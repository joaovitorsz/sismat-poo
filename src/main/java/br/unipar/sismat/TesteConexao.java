/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unipar.sismat;

import br.unipar.sismat.infrastructure.ConnectionFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 *
 * @author joaos
 */
public class TesteConexao {

    public static void main(String[] args) {

        String sql = "SELECT id_produto, codigo, descricao, saldo_estoque FROM produto LIMIT 5";

        try {
            Connection conn = new ConnectionFactory().getConnection();
            PreparedStatement pstm = conn.prepareStatement(sql);
            ResultSet rs = pstm.executeQuery();

            while (rs.next()) {
                System.out.println("ID: " + rs.getLong("id_produto"));
                System.out.println("Código: " + rs.getString("codigo"));
                System.out.println("Descrição: " + rs.getString("descricao"));
                System.out.println("Estoque: " + rs.getInt("saldo_estoque"));
                System.out.println("---------------------");
            }

            rs.close();
            pstm.close();
            conn.close();

        } catch (Exception exception) {
            System.out.println("Erro ao consultar produto:");
            System.out.println(exception.getMessage());
        }
    }
}
