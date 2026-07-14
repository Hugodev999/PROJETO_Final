package projetoFinal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO{

    //Matricular estudante em curso (salva uma noma matrícula no banco de dados)

    public void matricularEstudante(Matricula matricula) {

        String sql = "INSERT INTO matricula (matricula_estudante, codigo_curso, data_matricula) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, matricula.getEstudante1().getMatricula());
            stmt.setInt(2, matricula.getCurso1().getCodigo());
            stmt.setDouble(3, matricula.getDataMatricula());

            stmt.executeUpdate();

            System.out.println("Matrícula realizada com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao realizar matrícula: " + e.getMessage());
        }
    }

    //Remover matrícula (exclui associação entre estudante e curso)

    public void removerMatricula(String matriculaEstudante, int codigoCurso) {

        String sql = "DELETE FROM matricula WHERE matricula_estudante = ? AND codigo_curso = ?";

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, matriculaEstudante);
            stmt.setInt(2, codigoCurso);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Matrícula removida com sucesso.");
            } else {
                System.out.println("Matrícula não encontrada.");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao remover matrícula: " + e.getMessage());
        }
    }

    //Listar cursos de um estudante (retorna todos os cursos em que um estudante está matriculado)

    public List<Curso> listarCursosEstudante(String matriculaEstudante) {

        String sql = "SELECT codigo_curso FROM matricula WHERE matricula_estudante = ?";

        List<Curso> lista = new ArrayList<>();

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, matriculaEstudante);

            ResultSet rs = stmt.executeQuery();

            CursoDAO cursoDAO = new CursoDAO();

            while (rs.next()) {

                Curso curso = cursoDAO.consultarCurso(
                        String.valueOf(rs.getInt("codigo_curso")));

                if (curso != null) {
                    lista.add(curso);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar cursos do estudante: " + e.getMessage());
        }
        return lista;
    }

    //Listar estudantes matriculados em um curso (retorna todos os estudantes matriculados no curso informado)

    public List<Estudante> listarEstudantesCurso(int codigoCurso) {

        String sql = "SELECT matricula_estudante FROM matricula WHERE codigo_curso = ?";

        List<Estudante> lista = new ArrayList<>();

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, codigoCurso);

            ResultSet rs = stmt.executeQuery();

            EstudanteDAO estudanteDAO = new EstudanteDAO();

            while (rs.next()) {

                Estudante estudante = estudanteDAO.consultarEstudante(
                        rs.getString("matricula_estudante"));

                if (estudante != null) {
                    lista.add(estudante);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar estudantes do curso: " + e.getMessage());
        }

        return lista;
    }
}