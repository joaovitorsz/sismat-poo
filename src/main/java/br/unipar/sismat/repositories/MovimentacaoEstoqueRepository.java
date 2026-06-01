package br.unipar.sismat.repositories;

import br.unipar.sismat.domains.MovimentacaoEstoque;
import br.unipar.sismat.domains.Produto;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.enums.TipoMovimentacaoEnum;
import br.unipar.sismat.infrastructure.ConnectionFactory;
import br.unipar.sismat.repositories.interfaces.MovimentacaoEstoqueRepositoryInterface;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class MovimentacaoEstoqueRepository
        implements MovimentacaoEstoqueRepositoryInterface {

    private static final String INSERT =
            "INSERT INTO movimentacao_estoque "
            + "(id_produto, tipo_movimentacao, quantidade, data_movimentacao, "
            + "status_registro, deletado, dt_criacao, dt_atualizacao) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String FIND_ALL =
            "SELECT m.*, p.codigo, p.descricao, p.unidade_medida, p.saldo_estoque, "
            + "p.status_registro AS produto_status_registro, "
            + "p.deletado AS produto_deletado, p.dt_criacao AS produto_dt_criacao, "
            + "p.dt_atualizacao AS produto_dt_atualizacao "
            + "FROM movimentacao_estoque m "
            + "INNER JOIN produto p ON p.id_produto = m.id_produto "
            + "ORDER BY m.data_movimentacao";

    @Override
    public MovimentacaoEstoque inserir(MovimentacaoEstoque movimentacao)
            throws SQLException {

        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(
                     INSERT, Statement.RETURN_GENERATED_KEYS)) {

            pstm.setLong(1, movimentacao.getProduto().getId());
            pstm.setString(2, movimentacao.getTipoMovimentacao().toString());
            pstm.setInt(3, movimentacao.getQuantidade());
            pstm.setDate(
                    4,
                    new java.sql.Date(movimentacao.getDataMovimentacao().getTime())
            );
            pstm.setString(5, movimentacao.getStatusRegistro().toString());
            pstm.setBoolean(6, movimentacao.getDeletado());
            pstm.setDate(
                    7,
                    new java.sql.Date(movimentacao.getDtCriacao().getTime())
            );
            pstm.setDate(
                    8,
                    new java.sql.Date(movimentacao.getDtAtualizacao().getTime())
            );

            pstm.executeUpdate();

            try (ResultSet rs = pstm.getGeneratedKeys()) {
                if (rs.next()) {
                    movimentacao.setId(rs.getLong(1));
                }
            }

            return movimentacao;
        }
    }

    @Override
    public ArrayList<MovimentacaoEstoque> listarTodos() throws SQLException {
        ArrayList<MovimentacaoEstoque> movimentacoes = new ArrayList<>();

        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_ALL);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {
                movimentacoes.add(mapearMovimentacao(rs));
            }

            return movimentacoes;
        }
    }

    private MovimentacaoEstoque mapearMovimentacao(ResultSet rs) throws SQLException {
        Produto produto = new Produto();

        produto.setId(rs.getLong("id_produto"));
        produto.setCodigo(rs.getString("codigo"));
        produto.setDescricao(rs.getString("descricao"));
        produto.setUnidadeMedida(rs.getString("unidade_medida"));
        produto.setSaldoEstoque(rs.getInt("saldo_estoque"));
        produto.setStatusRegistro(
                StatusRegistroEnum.valueOf(rs.getString("produto_status_registro"))
        );
        produto.setDeletado(rs.getBoolean("produto_deletado"));
        produto.setDtCriacao(rs.getDate("produto_dt_criacao"));
        produto.setDtAtualizacao(rs.getDate("produto_dt_atualizacao"));

        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque();

        movimentacao.setId(rs.getLong("id_movimentacao"));
        movimentacao.setProduto(produto);
        movimentacao.setTipoMovimentacao(
                TipoMovimentacaoEnum.valueOf(rs.getString("tipo_movimentacao"))
        );
        movimentacao.setQuantidade(rs.getInt("quantidade"));
        movimentacao.setDataMovimentacao(rs.getDate("data_movimentacao"));
        movimentacao.setStatusRegistro(
                StatusRegistroEnum.valueOf(rs.getString("status_registro"))
        );
        movimentacao.setDeletado(rs.getBoolean("deletado"));
        movimentacao.setDtCriacao(rs.getDate("dt_criacao"));
        movimentacao.setDtAtualizacao(rs.getDate("dt_atualizacao"));

        return movimentacao;
    }
}
