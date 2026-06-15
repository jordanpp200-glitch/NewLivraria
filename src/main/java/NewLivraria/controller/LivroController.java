package NewLivraria.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import NewLivraria.Conexao;
import NewLivraria.model.Livro;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/livros")
public class LivroController {

        @GetMapping
        public List<Livro> listarLivros() {

                    List<Livro> livros = new ArrayList<>();

                Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 39.90,
                                "http://localhost:8080/imagens/livro1.jpg");
                livro1.setId(1);
                livros.add(livro1);

                Livro livro2 = new Livro("O Hobbit", "J.R.R Tolkien", 59.90,
                                "http://localhost:8080/imagens/livro2.jpg");
                livro2.setId(2);
                livros.add(livro2);

                Livro livro3 = new Livro("Harry Potter", "J.K. Rowling", 49.90,
                                "http://localhost:8080/imagens/livro3.jpg");
                livro3.setId(3);
                livros.add(livro3);

                Livro livro4 = new Livro("Percy Jackson", "Rick Riordan", 44.90,
                                "http://localhost:8080/imagens/livro4.jpg");
                livro4.setId(4);
                livros.add(livro4);

                Livro livro5 = new Livro("A Revolução dos Bichos", "George Orwell", 34.90,
                                "http://localhost:8080/imagens/livro5.jpg");
                livro5.setId(5);
                livros.add(livro5);

                Livro livro6 = new Livro("1984", "George Orwell", 42.90,
                                "http://localhost:8080/imagens/livro6.jpg");
                livro6.setId(6);
                livros.add(livro6);

