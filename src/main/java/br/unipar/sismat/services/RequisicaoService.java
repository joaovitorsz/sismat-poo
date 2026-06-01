package br.unipar.sismat.services;

import br.unipar.sismat.domains.ItemRequisicao;
import br.unipar.sismat.domains.Produto;
import br.unipar.sismat.domains.Requisicao;
import br.unipar.sismat.domains.Usuario;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.enums.StatusRequisicaoEnum;
import br.unipar.sismat.exceptions.EstoqueInsuficienteException;
import br.unipar.sismat.exceptions.ValidacaoNegocioException;
import br.unipar.sismat.repositories.ItemRequisicaoRepository;
import br.unipar.sismat.repositories.ProdutoRepository;
import br.unipar.sismat.repositories.RequisicaoRepository;
import br.unipar.sismat.repositories.interfaces.ItemRequisicaoRepositoryInterface;
import br.unipar.sismat.repositories.interfaces.ProdutoRepositoryInterface;
import br.unipar.sismat.repositories.interfaces.RequisicaoRepositoryInterface;
import java.sql.SQLException;
import java.util.Date;

public class RequisicaoService {

    private final RequisicaoRepositoryInterface requisicaoRepository;
    private final ItemRequisicaoRepositoryInterface itemRepository;
    private final ProdutoRepositoryInterface produtoRepository;

    public RequisicaoService() {
        this.requisicaoRepository = new RequisicaoRepository();
        this.itemRepository = new ItemRequisicaoRepository();
        this.produtoRepository = new ProdutoRepository();
    }

    public Requisicao realizarRequisicao(Requisicao requisicao, Usuario usuarioLogado)
            throws ValidacaoNegocioException, EstoqueInsuficienteException,
                   SQLException {

        if (usuarioLogado == null || usuarioLogado.getId() == null) {
            throw new ValidacaoNegocioException("Usuário deve estar autenticado.");
        }

        if (requisicao == null) {
            throw new ValidacaoNegocioException("Informe a requisição.");
        }

        if (requisicao.getItens() == null || requisicao.getItens().isEmpty()) {
            throw new ValidacaoNegocioException("Informe ao menos um item.");
        }

        for (ItemRequisicao item : requisicao.getItens()) {
            validarItem(item);
        }

        requisicao.setUsuario(usuarioLogado);
        requisicao.setDataRequisicao(new Date());
        requisicao.setStatus(StatusRequisicaoEnum.PENDENTE);
        requisicao.setStatusRegistro(StatusRegistroEnum.ATIVO);
        requisicao.setDeletado(Boolean.FALSE);
        requisicao.setDtCriacao(new Date());
        requisicao.setDtAtualizacao(new Date());

        requisicao = requisicaoRepository.inserir(requisicao);

        for (ItemRequisicao item : requisicao.getItens()) {
            item.setRequisicao(requisicao);
            item.setStatusRegistro(StatusRegistroEnum.ATIVO);
            item.setDeletado(Boolean.FALSE);
            item.setDtCriacao(new Date());
            item.setDtAtualizacao(new Date());

            itemRepository.inserir(item);
        }

        return requisicao;
    }

    private void validarItem(ItemRequisicao item)
            throws ValidacaoNegocioException, EstoqueInsuficienteException,
                   SQLException {

        if (item == null) {
            throw new ValidacaoNegocioException("Item da requisição obrigatório.");
        }

        if (item.getProduto() == null || item.getProduto().getId() == null) {
            throw new ValidacaoNegocioException("Produto obrigatório.");
        }

        if (item.getQuantidade() == null || item.getQuantidade() <= 0) {
            throw new ValidacaoNegocioException("Quantidade inválida.");
        }

        Produto produtoBanco = produtoRepository.findById(item.getProduto().getId());

        if (produtoBanco == null) {
            throw new ValidacaoNegocioException("Produto não encontrado.");
        }

        if (item.getQuantidade() > produtoBanco.getSaldoEstoque()) {
            throw new EstoqueInsuficienteException(
                    "Estoque insuficiente para o produto: "
                    + produtoBanco.getDescricao()
            );
        }

        item.setProduto(produtoBanco);
    }
}
