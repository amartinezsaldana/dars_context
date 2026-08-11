// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.CourtTypesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class CourtTypesDAO extends AbstractRdhiRspDAO {

public static final String TABLA="COURT_TYPES";
public static final String ALIAS="court_types";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long COURT_TYPE_ID;
 private String COURT_TYPE_NAME;
 private String COURT_TYPE_CODE;

public CourtTypesDAO() {}

	
public CourtTypesDAO(long COURT_TYPE_ID, String COURT_TYPE_NAME) {
	this.COURT_TYPE_ID = COURT_TYPE_ID;
	this.COURT_TYPE_NAME = COURT_TYPE_NAME;
}
public CourtTypesDAO(long COURT_TYPE_ID, String COURT_TYPE_NAME, String COURT_TYPE_CODE) {
	this.COURT_TYPE_ID = COURT_TYPE_ID;
	this.COURT_TYPE_NAME = COURT_TYPE_NAME;
	this.COURT_TYPE_CODE = COURT_TYPE_CODE;
}
   
public long getCOURT_TYPE_ID() {
 	return COURT_TYPE_ID;
 }  

    
public void setCOURT_TYPE_ID(long COURT_TYPE_ID) {
    this.COURT_TYPE_ID = COURT_TYPE_ID;
  }
  
public String getCOURT_TYPE_NAME() {
 	return Utiles.esNulo(COURT_TYPE_NAME);
 }  

    
public void setCOURT_TYPE_NAME(String COURT_TYPE_NAME) {
    this.COURT_TYPE_NAME = COURT_TYPE_NAME;
  }
  
public String getCOURT_TYPE_CODE() {
 	return Utiles.esNulo(COURT_TYPE_CODE);
 }  

    
public void setCOURT_TYPE_CODE(String COURT_TYPE_CODE) {
    this.COURT_TYPE_CODE = COURT_TYPE_CODE;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					COURT_TYPE_ID=r.getLong("COURT_TYPE_ID");
			COURT_TYPE_NAME=r.getString("COURT_TYPE_NAME");
			COURT_TYPE_CODE=r.getString("COURT_TYPE_CODE");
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
insert = "Insert into "+TABLA+" ( COURT_TYPE_ID, COURT_TYPE_NAME, COURT_TYPE_CODE ) Values ( '"+this.getCOURT_TYPE_ID()+"', '"+escapeString(this.getCOURT_TYPE_NAME())+"', '"+escapeString(this.getCOURT_TYPE_CODE())+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".COURT_TYPE_ID='"+this.getCOURT_TYPE_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".COURT_TYPE_ID='"+this.getCOURT_TYPE_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".COURT_TYPE_ID='"+this.getCOURT_TYPE_ID()+"',"+
	      
	   ALIAS+".COURT_TYPE_NAME='"+escapeString(this.getCOURT_TYPE_NAME())+"', "+
	    
	   ALIAS+".COURT_TYPE_CODE='"+escapeString(this.getCOURT_TYPE_CODE())+"' "+
	    
	" where "+ALIAS+".COURT_TYPE_ID='"+this.getCOURT_TYPE_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".COURT_TYPE_ID like '%"+filtro+"%' or"+ALIAS+".COURT_TYPE_NAME like '%"+filtro+"%' or"+ALIAS+".COURT_TYPE_CODE like '%"+filtro+"%' ";  } 


public CourtTypesBean toBean() throws RdhiDAOException{
		try{
			CourtTypesBean obj = new CourtTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


