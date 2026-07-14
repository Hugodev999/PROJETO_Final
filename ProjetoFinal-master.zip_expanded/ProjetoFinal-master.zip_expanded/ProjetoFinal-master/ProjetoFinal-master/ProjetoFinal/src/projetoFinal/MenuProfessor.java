package projetoFinal;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class MenuProfessor extends JFrame {

	private JTextField txtNome;
	private JTextField txtMatricula;
	private JTextField txtDataNascimento;
	private JTextField txtEspecialidade;
	private JTextField txtPesquisa;
	
	public MenuProfessor() {
		criarMenu();
	}
	
	private void criarMenu() {
		setTitle("Menu Professor");
		setSize(1000, 800);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().setLayout(null);
		setLocationRelativeTo(null);
		
		JButton btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.setBounds(350, 200, 250, 90);
		getContentPane().add(btnCadastrar);
		
		JButton btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(350, 400, 250, 90);
		getContentPane().add(btnConsultar);
		
		JButton btnVoltar = new JButton("Voltar para o Menu Principal");
        btnVoltar.setBounds(350,600,250,90);
        getContentPane().add(btnVoltar);
		
		btnCadastrar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				limparGeral();
				menuCadastrar();
			}
		});
		
		btnVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparGeral();
                dispose();
                JanelaPrincipal usuario  = new JanelaPrincipal();
                usuario.setVisible(true);
                setVisible(false);
            }
        });
		
		btnConsultar.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				limparGeral();
				menuConsultar();
			}
		});
	}
	
	private void limparGeral() {
		getContentPane().removeAll();
		getContentPane().validate();
		getContentPane().repaint();
	}
	
	private void menuCadastrar(){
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
		
		JLabel especialidade = new JLabel("Especialidade:");
		especialidade.setBounds(350, 420, 250, 30);
		getContentPane().add(especialidade);
		
		txtEspecialidade = new JTextField("", 10);
		txtEspecialidade.setBounds(350, 450, 250, 40);
		getContentPane().add(txtEspecialidade);
		
		JButton btnSalvar = new JButton("Salvar");
		btnSalvar.setBounds(350, 510, 250, 40);
		getContentPane().add(btnSalvar);
		
		JButton btnVoltar = new JButton("Voltar");
		btnVoltar.setBounds(350, 560, 250, 40);
		getContentPane().add(btnVoltar);
		
		btnVoltar.addActionListener(e -> {
			limparGeral();
			criarMenu();
		});
		
		// CORRIGIDO: Removido ações duplicadas de redesenho de tela aqui dentro
		btnSalvar.addActionListener(e -> salvarProfessor());
		
		getContentPane().validate();
		getContentPane().repaint();
	}
	
	private void salvarProfessor() {
		String nome = txtNome.getText().trim();
		String matricula = txtMatricula.getText().trim();
		String escritoDataNascimento = txtDataNascimento.getText().trim();
		String especialidade = txtEspecialidade.getText().trim();
		
		if (nome.isEmpty() || matricula.isEmpty() || escritoDataNascimento.isEmpty() || !escritoDataNascimento.matches("\\d+") || especialidade.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Preencha todos os campos corretamente.");
			return;
		}
		 
		double numeroDataNascimento = Double.parseDouble(escritoDataNascimento);
		Professor professor = new Professor(matricula, nome, numeroDataNascimento, especialidade);
		 
		if (!professor.setMatricula(matricula)) {
			JOptionPane.showMessageDialog(this, "Erro: A matrícula deve conter exatamente 8 dígitos numéricos.");
			return;
		}
		
		if (!professor.setNomeCompleto(nome)) {
			JOptionPane.showMessageDialog(this, "Erro: O nome fornecido é inválido.");
			return;
		}
		
		if (!professor.setDataNascimento(numeroDataNascimento)) {
			JOptionPane.showMessageDialog(this, "Erro: Data de nascimento inválida!");
			return;
		}
		
		if (!professor.setEspecialidade(especialidade)) {
			JOptionPane.showMessageDialog(this, "Erro: Especialidade inválida!");
			return;
		}
		
		ProfessorDAO dao = new ProfessorDAO();
		dao.cadastrarProfessor(professor);
		
		JOptionPane.showMessageDialog(this, "Professor Cadastrado com Sucesso");
		limparGeral();
		criarMenu();
	}
	
	private void menuConsultar(){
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
		
		btnPesquisar.addActionListener(e -> consultarProfessor());
		btnVoltar.addActionListener(e -> {
			limparGeral();
			criarMenu();
		});
		
		getContentPane().validate();
		getContentPane().repaint();
	}
	
	private void menuGerenciar(Professor professor){
		limparGeral();
		
		JLabel titulo = new JLabel("Gerenciar Professor");
		titulo.setBounds(350, 50, 250, 40);
		getContentPane().add(titulo);

		JLabel nome = new JLabel("Nome:");
		nome.setBounds(350, 120, 250, 30);
		getContentPane().add(nome);
		
		txtNome = new JTextField(professor.getNomeCompleto(), 10);
		txtNome.setBounds(350, 150, 250, 40);
		getContentPane().add(txtNome);
		
		JLabel dataNascimento = new JLabel("Data do nascimento:");
		dataNascimento.setBounds(350, 210, 250, 30);
		getContentPane().add(dataNascimento);
		
		txtDataNascimento = new JTextField(String.valueOf((int)professor.getDataNascimento()), 10);
		txtDataNascimento.setBounds(350, 240, 250, 40);
		getContentPane().add(txtDataNascimento);
		
		JLabel matricula = new JLabel("Matrícula (Não alterável):");
		matricula.setBounds(350, 300, 250, 30);
		getContentPane().add(matricula);
		
		txtMatricula = new JTextField(professor.getMatricula(), 10);
		txtMatricula.setBounds(350, 330, 250, 40);
		txtMatricula.setEditable(false); 
		getContentPane().add(txtMatricula);
		
		// ADICIONADO: Input de Especialidade no menu de Gerenciamento
		JLabel especialidade = new JLabel("Especialidade:");
		especialidade.setBounds(350, 390, 250, 30);
		getContentPane().add(especialidade);
		
		txtEspecialidade = new JTextField(professor.getEspecialidade(), 10);
		txtEspecialidade.setBounds(350, 420, 250, 40);
		getContentPane().add(txtEspecialidade);
		
		JButton btnEditar = new JButton("SALVAR ALTERAÇÕES");
		btnEditar.setBounds(350, 490, 250, 40);
		getContentPane().add(btnEditar);
		
		JButton btnExcluir = new JButton("EXCLUIR Professor");
		btnExcluir.setBounds(350, 540, 250, 40);
		btnExcluir.setBackground(Color.RED);
		btnExcluir.setForeground(Color.WHITE);
		getContentPane().add(btnExcluir);
		
		JButton btnVoltar = new JButton("Voltar");
		btnVoltar.setBounds(350, 610, 250, 40);
		getContentPane().add(btnVoltar);
		
		// CORRIGIDO: Passagem dinâmica das referências dos objetos
		btnEditar.addActionListener(e -> editarProfessor(professor));
		btnExcluir.addActionListener(e -> excluirProfessor(professor.getMatricula()));
		btnVoltar.addActionListener(e -> {
			limparGeral();
			criarMenu();
		});
		
		getContentPane().validate();
		getContentPane().repaint();
	}
	
	// IMPLEMENTADO: Lógica de Edição integrada ao banco
	private void editarProfessor(Professor professor) {
		String novoNome = txtNome.getText().trim();
		String novaDataStr = txtDataNascimento.getText().trim();
		String novaEspecialidade = txtEspecialidade.getText().trim();
		
		if(novoNome.isEmpty() || novaDataStr.isEmpty() || novaEspecialidade.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Nenhum campo pode ficar em branco.");
			return;
		}
		
		double novaData = Double.parseDouble(novaDataStr);
		
		professor.setNomeCompleto(novoNome);
		professor.setDataNascimento(novaData);
		professor.setEspecialidade(novaEspecialidade);
		
		ProfessorDAO dao = new ProfessorDAO();
		dao.editarProfessor(professor);
		
		JOptionPane.showMessageDialog(this, "Professor modificado com sucesso!");
		limparGeral();
		criarMenu();
	}
	
	// IMPLEMENTADO: Lógica de Exclusão integrada ao banco
	private void excluirProfessor(String matricula) {
		int confirmacao = JOptionPane.showConfirmDialog(this, "Deseja mesmo excluir este professor?", "Confirmar", JOptionPane.YES_NO_OPTION);
		
		if(confirmacao == JOptionPane.YES_OPTION) {
			ProfessorDAO dao = new ProfessorDAO();
			dao.excluirProfessor(matricula);
			
			JOptionPane.showMessageDialog(this, "Professor deletado!");
			limparGeral();
			criarMenu();
		}
	}
	
	private void consultarProfessor(){
		String termoPesquisa = txtPesquisa.getText().trim();
		
		if(termoPesquisa.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Digite algo para buscar.");
			return;
		}
		
		ProfessorDAO dao = new ProfessorDAO();
		Professor professor = dao.consultarProfessor(termoPesquisa);
		
		if(professor != null) {
			menuGerenciar(professor);
		} else {
			JOptionPane.showMessageDialog(this, "Nenhum Professor encontrado com o termo: " + termoPesquisa, "Aviso", JOptionPane.WARNING_MESSAGE);
		}
	}
}