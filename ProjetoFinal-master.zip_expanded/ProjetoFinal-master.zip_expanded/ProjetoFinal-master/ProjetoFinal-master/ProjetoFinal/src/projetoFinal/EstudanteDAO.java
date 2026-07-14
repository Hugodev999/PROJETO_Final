package projetoFinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstudanteDAO {

    public void cadastrarEstudante(Estudante estudante) {
        String sql = "INSERT INTO estudante (matricula, nome_completo, data_nascimento) VALUES (?, ?, ?)";
        
        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, estudante.getMatricula());
            stmt.setString(2, estudante.getNomeCompleto());
            stmt.setDouble(3, estudante.getDataNascimento());
            
            stmt.executeUpdate();
            System.out.println("Estudante cadastrado com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar estudante: " + e.getMessage());
        }
    }

    public Estudante consultarEstudante(String termoBusca) {
        // Agora busca por matrícula EXATA ou por partes do NOME
        String sql = "SELECT * FROM estudante WHERE matricula = ? OR nome_completo LIKE ?";
        Estudante estudante = null;

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, termoBusca);
            stmt.setString(2, "%" + termoBusca + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // O construtor do Estudante cuidará de re-fatiar a data capturada do banco
                    estudante = new Estudante(
                        rs.getString("matricula"),
                        rs.getString("nome_completo"),
                        rs.getDouble("data_nascimento")
                    );
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao consultar estudante: " + e.getMessage());
        }
        
        return estudante;
    }

    public void editarEstudante(Estudante estudante) {
        String sql = "UPDATE estudante SET nome_completo = ?, data_nascimento = ? WHERE matricula = ?";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, estudante.getNomeCompleto());
            stmt.setDouble(2, estudante.getDataNascimento());
            stmt.setString(3, estudante.getMatricula());
            
            stmt.executeUpdate();
            System.out.println("Dados do estudante atualizados com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao editar estudante: " + e.getMessage());
        }
    }

    public void excluirEstudante(String matricula) {
        String sql = "DELETE FROM estudante WHERE matricula = ?";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, matricula);
            stmt.executeUpdate();
            System.out.println("Estudante excluído com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao excluir estudante: " + e.getMessage());
        }
    }

    public List<Estudante> listarEstudantes() {
        String sql = "SELECT * FROM estudante";
        List<Estudante> lista = new ArrayList<>();

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Estudante estudante = new Estudante(
                    rs.getString("matricula"),
                    rs.getString("nome_completo"),
                    rs.getDouble("data_nascimento")
                );
                lista.add(estudante);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar estudantes: " + e.getMessage());
        }
        
        return lista;
    }
}
