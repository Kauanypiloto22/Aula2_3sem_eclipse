package Aula2;

public class Aluno {
	
	private String nome;
	private String email;
	private int datanasc;

	private Aluno (String nome, String email, int datanasc) {
		this.nome = nome;
		this.email = email;
		this.datanasc = datanasc;
		
	}

	public String getNome() {
		return nome;
	}


	public String getEmail() {
		return email;
	
	}

	public int getData_nasc() {
		return datanasc;
	}

	
}

