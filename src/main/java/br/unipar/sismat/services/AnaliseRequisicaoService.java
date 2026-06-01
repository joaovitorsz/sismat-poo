package br.unipar.sismat.services;

import br.unipar.sismat.domains.Requisicao;
import br.unipar.sismat.domains.Usuario;
import br.unipar.sismat.enums.PerfilUsuarioEnum;
import br.unipar.sismat.enums.StatusRequisicaoEnum;
import br.unipar.sismat.exceptions.NaoEncontradoException;
import br.unipar.sismat.exceptions.OperacaoInvalidaException;
import br.unipar.sismat.exceptions.PermissaoNegadaException;
import br.unipar.sismat.exceptions.ValidacaoNegocioException;
import br.unipar.sismat.repositories.RequisicaoRepository;
import br.unipar.sismat.repositories.interfaces.RequisicaoRepositoryInterface;
import java.sql.SQLException;
import java.util.Date;

public class AnaliseRequisicaoService {

    private final RequisicaoRepositoryInterface requisicaoRepository;

    public AnaliseRequisicaoService() {
        this.requisicaoRepository = new RequisicaoRepository();
    }

    public Requisicao aprovar(Long idRequisicao, Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException,
                   NaoEncontradoException, OperacaoInvalidaException,
                   SQLException {

        validarEstoquista(usuarioLogado);

        Requisicao requisicao = buscarRequisicao(idRequisicao);

        if (requisicao.getStatus() != StatusRequisicaoEnum.PENDENTE) {
            throw new OperacaoInvalidaException(
                    "Apenas requisições pendentes podem ser aprovadas."
            );
        }

        requisicao.setStatus(StatusRequisicaoEnum.APROVADA);
        requisicao.setMotivoRejeicao(null);
        requisicao.setDtAtualizacao(new Date());

        return requisicaoRepository.atualizar(requisicao);
    }

    public Requisicao rejeitar(
            Long idRequisicao, Usuario usuarioLogado, String motivo)
            throws ValidacaoNegocioException, PermissaoNegadaException,
                   NaoEncontradoException, OperacaoInvalidaException,
                   SQLException {

        validarEstoquista(usuarioLogado);

        if (motivo == null || motivo.isBlank()) {
            throw new ValidacaoNegocioException("Rejeição exige motivo.");
        }

        Requisicao requisicao = buscarRequisicao(idRequisicao);

        if (requisicao.getStatus() != StatusRequisicaoEnum.PENDENTE) {
            throw new OperacaoInvalidaException(
                    "Apenas requisições pendentes podem ser rejeitadas."
            );
        }

        requisicao.setStatus(StatusRequisicaoEnum.REJEITADA);
        requisicao.setMotivoRejeicao(motivo);
        requisicao.setDtAtualizacao(new Date());

        return requisicaoRepository.atualizar(requisicao);
    }

    private Requisicao buscarRequisicao(Long idRequisicao)
            throws ValidacaoNegocioException, NaoEncontradoException,
                   SQLException {

        if (idRequisicao == null) {
            throw new ValidacaoNegocioException("Informe a requisição.");
        }

        Requisicao requisicao = requisicaoRepository.findById(idRequisicao);

        if (requisicao == null) {
            throw new NaoEncontradoException("Requisição não encontrada.");
        }

        return requisicao;
    }

    private void validarEstoquista(Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException {

        if (usuarioLogado == null) {
            throw new ValidacaoNegocioException("Usuário logado obrigatório.");
        }

        if (usuarioLogado.getPerfil() != PerfilUsuarioEnum.ESTOQUISTA) {
            throw new PermissaoNegadaException(
                    "Apenas o estoquista pode analisar requisições."
            );
        }
    }
}
