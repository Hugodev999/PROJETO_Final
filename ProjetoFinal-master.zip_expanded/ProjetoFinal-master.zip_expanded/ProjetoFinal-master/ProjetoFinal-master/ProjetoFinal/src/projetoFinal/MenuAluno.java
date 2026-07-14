package projetoFinal;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class MenuAluno extends JFrame {
     
    private JTextField txtMatricula;
    private JTextField txtNome;
    private JTextField txtDataNascimento;
    private JTextField txtPesquisa;
	
    public MenuAluno() {
        criarMenu();
    }
	
    private void criarMenu(){
        setTitle("Menu Aluno");
        setSize(1000, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);
		
        JButton btnCadastrar = new JButton("CADASTRAR");
        btnCadastrar.setBounds(350, 150, 250, 80);
        getContentPane().add(btnCadastrar);
		
        JButton btnConsultar = new JButton("CONSULTAR");
        btnConsultar.setBounds(350, 270, 250, 80);
        getContentPane().add(btnConsultar);

        // LIGAÇÃO: Novo botão adicionado diretamente no menu principal do aluno
        JButton btnMatricular = new JButton("MATRICULAR EM CURSO");
        btnMatricular.setBounds(350, 390, 250, 80);
        btnMatricular.setBackground(new Color(173, 216, 230)); // Azul claro destacando o botão de ação NxN
        getContentPane().add(btnMatricular);
        
        JButton btnVoltar = new JButton("Voltar para o Menu Principal");
        btnVoltar.setBounds(350, 550, 250, 80);
        getContentPane().add(btnVoltar);
        
        // --- Configuração dos eventos ---
		
        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparTelaGeral();
                menuCadastrar();
            }
        });
        
        btnConsultar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparTelaGeral();
                menuConsultar();
            }
        });

        // Evento que liga o Aluno ao Curso através de inputs rápidos do JOptionPane
        btnMatricular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirJanelaRapidaMatricula();
            }
        });
        
        btnVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparTelaGeral();
                dispose();
                JanelaPrincipal usuario = new JanelaPrincipal();
                usuario.setVisible(true);
            }
        });
    }
	
    private void limparTelaGeral() {
        getContentPane().removeAll();
        getContentPane().validate();
        getContentPane().repaint();
    }
	
    public void menuCadastrar() {
        JLabel nome = new JLabel("Nome:");
        nome.setBounds(350, 150, 250, 30);
        getContentPane().add(nome);
		
        txtNome = new JTextField("", 10);
        txtNome.setBounds(350, 180, 250, 40);
        getContentPane().add(txtNome);

        JLabel dataNascimento = new JLabel("Data do nascimento (Exemplo: 15112006):");
        dataNascimento.setBounds(350, 240, 300, 30);
        getContentPane().add(dataNascimento);
		
        txtDataNascimento = new JTextField("", 10);
        txtDataNascimento.setBounds(350, 270, 250, 40);
        getContentPane().add(txtDataNascimento);
		
        JLabel matricula = new JLabel("Matrícula (Exatamente 8 números):");
        matricula.setBounds(350, 330, 300, 30);
        getContentPane().add(matricula);
		
        txtMatricula = new JTextField("", 10);
        txtMatricula.setBounds(350, 360, 250, 40);
        getContentPane().add(txtMatricula);
		
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(350, 430, 250, 40);
        getContentPane().add(btnSalvar);
		
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(350, 600, 250, 40);
        getContentPane().add(btnVoltar);
		
        btnVoltar.addActionListener(e -> {
            limparTelaGeral();
            criarMenu();
        });
        
        btnSalvar.addActionListener(e -> salvarAluno());
	    
        getContentPane().validate();
        getContentPane().repaint();
    }
	
    public void menuConsultar() {
        JLabel pesquisa = new JLabel("Pesquise por nome ou matrícula:");
        pesquisa.setBounds(350, 200, 250, 30);
        getContentPane().add(pesquisa);
		
        txtPesquisa = new JTextField("", 10);
        txtPesquisa.setBounds(350, 240, 250, 40);
        getContentPane().add(txtPesquisa);
		
        JButton btnPesquisar = new JButton("Buscar");
        btnPesquisar.setBounds(620, 240, 120, 40);
        getContentPane().add(btnPesquisar);
		
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(350, 600, 250, 40);
        getContentPane().add(btnVoltar);
        
        btnPesquisar.addActionListener(e -> consultarAluno());
        btnVoltar.addActionListener(e -> {
            limparTelaGeral();
            criarMenu();
        });
		
        getContentPane().validate();
        getContentPane().repaint();
    }
    
    public void menuGerenciar(Estudante estudante) {
        limparTelaGeral();
        
        JLabel titulo = new JLabel("Gerenciar Estudante");
        titulo.setBounds(350, 100, 250, 40);
        getContentPane().add(titulo);

        JLabel nome = new JLabel("Nome:");
        nome.setBounds(350, 180, 250, 30);
        getContentPane().add(nome);
        
        txtNome = new JTextField(estudante.getNomeCompleto(), 10);
        txtNome.setBounds(350, 210, 250, 40);
        getContentPane().add(txtNome);
        
        JLabel dataNascimento = new JLabel("Data do nascimento:");
        dataNascimento.setBounds(350, 260, 250, 30);
        getContentPane().add(dataNascimento);
        
        long dataLong = Math.round(estudante.getDataNascimento());
        String dataFormatada = String.format("%08d", dataLong);
        
        txtDataNascimento = new JTextField(dataFormatada, 10);
        txtDataNascimento.setBounds(350, 290, 250, 40);
        getContentPane().add(txtDataNascimento);
        
        JLabel matricula = new JLabel("Matrícula (Não alterável):");
        matricula.setBounds(350, 340, 250, 30);
        getContentPane().add(matricula);
        
        txtMatricula = new JTextField(estudante.getMatricula(), 10);
        txtMatricula.setBounds(350, 370, 250, 40);
        txtMatricula.setEditable(false); 
        getContentPane().add(txtMatricula);
        
        JButton btnEditar = new JButton("SALVAR ALTERAÇÕES");
        btnEditar.setBounds(350, 450, 250, 40);
        getContentPane().add(btnEditar);
        
        JButton btnExcluir = new JButton("EXCLUIR ESTUDANTE");
        btnExcluir.setBounds(350, 510, 250, 40);
        btnExcluir.setBackground(Color.RED);
        btnExcluir.setForeground(Color.WHITE);
        getContentPane().add(btnExcluir);
        
        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(350, 600, 250, 40);
        getContentPane().add(btnVoltar);
        
        btnEditar.addActionListener(e -> editarAluno());
        btnExcluir.addActionListener(e -> excluirAluno());
        btnVoltar.addActionListener(e -> {
            limparTelaGeral();
            criarMenu();
        });
        
        getContentPane().validate();
        getContentPane().repaint();
    }
	
    public void salvarAluno() {
        String nome = txtNome.getText().trim();
        String matricula = txtMatricula.getText().trim();
        String escritoDataNascimento = txtDataNascimento.getText().trim();
        
        if (nome.isEmpty() || matricula.isEmpty() || escritoDataNascimento.isEmpty() || !escritoDataNascimento.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos corretamente com números onde solicitado.");
            return;
        }
        
        double numeroDataNascimento = Double.parseDouble(escritoDataNascimento);
    	
        Estudante estudante = new Estudante(matricula, nome, numeroDataNascimento);
        
        if (!estudante.setMatricula(matricula)) {
            JOptionPane.showMessageDialog(this, "Erro: A matrícula deve conter exatamente 8 dígitos numéricos.");
            return;
        }
        
        if (!estudante.setNomeCompleto(nome)) {
            JOptionPane.showMessageDialog(this, "Erro: O nome fornecido é inválido.");
            return;
        }
        
        if (!estudante.setDataNascimento(numeroDataNascimento)) {
            JOptionPane.showMessageDialog(this, "Erro: Data de nascimento inválida! Verifique o dia, mês ou ano (1900-2026).");
            return;
        }
        
        EstudanteDAO dao = new EstudanteDAO();
        dao.cadastrarEstudante(estudante);
        
        JOptionPane.showMessageDialog(this, "Estudante cadastrado com sucesso!");
        limparTelaGeral();
        criarMenu();
    }

    public void consultarAluno() {
        String termoPesquisa = txtPesquisa.getText().trim();
        
        if (termoPesquisa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite algo para buscar.");
            return;
        }
        
        EstudanteDAO dao = new EstudanteDAO();
        Estudante estudante = dao.consultarEstudante(termoPesquisa);
        
        if (estudante != null) {
            menuGerenciar(estudante);
        } else {
            JOptionPane.showMessageDialog(this, "Nenhum estudante encontrado com o termo: " + termoPesquisa, "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void editarAluno() {
        String nome = txtNome.getText().trim();
        String matricula = txtMatricula.getText().trim();
        String escritoDataNascimento = txtDataNascimento.getText().trim();
        
        if(nome.isEmpty() || escritoDataNascimento.isEmpty() || nome.matches("\\d+") || !escritoDataNascimento.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos corretamente.");
            return;
        }
        
        double numeroDataNascimento = Double.parseDouble(escritoDataNascimento);
        
        Estudante estudanteAlterado = new Estudante(matricula, nome, numeroDataNascimento);
        
        if (!estudanteAlterado.setNomeCompleto(nome) || !estudanteAlterado.setDataNascimento(numeroDataNascimento)) {
            JOptionPane.showMessageDialog(this, "Erro: Verifique os dados informados. Nome inválido ou data incorreta.");
            return;
        }
        
        EstudanteDAO dao = new EstudanteDAO();
        dao.editarEstudante(estudanteAlterado);
        
        JOptionPane.showMessageDialog(this, "Dados updated com sucesso!");
        limparTelaGeral();
        criarMenu();
    }

    public void excluirAluno() {
        String matricula = txtMatricula.getText();
        
        int resposta = JOptionPane.showConfirmDialog(this, 
                "Tem certeza que deseja excluir o estudante de matrícula " + matricula + "?", 
                "Confirmar Exclusão", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE);
                
        if (resposta == JOptionPane.YES_OPTION) {
            EstudanteDAO dao = new EstudanteDAO();
            dao.excluirEstudante(matricula);
            
            JOptionPane.showMessageDialog(this, "Estudante removido com sucesso.");
            limparTelaGeral();
            criarMenu();
        }
    }

    // LIGAÇÃO DA MATRÍCULA: Método dinâmico de matrícula em curso para o aluno
    private void abrirJanelaRapidaMatricula() {
        String matEstudante = JOptionPane.showInputDialog(this, "Informe a matrícula do aluno (8 dígitos):", "Passo 1 de 3", JOptionPane.QUESTION_MESSAGE);
        if (matEstudante == null || matEstudante.trim().isEmpty()) return;

        // 1. Valida se o aluno existe no banco
        EstudanteDAO estDAO = new EstudanteDAO();
        Estudante estudanteObj = estDAO.consultarEstudante(matEstudante.trim());
        if (estudanteObj == null) {
            JOptionPane.showMessageDialog(this, "Estudante não encontrado no sistema!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String codCursoStr = JOptionPane.showInputDialog(this, "Informe o Código do Curso:", "Passo 2 de 3", JOptionPane.QUESTION_MESSAGE);
        if (codCursoStr == null || codCursoStr.trim().isEmpty()) return;

        // 2. Valida se o curso existe no banco
        CursoDAO curDAO = new CursoDAO();
        Curso cursoObj = curDAO.consultarCurso(codCursoStr.trim());
        if (cursoObj == null) {
            JOptionPane.showMessageDialog(this, "Curso não encontrado no sistema!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String dataMatStr = JOptionPane.showInputDialog(this, "Data da Matrícula (DDMMAAAA - Ex: 14072024):", "Passo 3 de 3", JOptionPane.QUESTION_MESSAGE);
        if (dataMatStr == null || dataMatStr.trim().isEmpty()) return;

        try {
            double dataMatDouble = Double.parseDouble(dataMatStr.trim());

            // 3. Cria a matrícula unindo Estudante + Curso e salva via MatriculaDAO
            Matricula novaMatricula = new Matricula(estudanteObj, cursoObj, dataMatDouble);
            novaMatricula.setDataMatricula(dataMatDouble); // Dispara a validação interna de data

            MatriculaDAO matDAO = new MatriculaDAO();
            matDAO.matricularEstudante(novaMatricula);

            JOptionPane.showMessageDialog(this, "Matrícula efetuada com sucesso!\n" +
                    "Aluno: " + estudanteObj.getNomeCompleto() + "\n" +
                    "Curso: " + cursoObj.getNomeCurso(), "Sucesso", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Formato numérico inválido na data de matrícula!", "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}