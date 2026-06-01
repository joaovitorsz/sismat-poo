package br.unipar.sismat.services;

import br.unipar.sismat.domains.Produto;
import br.unipar.sismat.domains.Usuario;
import br.unipar.sismat.enums.PerfilUsuarioEnum;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.exceptions.NaoEncontradoException;
import br.unipar.sismat.exceptions.PermissaoNegadaException;
import br.unipar.sismat.exceptions.ValidacaoNegocioException;
import br.unipar.sismat.repositories.ProdutoRepository;
import br.unipar.sismat.repositories.interfaces.ProdutoRepositoryInterface;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

public class ProdutoService {

    private final ProdutoRepositoryInterface produtoRepository;

    public ProdutoService() {
        this.produtoRepository = new ProdutoRepository();
    }

    public Produto inserir(Produto produto, Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException, SQLException {

        validarAdministrador(usuarioLogado);
        validarProduto(produto);

        if (produtoRepository.findByCodigo(produto.getCodigo()) != null) {
            throw new ValidacaoNegocioException("Produto já cadastrado.");
        }

        produto.setStatusRegistro(StatusRegistroEnum.ATIVO);
        produto.setDeletado(Boolean.FALSE);
        produto.setDtCriacao(new Date());
        produto.setDtAtualizacao(new Date());

        return produtoRepository.inserir(produto);
    }

    public Produto atualizar(Produto produto, Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException,
                   NaoEncontradoException, SQLException {

        validarAdministrador(usuarioLogado);

        if (produto == null || produto.getId() == null) {
            throw new ValidacaoNegocioException("Informe o produto para atualização.");
        }

        if (produtoRepository.findById(produto.getId()) == null) {
            throw new NaoEncontradoException("Produto não encontrado.");
        }

        validarProduto(produto);
        produto.setDtAtualizacao(new Date());

        return produtoRepository.atualizar(produto);
    }

    public void deletar(Long id, Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException,
                   NaoEncontradoException, SQLException {

        validarAdministrador(usuarioLogado);

        if (id == null) {
            throw new ValidacaoNegocioException("Informe o ID do produto.");
        }

        if (produtoRepository.findById(id) == null) {
            throw new NaoEncontradoException("Produto não encontrado.");
        }

        produtoRepository.deletar(id);
    }

    public Produto findById(Long id)
            throws ValidacaoNegocioException, NaoEncontradoException, SQLException {

        if (id == null) {
            throw new ValidacaoNegocioException("Informe o ID do produto.");
        }

        Produto produto = produtoRepository.findById(id);

        if (produto == null) {
            throw new NaoEncontradoException("Produto não encontrado.");
        }

        return produto;
    }

    public ArrayList<Produto> listarTodos() throws SQLException {
        return produtoRepository.listarTodos();
    }

    private void validarProduto(Produto produto) throws ValidacaoNegocioException {
        if (produto == null) {
            throw new ValidacaoNegocioException("Informe o produto.");
        }

        if (produto.getCodigo() == null || produto.getCodigo().isBlank()) {
            throw new ValidacaoNegocioException("Informe o código do produto.");
        }

        if (produto.getDescricao() == null || produto.getDescricao().isBlank()) {
            throw new ValidacaoNegocioException("Informe a descrição do produto.");
        }

        if (produto.getUnidadeMedida() == null
                || produto.getUnidadeMedida().isBlank()) {

            throw new ValidacaoNegocioException("Informe a unidade de medida.");
        }

        if (produto.getSaldoEstoque() == null || produto.getSaldoEstoque() < 0) {
            throw new ValidacaoNegocioException(
                    "Informe um saldo de estoque válido."
            );
        }
    }

    private void validarAdministrador(Usuario usuarioLogado)
            throws ValidacaoNegocioException, PermissaoNegadaException {

        if (usuarioLogado == null) {
            throw new ValidacaoNegocioException("Usuário logado obrigatório.");
        }

        if (usuarioLogado.getPerfil() != PerfilUsuarioEnum.ADMINISTRADOR) {
            throw new PermissaoNegadaException(
                    "Apenas administradores podem gerenciar produtos."
            );
        }
    }
}
