package NewLivraria;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import NewLivraria.model.Livro;

public class UsuarioDAO {

    public void cadastrarUsuario(Livro livro) {

        String sql
                = "INSERT INTO livros (titulo, autor, preco) VALUES (?, ?, ?)";

        try (PreparedStatement ps = Conexao.conectar().prepareStatement(sql)) {

            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setDouble(3, livro.getPreco());

            ps.execute();

            System.out.println("Usuário cadastrado!");

        } catch (SQLException e) {

            System.out.println("Erro: " + e.getMessage());
        }
    }
}