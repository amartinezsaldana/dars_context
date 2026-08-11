// Generated 07-mar-2018 9:04:03 by Hibernate Tools 3.4.0.CR1
package customBeans;

import hibernateBeans.PrealtasBean;

public class CustomPrealtasBean extends PrealtasBean {

	private String UNIDAD;
	private String ESPECIALIDAD;
	private String ORGANIZACION;
	
	public CustomPrealtasBean() {
	}
	
//	public String getCOD_GRUPO() {
//		return COD_GRUPO;
//	}
//
//	public void setCOD_GRUPO(String cOD_GRUPO) {
//		//FCG INI		
//		COD_GRUPO = cOD_GRUPO;
//		try{
//			if(Utiles.readConfig("organization", "DwmsConfig").equalsIgnoreCase(Constants.ORG_GC)){
//				//Seteamos el valor de la unidad y la especialidad a partir del cod_grupo
//				this.setUNIDAD(ADUtiles.getUnidad(cOD_GRUPO));
//				this.setESPECIALIDAD(ADUtiles.getEspecialidad(cOD_GRUPO));
//			}
//		}catch(Exception e){
//			Utiles.log.infoErrorLog("Se ha producido un error al cargar la unidad y especialidad en la clase: " + this.getClass());
//		}
//		//FCG FIN
//	}
	
	public String getUNIDAD() {
		return UNIDAD;
	}

	public void setUNIDAD(String uNIDAD) {
		UNIDAD = uNIDAD;
	}

	public String getESPECIALIDAD() {
		return ESPECIALIDAD;
	}

	public void setESPECIALIDAD(String eSPECIALIDAD) {
		ESPECIALIDAD = eSPECIALIDAD;
	}

	public String getORGANIZACION() {
		return ORGANIZACION;
	}

	public void setORGANIZACION(String oRGANIZACION) {
		ORGANIZACION = oRGANIZACION;
	}
}
