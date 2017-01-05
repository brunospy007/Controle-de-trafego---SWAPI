package br.com.controlegalatico.webservice.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.http.client.ClientProtocolException;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.controlegalatico.constants.ControleGalaticoContants;
import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.model.Tripulante;
import br.com.controlegalatico.webservice.APIService;
import br.com.controlegalatico.webservice.TripulanteService;

public class TripulanteServiceImpl implements TripulanteService {

	private APIService api;
	
	@SuppressWarnings("unchecked")
	@Override
	public ResultObject<Tripulante> todosOsTripulates() throws ClientProtocolException, IOException {
		api = new APIServiceImpl();
		String json = api.fazerRequisicao(ControleGalaticoContants.SWAPI_PESSOAS);
		
		ObjectMapper mapper = new ObjectMapper();
		ResultObject<Tripulante> tripulantes = mapper.readValue(json, ResultObject.class);
		return tripulantes;
	}

	@Override
	public List<Tripulante> getTripulantes(List<String> listaDeURI) throws ClientProtocolException, IOException{
		List<Tripulante> tripulantes = new ArrayList<>();
		
		for (String uri : listaDeURI) {
			Tripulante tripulante = this.getTripulante(uri);
			
			if(tripulante != null){
				tripulantes.add(tripulante);
			}
		}
		return tripulantes;
	}
	
	@Override
	public Tripulante getTripulante(String uri) throws ClientProtocolException, IOException{
		api = new APIServiceImpl();
		String json = api.fazerRequisicao(uri);
		
		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		Tripulante tripulante = mapper.readValue(json, Tripulante.class);
		return tripulante;
	}
	
	
}
