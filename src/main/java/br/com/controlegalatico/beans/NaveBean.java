package br.com.controlegalatico.beans;

import javax.faces.bean.ManagedBean;

import br.com.controlegalatico.model.Nave;
import br.com.controlegalatico.model.ResultObject;
import br.com.controlegalatico.webservice.NaveService;
import br.com.controlegalatico.webservice.impl.NaveServiceImpl;

@ManagedBean
public class NaveBean {

	public ResultObject<Nave> getNaves(){
		NaveService naveService = new NaveServiceImpl();
		ResultObject<Nave> naves = null;
		try {
			naves = naveService.todasAsNaves();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return naves;
	}
	
}
