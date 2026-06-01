package br.unipar.sismat.services;

import br.unipar.sismat.domains.ItemRequisicao;
import br.unipar.sismat.domains.MovimentacaoEstoque;
import br.unipar.sismat.domains.Produto;
import br.unipar.sismat.domains.Requisicao;
import br.unipar.sismat.domains.Usuario;
import br.unipar.sismat.enums.PerfilUsuarioEnum;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.enums.StatusRequisicaoEnum;
import br.unipar.sismat.enums.TipoMovimentacaoEnum;
import br.unipar.sismat.exceptions.EstoqueInsuficienteException;
import br.unipar.sismat.exceptions.NaoEncontradoException;
import br.unipar.sismat.exceptions.OperacaoInvalidaException;
import br.unipar.sismat.exceptions.PermissaoNegadaException;
import br.unipar.sismat.exceptions.ValidacaoNegocioException;
import br.unipar.sismat.repositories.ItemRequisicaoRepository;
import br.unipar.sismat.repositories.MovimentacaoEstoqueRepository;
import br.unipar.sismat.repositories.ProdutoRepository;
import br.unipar.sismat.repositories.RequisicaoRepository;
import br.unipar.sismat.repositories.interfaces.ItemRequisicaoRepositoryInterface;
import br.unipar.sismat.repositories.interfaces.MovimentacaoEstoqueRepositoryInterface;
import br.unipar.sismat.repositories.interfaces.ProdutoRepositoryInterface;
import br.unipar.sismat.repositories.interfaces.RequisicaoRepositoryInterface;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class EntregaMaterialService {

    private final RequisicaoRepositoryInterface requisicaoRepository;
    private final ItemRequisicaoRepositoryInterface itemRepository;
    private final ProdutoRepositoryInterface produtoRepository;
    private final MovimentacaoEstoqueRepositoryInterface movimentacaoRepository;

    public EntregaMaterialService() {
        this.requisicaoRepository = new RequisicaoRepository();
        this.itemRepository = new ItemRequisicaoRepository();
        this.produtoRepository = new ProdutoRepository();
        this.movimentacaoRepository = new MovimentacaoEstoqueRepository();
    }

    public Requisicao entregar(Long idRequisicao, Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException,
                   NaoEncontradoException, OperacaoInvalidaException,
                   EstoqueInsuficienteException, SQLException {

        validarEstoquista(usuarioLogado);

        if (idRequisicao == null) {
            throw new ValidacaoNegocioException("Informe a requisição.");
        }

        Requisicao requisicao = requisicaoRepository.findById(idRequisicao);

        if (requisicao == null) {
            throw new NaoEncontradoException("Requisição não encontrada.");
        }

        if (requisicao.getStatus() != StatusRequisicaoEnum.APROVADA) {
            throw new OperacaoInvalidaException(
                    "Apenas requisições aprovadas podem ser entregues."
            );
        }

        ArrayList<ItemRequisicao> itens =
                itemRepository.listarPorRequisicao(idRequisicao);

        if (itens.isEmpty()) {
            throw new ValidacaoNegocioException("Requisição sem itens.");
        }

        for (ItemRequisicao item : itens) {
            Produto produto = produtoRepository.findById(item.getProduto().getId());

            if (produto == null) {
                throw new NaoEncontradoException("Produto não encontrado.");
            }

            int novoSaldo = produto.getSaldoEstoque() - item.getQuantidade();

            if (novoSaldo < 0) {
                throw new EstoqueInsuficienteException(
                        "Estoque não pode ficar negativo para o produto: "
                        + produto.getDescricao()
                );
            }

            produto.setSaldoEstoque(novoSaldo);
            produto.setDtAtualizacao(new Date());
            produtoRepository.atualizar(produto);

            MovimentacaoEstoque movimentacao = criarMovimentacaoSaida(item, produto);
            movimentacaoRepository.inserir(movimentacao);
        }

        requisicao.setStatus(StatusRequisicaoEnum.ENTREGUE);
        requisicao.setDtAtualizacao(new Date());

        return requisicaoRepository.atualizar(requisicao);
    }

    private MovimentacaoEstoque criarMovimentacaoSaida(
            ItemRequisicao item, Produto produto) {

        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque();

        movimentacao.setProduto(produto);
        movimentacao.setTipoMovimentacao(TipoMovimentacaoEnum.SAIDA);
        movimentacao.setQuantidade(item.getQuantidade());
        movimentacao.setDataMovimentacao(new Date());
        movimentacao.setStatusRegistro(StatusRegistroEnum.ATIVO);
        movimentacao.setDeletado(Boolean.FALSE);
        movimentacao.setDtCriacao(new Date());
        movimentacao.setDtAtualizacao(new Date());

        return movimentacao;
    }

    private void validarEstoquista(Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException {

        if (usuarioLogado == null) {
            throw new ValidacaoNegocioException("Usuário logado obrigatório.");
        }

        if (usuarioLogado.getPerfil() != PerfilUsuarioEnum.ESTOQUISTA) {
            throw new PermissaoNegadaException(
                    "Apenas o estoquista pode entregar materiais."
            );
        }
    }
}
