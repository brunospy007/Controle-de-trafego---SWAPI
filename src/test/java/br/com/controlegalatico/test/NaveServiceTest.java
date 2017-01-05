package br.com.controlegalatico.test;

import java.io.IOException;

import org.apache.http.client.ClientProtocolException;
import org.junit.Assert;
import org.junit.Test;

import br.com.controlegalatico.model.Nave;
import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.webservice.NaveService;
import br.com.controlegalatico.webservice.impl.NaveServiceImpl;

public class NaveServiceTest {
	
	private NaveService naveService = new NaveServiceImpl();
	
	@Test
	public void todasAsNavesTest() throws ClientProtocolException, IOException{
		ResultObject<Nave> result = naveService.todasAsNaves();
		if(!result.getResults().isEmpty()){
			Assert.assertTrue(true);
		}
		Assert.assertNotNull(result);
	}
	
	@Test
	public void getNavePorUrlTest() throws ClientProtocolException, IOException{
		final String URL_NAVE = "http://swapi.co/api/starships/9/";
		final String URL_NAVE_COMPARACAO = "http://swapi.co/api/starships/5/";
		
		Nave nave = naveService.getNavePorUrl(URL_NAVE);
		Nave naveComparacao = naveService.getNavePorUrl(URL_NAVE_COMPARACAO);
		
		Assert.assertNotNull(nave);
		Assert.assertNotNull(naveComparacao);
		Assert.assertNotEquals(nave, naveComparacao);
	}
	
	
}
