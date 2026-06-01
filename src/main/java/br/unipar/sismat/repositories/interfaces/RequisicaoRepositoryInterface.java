package br.unipar.sismat.repositories.interfaces;

import br.unipar.sismat.domains.Requisicao;
import java.sql.SQLException;
import java.util.ArrayList;

public interface RequisicaoRepositoryInterface {

    Requisicao inserir(Requisicao requisicao) throws SQLException;

    Requisicao atualizar(Requisicao requisicao) throws SQLException;

    void deletar(Long id) throws SQLException;

    Requisicao findById(Long id) throws SQLException;

    ArrayList<Requisicao> listarTodos() throws SQLException;

    ArrayList<Requisicao> listarPendentes() throws SQLException;

    ArrayList<Requisicao> listarAprovadas() throws SQLException;
}
