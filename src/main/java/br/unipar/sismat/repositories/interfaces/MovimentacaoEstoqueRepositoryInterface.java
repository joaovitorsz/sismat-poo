package br.unipar.sismat.repositories.interfaces;

import br.unipar.sismat.domains.MovimentacaoEstoque;
import java.sql.SQLException;
import java.util.ArrayList;

public interface MovimentacaoEstoqueRepositoryInterface {

    MovimentacaoEstoque inserir(MovimentacaoEstoque movimentacao) throws SQLException;

    ArrayList<MovimentacaoEstoque> listarTodos() throws SQLException;
}
