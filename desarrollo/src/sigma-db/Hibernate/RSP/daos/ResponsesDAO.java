// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.ResponsesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class ResponsesDAO extends AbstractRdhiRspDAO {

public static final String TABLA="RESPONSES";
public static final String ALIAS="responses";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long RESPONSE_ID;
 private long SENT_REQUEST_PK_ID;
 private String RESPONSE_RECEPTION_DATE;
 private long RESPONSE_STATUS_ID;
 private long RESPONSE_TYPE;
 private String RESPONSE_FILENAME;
 private long DATA_HEADER_ID;
 private String ADDITIONAL_OTHER_INFO;
 private String ADDITIONAL_CONTACT_INFO;
 private long RESPONSE_PROCESS_STATE_ID;
 private String FILEPATH;

public ResponsesDAO() {}

	
public ResponsesDAO(long RESPONSE_ID, long SENT_REQUEST_PK_ID, String RESPONSE_RECEPTION_DATE, long RESPONSE_TYPE, String RESPONSE_FILENAME) {
	this.RESPONSE_ID = RESPONSE_ID;
	this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
	this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
	this.RESPONSE_TYPE = RESPONSE_TYPE;
	this.RESPONSE_FILENAME = RESPONSE_FILENAME;
}
public ResponsesDAO(long RESPONSE_ID, long SENT_REQUEST_PK_ID, String RESPONSE_RECEPTION_DATE, long RESPONSE_STATUS_ID, long RESPONSE_TYPE, String RESPONSE_FILENAME, long DATA_HEADER_ID, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_PROCESS_STATE_ID, String FILEPATH) {
	this.RESPONSE_ID = RESPONSE_ID;
	this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
	this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
	this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
	this.RESPONSE_TYPE = RESPONSE_TYPE;
	this.RESPONSE_FILENAME = RESPONSE_FILENAME;
	this.DATA_HEADER_ID = DATA_HEADER_ID;
	this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
	this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
	this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
	this.FILEPATH = FILEPATH;
}
   
public long getRESPONSE_ID() {
 	return RESPONSE_ID;
 }  

    
public void setRESPONSE_ID(long RESPONSE_ID) {
    this.RESPONSE_ID = RESPONSE_ID;
  }
  
public long getSENT_REQUEST_PK_ID() {
 	return SENT_REQUEST_PK_ID;
 }  

    
public void setSENT_REQUEST_PK_ID(long SENT_REQUEST_PK_ID) {
    this.SENT_REQUEST_PK_ID = SENT_REQUEST_PK_ID;
  }
  
public String getRESPONSE_RECEPTION_DATE() {
 	return Utiles.esNulo(RESPONSE_RECEPTION_DATE);
 }  

    
public void setRESPONSE_RECEPTION_DATE(String RESPONSE_RECEPTION_DATE) {
    this.RESPONSE_RECEPTION_DATE = RESPONSE_RECEPTION_DATE;
  }
  
public long getRESPONSE_STATUS_ID() {
 	return RESPONSE_STATUS_ID;
 }  

    
public void setRESPONSE_STATUS_ID(long RESPONSE_STATUS_ID) {
    this.RESPONSE_STATUS_ID = RESPONSE_STATUS_ID;
  }
  
public long getRESPONSE_TYPE() {
 	return RESPONSE_TYPE;
 }  

    
public void setRESPONSE_TYPE(long RESPONSE_TYPE) {
    this.RESPONSE_TYPE = RESPONSE_TYPE;
  }
  
public String getRESPONSE_FILENAME() {
 	return Utiles.esNulo(RESPONSE_FILENAME);
 }  

    
public void setRESPONSE_FILENAME(String RESPONSE_FILENAME) {
    this.RESPONSE_FILENAME = RESPONSE_FILENAME;
  }
  
public long getDATA_HEADER_ID() {
 	return DATA_HEADER_ID;
 }  

    
public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
    this.DATA_HEADER_ID = DATA_HEADER_ID;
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
  
public long getRESPONSE_PROCESS_STATE_ID() {
 	return RESPONSE_PROCESS_STATE_ID;
 }  

    
public void setRESPONSE_PROCESS_STATE_ID(long RESPONSE_PROCESS_STATE_ID) {
    this.RESPONSE_PROCESS_STATE_ID = RESPONSE_PROCESS_STATE_ID;
  }
  
public String getFILEPATH() {
 	return Utiles.esNulo(FILEPATH);
 }  

    
