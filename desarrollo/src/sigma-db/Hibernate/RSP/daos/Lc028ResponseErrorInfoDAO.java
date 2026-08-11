// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.Lc028ResponseErrorInfoBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Lc028ResponseErrorInfoDAO extends AbstractRdhiRspDAO {

public static final String TABLA="LC028_RESPONSE_ERROR_INFO";
public static final String ALIAS="lc028_response_error_info";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long LC0028_ID;
 private long LC0028_LC025_ID;
 private String LC028_ERROR_INFO;
 private String LC028_ERROR_CONTACT_INFO;

public Lc028ResponseErrorInfoDAO() {}

	
public Lc028ResponseErrorInfoDAO(long LC0028_ID, long LC0028_LC025_ID) {
	this.LC0028_ID = LC0028_ID;
	this.LC0028_LC025_ID = LC0028_LC025_ID;
}
public Lc028ResponseErrorInfoDAO(long LC0028_ID, long LC0028_LC025_ID, String LC028_ERROR_INFO, String LC028_ERROR_CONTACT_INFO) {
	this.LC0028_ID = LC0028_ID;
	this.LC0028_LC025_ID = LC0028_LC025_ID;
	this.LC028_ERROR_INFO = LC028_ERROR_INFO;
	this.LC028_ERROR_CONTACT_INFO = LC028_ERROR_CONTACT_INFO;
}
   
public long getLC0028_ID() {
 	return LC0028_ID;
 }  

    
public void setLC0028_ID(long LC0028_ID) {
    this.LC0028_ID = LC0028_ID;
  }
  
public long getLC0028_LC025_ID() {
 	return LC0028_LC025_ID;
 }  

    
public void setLC0028_LC025_ID(long LC0028_LC025_ID) {
    this.LC0028_LC025_ID = LC0028_LC025_ID;
  }
  
public String getLC028_ERROR_INFO() {
 	return Utiles.esNulo(LC028_ERROR_INFO);
 }  

    
public void setLC028_ERROR_INFO(String LC028_ERROR_INFO) {
    this.LC028_ERROR_INFO = LC028_ERROR_INFO;
  }
  
public String getLC028_ERROR_CONTACT_INFO() {
 	return Utiles.esNulo(LC028_ERROR_CONTACT_INFO);
 }  

    
public void setLC028_ERROR_CONTACT_INFO(String LC028_ERROR_CONTACT_INFO) {
    this.LC028_ERROR_CONTACT_INFO = LC028_ERROR_CONTACT_INFO;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					LC0028_ID=r.getLong("LC0028_ID");
			LC0028_LC025_ID=r.getLong("LC0028_LC025_ID");
			LC028_ERROR_INFO=r.getString("LC028_ERROR_INFO");
			LC028_ERROR_CONTACT_INFO=r.getString("LC028_ERROR_CONTACT_INFO");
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
insert = "Insert into "+TABLA+" ( LC0028_ID, LC0028_LC025_ID, LC028_ERROR_INFO, LC028_ERROR_CONTACT_INFO ) Values ( '"+this.getLC0028_ID()+"', '"+this.getLC0028_LC025_ID()+"', '"+escapeString(this.getLC028_ERROR_INFO())+"', '"+escapeString(this.getLC028_ERROR_CONTACT_INFO())+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC0028_ID='"+this.getLC0028_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC0028_ID='"+this.getLC0028_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".LC0028_ID='"+this.getLC0028_ID()+"',"+
	      
	   ALIAS+".LC0028_LC025_ID='"+this.getLC0028_LC025_ID()+"',"+
	      
	   ALIAS+".LC028_ERROR_INFO='"+escapeString(this.getLC028_ERROR_INFO())+"', "+
	    
	   ALIAS+".LC028_ERROR_CONTACT_INFO='"+escapeString(this.getLC028_ERROR_CONTACT_INFO())+"' "+
	    
	" where "+ALIAS+".LC0028_ID='"+this.getLC0028_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".LC0028_ID like '%"+filtro+"%' or"+ALIAS+".LC0028_LC025_ID like '%"+filtro+"%' or"+ALIAS+".LC028_ERROR_INFO like '%"+filtro+"%' or"+ALIAS+".LC028_ERROR_CONTACT_INFO like '%"+filtro+"%' ";  } 


public Lc028ResponseErrorInfoBean toBean() throws RdhiDAOException{
		try{
			Lc028ResponseErrorInfoBean obj = new Lc028ResponseErrorInfoBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


