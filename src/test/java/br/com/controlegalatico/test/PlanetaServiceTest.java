package br.com.controlegalatico.test;

import java.io.IOException;

import org.apache.http.client.ClientProtocolException;
import org.junit.Assert;
import org.junit.Test;

import br.com.controlegalatico.model.Planeta;
import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.webservice.PlanetaService;
import br.com.controlegalatico.webservice.impl.PlanetaServiceImpl;

public class PlanetaServiceTest {

	private PlanetaService planetaService = new PlanetaServiceImpl();
	
	@Test
	public void todosOsPlanetasTest() throws ClientProtocolException, IOException{
		ResultObject<Planeta> result = planetaService.todosOsPlanetas();
		if(!result.getResults().isEmpty()){
			Assert.assertTrue(true);
		}
		Assert.assertNotNull(result);
	}
	
	@Test
	public void getPlanetaDestinoTest() throws ClientProtocolException, IOException{
		final String URL_PLANETA = "http://swapi.co/api/planets/1/";
		final String URL_PLANETA_COMPARACAO = "http://swapi.co/api/planets/2/";
		
		Planeta planeta = planetaService.getPlanetaDestino(URL_PLANETA);
		Planeta planetaComparacao = planetaService.getPlanetaDestino(URL_PLANETA_COMPARACAO);
		
		Assert.assertNotNull(planeta);
		Assert.assertNotNull(planetaComparacao);
		Assert.assertNotEquals(planeta, planetaComparacao);
	}
	
}