                Livro livro7 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 29.90,
                                "http://localhost:8080/imagens/livro7.jpg");
                livro7.setId(7);
                livros.add(livro7);

                Livro livro8 = new Livro("Capitães da Areia", "Jorge Amado", 37.90,
                                "http://localhost:8080/imagens/livro8.jpg");
                livro8.setId(8);
                livros.add(livro8);

                Livro livro9 = new Livro("Senhor dos Anéis", "J.R.R Tolkien", 89.90,
                                "http://localhost:8080/imagens/livro9.jpg");
                livro9.setId(9);
                livros.add(livro9);

                Livro livro10 = new Livro("As Crônicas de Nárnia", "C.S. Lewis", 69.90,
                                "http://localhost:8080/imagens/livro10.jpg");
                livro10.setId(10);
                livros.add(livro10);

                Livro livro11 = new Livro("Os Miseráveis", "Victor Hugo", 39.90,
                                "http://localhost:8080/imagens/livro11.jpg");
                livro11.setId(11);
                livros.add(livro11);

                Livro livro12 = new Livro("A Metamorfose", "Franz Kafka", 42.90,
                                "http://localhost:8080/imagens/livro12.jpg");
                livro12.setId(12);
                livros.add(livro12);

                Livro livro13 = new Livro("Drácula", "Bram Stoker", 35.90,
                                "http://localhost:8080/imagens/livro13.jpg");
                livro13.setId(13);
                livros.add(livro13);

                Livro livro14 = new Livro("Fahrenheit", "Mary Shelley", 49.90,
                                "http://localhost:8080/imagens/livro14.jpg");
                livro14.setId(14);
                livros.add(livro14);

                Livro livro15 = new Livro("O Senhor dos Anéis", "J.R.R Tolkien", 54.90,
                                "http://localhost:8080/imagens/livro15.jpg");
                livro15.setId(15);
                livros.add(livro15);

                Livro livro16 = new Livro("As Crônicas de Nárnia", "C.S. Lewis", 29.90,
                                "http://localhost:8080/imagens/livro16.jpg");
                livro16.setId(16);
                livros.add(livro16);

                Livro livro17 = new Livro("Jogos Vorazes", "Suzanne Collins", 44.90,
                                "http://localhost:8080/imagens/livro17.jpg");
                livro17.setId(17);
                livros.add(livro17);

                Livro livro18 = new Livro("Twilight", "Stephenie Meyer", 37.90,
                                "http://localhost:8080/imagens/livro18.jpg");
                livro18.setId(18);
                livros.add(livro18);

                Livro livro19 = new Livro("IT", "Stephen King", 41.90,
                                "http://localhost:8080/imagens/livro19.jpg");
                livro19.setId(19);
                livros.add(livro19);

                Livro livro20 = new Livro("O Iluminado", "Stephen King", 59.90,
                                "http://localhost:8080/imagens/livro20.jpg");
                livro20.setId(20);
                livros.add(livro20);

                Livro livro21 = new Livro("A Culpa é das Estrelas", "John Green", 39.90,
                                "http://localhost:8080/imagens/livro21.jpg");
                livro21.setId(21);
                livros.add(livro21);

                Livro livro22 = new Livro("O Código Da Vinci", "Dan Brown", 45.90,
                                "http://localhost:8080/imagens/livro22.jpg");
                livro22.setId(22);
                livros.add(livro22);

                Livro livro23 = new Livro("Anjos e Demônios", "Dan Brown", 34.90,
                                "http://localhost:8080/imagens/livro23.jpg");
                livro23.setId(23);
                livros.add(livro23);

                Livro livro24 = new Livro("O Alquimista", "Paulo Coelho", 62.90,
                                "http://localhost:8080/imagens/livro24.jpg");
                livro24.setId(24);
                livros.add(livro24);

                Livro livro25 = new Livro("Memorias Póstumas de Brás Cubas", "Machado de Assis", 48.90,
                                "http://localhost:8080/imagens/livro25.jpg");
                livro25.setId(25);
                livros.add(livro25);

                Livro livro26 = new Livro("Capitães de Areia", "Jorge Amado", 57.90,
                                "http://localhost:8080/imagens/livro26.jpg");
                livro26.setId(26);
                livros.add(livro26);

                Livro livro27 = new Livro("Vidas Secas", "Graciliano Ramos", 39.90,
                                "http://localhost:8080/imagens/livro27.jpg");
                livro27.setId(27);
                livros.add(livro27);

                Livro livro28 = new Livro("O Cortiço", "Aluísio Azevedo", 33.90,
                                "http://localhost:8080/imagens/livro28.jpg");
                livro28.setId(28);
                livros.add(livro28);

                Livro livro29 = new Livro("A Divina Comédia", "Dante Alighieri", 51.90,
                                "http://localhost:8080/imagens/livro29.jpg");
                livro29.setId(29);
                livros.add(livro29);

                Livro livro30 = new Livro("Hamlet", "William Shakespeare", 43.90,
                                "http://localhost:8080/imagens/livro30.jpg");
                livro30.setId(30);
                livros.add(livro30);

                Livro livro31 = new Livro("Romeu e Julieta", "William Shakespeare", 69.90,
                                "http://localhost:8080/imagens/livro31.jpg");
                livro31.setId(31);
                livros.add(livro31);

                Livro livro32 = new Livro("The Catcher in the Rye", "J.D. Salinger", 38.90,
                                "http://localhost:8080/imagens/livro32.jpg");
                livro32.setId(32);
                livros.add(livro32);

                Livro livro33 = new Livro("frankenstein 451", "Ray Bradbury", 46.90,
                                "http://localhost:8080/imagens/livro33.jpg");
                livro33.setId(33);
                livros.add(livro33);

                Livro livro34 = new Livro("A menina que roubava livros", "Markus Zusak", 52.90,
                                "http://localhost:8080/imagens/livro34.jpg");
                livro34.setId(34);
                livros.add(livro34);

                String sql = "SELECT * FROM livros";

                try (
                                Connection conn = Conexao.conectar();
                                PreparedStatement ps = conn.prepareStatement(sql);
                                ResultSet rs = ps.executeQuery()) {

                        while (rs.next()) {

                                Livro livro = new Livro();

                                livro.setId(rs.getInt("id"));
                                livro.setTitulo(rs.getString("titulo"));
                                livro.setAutor(rs.getString("autor"));
                                livro.setPreco(rs.getDouble("preco"));

                                livros.add(livro);
                        }

                } catch (java.sql.SQLException e) {
                        throw new RuntimeException("Erro ao listar livros", e);
                }

                  return livros;
        }
}