// Generated 17-ene-2020 11:13:39 by Hibernate Tools 3.5.0.Final
package hibernateRspDaos;

import java.sql.Timestamp;
import java.util.Date;

import hibernateRspBeans.Lc025ResponsesBean;
import dao.AbstractRdhiRspDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class Lc025ResponsesDAO extends AbstractRdhiRspDAO {

public static final String TABLA="LC025_RESPONSES";
public static final String ALIAS="lc025_responses";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long LC025_ID;
 private long LC025_LC003_ID;
 private Timestamp LC025_RECEPTION_DATE;
 private Date LC025_CREATION_DATE;
 private long LC025_RSP_STATUS_ID;
 private long LC025_RSP_PROC_STATE_ID;
 private long LC025_DATA_TYPE;
 private String LC025_ADDITIONAL_OTHER_INFO;
 private String LC025_ADDITIONAL_CONTACT_INFO;
 private String LC025_FILENAME;
 private String LC025_FILEPATH;
 private long LC025_LC027_ID;
 private long LC025_ETSI_TYPE;

public Lc025ResponsesDAO() {}

	
public Lc025ResponsesDAO(long LC025_ID, long LC025_LC003_ID, Timestamp LC025_RECEPTION_DATE, Date LC025_CREATION_DATE, long LC025_DATA_TYPE, String LC025_FILENAME, long LC025_LC027_ID) {
	this.LC025_ID = LC025_ID;
	this.LC025_LC003_ID = LC025_LC003_ID;
	this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
	this.LC025_CREATION_DATE = LC025_CREATION_DATE;
	this.LC025_DATA_TYPE = LC025_DATA_TYPE;
	this.LC025_FILENAME = LC025_FILENAME;
	this.LC025_LC027_ID = LC025_LC027_ID;
}
public Lc025ResponsesDAO(long LC025_ID, long LC025_LC003_ID, Timestamp LC025_RECEPTION_DATE, Date LC025_CREATION_DATE, long LC025_RSP_STATUS_ID, long LC025_RSP_PROC_STATE_ID, long LC025_DATA_TYPE, String LC025_ADDITIONAL_OTHER_INFO, String LC025_ADDITIONAL_CONTACT_INFO, String LC025_FILENAME, String LC025_FILEPATH, long LC025_LC027_ID, long LC025_ETSI_TYPE) {
	this.LC025_ID = LC025_ID;
	this.LC025_LC003_ID = LC025_LC003_ID;
	this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
	this.LC025_CREATION_DATE = LC025_CREATION_DATE;
	this.LC025_RSP_STATUS_ID = LC025_RSP_STATUS_ID;
	this.LC025_RSP_PROC_STATE_ID = LC025_RSP_PROC_STATE_ID;
	this.LC025_DATA_TYPE = LC025_DATA_TYPE;
	this.LC025_ADDITIONAL_OTHER_INFO = LC025_ADDITIONAL_OTHER_INFO;
	this.LC025_ADDITIONAL_CONTACT_INFO = LC025_ADDITIONAL_CONTACT_INFO;
	this.LC025_FILENAME = LC025_FILENAME;
	this.LC025_FILEPATH = LC025_FILEPATH;
	this.LC025_LC027_ID = LC025_LC027_ID;
	this.LC025_ETSI_TYPE = LC025_ETSI_TYPE;
}
   
public long getLC025_ID() {
 	return LC025_ID;
 }  

    
public void setLC025_ID(long LC025_ID) {
    this.LC025_ID = LC025_ID;
  }
  
public long getLC025_LC003_ID() {
 	return LC025_LC003_ID;
 }  

    
public void setLC025_LC003_ID(long LC025_LC003_ID) {
    this.LC025_LC003_ID = LC025_LC003_ID;
  }
  
public Timestamp getLC025_RECEPTION_DATE() {
 	return LC025_RECEPTION_DATE;
 }  

    
public void setLC025_RECEPTION_DATE(Timestamp LC025_RECEPTION_DATE) {
    this.LC025_RECEPTION_DATE = LC025_RECEPTION_DATE;
  }
  
public Date getLC025_CREATION_DATE() {
 	return LC025_CREATION_DATE;
 }  

    
public void setLC025_CREATION_DATE(Date LC025_CREATION_DATE) {
    this.LC025_CREATION_DATE = LC025_CREATION_DATE;
  }
  
public long getLC025_RSP_STATUS_ID() {
 	return LC025_RSP_STATUS_ID;
 }  

    
public void setLC025_RSP_STATUS_ID(long LC025_RSP_STATUS_ID) {
    this.LC025_RSP_STATUS_ID = LC025_RSP_STATUS_ID;
  }
  
public long getLC025_RSP_PROC_STATE_ID() {
 	return LC025_RSP_PROC_STATE_ID;
 }  

    
public void setLC025_RSP_PROC_STATE_ID(long LC025_RSP_PROC_STATE_ID) {
    this.LC025_RSP_PROC_STATE_ID = LC025_RSP_PROC_STATE_ID;
  }
  
public long getLC025_DATA_TYPE() {
 	return LC025_DATA_TYPE;
 }  

    
public void setLC025_DATA_TYPE(long LC025_DATA_TYPE) {
    this.LC025_DATA_TYPE = LC025_DATA_TYPE;
  }
  
public String getLC025_ADDITIONAL_OTHER_INFO() {
 	return Utiles.esNulo(LC025_ADDITIONAL_OTHER_INFO);
 }  

    
public void setLC025_ADDITIONAL_OTHER_INFO(String LC025_ADDITIONAL_OTHER_INFO) {
    this.LC025_ADDITIONAL_OTHER_INFO = LC025_ADDITIONAL_OTHER_INFO;
  }
  
public String getLC025_ADDITIONAL_CONTACT_INFO() {
 	return Utiles.esNulo(LC025_ADDITIONAL_CONTACT_INFO);
 }  

    
public void setLC025_ADDITIONAL_CONTACT_INFO(String LC025_ADDITIONAL_CONTACT_INFO) {
    this.LC025_ADDITIONAL_CONTACT_INFO = LC025_ADDITIONAL_CONTACT_INFO;
  }
  
public String getLC025_FILENAME() {
 	return Utiles.esNulo(LC025_FILENAME);
 }  

    
public void setLC025_FILENAME(String LC025_FILENAME) {
    this.LC025_FILENAME = LC025_FILENAME;
  }
  
public String getLC025_FILEPATH() {
 	return Utiles.esNulo(LC025_FILEPATH);
 }  

    
public void setLC025_FILEPATH(String LC025_FILEPATH) {
    this.LC025_FILEPATH = LC025_FILEPATH;
  }
  
public long getLC025_LC027_ID() {
 	return LC025_LC027_ID;
 }  

    
public void setLC025_LC027_ID(long LC025_LC027_ID) {
    this.LC025_LC027_ID = LC025_LC027_ID;
  }
  
public long getLC025_ETSI_TYPE() {
 	return LC025_ETSI_TYPE;
 }  

    
public void setLC025_ETSI_TYPE(long LC025_ETSI_TYPE) {
    this.LC025_ETSI_TYPE = LC025_ETSI_TYPE;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					LC025_ID=r.getLong("LC025_ID");
			LC025_LC003_ID=r.getLong("LC025_LC003_ID");
			LC025_RECEPTION_DATE=r.getTimestamp("LC025_RECEPTION_DATE");
			LC025_CREATION_DATE=r.getDate("LC025_CREATION_DATE");
			LC025_RSP_STATUS_ID=r.getLong("LC025_RSP_STATUS_ID");
			LC025_RSP_PROC_STATE_ID=r.getLong("LC025_RSP_PROC_STATE_ID");
			LC025_DATA_TYPE=r.getLong("LC025_DATA_TYPE");
			LC025_ADDITIONAL_OTHER_INFO=r.getString("LC025_ADDITIONAL_OTHER_INFO");
			LC025_ADDITIONAL_CONTACT_INFO=r.getString("LC025_ADDITIONAL_CONTACT_INFO");
			LC025_FILENAME=r.getString("LC025_FILENAME");
			LC025_FILEPATH=r.getString("LC025_FILEPATH");
			LC025_LC027_ID=r.getLong("LC025_LC027_ID");
			LC025_ETSI_TYPE=r.getLong("LC025_ETSI_TYPE");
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
insert = "Insert into "+TABLA+" ( LC025_ID, LC025_LC003_ID, LC025_RECEPTION_DATE, LC025_CREATION_DATE, LC025_RSP_STATUS_ID, LC025_RSP_PROC_STATE_ID, LC025_DATA_TYPE, LC025_ADDITIONAL_OTHER_INFO, LC025_ADDITIONAL_CONTACT_INFO, LC025_FILENAME, LC025_FILEPATH, LC025_LC027_ID, LC025_ETSI_TYPE ) Values ( '"+this.getLC025_ID()+"', '"+this.getLC025_LC003_ID()+"', '"+this.getLC025_RECEPTION_DATE()+"', "+Utiles.insertDateOracle(this.getLC025_CREATION_DATE())+", '"+this.getLC025_RSP_STATUS_ID()+"', '"+this.getLC025_RSP_PROC_STATE_ID()+"', '"+this.getLC025_DATA_TYPE()+"', '"+escapeString(this.getLC025_ADDITIONAL_OTHER_INFO())+"', '"+escapeString(this.getLC025_ADDITIONAL_CONTACT_INFO())+"', '"+escapeString(this.getLC025_FILENAME())+"', '"+escapeString(this.getLC025_FILEPATH())+"', '"+this.getLC025_LC027_ID()+"', '"+this.getLC025_ETSI_TYPE()+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC025_ID='"+this.getLC025_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC025_ID='"+this.getLC025_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".LC025_ID='"+this.getLC025_ID()+"',"+
	      
	   ALIAS+".LC025_LC003_ID='"+this.getLC025_LC003_ID()+"',"+
	      
	   ALIAS+".LC025_RECEPTION_DATE='"+this.getLC025_RECEPTION_DATE()+"',"+
	      
	   ALIAS+".LC025_CREATION_DATE='"+this.getLC025_CREATION_DATE()+"',"+
	      
	   ALIAS+".LC025_RSP_STATUS_ID='"+this.getLC025_RSP_STATUS_ID()+"',"+
	      
	   ALIAS+".LC025_RSP_PROC_STATE_ID='"+this.getLC025_RSP_PROC_STATE_ID()+"',"+
	      
	   ALIAS+".LC025_DATA_TYPE='"+this.getLC025_DATA_TYPE()+"',"+
	      
	   ALIAS+".LC025_ADDITIONAL_OTHER_INFO='"+escapeString(this.getLC025_ADDITIONAL_OTHER_INFO())+"', "+
	    
	   ALIAS+".LC025_ADDITIONAL_CONTACT_INFO='"+escapeString(this.getLC025_ADDITIONAL_CONTACT_INFO())+"', "+
	    
	   ALIAS+".LC025_FILENAME='"+escapeString(this.getLC025_FILENAME())+"', "+
	    
	   ALIAS+".LC025_FILEPATH='"+escapeString(this.getLC025_FILEPATH())+"', "+
	    
	   ALIAS+".LC025_LC027_ID='"+this.getLC025_LC027_ID()+"',"+
	      
	   ALIAS+".LC025_ETSI_TYPE='"+this.getLC025_ETSI_TYPE()+"'"+
	      
	" where "+ALIAS+".LC025_ID='"+this.getLC025_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".LC025_ID like '%"+filtro+"%' or"+ALIAS+".LC025_LC003_ID like '%"+filtro+"%' or"+ALIAS+".LC025_RECEPTION_DATE like '%"+filtro+"%' or"+ALIAS+".LC025_CREATION_DATE like '%"+filtro+"%' or"+ALIAS+".LC025_RSP_STATUS_ID like '%"+filtro+"%' or"+ALIAS+".LC025_RSP_PROC_STATE_ID like '%"+filtro+"%' or"+ALIAS+".LC025_DATA_TYPE like '%"+filtro+"%' or"+ALIAS+".LC025_ADDITIONAL_OTHER_INFO like '%"+filtro+"%' or"+ALIAS+".LC025_ADDITIONAL_CONTACT_INFO like '%"+filtro+"%' or"+ALIAS+".LC025_FILENAME like '%"+filtro+"%' or"+ALIAS+".LC025_FILEPATH like '%"+filtro+"%' or"+ALIAS+".LC025_LC027_ID like '%"+filtro+"%' or"+ALIAS+".LC025_ETSI_TYPE like '%"+filtro+"%' ";  } 


public Lc025ResponsesBean toBean() throws RdhiDAOException{
		try{
			Lc025ResponsesBean obj = new Lc025ResponsesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


