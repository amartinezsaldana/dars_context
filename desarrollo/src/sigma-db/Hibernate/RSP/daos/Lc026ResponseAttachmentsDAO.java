// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.Lc026ResponseAttachmentsBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Lc026ResponseAttachmentsDAO extends AbstractRdhiRspDAO {

public static final String TABLA="LC026_RESPONSE_ATTACHMENTS";
public static final String ALIAS="lc026_response_attachments";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long LC026_ID;
 private long LC026_LC025_ID;
 private String LC026_ATTACHMENT_PATH;
 private String LC026_ATTACHMENT_FILE_NAME;

public Lc026ResponseAttachmentsDAO() {}

	
public Lc026ResponseAttachmentsDAO(long LC026_ID, long LC026_LC025_ID) {
	this.LC026_ID = LC026_ID;
	this.LC026_LC025_ID = LC026_LC025_ID;
}
public Lc026ResponseAttachmentsDAO(long LC026_ID, long LC026_LC025_ID, String LC026_ATTACHMENT_PATH, String LC026_ATTACHMENT_FILE_NAME) {
	this.LC026_ID = LC026_ID;
	this.LC026_LC025_ID = LC026_LC025_ID;
	this.LC026_ATTACHMENT_PATH = LC026_ATTACHMENT_PATH;
	this.LC026_ATTACHMENT_FILE_NAME = LC026_ATTACHMENT_FILE_NAME;
}
   
public long getLC026_ID() {
 	return LC026_ID;
 }  

    
public void setLC026_ID(long LC026_ID) {
    this.LC026_ID = LC026_ID;
  }
  
public long getLC026_LC025_ID() {
 	return LC026_LC025_ID;
 }  

    
public void setLC026_LC025_ID(long LC026_LC025_ID) {
    this.LC026_LC025_ID = LC026_LC025_ID;
  }
  
public String getLC026_ATTACHMENT_PATH() {
 	return Utiles.esNulo(LC026_ATTACHMENT_PATH);
 }  

    
public void setLC026_ATTACHMENT_PATH(String LC026_ATTACHMENT_PATH) {
    this.LC026_ATTACHMENT_PATH = LC026_ATTACHMENT_PATH;
  }
  
public String getLC026_ATTACHMENT_FILE_NAME() {
 	return Utiles.esNulo(LC026_ATTACHMENT_FILE_NAME);
 }  

    
public void setLC026_ATTACHMENT_FILE_NAME(String LC026_ATTACHMENT_FILE_NAME) {
    this.LC026_ATTACHMENT_FILE_NAME = LC026_ATTACHMENT_FILE_NAME;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					LC026_ID=r.getLong("LC026_ID");
			LC026_LC025_ID=r.getLong("LC026_LC025_ID");
			LC026_ATTACHMENT_PATH=r.getString("LC026_ATTACHMENT_PATH");
			LC026_ATTACHMENT_FILE_NAME=r.getString("LC026_ATTACHMENT_FILE_NAME");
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
insert = "Insert into "+TABLA+" ( LC026_ID, LC026_LC025_ID, LC026_ATTACHMENT_PATH, LC026_ATTACHMENT_FILE_NAME ) Values ( '"+this.getLC026_ID()+"', '"+this.getLC026_LC025_ID()+"', '"+escapeString(this.getLC026_ATTACHMENT_PATH())+"', '"+escapeString(this.getLC026_ATTACHMENT_FILE_NAME())+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC026_ID='"+this.getLC026_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC026_ID='"+this.getLC026_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".LC026_ID='"+this.getLC026_ID()+"',"+
	      
	   ALIAS+".LC026_LC025_ID='"+this.getLC026_LC025_ID()+"',"+
	      
	   ALIAS+".LC026_ATTACHMENT_PATH='"+escapeString(this.getLC026_ATTACHMENT_PATH())+"', "+
	    
	   ALIAS+".LC026_ATTACHMENT_FILE_NAME='"+escapeString(this.getLC026_ATTACHMENT_FILE_NAME())+"' "+
	    
	" where "+ALIAS+".LC026_ID='"+this.getLC026_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".LC026_ID like '%"+filtro+"%' or"+ALIAS+".LC026_LC025_ID like '%"+filtro+"%' or"+ALIAS+".LC026_ATTACHMENT_PATH like '%"+filtro+"%' or"+ALIAS+".LC026_ATTACHMENT_FILE_NAME like '%"+filtro+"%' ";  } 


public Lc026ResponseAttachmentsBean toBean() throws RdhiDAOException{
		try{
			Lc026ResponseAttachmentsBean obj = new Lc026ResponseAttachmentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


