package br.com.controlegalatico.beans;

import javax.faces.bean.ManagedBean;

import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.model.Tripulante;
import br.com.controlegalatico.webservice.TripulanteService;
import br.com.controlegalatico.webservice.impl.TripulanteServiceImpl;

@ManagedBean
public class TripulanteBean {

	public ResultObject<Tripulante> getTripulantes(){
		TripulanteService tripulanteService = new TripulanteServiceImpl();
		ResultObject<Tripulante> tripulantes = null;
		try {
			tripulantes = tripulanteService.todosOsTripulates();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tripulantes;
	}
}
