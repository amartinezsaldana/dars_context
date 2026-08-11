package utilities.services;

import utilities.Utiles;

public class Parametro {


	private String clave;
	private String valor;

	public Parametro(){}

	public String getClave() {
		return Utiles.esNulo(clave);
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public String getValor() {
		return Utiles.esNulo(valor);
	}

	public void setValor(String valor) {
		this.valor = valor;
	}

	public Parametro(String clave, String valor) {
		super();
		this.clave = clave;
		this.valor = valor;
	}

	public Parametro(String clave, int valor) {
		super();
		this.clave = clave;
		this.valor = Integer.toString(valor);
	}
	
	public Parametro(String clave, boolean valor) {
		super();
		this.clave = clave;
		this.valor = String.valueOf(valor);
	}


}
