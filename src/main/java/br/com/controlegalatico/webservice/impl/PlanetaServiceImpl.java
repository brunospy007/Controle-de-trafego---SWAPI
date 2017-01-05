package br.com.controlegalatico.webservice.impl;

import java.io.IOException;

import org.apache.http.client.ClientProtocolException;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.controlegalatico.constants.ControleGalaticoContants;
import br.com.controlegalatico.model.Planeta;
import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.webservice.APIService;
import br.com.controlegalatico.webservice.PlanetaService;

public class PlanetaServiceImpl implements PlanetaService{

	private APIService api;
	
	@SuppressWarnings("unchecked")
	@Override
	public ResultObject<Planeta> todosOsPlanetas() throws ClientProtocolException, IOException {
		api = new APIServiceImpl();
		String json = api.fazerRequisicao(ControleGalaticoContants.SWAPI_PLANETAS);
		
		ObjectMapper mapper = new ObjectMapper();
		ResultObject<Planeta> planetas = mapper.readValue(json, ResultObject.class);
		return planetas;
	}

	@Override
	public Planeta getPlanetaDestino(String urlPlanetaDestino) throws ClientProtocolException, IOException{
		api = new APIServiceImpl();
		String json = api.fazerRequisicao(urlPlanetaDestino);
		
		ObjectMapper mapper = new ObjectMapper();
		Planeta planetas= mapper.readValue(json, Planeta.class);
		return planetas;
	}
	
	
}
