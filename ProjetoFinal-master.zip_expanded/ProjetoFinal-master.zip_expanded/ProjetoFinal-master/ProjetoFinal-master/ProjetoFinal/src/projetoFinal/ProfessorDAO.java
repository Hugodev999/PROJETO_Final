package projetoFinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {
    
    // Cadastrar professor (recebe objeto e salva no banco de dados)
    public void cadastrarProfessor(Professor professor) {
        String sql = "INSERT into professor (matricula, nome_completo, data_nascimento, especialidade) VALUES(?,?,?,?)";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, professor.getMatricula());
            stmt.setString(2, professor.getNomeCompleto());
            stmt.setDouble(3, professor.getDataNascimento());
            stmt.setString(4, professor.getEspecialidade());

            stmt.executeUpdate();
            System.out.println("Professor foi cadastrado com sucesso");

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar professor: " + e.getMessage());
        }
    }

    // Consultar professor (procura o professor pela matrícula ou nome)
    // CORRIGIDO: Alterado de 'estudante' para 'professor'
    public Professor consultarProfessor(String termoBusca) {
        String sql = "SELECT * FROM professor WHERE matricula = ? OR nome_completo LIKE ?";
        Professor professor = null;

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, termoBusca);
            stmt.setString(2, "%" + termoBusca + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    professor = new Professor(
                            rs.getString("matricula"),
                            rs.getString("nome_completo"),
                            rs.getDouble("data_nascimento"),
                            rs.getString("especialidade")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar professor: " + e.getMessage());
        }
        return professor;
    }

    // Editar professor (atualiza os dados de um professor existente)
    // CORRIGIDO: Removido erro de digitação em 'especialidade'
    public void editarProfessor(Professor professor) {
        String sql = "UPDATE professor SET nome_completo = ?, data_nascimento = ?, especialidade = ? WHERE matricula = ?";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, professor.getNomeCompleto());
            stmt.setDouble(2, professor.getDataNascimento());
            stmt.setString(3, professor.getEspecialidade());
            stmt.setString(4, professor.getMatricula());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Professor atualizado no banco com sucesso.");
            } else {
                System.out.println("Nenhum professor corresponde à matrícula informada.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao editar professor: " + e.getMessage());
        }
    }

    // Excluir professor (remove professor utilizando a matricula)
    public void excluirProfessor(String matricula) {
        String sql = "DELETE FROM professor WHERE matricula = ?";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, matricula);
            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Professor foi excluído do banco com sucesso.");
            } else {
                System.out.println("Nenhum professor corresponde à matrícula informada.");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao excluir professor: " + e.getMessage());
        }
    }

    // Listar professores (busca todos os professores cadastrados)

    public List<Professor> listarProfessores() {
        String sql = "SELECT * FROM professor";
        List<Professor> lista = new ArrayList<>();

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Professor professor = new Professor(
                        rs.getString("matricula"),
                        rs.getString("nome_completo"),
                        rs.getDouble("data_nascimento"),
                        rs.getString("especialidade")
                );
                lista.add(professor);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar professores: " + e.getMessage());
        }
        return lista;
    }
}