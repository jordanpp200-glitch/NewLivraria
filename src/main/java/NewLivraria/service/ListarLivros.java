package NewLivraria.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import NewLivraria.Conexao;

public class ListarLivros {

    public void listar() {

        String sql = "SELECT * FROM livros";

        try {

            Connection conn = Conexao.conectar();

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Título: " + rs.getString("titulo"));
                System.out.println("Autor: " + rs.getString("autor"));
                System.out.println("Preço: " + rs.getDouble("preco"));
                System.out.println("-------------------------");
            }

        } catch (SQLException e) {

            System.out.println("Erro ao listar: " + e.getMessage());
        }
    }
}

