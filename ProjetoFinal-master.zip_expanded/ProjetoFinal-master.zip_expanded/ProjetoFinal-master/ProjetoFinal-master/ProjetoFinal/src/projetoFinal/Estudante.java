package projetoFinal;

public class Estudante extends Pessoa {

    public Estudante(String matricula, String nomeCompleto, double dataNascimento) {
        // Envia os dados diretamente para o construtor da classe Pessoa rodar as validações
        super(matricula, nomeCompleto, dataNascimento);
    }
}
