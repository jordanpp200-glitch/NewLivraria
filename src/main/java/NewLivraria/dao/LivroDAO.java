package NewLivraria.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import NewLivraria.Conexao;
import NewLivraria.model.Livro;

public class LivroDAO {

    public boolean livroExiste(String titulo) {

        String sql = "SELECT COUNT(*) FROM livros WHERE titulo = ?";

        try (
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, titulo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("Erro ao verificar livro: " + e.getMessage());
        }

        return false;
    }

    public void cadastrarLivro(Livro livro) {

        if (livroExiste(livro.getTitulo())) {
            System.out.println("Livro já cadastrado: " + livro.getTitulo());
            return;
        }

        String sql = "INSERT INTO livros (titulo, autor, preco) VALUES (?, ?, ?)";

        try (
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setDouble(3, livro.getPreco());

            int linhas = ps.executeUpdate();

            if (linhas > 0) {
                System.out.println("Livro cadastrado com sucesso!");
            }

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar livro: " + e.getMessage());
        }
    }

    public List<Livro> listarLivros() {

        List<Livro> livros = new ArrayList<>();

        String sql = "SELECT * FROM livros";

        try (
            Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                Livro livro = new Livro();

                livro.setId(rs.getInt("id"));
                livro.setTitulo(rs.getString("titulo"));
                livro.setAutor(rs.getString("autor"));
                livro.setPreco(rs.getDouble("preco"));
                livro.setImagem(rs.getString("imagem"));

                livros.add(livro);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar livros: " + e.getMessage());
        }

        return livros;
    }

}