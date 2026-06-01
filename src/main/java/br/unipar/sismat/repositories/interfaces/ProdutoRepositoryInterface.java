package br.unipar.sismat.repositories.interfaces;

import br.unipar.sismat.domains.Produto;
import java.sql.SQLException;
import java.util.ArrayList;

public interface ProdutoRepositoryInterface {

    Produto inserir(Produto produto) throws SQLException;

    Produto atualizar(Produto produto) throws SQLException;

    void deletar(Long id) throws SQLException;

    Produto findById(Long id) throws SQLException;

    Produto findByCodigo(String codigo) throws SQLException;

    ArrayList<Produto> listarTodos() throws SQLException;
}
