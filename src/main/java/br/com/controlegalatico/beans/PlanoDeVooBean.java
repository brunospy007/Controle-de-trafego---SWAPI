package br.com.controlegalatico.beans;

import java.util.ArrayList;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;

import org.primefaces.model.DualListModel;

import br.com.controlegalatico.enumeration.MensagensEnum;
import br.com.controlegalatico.model.Nave;
import br.com.controlegalatico.model.Planeta;
import br.com.controlegalatico.model.PlanoDeVoo;
import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.model.Tripulante;
import br.com.controlegalatico.webservice.NaveService;
import br.com.controlegalatico.webservice.PlanetaService;
import br.com.controlegalatico.webservice.TripulanteService;
import br.com.controlegalatico.webservice.impl.NaveServiceImpl;
import br.com.controlegalatico.webservice.impl.PlanetaServiceImpl;
import br.com.controlegalatico.webservice.impl.TripulanteServiceImpl;

@ManagedBean
@SessionScoped
public class PlanoDeVooBean {

	private String nome;
	private String urlPlanetaDestino;
	private String urlNave;
	private DualListModel<String> urlTripulates;
	private DualListModel<Tripulante> tripulantes;
	private List<PlanoDeVoo> planos = new ArrayList<>();
	
	public DualListModel<Tripulante> getTripulantes() {
		TripulanteService tripulanteService = new TripulanteServiceImpl();
		ResultObject<Tripulante> resultTripulantes;
		try {
			resultTripulantes = tripulanteService.todosOsTripulates();
			List<Tripulante> tripulacao = resultTripulantes.getResults();
			List<Tripulante> tripulantesTarget = new ArrayList<Tripulante>();
			tripulantes = new DualListModel<Tripulante>(tripulacao, tripulantesTarget);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tripulantes;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getUrlPlanetaDestino() {
		return urlPlanetaDestino;
	}

	public void setUrlPlanetaDestino(String urlPlanetaDestino) {
		this.urlPlanetaDestino = urlPlanetaDestino;
	}

	public String getUrlNave() {
		return urlNave;
	}

	public void setUrlNave(String urlNave) {
		this.urlNave = urlNave;
	}

	public DualListModel<String> getUrlTripulates() {
		return urlTripulates;
	}

	public void setUrlTripulates(DualListModel<String> urlTripulates) {
		this.urlTripulates = urlTripulates;
	}

	public void setTripulantes(DualListModel<Tripulante> tripulantes) {
		this.tripulantes = tripulantes;
	}

	public List<PlanoDeVoo> getPlanos() {
		return planos;
	}

	public void setPlanos(List<PlanoDeVoo> planos) {
		this.planos = planos;
	}
	
	public List<Tripulante> getTripulantesDoVoo(){
		TripulanteService tripulanteServie = new TripulanteServiceImpl();
		PlanoDeVoo plano = this.getDetalhes();
		
		List<Tripulante> tripulantes = new ArrayList<Tripulante>();
		for (int i= 0; i< plano.getTripulantes().size(); i++) {
			try {
				Tripulante tripulante = tripulanteServie.getTripulante(plano.getTripulantes().get(i)+"");
				
				if(tripulante != null){
					tripulantes.add(tripulante);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return tripulantes;
	}
	
	public PlanoDeVoo getDetalhes(){
		String index = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("id"); 
		PlanoDeVoo plano = planos.get(Integer.parseInt(index));
		return plano;
	}

	public void salvarPlanoDeVoo() {
		PlanetaService planetaService = new PlanetaServiceImpl();
		NaveService naveService = new NaveServiceImpl();
		
		try {
			Planeta planeta = planetaService.getPlanetaDestino(urlPlanetaDestino);
			Nave nave = naveService.getNavePorUrl(urlNave);
			List<Tripulante> target = tripulantes.getTarget();
			
			if(validaCamposObrigatorios(planeta, nave, target)){
				PlanoDeVoo plano = new PlanoDeVoo(nome, planeta, nave, target);
				this.planos.add(plano);
				message(MensagensEnum.SUCESSO_CAD_PLANO_VOO);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private Boolean validaCamposObrigatorios(Planeta planeta, Nave nave, List<Tripulante> target) {
		if (nome.isEmpty()){
			message(MensagensEnum.ERROR_NOME_VAZIO);
			return false;
		}
		
		Integer quantidadeMaxima = Integer.parseInt(nave.getPassengers());
		if(quantidadeMaxima < target.size()){
			message(MensagensEnum.ERROR_CARGA_NAVE_ULTRAPASSADA);
			return false;
		} 
		
		if(target.isEmpty()){
			message(MensagensEnum.ERROR_NENHUM_PASSAGEIRO_ADICIONADO);
			return false;
		}
		
		if (!planos.isEmpty()){
			PlanoDeVoo ultimoPlanoCadastro = planos.get(planos.size() - 1);
			Planeta ultimoDestino = ultimoPlanoCadastro.getPlaneta();
			
			if(ultimoDestino.equals(planeta)){
				message(MensagensEnum.ERROR_DESTINO_ANTERIOR_IGUAL);
				return false;	
			}
		}
		
		return true;
	}
	
	public void message(MensagensEnum mensagem) {
	   FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(mensagem.getFacesType(), mensagem.getTipo(), mensagem.getMensagem()));
	}

}
