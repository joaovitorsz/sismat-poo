package br.unipar.sismat.repositories.interfaces;

import br.unipar.sismat.domains.Usuario;
import java.sql.SQLException;
import java.util.ArrayList;

public interface UsuarioRepositoryInterface {

    Usuario inserir(Usuario usuario) throws SQLException;

    Usuario atualizar(Usuario usuario) throws SQLException;

    void deletar(Long id) throws SQLException;

    Usuario findById(Long id) throws SQLException;

    Usuario findByEmail(String email) throws SQLException;

    ArrayList<Usuario> listarTodos() throws SQLException;
}
