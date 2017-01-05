package br.com.controlegalatico.beans;

import javax.faces.bean.ManagedBean;

import br.com.controlegalatico.model.Planeta;
import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.webservice.PlanetaService;
import br.com.controlegalatico.webservice.impl.PlanetaServiceImpl;

@ManagedBean
public class PlanetaBean {

	public ResultObject<Planeta> getplanetas(){
		PlanetaService planetaService = new PlanetaServiceImpl();
		ResultObject<Planeta> planetas = null;
		try {
			planetas = planetaService.todosOsPlanetas();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planetas;
	}
	
}
