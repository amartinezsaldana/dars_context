// Generated 17-ene-2020 11:07:27 by Hibernate Tools 3.5.0.Final
package hibernateDaos;

import java.util.Date;

import hibernateBeans.Lc035CancelRequestsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Lc035CancelRequestsDAO extends AbstractRdhiDAO {

public static final String TABLA="LC035_CANCEL_REQUESTS";
public static final String ALIAS="lc035_cancel_requests";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long LC035_ID;
 private Date LC035_CREATION_DATE;
 private long LC035_CREATE_USER;
 private long LC035_LC003_ID;

public Lc035CancelRequestsDAO() {}

	
public Lc035CancelRequestsDAO(long LC035_ID) {
	this.LC035_ID = LC035_ID;
}
public Lc035CancelRequestsDAO(long LC035_ID, Date LC035_CREATION_DATE, long LC035_CREATE_USER, long LC035_LC003_ID) {
	this.LC035_ID = LC035_ID;
	this.LC035_CREATION_DATE = LC035_CREATION_DATE;
	this.LC035_CREATE_USER = LC035_CREATE_USER;
	this.LC035_LC003_ID = LC035_LC003_ID;
}
   
public long getLC035_ID() {
 	return LC035_ID;
 }  

    
public void setLC035_ID(long LC035_ID) {
    this.LC035_ID = LC035_ID;
  }
  
public Date getLC035_CREATION_DATE() {
 	return LC035_CREATION_DATE;
 }  

    
public void setLC035_CREATION_DATE(Date LC035_CREATION_DATE) {
    this.LC035_CREATION_DATE = LC035_CREATION_DATE;
  }
  
public long getLC035_CREATE_USER() {
 	return LC035_CREATE_USER;
 }  

    
public void setLC035_CREATE_USER(long LC035_CREATE_USER) {
    this.LC035_CREATE_USER = LC035_CREATE_USER;
  }
  
public long getLC035_LC003_ID() {
 	return LC035_LC003_ID;
 }  

    
public void setLC035_LC003_ID(long LC035_LC003_ID) {
    this.LC035_LC003_ID = LC035_LC003_ID;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					LC035_ID=r.getLong("LC035_ID");
			LC035_CREATION_DATE=r.getDate("LC035_CREATION_DATE");
			LC035_CREATE_USER=r.getLong("LC035_CREATE_USER");
			LC035_LC003_ID=r.getLong("LC035_LC003_ID");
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
insert = "Insert into "+TABLA+" ( LC035_ID, LC035_CREATION_DATE, LC035_CREATE_USER, LC035_LC003_ID ) Values ( '"+this.getLC035_ID()+"', "+Utiles.insertDateOracle(this.getLC035_CREATION_DATE())+", '"+this.getLC035_CREATE_USER()+"', '"+this.getLC035_LC003_ID()+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC035_ID='"+this.getLC035_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC035_ID='"+this.getLC035_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".LC035_ID='"+this.getLC035_ID()+"',"+
	      
	   ALIAS+".LC035_CREATION_DATE='"+this.getLC035_CREATION_DATE()+"',"+
	      
	   ALIAS+".LC035_CREATE_USER='"+this.getLC035_CREATE_USER()+"',"+
	      
	   ALIAS+".LC035_LC003_ID='"+this.getLC035_LC003_ID()+"'"+
	      
	" where "+ALIAS+".LC035_ID='"+this.getLC035_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".LC035_ID like '%"+filtro+"%' or"+ALIAS+".LC035_CREATION_DATE like '%"+filtro+"%' or"+ALIAS+".LC035_CREATE_USER like '%"+filtro+"%' or"+ALIAS+".LC035_LC003_ID like '%"+filtro+"%' ";  } 


public Lc035CancelRequestsBean toBean() throws RdhiDAOException{
		try{
			Lc035CancelRequestsBean obj = new Lc035CancelRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


