package projetoFinal;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MenuCurso extends JFrame {

    private final CursoDAO cursoDAO = new CursoDAO();
    private final ProfessorDAO professorDAO = new ProfessorDAO(); // Necessário para buscar professores nas associações

    public MenuCurso() {
        setTitle("Gerenciamento de Cursos");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Título da Janela
        JLabel titulo = new JLabel("Menu - Gerenciamento de Cursos");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Botões de Ação
        JButton btnCadastrar = new JButton("Cadastrar Curso");
        JButton btnConsultar = new JButton("Consultar Curso");
        JButton btnEditar = new JButton("Editar Curso");
        JButton btnExcluir = new JButton("Excluir Curso");
        JButton btnListar = new JButton("Listar Cursos");
        JButton btnAssociar = new JButton("Associar Professor");
        JButton btnVoltar = new JButton("Voltar ao Menu Principal");

        // Painel dos Botões
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridLayout(7, 1, 10, 10));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        
        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnConsultar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnListar);
        painelBotoes.add(btnAssociar);
        painelBotoes.add(btnVoltar);

        add(titulo, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);

        // --- EVENTOS DOS BOTÕES ---

        // 1. CADASTRAR
        btnCadastrar.addActionListener(e -> {
            try {
                int codigo = Integer.parseInt(JOptionPane.showInputDialog(this, "Código do Curso:"));
                String nome = JOptionPane.showInputDialog(this, "Nome do Curso:");
                int carga = Integer.parseInt(JOptionPane.showInputDialog(this, "Carga Horária (horas):"));
                String matProf = JOptionPane.showInputDialog(this, "Matrícula do Professor Responsável:");

                Professor prof = professorDAO.consultarProfessor(matProf);
                if (prof != null) {
                    Curso novoCurso = new Curso(codigo, nome, carga, prof);
                    cursoDAO.cadastrarCurso(novoCurso);
                    JOptionPane.showMessageDialog(this, "Curso cadastrado com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(this, "Professor não encontrado! Cadastre o professor primeiro.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Dados inválidos digitados!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        // 2. CONSULTAR
        btnConsultar.addActionListener(e -> {
            String termo = JOptionPane.showInputDialog(this, "Digite o código ou nome do curso:");
            if (termo != null && !termo.trim().isEmpty()) {
                Curso curso = cursoDAO.consultarCurso(termo);
                if (curso != null) {
                    String info = "Código: " + curso.getCodigo() +
                                 "\nCurso: " + curso.getNomeCurso() +
                                 "\nCarga Horária: " + curso.getCargaHoraria() + "h" +
                                 "\nProfessor: " + curso.getProfessorResponsavel().getNomeCompleto();
                    JOptionPane.showMessageDialog(this, info, "Detalhes do Curso", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Curso não encontrado.", "Aviso", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        // 3. EDITAR
        btnEditar.addActionListener(e -> {
            try {
                String codigoStr = JOptionPane.showInputDialog(this, "Código do curso que deseja editar:");
                if (codigoStr != null) {
                    Curso cursoExistente = cursoDAO.consultarCurso(codigoStr);
                    if (cursoExistente != null) {
                        String novoNome = JOptionPane.showInputDialog(this, "Novo Nome:", cursoExistente.getNomeCurso());
                        int novaCarga = Integer.parseInt(JOptionPane.showInputDialog(this, "Nova Carga Horária:", cursoExistente.getCargaHoraria()));
                        String novaMatProf = JOptionPane.showInputDialog(this, "Matrícula do Novo Professor:", cursoExistente.getProfessorResponsavel().getMatricula());

                        Professor novoProf = professorDAO.consultarProfessor(novaMatProf);
                        if (novoProf != null) {
                            Curso cursoAtualizado = new Curso(cursoExistente.getCodigo(), novoNome, novaCarga, novoProf);
                            cursoDAO.editarCurso(cursoAtualizado);
                            JOptionPane.showMessageDialog(this, "Curso atualizado com sucesso!");
                        } else {
                            JOptionPane.showMessageDialog(this, "Professor não encontrado!", "Erro", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Curso não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao editar dados.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        // 4. EXCLUIR
        btnExcluir.addActionListener(e -> {
            try {
                String codigoStr = JOptionPane.showInputDialog(this, "Código do curso para excluir:");
                if (codigoStr != null) {
                    int codigo = Integer.parseInt(codigoStr);
                    int confirmacao = JOptionPane.showConfirmDialog(this, "Deseja realmente excluir este curso?", "Confirmar", JOptionPane.YES_NO_OPTION);
                    if (confirmacao == JOptionPane.YES_OPTION) {
                        cursoDAO.excluirCurso(codigo);
                        JOptionPane.showMessageDialog(this, "Operação de exclusão processada.");
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Código inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        // 5. LISTAR
        btnListar.addActionListener(e -> {
            List<Curso> lista = cursoDAO.listarCurso();
            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhum curso cadastrado.");
            } else {
                StringBuilder sb = new StringBuilder("--- LISTA DE CURSOS ---\n\n");
                for (Curso c : lista) {
                    sb.append("Cod: ").append(c.getCodigo())
                      .append(" | ").append(c.getNomeCurso())
                      .append(" (").append(c.getCargaHoraria()).append("h)")
                      .append("\nProf: ").append(c.getProfessorResponsavel().getNomeCompleto())
                      .append("\n---------------------------------------\n");
                }
                
                // Exibe em uma caixa de diálogo com barra de rolagem caso a lista seja grande
                JTextArea textArea = new JTextArea(15, 30);
                textArea.setText(sb.toString());
                textArea.setEditable(false);
                JScrollPane scrollPane = new JScrollPane(textArea);
                
                JOptionPane.showMessageDialog(this, scrollPane, "Cursos Cadastrados", JOptionPane.PLAIN_MESSAGE);
            }
        });

        // 6. ASSOCIAR PROFESSOR
        btnAssociar.addActionListener(e -> {
            try {
                int codigoCurso = Integer.parseInt(JOptionPane.showInputDialog(this, "Código do Curso:"));
                String matriculaProf = JOptionPane.showInputDialog(this, "Matrícula do Professor:");

                Professor prof = professorDAO.consultarProfessor(matriculaProf);
                if (prof != null) {
                    cursoDAO.associarProfessor(codigoCurso, prof);
                    JOptionPane.showMessageDialog(this, "Professor associado com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(this, "Professor não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao processar associação.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        // 7. VOLTAR
        btnVoltar.addActionListener(e -> {
            dispose(); // Fecha a janela atual (Curso)
            new JanelaPrincipal().setVisible(true); // Reabre a Janela Principal
        });

        setVisible(true);
    }
}