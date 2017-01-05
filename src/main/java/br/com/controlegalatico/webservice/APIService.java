package br.com.controlegalatico.webservice;

import java.io.IOException;

import org.apache.http.client.ClientProtocolException;

public interface APIService {

	String fazerRequisicao(String uri) throws ClientProtocolException, IOException;
}
