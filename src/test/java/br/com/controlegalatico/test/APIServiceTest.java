package br.com.controlegalatico.test;

import java.io.IOException;

import org.apache.http.client.ClientProtocolException;
import org.junit.Assert;
import org.junit.Test;

import br.com.controlegalatico.constants.ControleGalaticoContants;
import br.com.controlegalatico.webservice.APIService;
import br.com.controlegalatico.webservice.impl.APIServiceImpl;

public class APIServiceTest {

	private APIService apiService = new APIServiceImpl();
	
	@Test
	public void fazerRequisicaoTest() throws ClientProtocolException, IOException{
		String jsonSwapiNaves = apiService.fazerRequisicao(ControleGalaticoContants.SWAPI_NAVES);
		String jsonSwapiPessoas = apiService.fazerRequisicao(ControleGalaticoContants.SWAPI_PESSOAS);
		
		if(jsonSwapiNaves.isEmpty() || jsonSwapiPessoas.isEmpty()){
			Assert.assertTrue(false);
		}
		
		Assert.assertNotNull(jsonSwapiNaves);
		Assert.assertNotNull(jsonSwapiPessoas);
		Assert.assertNotEquals(jsonSwapiNaves, jsonSwapiPessoas);
	}
	
}