public void setFILEPATH(String FILEPATH) {
    this.FILEPATH = FILEPATH;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					RESPONSE_ID=r.getLong("RESPONSE_ID");
			SENT_REQUEST_PK_ID=r.getLong("SENT_REQUEST_PK_ID");
			RESPONSE_RECEPTION_DATE=r.getString("RESPONSE_RECEPTION_DATE");
			RESPONSE_STATUS_ID=r.getLong("RESPONSE_STATUS_ID");
			RESPONSE_TYPE=r.getLong("RESPONSE_TYPE");
			RESPONSE_FILENAME=r.getString("RESPONSE_FILENAME");
			DATA_HEADER_ID=r.getLong("DATA_HEADER_ID");
			ADDITIONAL_OTHER_INFO=r.getString("ADDITIONAL_OTHER_INFO");
			ADDITIONAL_CONTACT_INFO=r.getString("ADDITIONAL_CONTACT_INFO");
			RESPONSE_PROCESS_STATE_ID=r.getLong("RESPONSE_PROCESS_STATE_ID");
			FILEPATH=r.getString("FILEPATH");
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
insert = "Insert into "+TABLA+" ( RESPONSE_ID, SENT_REQUEST_PK_ID, RESPONSE_RECEPTION_DATE, RESPONSE_STATUS_ID, RESPONSE_TYPE, RESPONSE_FILENAME, DATA_HEADER_ID, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_PROCESS_STATE_ID, FILEPATH ) Values ( '"+this.getRESPONSE_ID()+"', '"+this.getSENT_REQUEST_PK_ID()+"', '"+escapeString(this.getRESPONSE_RECEPTION_DATE())+"', '"+this.getRESPONSE_STATUS_ID()+"', '"+this.getRESPONSE_TYPE()+"', '"+escapeString(this.getRESPONSE_FILENAME())+"', '"+this.getDATA_HEADER_ID()+"', '"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', '"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', '"+this.getRESPONSE_PROCESS_STATE_ID()+"', '"+escapeString(this.getFILEPATH())+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".RESPONSE_ID='"+this.getRESPONSE_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".RESPONSE_ID='"+this.getRESPONSE_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".RESPONSE_ID='"+this.getRESPONSE_ID()+"',"+
	      
	   ALIAS+".SENT_REQUEST_PK_ID='"+this.getSENT_REQUEST_PK_ID()+"',"+
	      
	   ALIAS+".RESPONSE_RECEPTION_DATE='"+escapeString(this.getRESPONSE_RECEPTION_DATE())+"', "+
	    
	   ALIAS+".RESPONSE_STATUS_ID='"+this.getRESPONSE_STATUS_ID()+"',"+
	      
	   ALIAS+".RESPONSE_TYPE='"+this.getRESPONSE_TYPE()+"',"+
	      
	   ALIAS+".RESPONSE_FILENAME='"+escapeString(this.getRESPONSE_FILENAME())+"', "+
	    
	   ALIAS+".DATA_HEADER_ID='"+this.getDATA_HEADER_ID()+"',"+
	      
	   ALIAS+".ADDITIONAL_OTHER_INFO='"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', "+
	    
	   ALIAS+".ADDITIONAL_CONTACT_INFO='"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', "+
	    
	   ALIAS+".RESPONSE_PROCESS_STATE_ID='"+this.getRESPONSE_PROCESS_STATE_ID()+"',"+
	      
	   ALIAS+".FILEPATH='"+escapeString(this.getFILEPATH())+"' "+
	    
	" where "+ALIAS+".RESPONSE_ID='"+this.getRESPONSE_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".RESPONSE_ID like '%"+filtro+"%' or"+ALIAS+".SENT_REQUEST_PK_ID like '%"+filtro+"%' or"+ALIAS+".RESPONSE_RECEPTION_DATE like '%"+filtro+"%' or"+ALIAS+".RESPONSE_STATUS_ID like '%"+filtro+"%' or"+ALIAS+".RESPONSE_TYPE like '%"+filtro+"%' or"+ALIAS+".RESPONSE_FILENAME like '%"+filtro+"%' or"+ALIAS+".DATA_HEADER_ID like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_OTHER_INFO like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_CONTACT_INFO like '%"+filtro+"%' or"+ALIAS+".RESPONSE_PROCESS_STATE_ID like '%"+filtro+"%' or"+ALIAS+".FILEPATH like '%"+filtro+"%' ";  } 


public ResponsesBean toBean() throws RdhiDAOException{
		try{
			ResponsesBean obj = new ResponsesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


