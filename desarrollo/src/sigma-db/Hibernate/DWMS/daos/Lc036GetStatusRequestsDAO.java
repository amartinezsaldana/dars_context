// Generated 17-ene-2020 11:07:27 by Hibernate Tools 3.5.0.Final
package hibernateDaos;

import java.util.Date;

import hibernateBeans.Lc036GetStatusRequestsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Lc036GetStatusRequestsDAO extends AbstractRdhiDAO {

public static final String TABLA="LC036_GET_STATUS_REQUESTS";
public static final String ALIAS="lc036_get_status_requests";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long LC036_ID;
 private Date LC036_CREATION_DATE;
 private long LC036_CREATE_USER;
 private long LC036_LC003_ID;

public Lc036GetStatusRequestsDAO() {}

	
public Lc036GetStatusRequestsDAO(long LC036_ID) {
	this.LC036_ID = LC036_ID;
}
public Lc036GetStatusRequestsDAO(long LC036_ID, Date LC036_CREATION_DATE, long LC036_CREATE_USER, long LC036_LC003_ID) {
	this.LC036_ID = LC036_ID;
	this.LC036_CREATION_DATE = LC036_CREATION_DATE;
	this.LC036_CREATE_USER = LC036_CREATE_USER;
	this.LC036_LC003_ID = LC036_LC003_ID;
}
   
public long getLC036_ID() {
 	return LC036_ID;
 }  

    
public void setLC036_ID(long LC036_ID) {
    this.LC036_ID = LC036_ID;
  }
  
public Date getLC036_CREATION_DATE() {
 	return LC036_CREATION_DATE;
 }  

    
public void setLC036_CREATION_DATE(Date LC036_CREATION_DATE) {
    this.LC036_CREATION_DATE = LC036_CREATION_DATE;
  }
  
public long getLC036_CREATE_USER() {
 	return LC036_CREATE_USER;
 }  

    
public void setLC036_CREATE_USER(long LC036_CREATE_USER) {
    this.LC036_CREATE_USER = LC036_CREATE_USER;
  }
  
public long getLC036_LC003_ID() {
 	return LC036_LC003_ID;
 }  

    
public void setLC036_LC003_ID(long LC036_LC003_ID) {
    this.LC036_LC003_ID = LC036_LC003_ID;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					LC036_ID=r.getLong("LC036_ID");
			LC036_CREATION_DATE=r.getDate("LC036_CREATION_DATE");
			LC036_CREATE_USER=r.getLong("LC036_CREATE_USER");
			LC036_LC003_ID=r.getLong("LC036_LC003_ID");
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
insert = "Insert into "+TABLA+" ( LC036_ID, LC036_CREATION_DATE, LC036_CREATE_USER, LC036_LC003_ID ) Values ( '"+this.getLC036_ID()+"', "+Utiles.insertDateOracle(this.getLC036_CREATION_DATE())+", '"+this.getLC036_CREATE_USER()+"', '"+this.getLC036_LC003_ID()+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC036_ID='"+this.getLC036_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC036_ID='"+this.getLC036_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".LC036_ID='"+this.getLC036_ID()+"',"+
	      
	   ALIAS+".LC036_CREATION_DATE='"+this.getLC036_CREATION_DATE()+"',"+
	      
	   ALIAS+".LC036_CREATE_USER='"+this.getLC036_CREATE_USER()+"',"+
	      
	   ALIAS+".LC036_LC003_ID='"+this.getLC036_LC003_ID()+"'"+
	      
	" where "+ALIAS+".LC036_ID='"+this.getLC036_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".LC036_ID like '%"+filtro+"%' or"+ALIAS+".LC036_CREATION_DATE like '%"+filtro+"%' or"+ALIAS+".LC036_CREATE_USER like '%"+filtro+"%' or"+ALIAS+".LC036_LC003_ID like '%"+filtro+"%' ";  } 


public Lc036GetStatusRequestsBean toBean() throws RdhiDAOException{
		try{
			Lc036GetStatusRequestsBean obj = new Lc036GetStatusRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


