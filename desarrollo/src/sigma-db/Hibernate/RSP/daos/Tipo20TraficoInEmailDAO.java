// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.Tipo20TraficoInEmailBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Tipo20TraficoInEmailDAO extends AbstractRdhiRspDAO {

public static final String TABLA="TIPO_20_TRAFICO_IN_EMAIL";
public static final String ALIAS="tipo_20_trafico_in_email";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long TIPO_20_ID;
 private String FECHA_ENVIO;
 private String EMAIL_ORIGEN;
 private long RECORD_NUMBER;
 private String ADDITIONAL_OTHER_INFO;
 private String ADDITIONAL_CONTACT_INFO;
 private long RESPONSE_ID;

public Tipo20TraficoInEmailDAO() {}

	
public Tipo20TraficoInEmailDAO(long TIPO_20_ID, long RESPONSE_ID) {
	this.TIPO_20_ID = TIPO_20_ID;
	this.RESPONSE_ID = RESPONSE_ID;
}
public Tipo20TraficoInEmailDAO(long TIPO_20_ID, String FECHA_ENVIO, String EMAIL_ORIGEN, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
	this.TIPO_20_ID = TIPO_20_ID;
	this.FECHA_ENVIO = FECHA_ENVIO;
	this.EMAIL_ORIGEN = EMAIL_ORIGEN;
	this.RECORD_NUMBER = RECORD_NUMBER;
	this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
	this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
	this.RESPONSE_ID = RESPONSE_ID;
}
   
public long getTIPO_20_ID() {
 	return TIPO_20_ID;
 }  

    
public void setTIPO_20_ID(long TIPO_20_ID) {
    this.TIPO_20_ID = TIPO_20_ID;
  }
  
public String getFECHA_ENVIO() {
 	return Utiles.esNulo(FECHA_ENVIO);
 }  

    
public void setFECHA_ENVIO(String FECHA_ENVIO) {
    this.FECHA_ENVIO = FECHA_ENVIO;
  }
  
public String getEMAIL_ORIGEN() {
 	return Utiles.esNulo(EMAIL_ORIGEN);
 }  

    
public void setEMAIL_ORIGEN(String EMAIL_ORIGEN) {
    this.EMAIL_ORIGEN = EMAIL_ORIGEN;
  }
  
public long getRECORD_NUMBER() {
 	return RECORD_NUMBER;
 }  

    
public void setRECORD_NUMBER(long RECORD_NUMBER) {
    this.RECORD_NUMBER = RECORD_NUMBER;
  }
  
public String getADDITIONAL_OTHER_INFO() {
 	return Utiles.esNulo(ADDITIONAL_OTHER_INFO);
 }  

    
public void setADDITIONAL_OTHER_INFO(String ADDITIONAL_OTHER_INFO) {
    this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
  }
  
public String getADDITIONAL_CONTACT_INFO() {
 	return Utiles.esNulo(ADDITIONAL_CONTACT_INFO);
 }  

    
public void setADDITIONAL_CONTACT_INFO(String ADDITIONAL_CONTACT_INFO) {
    this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
  }
  
public long getRESPONSE_ID() {
 	return RESPONSE_ID;
 }  

    
public void setRESPONSE_ID(long RESPONSE_ID) {
    this.RESPONSE_ID = RESPONSE_ID;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					TIPO_20_ID=r.getLong("TIPO_20_ID");
			FECHA_ENVIO=r.getString("FECHA_ENVIO");
			EMAIL_ORIGEN=r.getString("EMAIL_ORIGEN");
			RECORD_NUMBER=r.getLong("RECORD_NUMBER");
			ADDITIONAL_OTHER_INFO=r.getString("ADDITIONAL_OTHER_INFO");
			ADDITIONAL_CONTACT_INFO=r.getString("ADDITIONAL_CONTACT_INFO");
			RESPONSE_ID=r.getLong("RESPONSE_ID");
		}catch(Exception e){
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "+this.getClass().getName());
		}
	}

/**
* Método que devuelve la query necesaria para la inserción de un objeto de
* esta clase.
* @return Consulta sql por la que insertará el objeto en base de datos.
*/
public String getInsert() {
insert = "Insert into "+TABLA+" ( TIPO_20_ID, FECHA_ENVIO, EMAIL_ORIGEN, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"+this.getTIPO_20_ID()+"', '"+escapeString(this.getFECHA_ENVIO())+"', '"+escapeString(this.getEMAIL_ORIGEN())+"', '"+this.getRECORD_NUMBER()+"', '"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', '"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', '"+this.getRESPONSE_ID()+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".TIPO_20_ID='"+this.getTIPO_20_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".TIPO_20_ID='"+this.getTIPO_20_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".TIPO_20_ID='"+this.getTIPO_20_ID()+"',"+
	      
	   ALIAS+".FECHA_ENVIO='"+escapeString(this.getFECHA_ENVIO())+"', "+
	    
	   ALIAS+".EMAIL_ORIGEN='"+escapeString(this.getEMAIL_ORIGEN())+"', "+
	    
	   ALIAS+".RECORD_NUMBER='"+this.getRECORD_NUMBER()+"',"+
	      
	   ALIAS+".ADDITIONAL_OTHER_INFO='"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', "+
	    
	   ALIAS+".ADDITIONAL_CONTACT_INFO='"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', "+
	    
	   ALIAS+".RESPONSE_ID='"+this.getRESPONSE_ID()+"'"+
	      
	" where "+ALIAS+".TIPO_20_ID='"+this.getTIPO_20_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".TIPO_20_ID like '%"+filtro+"%' or"+ALIAS+".FECHA_ENVIO like '%"+filtro+"%' or"+ALIAS+".EMAIL_ORIGEN like '%"+filtro+"%' or"+ALIAS+".RECORD_NUMBER like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_OTHER_INFO like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_CONTACT_INFO like '%"+filtro+"%' or"+ALIAS+".RESPONSE_ID like '%"+filtro+"%' ";  } 


public Tipo20TraficoInEmailBean toBean() throws RdhiDAOException{
		try{
			Tipo20TraficoInEmailBean obj = new Tipo20TraficoInEmailBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


