// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.Lc027ResponsesTypesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Lc027ResponsesTypesDAO extends AbstractRdhiRspDAO {

public static final String TABLA="LC027_RESPONSES_TYPES";
public static final String ALIAS="lc027_responses_types";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long LC027_ID;
 private String LC027_DESC;
 private long LC027_MODULE_ID;
 private String LC027_SUFFIX_EXTENSION;

public Lc027ResponsesTypesDAO() {}

	
public Lc027ResponsesTypesDAO(long LC027_ID) {
	this.LC027_ID = LC027_ID;
}
public Lc027ResponsesTypesDAO(long LC027_ID, String LC027_DESC, long LC027_MODULE_ID, String LC027_SUFFIX_EXTENSION) {
	this.LC027_ID = LC027_ID;
	this.LC027_DESC = LC027_DESC;
	this.LC027_MODULE_ID = LC027_MODULE_ID;
	this.LC027_SUFFIX_EXTENSION = LC027_SUFFIX_EXTENSION;
}
   
public long getLC027_ID() {
 	return LC027_ID;
 }  

    
public void setLC027_ID(long LC027_ID) {
    this.LC027_ID = LC027_ID;
  }
  
public String getLC027_DESC() {
 	return Utiles.esNulo(LC027_DESC);
 }  

    
public void setLC027_DESC(String LC027_DESC) {
    this.LC027_DESC = LC027_DESC;
  }
  
public long getLC027_MODULE_ID() {
 	return LC027_MODULE_ID;
 }  

    
public void setLC027_MODULE_ID(long LC027_MODULE_ID) {
    this.LC027_MODULE_ID = LC027_MODULE_ID;
  }
  
public String getLC027_SUFFIX_EXTENSION() {
 	return Utiles.esNulo(LC027_SUFFIX_EXTENSION);
 }  

    
public void setLC027_SUFFIX_EXTENSION(String LC027_SUFFIX_EXTENSION) {
    this.LC027_SUFFIX_EXTENSION = LC027_SUFFIX_EXTENSION;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					LC027_ID=r.getLong("LC027_ID");
			LC027_DESC=r.getString("LC027_DESC");
			LC027_MODULE_ID=r.getLong("LC027_MODULE_ID");
			LC027_SUFFIX_EXTENSION=r.getString("LC027_SUFFIX_EXTENSION");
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
insert = "Insert into "+TABLA+" ( LC027_ID, LC027_DESC, LC027_MODULE_ID, LC027_SUFFIX_EXTENSION ) Values ( '"+this.getLC027_ID()+"', '"+escapeString(this.getLC027_DESC())+"', '"+this.getLC027_MODULE_ID()+"', '"+escapeString(this.getLC027_SUFFIX_EXTENSION())+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC027_ID='"+this.getLC027_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC027_ID='"+this.getLC027_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".LC027_ID='"+this.getLC027_ID()+"',"+
	      
	   ALIAS+".LC027_DESC='"+escapeString(this.getLC027_DESC())+"', "+
	    
	   ALIAS+".LC027_MODULE_ID='"+this.getLC027_MODULE_ID()+"',"+
	      
	   ALIAS+".LC027_SUFFIX_EXTENSION='"+escapeString(this.getLC027_SUFFIX_EXTENSION())+"' "+
	    
	" where "+ALIAS+".LC027_ID='"+this.getLC027_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".LC027_ID like '%"+filtro+"%' or"+ALIAS+".LC027_DESC like '%"+filtro+"%' or"+ALIAS+".LC027_MODULE_ID like '%"+filtro+"%' or"+ALIAS+".LC027_SUFFIX_EXTENSION like '%"+filtro+"%' ";  } 


public Lc027ResponsesTypesBean toBean() throws RdhiDAOException{
		try{
			Lc027ResponsesTypesBean obj = new Lc027ResponsesTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


