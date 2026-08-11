// Generated 17-ene-2020 11:16:25 by Hibernate Tools 3.5.0.Final
package hibernateDAOs;


import hibernateBeans.CourtsBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;



public class CourtsDAO extends AbstractDAO {


public static final String TABLA="COURTS";
public static final String ALIAS="courts";
public static final String PRIMARY_KEY_COLUMN_NAME="COURT_ID";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}
public String getPkColumnName(){return PRIMARY_KEY_COLUMN_NAME;}

 private long COURT_ID;
 private String COURT_CODE;
 private String COURT_DESC;
 private String COURT_SHOW;
 private String COURT_NUMBER;
 private long COURT_TYPE_ID;
 private long TOWN_ID;
 private long PROVINCE_ID;
 private String FUNCTIONAL_UNIT_CODE;

public CourtsDAO() {
super(DBConstants.DB_CONNECTION_SGI);
}

	
public CourtsDAO(long COURT_ID, String COURT_DESC, long COURT_TYPE_ID, long TOWN_ID, long PROVINCE_ID) {
super(DBConstants.DB_CONNECTION_SGI);
	this.COURT_ID = COURT_ID;
	this.COURT_DESC = COURT_DESC;
	this.COURT_TYPE_ID = COURT_TYPE_ID;
	this.TOWN_ID = TOWN_ID;
	this.PROVINCE_ID = PROVINCE_ID;
}
public CourtsDAO(long COURT_ID, String COURT_CODE, String COURT_DESC, String COURT_SHOW, String COURT_NUMBER, long COURT_TYPE_ID, long TOWN_ID, long PROVINCE_ID, String FUNCTIONAL_UNIT_CODE) {
super(DBConstants.DB_CONNECTION_SGI);
	this.COURT_ID = COURT_ID;
	this.COURT_CODE = COURT_CODE;
	this.COURT_DESC = COURT_DESC;
	this.COURT_SHOW = COURT_SHOW;
	this.COURT_NUMBER = COURT_NUMBER;
	this.COURT_TYPE_ID = COURT_TYPE_ID;
	this.TOWN_ID = TOWN_ID;
	this.PROVINCE_ID = PROVINCE_ID;
	this.FUNCTIONAL_UNIT_CODE = FUNCTIONAL_UNIT_CODE;
}
   
public long getCOURT_ID() {
 	return COURT_ID;
 }  

    
public void setCOURT_ID(long COURT_ID) {
    this.COURT_ID = COURT_ID;
  }
  
public String getCOURT_CODE() {
 	return Utiles.esNulo(COURT_CODE);
 }  

    
public void setCOURT_CODE(String COURT_CODE) {
    this.COURT_CODE = COURT_CODE;
  }
  
public String getCOURT_DESC() {
 	return Utiles.esNulo(COURT_DESC);
 }  

    
public void setCOURT_DESC(String COURT_DESC) {
    this.COURT_DESC = COURT_DESC;
  }
  
public String getCOURT_SHOW() {
 	return Utiles.esNulo(COURT_SHOW);
 }  

    
public void setCOURT_SHOW(String COURT_SHOW) {
    this.COURT_SHOW = COURT_SHOW;
  }
  
public String getCOURT_NUMBER() {
 	return Utiles.esNulo(COURT_NUMBER);
 }  

    
public void setCOURT_NUMBER(String COURT_NUMBER) {
    this.COURT_NUMBER = COURT_NUMBER;
  }
  
public long getCOURT_TYPE_ID() {
 	return COURT_TYPE_ID;
 }  

    
public void setCOURT_TYPE_ID(long COURT_TYPE_ID) {
    this.COURT_TYPE_ID = COURT_TYPE_ID;
  }
  
public long getTOWN_ID() {
 	return TOWN_ID;
 }  

    
public void setTOWN_ID(long TOWN_ID) {
    this.TOWN_ID = TOWN_ID;
  }
  
public long getPROVINCE_ID() {
 	return PROVINCE_ID;
 }  

    
public void setPROVINCE_ID(long PROVINCE_ID) {
    this.PROVINCE_ID = PROVINCE_ID;
  }
  
public String getFUNCTIONAL_UNIT_CODE() {
 	return Utiles.esNulo(FUNCTIONAL_UNIT_CODE);
 }  

    
public void setFUNCTIONAL_UNIT_CODE(String FUNCTIONAL_UNIT_CODE) {
    this.FUNCTIONAL_UNIT_CODE = FUNCTIONAL_UNIT_CODE;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					COURT_ID=r.getLong("COURT_ID");
			COURT_CODE=r.getString("COURT_CODE");
			COURT_DESC=r.getString("COURT_DESC");
			COURT_SHOW=r.getString("COURT_SHOW");
			COURT_NUMBER=r.getString("COURT_NUMBER");
			COURT_TYPE_ID=r.getLong("COURT_TYPE_ID");
			TOWN_ID=r.getLong("TOWN_ID");
			PROVINCE_ID=r.getLong("PROVINCE_ID");
			FUNCTIONAL_UNIT_CODE=r.getString("FUNCTIONAL_UNIT_CODE");
		}catch(Exception e){
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "+this.getClass().getName());
		}
	}

