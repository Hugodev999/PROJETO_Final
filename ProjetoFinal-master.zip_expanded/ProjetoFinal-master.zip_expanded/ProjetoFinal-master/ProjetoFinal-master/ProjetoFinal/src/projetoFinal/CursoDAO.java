package projetoFinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {

    //Cadastrar curso (recebe objeto curso e salva no banco de dados)

    public void cadastrarCurso(Curso curso) {
        String sql = "INSERT INTO curso (codigo, nome_curso, carga_horaria, professor_responsavel) VALUES (?,?,?,?)";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, curso.getCodigo());
            stmt.setString(2, curso.getNomeCurso());
            stmt.setInt(3, curso.getCargaHoraria());
            stmt.setString(4, curso.getProfessorResponsavel().getMatricula());

            stmt.executeUpdate();
            System.out.println("Curso cadastrado com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar curso:" + e.getMessage());
        }
    }
    //Consultar curso(consulta curso pelo código ou nome)

    public Curso consultarCurso(String termoBusca) {

        String sql = "SELECT*FRom curso WHERE codigo = ? OR nome_curso LIKE ?";

        Curso curso = null;

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, termoBusca);
            stmt.setString(2, "%" + termoBusca + "%");

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    ProfessorDAO professorDAO = new ProfessorDAO();

                    Professor professor = professorDAO.consultarProfessor(
                            rs.getString("professor_responsavel"));

                    curso = new Curso(
                            rs.getInt("codigo"),
                            rs.getString("nome_curso"),
                            rs.getInt("carga_horaria"),
                            professor
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar curso: " + e.getMessage());
        }
        return curso;
    }
    //Editar curso(atualiza os dados de um curso existente)

    public void editarCurso(Curso curso) {

        String sql = "UPDATE curso SET nome_curso = ?, carga_horaria = ?, professor_responsavel = ? WHERE codigo = ?";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, curso.getNomeCurso());
            stmt.setInt(2, curso.getCargaHoraria());
            stmt.setString(3, curso.getProfessorResponsavel().getMatricula());
            stmt.setInt(4, curso.getCodigo());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Curso atualizado com sucesso.");
            } else {
                System.out.println("Nenhum curso corresponde ao código.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ad editar curso: " + e.getMessage());
        }
    }
    //Excluir curso (remove curso utilizando o código)

    public void excluirCurso(int codigo) {

        String sql = "DELETE FROM curso WHERE codigo = ?";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigo);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Curso excluido com sucesso.");
            } else {
                System.out.println("Nenhum curso correspoad a esse código.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao excluir curso: " + e.getMessage());
        }
    }
    //Listar cursos (busca todos os cursos cadastrados)

    public List<Curso> listarCurso() {

        String sql = "SELECT * FROM curso";

        List<Curso> lista = new ArrayList<>();

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            ProfessorDAO professorDAO = new ProfessorDAO();
            while (rs.next()) {

                Professor professor = professorDAO.consultarProfessor(
                        rs.getString("professor_responsavel"));

                Curso curso = new Curso(
                        rs.getInt("codigo"),
                        rs.getString("nome_curso"),
                        rs.getInt("carga_horaria"),
                        professor);

                lista.add(curso);
            }
        } catch (SQLException e) {
            System.err.println("Erro ap listar curso: " + e.getMessage());
        }
        return lista;
    }

    //Associar professor (associa um professor a um pelo código)

    public void associarProfessor(int codigoCurso, Professor professor) {

        String sql = "UPDATE curso SET professor_responsavel = ? WHERE codigo = ?";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1 ,professor.getMatricula());
            stmt.setInt(2, codigoCurso);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Professor associado ao curso com sucesso.");
            } else {
                System.out.println("Curso não encontrado.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao associar professor ao curso:" + e.getMessage());
        }
    }
}