package Aula2;

public class Curso {
	
	private String nome;
	private int carga_h;
	private String descricao;
	
	private Curso(String nome, int carga_h, String descricao) {
		this.nome = nome;
		this.carga_h = carga_h;
		this.descricao = descricao;
		
	}

	public String getNome() {
		return nome;
	}

	public int getCarga_h() {
		return carga_h;
	}

	public String getDescricao() {
		return descricao;
	}

}








