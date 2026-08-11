package utilities.services;

import java.util.Vector;


public class Respuesta {

	private boolean success;
	private Vector <Parametro>parametros;

	public Respuesta(){
		this.success=true;
		parametros=new Vector<Parametro>();
	}

	public Respuesta(boolean success) {
		this.success = success;
		parametros=new Vector<Parametro>();
	}

	public Vector<Parametro> getParametros() {
		return parametros;
	}
	public void setParams(Vector<Parametro> parametros) {
		this.parametros = parametros;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}

	public void addParametro(Parametro param){
		parametros.add(param);
	}

}
