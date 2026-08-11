package hibernateLecBeans.custom;

import hibernateLecBeans.V001LecrimRequestsBean;

public class CustomV001LecrimRequestsBean extends V001LecrimRequestsBean{
	
	/**
	 * IMPORTANTE
	 * En caso de tener que añadir un atributo adicional a un custom que extienda de la clase padre
	 * es necesario que se añada la anotacion @override a los atributos repetidos para evitar errores 
	 * al serializar el bean en json
	 */
	/*
	private String HI_STATE_SHOW;
	private String FLOW_STATE_SHOW;
	
	public String getHI_STATE_SHOW() {
		return HI_STATE_SHOW;
	}
	public void setHI_STATE_SHOW(String hI_STATE_SHOW) {
		HI_STATE_SHOW = hI_STATE_SHOW;
	}
	public String getFLOW_STATE_SHOW() {
		return FLOW_STATE_SHOW;
	}
	public void setFLOW_STATE_SHOW(String fLOW_STATE_SHOW) {
		FLOW_STATE_SHOW = fLOW_STATE_SHOW;
	}*/
}
