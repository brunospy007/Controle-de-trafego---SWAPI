package br.com.controlegalatico.webservice;

import java.io.IOException;

import org.apache.http.client.ClientProtocolException;

import br.com.controlegalatico.model.Planeta;
import br.com.controlegalatico.model.ResultObject;

public interface PlanetaService {

	ResultObject<Planeta> todosOsPlanetas() throws ClientProtocolException, IOException;

	Planeta getPlanetaDestino(String urlPlanetaDestino) throws ClientProtocolException, IOException;
	
}
