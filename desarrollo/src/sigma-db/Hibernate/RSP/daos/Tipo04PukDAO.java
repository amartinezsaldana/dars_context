// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;


import hibernateRspBeans.Tipo04PukBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Tipo04PukDAO extends AbstractRdhiRspDAO {

public static final String TABLA="TIPO_04_PUK";
public static final String ALIAS="tipo_04_puk";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long TIPO_04_ID;
 private String ICC;
 private String PUK1;
 private String PUK2;
 private long RECORD_NUMBER;
 private String ADDITIONAL_OTHER_INFO;
 private String ADDITIONAL_CONTACT_INFO;
 private long RESPONSE_ID;

public Tipo04PukDAO() {}

	
public Tipo04PukDAO(long TIPO_04_ID, long RESPONSE_ID) {
	this.TIPO_04_ID = TIPO_04_ID;
	this.RESPONSE_ID = RESPONSE_ID;
}
public Tipo04PukDAO(long TIPO_04_ID, String ICC, String PUK1, String PUK2, long RECORD_NUMBER, String ADDITIONAL_OTHER_INFO, String ADDITIONAL_CONTACT_INFO, long RESPONSE_ID) {
	this.TIPO_04_ID = TIPO_04_ID;
	this.ICC = ICC;
	this.PUK1 = PUK1;
	this.PUK2 = PUK2;
	this.RECORD_NUMBER = RECORD_NUMBER;
	this.ADDITIONAL_OTHER_INFO = ADDITIONAL_OTHER_INFO;
	this.ADDITIONAL_CONTACT_INFO = ADDITIONAL_CONTACT_INFO;
	this.RESPONSE_ID = RESPONSE_ID;
}
   
public long getTIPO_04_ID() {
 	return TIPO_04_ID;
 }  

    
public void setTIPO_04_ID(long TIPO_04_ID) {
    this.TIPO_04_ID = TIPO_04_ID;
  }
  
public String getICC() {
 	return Utiles.esNulo(ICC);
 }  

    
public void setICC(String ICC) {
    this.ICC = ICC;
  }
  
public String getPUK1() {
 	return Utiles.esNulo(PUK1);
 }  

    
public void setPUK1(String PUK1) {
    this.PUK1 = PUK1;
  }
  
public String getPUK2() {
 	return Utiles.esNulo(PUK2);
 }  

    
public void setPUK2(String PUK2) {
    this.PUK2 = PUK2;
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
					TIPO_04_ID=r.getLong("TIPO_04_ID");
			ICC=r.getString("ICC");
			PUK1=r.getString("PUK1");
			PUK2=r.getString("PUK2");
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
insert = "Insert into "+TABLA+" ( TIPO_04_ID, ICC, PUK1, PUK2, RECORD_NUMBER, ADDITIONAL_OTHER_INFO, ADDITIONAL_CONTACT_INFO, RESPONSE_ID ) Values ( '"+this.getTIPO_04_ID()+"', '"+escapeString(this.getICC())+"', '"+escapeString(this.getPUK1())+"', '"+escapeString(this.getPUK2())+"', '"+this.getRECORD_NUMBER()+"', '"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', '"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', '"+this.getRESPONSE_ID()+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".TIPO_04_ID='"+this.getTIPO_04_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".TIPO_04_ID='"+this.getTIPO_04_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".TIPO_04_ID='"+this.getTIPO_04_ID()+"',"+
	      
	   ALIAS+".ICC='"+escapeString(this.getICC())+"', "+
	    
	   ALIAS+".PUK1='"+escapeString(this.getPUK1())+"', "+
	    
	   ALIAS+".PUK2='"+escapeString(this.getPUK2())+"', "+
	    
	   ALIAS+".RECORD_NUMBER='"+this.getRECORD_NUMBER()+"',"+
	      
	   ALIAS+".ADDITIONAL_OTHER_INFO='"+escapeString(this.getADDITIONAL_OTHER_INFO())+"', "+
	    
	   ALIAS+".ADDITIONAL_CONTACT_INFO='"+escapeString(this.getADDITIONAL_CONTACT_INFO())+"', "+
	    
	   ALIAS+".RESPONSE_ID='"+this.getRESPONSE_ID()+"'"+
	      
	" where "+ALIAS+".TIPO_04_ID='"+this.getTIPO_04_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".TIPO_04_ID like '%"+filtro+"%' or"+ALIAS+".ICC like '%"+filtro+"%' or"+ALIAS+".PUK1 like '%"+filtro+"%' or"+ALIAS+".PUK2 like '%"+filtro+"%' or"+ALIAS+".RECORD_NUMBER like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_OTHER_INFO like '%"+filtro+"%' or"+ALIAS+".ADDITIONAL_CONTACT_INFO like '%"+filtro+"%' or"+ALIAS+".RESPONSE_ID like '%"+filtro+"%' ";  } 


public Tipo04PukBean toBean() throws RdhiDAOException{
		try{
			Tipo04PukBean obj = new Tipo04PukBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


