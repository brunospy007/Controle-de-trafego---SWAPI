package br.com.controlegalatico.webservice.impl;

import java.io.IOException;

import org.apache.http.client.ClientProtocolException;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.controlegalatico.constants.ControleGalaticoContants;
import br.com.controlegalatico.model.Nave;
import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.webservice.APIService;
import br.com.controlegalatico.webservice.NaveService;

public class NaveServiceImpl implements NaveService {

	private APIService api;
	
	@SuppressWarnings("unchecked")
	@Override
	public ResultObject<Nave> todasAsNaves() throws ClientProtocolException, IOException {
		api = new APIServiceImpl();
		String json = api.fazerRequisicao(ControleGalaticoContants.SWAPI_NAVES);
		
		ObjectMapper mapper = new ObjectMapper();
		ResultObject<Nave> naves = mapper.readValue(json, ResultObject.class);
		return naves;
	}

	@Override
	public Nave getNavePorUrl(String urlNave) throws ClientProtocolException, IOException{
		api = new APIServiceImpl();
		String json = api.fazerRequisicao(urlNave);
		
		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		Nave nave = mapper.readValue(json, Nave.class);
		return nave;
	}
	
}
