package br.com.controlegalatico.model;

import java.util.List;

public class PlanoDeVoo {

	private String nome;
	private Planeta planeta;
	private Nave nave;
	private List<Tripulante> tripulantes;
	
	public PlanoDeVoo(){}
	
	public PlanoDeVoo(String nome, Planeta planeta, Nave nave, List<Tripulante> tripulantes) {
		this.nome = nome;
		this.planeta = planeta;
		this.nave = nave;
		this.tripulantes = tripulantes;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Planeta getPlaneta() {
		return planeta;
	}

	public void setPlaneta(Planeta planeta) {
		this.planeta = planeta;
	}

	public Nave getNave() {
		return nave;
	}

	public void setNave(Nave nave) {
		this.nave = nave;
	}

	public List<Tripulante> getTripulantes() {
		return tripulantes;
	}

	public void setTripulantes(List<Tripulante> tripulantes) {
		this.tripulantes = tripulantes;
	}

}
