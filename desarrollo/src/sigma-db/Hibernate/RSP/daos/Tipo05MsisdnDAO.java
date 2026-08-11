// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.Tipo05MsisdnBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Tipo05MsisdnDAO extends AbstractRdhiRspDAO {

public static final String TABLA="TIPO_05_MSISDN";
public static final String ALIAS="tipo_05_msisdn";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long TIPO_05_ID;
 private String MSISDN;
 private String FECHA_EVENTO;
 private long RECORD_NUMBER;
 private String ADDITIONAL_OTHER_INFO;
 private String ADDITIONAL_CONTACT_INFO;
 private long RESPONSE_ID;

public Tipo05MsisdnDAO() {}

	
public Tipo05MsisdnDAO(long TIPO_05_ID, long RESPONSE_ID) {
	this.TIPO_05_ID = TIPO_05_ID;
	this.RESPONSE_ID = RESPONSE_ID;
}
public Tipo05MsisdnDAO(long TIPO_05_ID, String MSISDN, String FECHA_EVENTO, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
	this.TIPO_05_ID = TIPO_05_ID;
	this.MSISDN = MSISDN;
	this.FECHA_EVENTO = FECHA_EVENTO;
	this.RECORD_NUMBER = RECORD_NUMBER;
	this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
	this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
	this.RESPONSE_ID = RESPONSE_ID;
}
   
public long getTIPO_05_ID() {
 	return TIPO_05_ID;
 }  

    
public void setTIPO_05_ID(long TIPO_05_ID) {
    this.TIPO_05_ID = TIPO_05_ID;
  }
  
public String getMSISDN() {
 	return Utiles.esNulo(MSISDN);
 }  

    
public void setMSISDN(String MSISDN) {
    this.MSISDN = MSISDN;
  }
  
public String getFECHA_EVENTO() {
 	return Utiles.esNulo(FECHA_EVENTO);
 }  

    
public void setFECHA_EVENTO(String FECHA_EVENTO) {
    this.FECHA_EVENTO = FECHA_EVENTO;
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
					TIPO_05_ID=r.getLong("TIPO_05_ID");
			MSISDN=r.getString("MSISDN");
			FECHA_EVENTO=r.getString("FECHA_EVENTO");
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
insert = "Insert into "+TABLA+" ( TIPO_05_ID, MSISDN, FECHA_EVENTO, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"+this.getTIPO_05_ID()+"', '"+escapeString(this.getMSISDN())+"', '"+escapeString(this.getFECHA_EVENTO())+"', '"+this.getRECORD_NUMBER()+"', '"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', '"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', '"+this.getRESPONSE_ID()+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".TIPO_05_ID='"+this.getTIPO_05_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".TIPO_05_ID='"+this.getTIPO_05_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".TIPO_05_ID='"+this.getTIPO_05_ID()+"',"+
	      
	   ALIAS+".MSISDN='"+escapeString(this.getMSISDN())+"', "+
	    
	   ALIAS+".FECHA_EVENTO='"+escapeString(this.getFECHA_EVENTO())+"', "+
	    
	   ALIAS+".RECORD_NUMBER='"+this.getRECORD_NUMBER()+"',"+
	      
	   ALIAS+".ADDITIONAL_OTHER_INFO='"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', "+
	    
	   ALIAS+".ADDITIONAL_CONTACT_INFO='"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', "+
	    
	   ALIAS+".RESPONSE_ID='"+this.getRESPONSE_ID()+"'"+
	      
	" where "+ALIAS+".TIPO_05_ID='"+this.getTIPO_05_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".TIPO_05_ID like '%"+filtro+"%' or"+ALIAS+".MSISDN like '%"+filtro+"%' or"+ALIAS+".FECHA_EVENTO like '%"+filtro+"%' or"+ALIAS+".RECORD_NUMBER like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_OTHER_INFO like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_CONTACT_INFO like '%"+filtro+"%' or"+ALIAS+".RESPONSE_ID like '%"+filtro+"%' ";  } 


public Tipo05MsisdnBean toBean() throws RdhiDAOException{
		try{
			Tipo05MsisdnBean obj = new Tipo05MsisdnBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


