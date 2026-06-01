package br.unipar.sismat.repositories;

import br.unipar.sismat.domains.Usuario;
import br.unipar.sismat.enums.PerfilUsuarioEnum;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.infrastructure.ConnectionFactory;
import br.unipar.sismat.repositories.interfaces.UsuarioRepositoryInterface;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class UsuarioRepository implements UsuarioRepositoryInterface {

    private static final String INSERT =
            "INSERT INTO usuario "
            + "(nome, setor, email, senha, perfil, status_registro, deletado, "
            + "dt_criacao, dt_atualizacao) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE =
            "UPDATE usuario SET "
            + "nome = ?, setor = ?, email = ?, senha = ?, perfil = ?, "
            + "status_registro = ?, deletado = ?, dt_atualizacao = ? "
            + "WHERE id_usuario = ?";

    private static final String DELETE =
            "DELETE FROM usuario WHERE id_usuario = ?";

    private static final String FIND_BY_ID =
            "SELECT * FROM usuario WHERE id_usuario = ?";

    private static final String FIND_BY_EMAIL =
            "SELECT * FROM usuario WHERE email = ?";

    private static final String FIND_ALL =
            "SELECT * FROM usuario ORDER BY nome";

    @Override
    public Usuario inserir(Usuario usuario) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(
                     INSERT, Statement.RETURN_GENERATED_KEYS)) {

            preencherStatement(usuario, pstm, false);
            pstm.executeUpdate();

            try (ResultSet rs = pstm.getGeneratedKeys()) {
                if (rs.next()) {
                    usuario.setId(rs.getLong(1));
                }
            }

            return usuario;
        }
    }

    @Override
    public Usuario atualizar(Usuario usuario) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(UPDATE)) {

            preencherStatement(usuario, pstm, true);
            pstm.executeUpdate();

            return usuario;
        }
    }

    @Override
    public void deletar(Long id) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(DELETE)) {

            pstm.setLong(1, id);
            pstm.executeUpdate();
        }
    }

    @Override
    public Usuario findById(Long id) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_BY_ID)) {

            pstm.setLong(1, id);

            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }

                return null;
            }
        }
    }

    @Override
    public Usuario findByEmail(String email) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_BY_EMAIL)) {

            pstm.setString(1, email);

            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return mapearUsuario(rs);
                }

                return null;
            }
        }
    }

    @Override
    public ArrayList<Usuario> listarTodos() throws SQLException {
        ArrayList<Usuario> usuarios = new ArrayList<>();

        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_ALL);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {
                usuarios.add(mapearUsuario(rs));
            }

            return usuarios;
        }
    }

    private void preencherStatement(
            Usuario usuario, PreparedStatement pstm, boolean atualizar) throws SQLException {

        pstm.setString(1, usuario.getNome());
        pstm.setString(2, usuario.getSetor());
        pstm.setString(3, usuario.getEmail());
        pstm.setString(4, usuario.getSenha());
        pstm.setString(5, usuario.getPerfil().toString());
        pstm.setString(6, usuario.getStatusRegistro().toString());
        pstm.setBoolean(7, usuario.getDeletado());

        if (atualizar) {
            pstm.setDate(
                    8,
                    new java.sql.Date(usuario.getDtAtualizacao().getTime())
            );
            pstm.setLong(9, usuario.getId());
        } else {
            pstm.setDate(
                    8,
                    new java.sql.Date(usuario.getDtCriacao().getTime())
            );
            pstm.setDate(
                    9,
                    new java.sql.Date(usuario.getDtAtualizacao().getTime())
            );
        }
    }

    private Usuario mapearUsuario(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();

        usuario.setId(rs.getLong("id_usuario"));
        usuario.setNome(rs.getString("nome"));
        usuario.setSetor(rs.getString("setor"));
        usuario.setEmail(rs.getString("email"));
        usuario.setSenha(rs.getString("senha"));
        usuario.setPerfil(PerfilUsuarioEnum.valueOf(rs.getString("perfil")));
        usuario.setStatusRegistro(
                StatusRegistroEnum.valueOf(rs.getString("status_registro"))
        );
        usuario.setDeletado(rs.getBoolean("deletado"));
        usuario.setDtCriacao(rs.getDate("dt_criacao"));
        usuario.setDtAtualizacao(rs.getDate("dt_atualizacao"));

        return usuario;
    }
}
