package projetoFinal;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Relatorio {

    // 1. Gerar relatório de professores (COMPLETO E FORMATADO)
    public void gerarRelatorioProfessores() {
        ProfessorDAO professorDAO = new ProfessorDAO();
        List<Professor> professores = professorDAO.listarProfessores();

        if (professores == null || professores.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum professor cadastrado no sistema.");
            return;
        }

        StringBuilder relatorio = new StringBuilder();
        relatorio.append("==================================================\n");
        relatorio.append("            RELATÓRIO DE PROFESSORES             \n");
        relatorio.append("==================================================\n\n");

        for (Professor p : professores) {
            relatorio.append(String.format("Matrícula: %s\n", p.getMatricula()));
            relatorio.append(String.format("Nome: %s\n", p.getNomeCompleto()));
            
            // Converte o double para long arredondando corretamente
            long dataLong = Math.round(p.getDataNascimento());
            // Garante 8 dígitos preenchendo com zeros à esquerda se necessário
            String dataStr = String.format("%08d", dataLong);
            
            if (dataStr.length() == 8) {
                dataStr = dataStr.substring(0, 2) + "/" + dataStr.substring(2, 4) + "/" + dataStr.substring(4, 8);
            }
            
            relatorio.append(String.format("Data de Nascimento: %s\n", dataStr));
            relatorio.append(String.format("Especialidade: %s\n", p.getEspecialidade()));
            relatorio.append("--------------------------------------------------\n");
        }

        exibirJanelaRelatorio("Relatório de Professores", relatorio.toString());
    }

    // 2. Gerar relatório de estudantes (FORMATADO)
    public void gerarRelatorioEstudantes() {
        EstudanteDAO estudanteDAO = new EstudanteDAO();
        List<Estudante> estudantes = estudanteDAO.listarEstudantes();

        if (estudantes == null || estudantes.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum estudante cadastrado no sistema.");
            return;
        }

        StringBuilder relatorio = new StringBuilder();
        relatorio.append("==================================================\n");
        relatorio.append("            RELATÓRIO DE ESTUDANTES            \n");
        relatorio.append("==================================================\n\n");

        for (Estudante est : estudantes) {
            relatorio.append(String.format("Matrícula: %s\n", est.getMatricula()));
            relatorio.append(String.format("Nome: %s\n", est.getNomeCompleto()));
            
            // Converte o double para long arredondando corretamente
            long dataLong = Math.round(est.getDataNascimento());
            // Garante 8 dígitos preenchendo com zeros à esquerda
            String dataStr = String.format("%08d", dataLong);
            
            if (dataStr.length() == 8) {
                dataStr = dataStr.substring(0, 2) + "/" + dataStr.substring(2, 4) + "/" + dataStr.substring(4, 8);
            }
            
            relatorio.append(String.format("Data de Nascimento: %s\n", dataStr));
            relatorio.append("--------------------------------------------------\n");
        }

        exibirJanelaRelatorio("Relatório de Alunos", relatorio.toString());
    }  

    // 3. Gerar relatório de cursos (INTEGRADO COM CURSODAO)
    public void gerarRelatorioCursos() {
        CursoDAO cursoDAO = new CursoDAO();
        List<Curso> cursos = cursoDAO.listarCurso();

        if (cursos == null || cursos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum curso cadastrado no sistema.");
            return;
        }

        StringBuilder relatorio = new StringBuilder();
        relatorio.append("==================================================\n");
        relatorio.append("               RELATÓRIO DE CURSOS                \n");
        relatorio.append("==================================================\n\n");

        for (Curso c : cursos) {
            relatorio.append(String.format("Código: %d\n", c.getCodigo()));
            relatorio.append(String.format("Curso: %s\n", c.getNomeCurso()));
            relatorio.append(String.format("Carga Horária: %d horas\n", c.getCargaHoraria()));
            
            // Tratamento preventivo para evitar NullPointerException caso o professor não esteja associado
            if (c.getProfessorResponsavel() != null) {
                relatorio.append(String.format("Professor Responsável: %s (Matrícula: %s)\n", 
                        c.getProfessorResponsavel().getNomeCompleto(), 
                        c.getProfessorResponsavel().getMatricula()));
            } else {
                relatorio.append("Professor Responsável: Nenhum professor associado.\n");
            }
            relatorio.append("--------------------------------------------------\n");
        }

        exibirJanelaRelatorio("Relatório de Cursos", relatorio.toString());
    }

    // 4. Gerar relatório de matrículas (INTEGRADO COM LEFT JOIN E COALESCE)
    public void gerarRelatorioMatriculas() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("==================================================\n");
        relatorio.append("            RELATÓRIO DE MATRÍCULAS              \n");
        relatorio.append("==================================================\n\n");

        // Consulta SQL com tratamento de dados para evitar inconsistências
        String sql = "SELECT m.data_matricula, " +
                     "       COALESCE(e.nome_completo, 'Estudante Não Cadastrado') AS nome_aluno, " +
                     "       m.matricula_estudante AS mat_aluno, " +
                     "       COALESCE(c.nome_curso, 'Curso Não Encontrado') AS nome_curso " +
                     "FROM matricula m " +
                     "LEFT JOIN estudante e ON m.matricula_estudante = e.matricula " +
                     "LEFT JOIN curso c ON m.codigo_curso = c.codigo";

        boolean temDados = false;

        try (Connection conn = ConexaoBanco.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                temDados = true;
                relatorio.append(String.format("Aluno: %s (Matrícula: %s)\n", 
                        rs.getString("nome_aluno"), 
                        rs.getString("mat_aluno")));
                relatorio.append(String.format("Curso: %s\n", rs.getString("nome_curso")));
                
                // Formatação da data de matrícula salva no banco como double
                long dataLong = Math.round(rs.getDouble("data_matricula"));
                String dataStr = String.format("%08d", dataLong);
                if (dataStr.length() == 8) {
                    dataStr = dataStr.substring(0, 2) + "/" + dataStr.substring(2, 4) + "/" + dataStr.substring(4, 8);
                }
                
                relatorio.append(String.format("Data da Matrícula: %s\n", dataStr));
                relatorio.append("--------------------------------------------------\n");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar matrículas no banco: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!temDados) {
            JOptionPane.showMessageDialog(null, "Nenhuma matrícula ativa cadastrada no banco de dados.");
            return;
        }

        exibirJanelaRelatorio("Relatório de Matrículas", relatorio.toString());
    }

    /**
     * Caixa de renderização textual para exibir o relatório com barra de rolagem.
     */
    private void exibirJanelaRelatorio(String titulo, String conteudo) {
        JTextArea textArea = new JTextArea(conteudo);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13)); 
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(550, 450));
        
        JOptionPane.showMessageDialog(null, scrollPane, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
}