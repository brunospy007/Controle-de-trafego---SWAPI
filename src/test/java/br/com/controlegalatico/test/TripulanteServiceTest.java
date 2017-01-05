package br.com.controlegalatico.test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.http.client.ClientProtocolException;
import org.junit.Assert;
import org.junit.Test;

import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.model.Tripulante;
import br.com.controlegalatico.webservice.TripulanteService;
import br.com.controlegalatico.webservice.impl.TripulanteServiceImpl;

public class TripulanteServiceTest {

	private TripulanteService tripulanteService  = new TripulanteServiceImpl();
	
	@Test
	public void todosOsTripulatesTest() throws ClientProtocolException, IOException{
		ResultObject<Tripulante> result = tripulanteService.todosOsTripulates();
		if(!result.getResults().isEmpty()){
			Assert.assertTrue(true);
		}
		Assert.assertNotNull(result);
	}
	
	@Test
	public void getPlanetaDestinoTest() throws ClientProtocolException, IOException{
		final String URL_TRIPULANTE = "http://swapi.co/api/planets/1/";
		final String URL_TRIPULANTE_COMPARACAO = "http://swapi.co/api/planets/2/";
		
		Tripulante tripulante = tripulanteService.getTripulante(URL_TRIPULANTE);
		Tripulante tripulanteComparacao = tripulanteService.getTripulante(URL_TRIPULANTE_COMPARACAO);
		
		Assert.assertNotNull(tripulante);
		Assert.assertNotNull(tripulanteComparacao);
		Assert.assertNotEquals(tripulante, tripulanteComparacao);
	}
	
	@Test
	public void getTripulantesTest() throws ClientProtocolException, IOException{
		List<String> uris = new ArrayList<>();
		uris.add("http://swapi.co/api/planets/1/");
		uris.add("http://swapi.co/api/planets/2/");
		
		List<Tripulante> tripulantes = tripulanteService.getTripulantes(uris);
		Assert.assertNotNull(tripulantes);
		
		if(!tripulantes.isEmpty()){
			Assert.assertTrue(true);
		}	
	}
	
	
	
}
