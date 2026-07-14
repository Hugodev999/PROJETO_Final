package projetoFinal;

abstract public class Pessoa {

    private String matricula;
    private String nomeCompleto;
    private double dataNascimento;
    private int dia;
    private int mes;
    private int ano;
	
    public Pessoa(String matricula, String nomeCompleto, double dataNascimento) {
        setMatricula(matricula);
        setNomeCompleto(nomeCompleto);
        setDataNascimento(dataNascimento);
    }
	
    public boolean setMatricula(String matricula) {
        if (matricula == null || matricula.isEmpty() || !matricula.matches("\\d+") || matricula.length() != 8) {
            System.out.println("Matrícula inválida");
            return false;
        } else {
            System.out.println("Matrícula aceita");
            this.matricula = matricula;
            return true;
        }
    }
	
    public boolean setNomeCompleto(String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.isEmpty() || nomeCompleto.matches("\\d+")) {
            System.out.println("Nome inválido");
            return false;
        } else {
            System.out.println("Nome válido");
            this.nomeCompleto = nomeCompleto;
            return true;
        }
    }
	
    public boolean setDataNascimento(double dataNascimento) {
        long dataInt = Math.round(dataNascimento);
        
        // CORREÇÃO: Transforma o número em texto e garante exatamente 8 caracteres,
        // recolocando os zeros à esquerda que o Java removeu (Ex: de "1051980" para "01051980")
        String dataStr = String.format("%08d", dataInt);
        
        // Extrai as partes de forma segura como substrings do texto garantido de 8 dígitos
        int dia = Integer.parseInt(dataStr.substring(0, 2));
        int mes = Integer.parseInt(dataStr.substring(2, 4));
        int ano = Integer.parseInt(dataStr.substring(4, 8));
		
        if (dia > 31 || dia <= 0 || mes > 12 || mes <= 0 || ano > 2026 || ano < 1900) {
            System.out.println("Data de nascimento inválida");
            return false;
        } else {
            System.out.println("Data de nascimento válida");
            this.dataNascimento = dataNascimento;
            this.dia = dia;
            this.mes = mes;
            this.ano = ano;
            return true;
        }
    }
	
    public String getNomeCompleto() { return nomeCompleto; }
    public String getMatricula() { return matricula; }
    public double getDataNascimento() { return dataNascimento; }
	
    public void exibirDados() {
        System.out.println("Nome: " + nomeCompleto);
        // CORREÇÃO EXTRA: Garante que na exibição o dia e o mês também usem 2 dígitos (ex: 01/05/1980)
        System.out.printf("Data de nascimento: %02d/%02d/%04d\n", dia, mes, ano);
        System.out.println("Matrícula: " + matricula);
    }
}
