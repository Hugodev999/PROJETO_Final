package projetoFinal;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class MenuRelatorio extends JFrame {

    public MenuRelatorio() {
        criarMenu();
    }

    private void criarMenu() {
        setTitle("Menu de Relatórios");
        setSize(1000, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);

        // Título centralizado na parte superior da tela
        JLabel lblTitulo = new JLabel("Central de Consultas e Relatórios", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setBounds(200, 60, 600, 40);
        getContentPane().add(lblTitulo);

        // Subtítulo informativo
        JLabel lblSubtitulo = new JLabel("Selecione o relatório que deseja gerar:", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        lblSubtitulo.setBounds(200, 110, 600, 20);
        getContentPane().add(lblSubtitulo);

        // 1. Botão Relatório de Estudantes
        JButton btnEstudantes = new JButton("Relatório de Estudantes");
        btnEstudantes.setBounds(350, 180, 250, 60);
        btnEstudantes.setFont(new Font("Arial", Font.PLAIN, 14));
        getContentPane().add(btnEstudantes);

        // 2. Botão Relatório de Professores
        JButton btnProfessores = new JButton("Relatório de Professores");
        btnProfessores.setBounds(350, 270, 250, 60);
        btnProfessores.setFont(new Font("Arial", Font.PLAIN, 14));
        getContentPane().add(btnProfessores);

        // 3. Botão Relatório de Cursos
        JButton btnCursos = new JButton("Relatório de Cursos");
        btnCursos.setBounds(350, 360, 250, 60);
        btnCursos.setFont(new Font("Arial", Font.PLAIN, 14));
        getContentPane().add(btnCursos);

        // 4. Botão Relatório de Matrículas
        JButton btnMatriculas = new JButton("Relatório de Matrículas");
        btnMatriculas.setBounds(350, 450, 250, 60);
        btnMatriculas.setFont(new Font("Arial", Font.PLAIN, 14));
        getContentPane().add(btnMatriculas);

        // Botão para voltar ao Menu Principal do sistema
        JButton btnVoltar = new JButton("Voltar ao Menu Principal");
        btnVoltar.setBounds(350, 580, 250, 50);
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 13));
        btnVoltar.setBackground(new Color(220, 220, 220));
        getContentPane().add(btnVoltar);

        // Instancia a classe que possui as lógicas de busca no banco
        Relatorio relatorio = new Relatorio();

        // --- Configuração dos cliques dos botões ---

        btnEstudantes.addActionListener(e -> {
            relatorio.gerarRelatorioEstudantes();
        });

        btnProfessores.addActionListener(e -> {
            relatorio.gerarRelatorioProfessores();
        });

        btnCursos.addActionListener(e -> {
            relatorio.gerarRelatorioCursos();
        });

        btnMatriculas.addActionListener(e -> {
            relatorio.gerarRelatorioMatriculas();
        });

        btnVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Fecha a janela atual de relatórios
                dispose(); 
                JanelaPrincipal usuario = new JanelaPrincipal();
                usuario.setVisible(true);
                
                
            }
        });
    }
}
