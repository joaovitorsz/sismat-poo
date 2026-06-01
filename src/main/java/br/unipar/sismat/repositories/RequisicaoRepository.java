package br.unipar.sismat.repositories;

import br.unipar.sismat.domains.Requisicao;
import br.unipar.sismat.domains.Usuario;
import br.unipar.sismat.enums.PerfilUsuarioEnum;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.enums.StatusRequisicaoEnum;
import br.unipar.sismat.infrastructure.ConnectionFactory;
import br.unipar.sismat.repositories.interfaces.RequisicaoRepositoryInterface;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class RequisicaoRepository implements RequisicaoRepositoryInterface {

    private static final String SELECT_BASE =
            "SELECT r.*, "
            + "u.id_usuario, u.nome, u.setor, u.email, u.senha, u.perfil, "
            + "u.status_registro AS usuario_status_registro, "
            + "u.deletado AS usuario_deletado, "
            + "u.dt_criacao AS usuario_dt_criacao, "
            + "u.dt_atualizacao AS usuario_dt_atualizacao "
            + "FROM requisicao r "
            + "INNER JOIN usuario u ON u.id_usuario = r.id_usuario ";

    private static final String INSERT =
            "INSERT INTO requisicao "
            + "(id_usuario, data_requisicao, status, motivo_rejeicao, "
            + "status_registro, deletado, dt_criacao, dt_atualizacao) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE =
            "UPDATE requisicao SET "
            + "status = ?, motivo_rejeicao = ?, status_registro = ?, "
            + "deletado = ?, dt_atualizacao = ? "
            + "WHERE id_requisicao = ?";

    private static final String DELETE =
            "DELETE FROM requisicao WHERE id_requisicao = ?";

    private static final String FIND_BY_ID =
            SELECT_BASE + "WHERE r.id_requisicao = ?";

    private static final String FIND_ALL =
            SELECT_BASE + "ORDER BY r.id_requisicao";

    private static final String FIND_PENDENTES =
            SELECT_BASE + "WHERE r.status = 'PENDENTE' ORDER BY r.id_requisicao";

    private static final String FIND_APROVADAS =
            SELECT_BASE + "WHERE r.status = 'APROVADA' ORDER BY r.id_requisicao";

    @Override
    public Requisicao inserir(Requisicao requisicao) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(
                     INSERT, Statement.RETURN_GENERATED_KEYS)) {

            pstm.setLong(1, requisicao.getUsuario().getId());
            pstm.setDate(
                    2,
                    new java.sql.Date(requisicao.getDataRequisicao().getTime())
            );
            pstm.setString(3, requisicao.getStatus().toString());
            pstm.setString(4, requisicao.getMotivoRejeicao());
            pstm.setString(5, requisicao.getStatusRegistro().toString());
            pstm.setBoolean(6, requisicao.getDeletado());
            pstm.setDate(7, new java.sql.Date(requisicao.getDtCriacao().getTime()));
            pstm.setDate(
                    8,
                    new java.sql.Date(requisicao.getDtAtualizacao().getTime())
            );

            pstm.executeUpdate();

            try (ResultSet rs = pstm.getGeneratedKeys()) {
                if (rs.next()) {
                    requisicao.setId(rs.getLong(1));
                }
            }

            return requisicao;
        }
    }

    @Override
    public Requisicao atualizar(Requisicao requisicao) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(UPDATE)) {

            pstm.setString(1, requisicao.getStatus().toString());
            pstm.setString(2, requisicao.getMotivoRejeicao());
            pstm.setString(3, requisicao.getStatusRegistro().toString());
            pstm.setBoolean(4, requisicao.getDeletado());
            pstm.setDate(
                    5,
                    new java.sql.Date(requisicao.getDtAtualizacao().getTime())
            );
            pstm.setLong(6, requisicao.getId());

            pstm.executeUpdate();

            return requisicao;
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
    public Requisicao findById(Long id) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_BY_ID)) {

            pstm.setLong(1, id);

            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return mapearRequisicao(rs);
                }

                return null;
            }
        }
    }

    @Override
    public ArrayList<Requisicao> listarTodos() throws SQLException {
        return listarPorSql(FIND_ALL);
    }

    @Override
    public ArrayList<Requisicao> listarPendentes() throws SQLException {
        return listarPorSql(FIND_PENDENTES);
    }

    @Override
    public ArrayList<Requisicao> listarAprovadas() throws SQLException {
        return listarPorSql(FIND_APROVADAS);
    }

    private ArrayList<Requisicao> listarPorSql(String sql) throws SQLException {
        ArrayList<Requisicao> requisicoes = new ArrayList<>();

        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(sql);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {
                requisicoes.add(mapearRequisicao(rs));
            }

            return requisicoes;
        }
    }

    private Requisicao mapearRequisicao(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();

        usuario.setId(rs.getLong("id_usuario"));
        usuario.setNome(rs.getString("nome"));
        usuario.setSetor(rs.getString("setor"));
        usuario.setEmail(rs.getString("email"));
        usuario.setSenha(rs.getString("senha"));
        usuario.setPerfil(PerfilUsuarioEnum.valueOf(rs.getString("perfil")));
        usuario.setStatusRegistro(
                StatusRegistroEnum.valueOf(rs.getString("usuario_status_registro"))
        );
        usuario.setDeletado(rs.getBoolean("usuario_deletado"));
        usuario.setDtCriacao(rs.getDate("usuario_dt_criacao"));
        usuario.setDtAtualizacao(rs.getDate("usuario_dt_atualizacao"));

        Requisicao requisicao = new Requisicao();

        requisicao.setId(rs.getLong("id_requisicao"));
        requisicao.setUsuario(usuario);
        requisicao.setDataRequisicao(rs.getDate("data_requisicao"));
        requisicao.setStatus(StatusRequisicaoEnum.valueOf(rs.getString("status")));
        requisicao.setMotivoRejeicao(rs.getString("motivo_rejeicao"));
        requisicao.setStatusRegistro(
                StatusRegistroEnum.valueOf(rs.getString("status_registro"))
        );
        requisicao.setDeletado(rs.getBoolean("deletado"));
        requisicao.setDtCriacao(rs.getDate("dt_criacao"));
        requisicao.setDtAtualizacao(rs.getDate("dt_atualizacao"));

        return requisicao;
    }
}
