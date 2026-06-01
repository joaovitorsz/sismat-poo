package br.unipar.sismat.repositories;

import br.unipar.sismat.domains.Produto;
import br.unipar.sismat.enums.StatusRegistroEnum;
import br.unipar.sismat.infrastructure.ConnectionFactory;
import br.unipar.sismat.repositories.interfaces.ProdutoRepositoryInterface;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class ProdutoRepository implements ProdutoRepositoryInterface {

    private static final String INSERT =
            "INSERT INTO produto "
            + "(codigo, descricao, unidade_medida, saldo_estoque, "
            + "status_registro, deletado, dt_criacao, dt_atualizacao) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String UPDATE =
            "UPDATE produto SET "
            + "codigo = ?, descricao = ?, unidade_medida = ?, saldo_estoque = ?, "
            + "status_registro = ?, deletado = ?, dt_atualizacao = ? "
            + "WHERE id_produto = ?";

    private static final String DELETE =
            "DELETE FROM produto WHERE id_produto = ?";

    private static final String FIND_BY_ID =
            "SELECT * FROM produto WHERE id_produto = ?";

    private static final String FIND_BY_CODIGO =
            "SELECT * FROM produto WHERE codigo = ?";

    private static final String FIND_ALL =
            "SELECT * FROM produto ORDER BY descricao";

    @Override
    public Produto inserir(Produto produto) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(
                     INSERT, Statement.RETURN_GENERATED_KEYS)) {

            pstm.setString(1, produto.getCodigo());
            pstm.setString(2, produto.getDescricao());
            pstm.setString(3, produto.getUnidadeMedida());
            pstm.setInt(4, produto.getSaldoEstoque());
            pstm.setString(5, produto.getStatusRegistro().toString());
            pstm.setBoolean(6, produto.getDeletado());
            pstm.setDate(7, new java.sql.Date(produto.getDtCriacao().getTime()));
            pstm.setDate(8, new java.sql.Date(produto.getDtAtualizacao().getTime()));

            pstm.executeUpdate();

            try (ResultSet rs = pstm.getGeneratedKeys()) {
                if (rs.next()) {
                    produto.setId(rs.getLong(1));
                }
            }

            return produto;
        }
    }

    @Override
    public Produto atualizar(Produto produto) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(UPDATE)) {

            pstm.setString(1, produto.getCodigo());
            pstm.setString(2, produto.getDescricao());
            pstm.setString(3, produto.getUnidadeMedida());
            pstm.setInt(4, produto.getSaldoEstoque());
            pstm.setString(5, produto.getStatusRegistro().toString());
            pstm.setBoolean(6, produto.getDeletado());
            pstm.setDate(7, new java.sql.Date(produto.getDtAtualizacao().getTime()));
            pstm.setLong(8, produto.getId());

            pstm.executeUpdate();

            return produto;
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
    public Produto findById(Long id) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_BY_ID)) {

            pstm.setLong(1, id);

            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return mapearProduto(rs);
                }

                return null;
            }
        }
    }

    @Override
    public Produto findByCodigo(String codigo) throws SQLException {
        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_BY_CODIGO)) {

            pstm.setString(1, codigo);

            try (ResultSet rs = pstm.executeQuery()) {
                if (rs.next()) {
                    return mapearProduto(rs);
                }

                return null;
            }
        }
    }

    @Override
    public ArrayList<Produto> listarTodos() throws SQLException {
        ArrayList<Produto> produtos = new ArrayList<>();

        try (Connection conn = new ConnectionFactory().getConnection();
             PreparedStatement pstm = conn.prepareStatement(FIND_ALL);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {
                produtos.add(mapearProduto(rs));
            }

            return produtos;
        }
    }

    private Produto mapearProduto(ResultSet rs) throws SQLException {
        Produto produto = new Produto();

        produto.setId(rs.getLong("id_produto"));
        produto.setCodigo(rs.getString("codigo"));
        produto.setDescricao(rs.getString("descricao"));
        produto.setUnidadeMedida(rs.getString("unidade_medida"));
        produto.setSaldoEstoque(rs.getInt("saldo_estoque"));
        produto.setStatusRegistro(
                StatusRegistroEnum.valueOf(rs.getString("status_registro"))
        );
        produto.setDeletado(rs.getBoolean("deletado"));
        produto.setDtCriacao(rs.getDate("dt_criacao"));
        produto.setDtAtualizacao(rs.getDate("dt_atualizacao"));

        return produto;
    }
}
