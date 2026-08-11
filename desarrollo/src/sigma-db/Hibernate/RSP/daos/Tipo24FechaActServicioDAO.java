// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.Tipo24FechaActServicioBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Tipo24FechaActServicioDAO extends AbstractRdhiRspDAO {

public static final String TABLA="TIPO_24_FECHA_ACT_SERVICIO";
public static final String ALIAS="tipo_24_fecha_act_servicio";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long TIPO_24_ID;
 private String FECHA_ACTIVACION;
 private long RECORD_NUMBER;
 private String ADDITIONAL_OTHER_INFO;
 private String ADDITIONAL_CONTACT_INFO;
 private long RESPONSE_ID;

public Tipo24FechaActServicioDAO() {}

	
public Tipo24FechaActServicioDAO(long TIPO_24_ID, long RESPONSE_ID) {
	this.TIPO_24_ID = TIPO_24_ID;
	this.RESPONSE_ID = RESPONSE_ID;
}
public Tipo24FechaActServicioDAO(long TIPO_24_ID, String FECHA_ACTIVACION, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
	this.TIPO_24_ID = TIPO_24_ID;
	this.FECHA_ACTIVACION = FECHA_ACTIVACION;
	this.RECORD_NUMBER = RECORD_NUMBER;
	this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
	this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
	this.RESPONSE_ID = RESPONSE_ID;
}
   
public long getTIPO_24_ID() {
 	return TIPO_24_ID;
 }  

    
public void setTIPO_24_ID(long TIPO_24_ID) {
    this.TIPO_24_ID = TIPO_24_ID;
  }
  
public String getFECHA_ACTIVACION() {
 	return Utiles.esNulo(FECHA_ACTIVACION);
 }  

    
public void setFECHA_ACTIVACION(String FECHA_ACTIVACION) {
    this.FECHA_ACTIVACION = FECHA_ACTIVACION;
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
					TIPO_24_ID=r.getLong("TIPO_24_ID");
			FECHA_ACTIVACION=r.getString("FECHA_ACTIVACION");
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
insert = "Insert into "+TABLA+" ( TIPO_24_ID, FECHA_ACTIVACION, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"+this.getTIPO_24_ID()+"', '"+escapeString(this.getFECHA_ACTIVACION())+"', '"+this.getRECORD_NUMBER()+"', '"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', '"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', '"+this.getRESPONSE_ID()+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".TIPO_24_ID='"+this.getTIPO_24_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".TIPO_24_ID='"+this.getTIPO_24_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".TIPO_24_ID='"+this.getTIPO_24_ID()+"',"+
	      
	   ALIAS+".FECHA_ACTIVACION='"+escapeString(this.getFECHA_ACTIVACION())+"', "+
	    
	   ALIAS+".RECORD_NUMBER='"+this.getRECORD_NUMBER()+"',"+
	      
	   ALIAS+".ADDITIONAL_OTHER_INFO='"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', "+
	    
	   ALIAS+".ADDITIONAL_CONTACT_INFO='"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', "+
	    
	   ALIAS+".RESPONSE_ID='"+this.getRESPONSE_ID()+"'"+
	      
	" where "+ALIAS+".TIPO_24_ID='"+this.getTIPO_24_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".TIPO_24_ID like '%"+filtro+"%' or"+ALIAS+".FECHA_ACTIVACION like '%"+filtro+"%' or"+ALIAS+".RECORD_NUMBER like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_OTHER_INFO like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_CONTACT_INFO like '%"+filtro+"%' or"+ALIAS+".RESPONSE_ID like '%"+filtro+"%' ";  } 


public Tipo24FechaActServicioBean toBean() throws RdhiDAOException{
		try{
			Tipo24FechaActServicioBean obj = new Tipo24FechaActServicioBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


