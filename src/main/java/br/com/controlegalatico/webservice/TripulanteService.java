package br.com.controlegalatico.webservice;

import java.io.IOException;
import java.util.List;

import org.apache.http.client.ClientProtocolException;

import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.model.Tripulante;

public interface TripulanteService {

	ResultObject<Tripulante> todosOsTripulates() throws ClientProtocolException, IOException;

	List<Tripulante> getTripulantes(List<String> listaDeURI) throws ClientProtocolException, IOException;

	Tripulante getTripulante(String uri) throws ClientProtocolException, IOException;
}
