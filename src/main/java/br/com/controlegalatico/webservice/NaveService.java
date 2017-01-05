package br.com.controlegalatico.webservice;

import java.io.IOException;

import org.apache.http.client.ClientProtocolException;

import br.com.controlegalatico.model.Nave;
import br.com.controlegalatico.model.ResultObject;

public interface NaveService {

	ResultObject<Nave> todasAsNaves() throws ClientProtocolException, IOException;

	Nave getNavePorUrl(String urlNave) throws ClientProtocolException, IOException;
}
