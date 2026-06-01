package br.unipar.sismat.repositories;

import br.unipar.sismat.domains.ItemRequisicao;
import br.unipar.sismat.domains.Produto;
import br.unipar.sismat.domains.Requisicao;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.infrastructure.ConnectionFactory;
import br.unipar.sismat.repositories.interfaces.ItemRequisicaoRepositoryInterface;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class ItemRequisicaoRepository implements ItemRequisicaoRepositoryInterface {

    private static final String INSERT =
            "INSERT INTO item_requisicao "
            + "(id_requisicao, id_produto, quantidade, status_registro, "
            + "deletado, dt_criacao, dt_atualizacao) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String FIND_BY_REQUISICAO =
            "SELECT ir.*, p.codigo, p.descricao, p.unidade_medida, "
            + "p.saldo_estoque, p.status_registro AS produto_status_registro, "
            + "p.deletado AS produto_deletado, p.dt_criacao AS produto_dt_criacao, "
            + "p.dt_atualizacao AS produto_dt_atualizacao "
            + "FROM item_requisicao ir "
            + "INNER JOIN produto p ON p.id_produto = ir.id_produto "
            + "WHERE ir.id_requisicao = ? "
            + "ORDER BY ir.id_item";

    @Override
    public ItemRequisicao inserir(ItemRequisicao item) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(
                     INSERT, Statement.RETURN_GENERATED_KEYS)) {

            pstm.setLong(1, item.getRequisicao().getId());
            pstm.setLong(2, item.getProduto().getId());
            pstm.setInt(3, item.getQuantidade());
            pstm.setString(4, item.getStatusRegistro().toString());
            pstm.setBoolean(5, item.getDeletado());
            pstm.setDate(6, new java.sql.Date(item.getDtCriacao().getTime()));
            pstm.setDate(7, new java.sql.Date(item.getDtAtualizacao().getTime()));

            pstm.executeUpdate();

            try (ResultSet rs = pstm.getGeneratedKeys()) {
                if (rs.next()) {
                    item.setId(rs.getLong(1));
                }
            }

            return item;
        }
    }

    @Override
    public ArrayList<ItemRequisicao> listarPorRequisicao(Long idRequisicao)
            throws SQLException {

        ArrayList<ItemRequisicao> itens = new ArrayList<>();

        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_BY_REQUISICAO)) {

            pstm.setLong(1, idRequisicao);

            try (ResultSet rs = pstm.executeQuery()) {
                while (rs.next()) {
                    itens.add(mapearItem(rs));
                }
            }

            return itens;
        }
    }

    private ItemRequisicao mapearItem(ResultSet rs) throws SQLException {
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

        Requisicao requisicao = new Requisicao();
        requisicao.setId(rs.getLong("id_requisicao"));

        ItemRequisicao item = new ItemRequisicao();

        item.setId(rs.getLong("id_item"));
        item.setRequisicao(requisicao);
        item.setProduto(produto);
        item.setQuantidade(rs.getInt("quantidade"));
        item.setStatusRegistro(
                StatusRegistroEnum.valueOf(rs.getString("status_registro"))
        );
        item.setDeletado(rs.getBoolean("deletado"));
        item.setDtCriacao(rs.getDate("dt_criacao"));
        item.setDtAtualizacao(rs.getDate("dt_atualizacao"));

        return item;
    }
}