/**  
* Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
*/	
public void loadJson(JSONObject jsonData) throws RdhiDAOException{
		try {
		if(jsonData.containsKey(COURT_ID)){
			COURT_ID=jsonData.getLong("COURT_ID");
		}
		if(jsonData.containsKey(COURT_CODE)){
			COURT_CODE=jsonData.getString("COURT_CODE");
		}
		if(jsonData.containsKey(COURT_DESC)){
			COURT_DESC=jsonData.getString("COURT_DESC");
		}
		if(jsonData.containsKey(COURT_SHOW)){
			COURT_SHOW=jsonData.getString("COURT_SHOW");
		}
		if(jsonData.containsKey(COURT_NUMBER)){
			COURT_NUMBER=jsonData.getString("COURT_NUMBER");
		}
		if(jsonData.containsKey(COURT_TYPE_ID)){
			COURT_TYPE_ID=jsonData.getLong("COURT_TYPE_ID");
		}
		if(jsonData.containsKey(TOWN_ID)){
			TOWN_ID=jsonData.getLong("TOWN_ID");
		}
		if(jsonData.containsKey(PROVINCE_ID)){
			PROVINCE_ID=jsonData.getLong("PROVINCE_ID");
		}
		if(jsonData.containsKey(FUNCTIONAL_UNIT_CODE)){
			FUNCTIONAL_UNIT_CODE=jsonData.getString("FUNCTIONAL_UNIT_CODE");
		}
		}catch(Exception e){
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de "+this.getClass().getName());
		}
	}	

/**
* Método que devuelve la query necesaria para la inserción de un objeto de
* esta clase.
* @return Consulta sql por la que insertará el objeto en base de datos.
*/
public String getInsert() {
insert = "Insert into "+TABLA+" ( COURT_CODE, COURT_DESC, COURT_SHOW, COURT_NUMBER, COURT_TYPE_ID, TOWN_ID, PROVINCE_ID, FUNCTIONAL_UNIT_CODE ) Values ( :COURT_CODE, :COURT_DESC, :COURT_SHOW, :COURT_NUMBER, :COURT_TYPE_ID, :TOWN_ID, :PROVINCE_ID, :FUNCTIONAL_UNIT_CODE )";	return insert;
}


public String getInsertWithId() {
insert = "Insert into "+TABLA+" ( COURT_ID, COURT_CODE, COURT_DESC, COURT_SHOW, COURT_NUMBER, COURT_TYPE_ID, TOWN_ID, PROVINCE_ID, FUNCTIONAL_UNIT_CODE ) Values ( :COURT_ID, :COURT_CODE, :COURT_DESC, :COURT_SHOW, :COURT_NUMBER, :COURT_TYPE_ID, :TOWN_ID, :PROVINCE_ID, :FUNCTIONAL_UNIT_CODE )";	return insert;
}


/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".COURT_ID=:COURT_ID";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".COURT_ID= :COURT_ID";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	ALIAS+".COURT_ID= :COURT_ID ,"+
	ALIAS+".COURT_CODE= :COURT_CODE ,"+
	ALIAS+".COURT_DESC= :COURT_DESC ,"+
	ALIAS+".COURT_SHOW= :COURT_SHOW ,"+
	ALIAS+".COURT_NUMBER= :COURT_NUMBER ,"+
	ALIAS+".COURT_TYPE_ID= :COURT_TYPE_ID ,"+
	ALIAS+".TOWN_ID= :TOWN_ID ,"+
	ALIAS+".PROVINCE_ID= :PROVINCE_ID ,"+
	ALIAS+".FUNCTIONAL_UNIT_CODE= :FUNCTIONAL_UNIT_CODE "+
	" where "+ALIAS+".COURT_ID= :COURT_ID";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".COURT_ID like '%"+filtro+"%' or"+ALIAS+".COURT_CODE like '%"+filtro+"%' or"+ALIAS+".COURT_DESC like '%"+filtro+"%' or"+ALIAS+".COURT_SHOW like '%"+filtro+"%' or"+ALIAS+".COURT_NUMBER like '%"+filtro+"%' or"+ALIAS+".COURT_TYPE_ID like '%"+filtro+"%' or"+ALIAS+".TOWN_ID like '%"+filtro+"%' or"+ALIAS+".PROVINCE_ID like '%"+filtro+"%' or"+ALIAS+".FUNCTIONAL_UNIT_CODE like '%"+filtro+"%' ";  } 


public CourtsBean toBean() throws RdhiDAOException{
		try{
			CourtsBean obj = new CourtsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


