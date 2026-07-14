package projetoFinal;

public class Matricula {

	private double dataMatricula;
	private int dia;
	private int mes;
	private int ano;
	private Estudante estudante1;
	private Curso curso1;
	
	
	public Matricula(Estudante estudante1,Curso curso1,double dataMatricula) {
		this.estudante1 = estudante1;
		this.curso1 = curso1;
		this.dataMatricula = dataMatricula;
	}
	
	public void setDataMatricula(double dataMatricula) {
		double numeroGuardado;
		int numeroTransformado;
		int dia;
		int mes;
		int ano;
		
		
		
		//dividindo o dia,mes e ano para para a verificaçao
		numeroGuardado = dataMatricula / 1000000;
		numeroTransformado = (int) numeroGuardado;
		dia = numeroTransformado;
		
		
		
		numeroGuardado = numeroGuardado - dia;
		numeroGuardado = numeroGuardado *100;
		numeroTransformado = (int) numeroGuardado;
		mes = numeroTransformado;
		
		numeroGuardado = numeroGuardado - mes;
		numeroGuardado = numeroGuardado * 10000;
		numeroTransformado = (int) numeroGuardado;
		ano = numeroTransformado + 1;
		
		//verificando as condiçoes para ver se estar correto
		if(dia > 30 || dia < 0 || mes > 12 || mes < 0 || ano >= 2026 || ano < 1900) {
			System.out.println("Data de nascimento invalido");
		}else {
			System.out.println("Data de nascimento valido");
			this.dataMatricula = dataMatricula;
			this.dia = dia;
			this.mes = mes;
			this.ano = ano;
		}
	}
	
	public Estudante getEstudante1() {
		return estudante1;
	}
	
	public Curso getCurso1(){
		return curso1;
	}
	
	public void setEstudante1(Estudante estudante1) {
		this.estudante1 = estudante1;
	}
	
	public void setCurso1(Curso curso1){
		this.curso1 = curso1;
	}
	
	public Double getDataMatricula() {
		return dataMatricula;
	}
	
	
	public void exibirDados() {
		System.out.println("informaçoes sobre a matricula");
		System.out.println("Estudante: "+ this.estudante1.getNomeCompleto());
		System.out.println("Curso: "+ this.curso1.getNomeCurso());
		System.out.println("Data de Matricula: "+ this.dataMatricula);
	}
	
}
