// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.DataHeadersBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class DataHeadersDAO extends AbstractRdhiRspDAO {

public static final String TABLA="DATA_HEADERS";
public static final String ALIAS="data_headers";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long DATA_HEADER_ID;
 private String TIMESTAMP;
 private long COUNTRY_ID;
 private String REQUEST_NUMBER;
 private long CSP_ID;
 private long WARRANT_ID;
 private long COURT_ID;

public DataHeadersDAO() {}

	
public DataHeadersDAO(long DATA_HEADER_ID, long COUNTRY_ID, long CSP_ID) {
	this.DATA_HEADER_ID = DATA_HEADER_ID;
	this.COUNTRY_ID = COUNTRY_ID;
	this.CSP_ID = CSP_ID;
}
public DataHeadersDAO(long DATA_HEADER_ID, long COUNTRY_ID, String REQUEST_NUMBER, long CSP_ID, long WARRANT_ID, long COURT_ID) {
	this.DATA_HEADER_ID = DATA_HEADER_ID;
	this.COUNTRY_ID = COUNTRY_ID;
	this.REQUEST_NUMBER = REQUEST_NUMBER;
	this.CSP_ID = CSP_ID;
	this.WARRANT_ID = WARRANT_ID;
	this.COURT_ID = COURT_ID;
}
   
public long getDATA_HEADER_ID() {
 	return DATA_HEADER_ID;
 }  

    
public void setDATA_HEADER_ID(long DATA_HEADER_ID) {
    this.DATA_HEADER_ID = DATA_HEADER_ID;
  }
  
public String getTIMESTAMP() {
 	return Utiles.esNulo(TIMESTAMP);
 }  

    
public void setTIMESTAMP(String TIMESTAMP) {
    this.TIMESTAMP = TIMESTAMP;
  }
  
public long getCOUNTRY_ID() {
 	return COUNTRY_ID;
 }  

    
public void setCOUNTRY_ID(long COUNTRY_ID) {
    this.COUNTRY_ID = COUNTRY_ID;
  }
  
public String getREQUEST_NUMBER() {
 	return Utiles.esNulo(REQUEST_NUMBER);
 }  

    
public void setREQUEST_NUMBER(String REQUEST_NUMBER) {
    this.REQUEST_NUMBER = REQUEST_NUMBER;
  }
  
public long getCSP_ID() {
 	return CSP_ID;
 }  

    
public void setCSP_ID(long CSP_ID) {
    this.CSP_ID = CSP_ID;
  }
  
public long getWARRANT_ID() {
 	return WARRANT_ID;
 }  

    
public void setWARRANT_ID(long WARRANT_ID) {
    this.WARRANT_ID = WARRANT_ID;
  }
  
public long getCOURT_ID() {
 	return COURT_ID;
 }  

    
public void setCOURT_ID(long COURT_ID) {
    this.COURT_ID = COURT_ID;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					DATA_HEADER_ID=r.getLong("DATA_HEADER_ID");
			TIMESTAMP=r.getString("TIMESTAMP");
			COUNTRY_ID=r.getLong("COUNTRY_ID");
			REQUEST_NUMBER=r.getString("REQUEST_NUMBER");
			CSP_ID=r.getLong("CSP_ID");
			WARRANT_ID=r.getLong("WARRANT_ID");
			COURT_ID=r.getLong("COURT_ID");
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
insert = "Insert into "+TABLA+" ( DATA_HEADER_ID, TIMESTAMP, COUNTRY_ID, REQUEST_NUMBER, CSP_ID, WARRANT_ID, COURT_ID ) Values ( '"+this.getDATA_HEADER_ID()+"', '"+escapeString(this.getTIMESTAMP())+"', '"+this.getCOUNTRY_ID()+"', '"+escapeString(this.getREQUEST_NUMBER())+"', '"+this.getCSP_ID()+"', '"+this.getWARRANT_ID()+"', '"+this.getCOURT_ID()+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".DATA_HEADER_ID='"+this.getDATA_HEADER_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".DATA_HEADER_ID='"+this.getDATA_HEADER_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".DATA_HEADER_ID='"+this.getDATA_HEADER_ID()+"',"+
	      
	   ALIAS+".TIMESTAMP='"+escapeString(this.getTIMESTAMP())+"', "+
	    
	   ALIAS+".COUNTRY_ID='"+this.getCOUNTRY_ID()+"',"+
	      
	   ALIAS+".REQUEST_NUMBER='"+escapeString(this.getREQUEST_NUMBER())+"', "+
	    
	   ALIAS+".CSP_ID='"+this.getCSP_ID()+"',"+
	      
	   ALIAS+".WARRANT_ID='"+this.getWARRANT_ID()+"',"+
	      
	   ALIAS+".COURT_ID='"+this.getCOURT_ID()+"'"+
	      
	" where "+ALIAS+".DATA_HEADER_ID='"+this.getDATA_HEADER_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".DATA_HEADER_ID like '%"+filtro+"%' or"+ALIAS+".TIMESTAMP like '%"+filtro+"%' or"+ALIAS+".COUNTRY_ID like '%"+filtro+"%' or"+ALIAS+".REQUEST_NUMBER like '%"+filtro+"%' or"+ALIAS+".CSP_ID like '%"+filtro+"%' or"+ALIAS+".WARRANT_ID like '%"+filtro+"%' or"+ALIAS+".COURT_ID like '%"+filtro+"%' ";  } 


public DataHeadersBean toBean() throws RdhiDAOException{
		try{
			DataHeadersBean obj = new DataHeadersBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


