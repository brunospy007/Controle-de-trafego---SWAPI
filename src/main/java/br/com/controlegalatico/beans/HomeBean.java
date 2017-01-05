package br.com.controlegalatico.beans;

import java.util.ArrayList;
import java.util.List;

import javax.faces.bean.ManagedBean;

@ManagedBean
public class HomeBean {

	private String nome;
	private List<String> voos;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<String> getVoos() {
		voos = new ArrayList<String>();
		voos.add("ola");	
		return voos;
	}

	public void setVoos(List<String> voos) {
		this.voos = voos;
	}

	public String novoPlanoDeVoo(){
		return "novo-plano?faces-redirect=true";
	}
}
