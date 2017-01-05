package br.com.controlegalatico.enumeration;

import javax.faces.application.FacesMessage;
import javax.faces.application.FacesMessage.Severity;

public enum MensagensEnum {

	SUCESSO_CAD_PLANO_VOO("Sucesso:", "O plano de voo foi cadastrado com sucesso!", FacesMessage.SEVERITY_INFO),
	ERROR_CARGA_NAVE_ULTRAPASSADA("Erro:", "O número de tripulantes excede o permitido!", FacesMessage.SEVERITY_ERROR),
	ERROR_NENHUM_PASSAGEIRO_ADICIONADO("Erro:", "Selecione pelo menos um tripulante!", FacesMessage.SEVERITY_ERROR),
	ERROR_NOME_VAZIO("Erro:", "Informe o nome do plano de voo!", FacesMessage.SEVERITY_ERROR),
	ERROR_DESTINO_ANTERIOR_IGUAL("Erro:", "O último plano cadastrado foi para o destino escolhido, escolha um novo por favor!", FacesMessage.SEVERITY_WARN);

	private String tipo;
	private String mensagem;
	private Severity facesType;

	MensagensEnum(String tipo, String mensagem, Severity facesType) {
		this.tipo = tipo;
		this.mensagem = mensagem;
		this.facesType = facesType;
	}

	public String getTipo() {
		return tipo;
	}

	public String getMensagem() {
		return mensagem;
	}

	public Severity getFacesType(){
		return facesType;
	}
}
