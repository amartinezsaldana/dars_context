// Generated 17-ene-2020 11:07:27 by Hibernate Tools 3.5.0.Final
package hibernateDaos;

import java.sql.Timestamp;

import hibernateBeans.V001LecrimRequestsBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;


public class V001LecrimRequestsDAO extends AbstractRdhiDAO {

public static final String TABLA="V001_LECRIM_REQUESTS";
public static final String ALIAS="v001_lecrim_requests";

public String getTabla(){return TABLA;}
public String getAlias(){return ALIAS;}

 private long LC003_ID;
 private String LC003_LEC_NUMBER;
 private long LC003_HI_STATE_ID;
 private Timestamp LC003_CREATION_DATE;
 private long LC003_FLOW_STATE_ID;
 private Timestamp LC003_START_DATE;
 private Timestamp LC003_END_DATE;
 private long LC003_IS_DELETED;
 private long LC003_AD_H_NODE_ID;
 private long LC002_ID;
 private String LC002_OFICIO_XML_ID;
 private String LC002_PROC_NUMBER;
 private String LC019_IN_FIELD_VALUE;
 private String LC019_IN_FIELD_SHOW;
 private String CSP_SHOW;
 private String COD_H_NODE_STR;
 private String IN_FIELD_TYPE_VALUE;
 private long PRIORITY_ID;
 private String PRIORITY_DESC;
 private String USER_CODE;
 private String HI_STATE_SHOW;
 private String FLOW_STATE_SHOW;

public V001LecrimRequestsDAO() {}

	
public V001LecrimRequestsDAO(long LC003_ID, long LC003_HI_STATE_ID, long LC003_FLOW_STATE_ID, long LC003_AD_H_NODE_ID, long LC002_ID, String COD_H_NODE_STR, String IN_FIELD_TYPE_VALUE, long PRIORITY_ID, String PRIORITY_DESC, String USER_CODE, String HI_STATE_SHOW, String FLOW_STATE_SHOW) {
	this.LC003_ID = LC003_ID;
	this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
	this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
	this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
	this.LC002_ID = LC002_ID;
	this.COD_H_NODE_STR = COD_H_NODE_STR;
	this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	this.PRIORITY_ID = PRIORITY_ID;
	this.PRIORITY_DESC = PRIORITY_DESC;
	this.USER_CODE = USER_CODE;
	this.HI_STATE_SHOW = HI_STATE_SHOW;
	this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
}
public V001LecrimRequestsDAO(long LC003_ID, String LC003_LEC_NUMBER, long LC003_HI_STATE_ID, Timestamp LC003_CREATION_DATE, long LC003_FLOW_STATE_ID, Timestamp LC003_START_DATE, Timestamp LC003_END_DATE, long LC003_IS_DELETED, long LC003_AD_H_NODE_ID, long LC002_ID, String LC002_OFICIO_XML_ID, String LC002_PROC_NUMBER, String LC019_IN_FIELD_VALUE, String LC019_IN_FIELD_SHOW, String CSP_SHOW, String COD_H_NODE_STR, String IN_FIELD_TYPE_VALUE, long PRIORITY_ID, String PRIORITY_DESC, String USER_CODE, String HI_STATE_SHOW, String FLOW_STATE_SHOW) {
	this.LC003_ID = LC003_ID;
	this.LC003_LEC_NUMBER = LC003_LEC_NUMBER;
	this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
	this.LC003_CREATION_DATE = LC003_CREATION_DATE;
	this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
	this.LC003_START_DATE = LC003_START_DATE;
	this.LC003_END_DATE = LC003_END_DATE;
	this.LC003_IS_DELETED = LC003_IS_DELETED;
	this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
	this.LC002_ID = LC002_ID;
	this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
	this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
	this.LC019_IN_FIELD_VALUE = LC019_IN_FIELD_VALUE;
	this.LC019_IN_FIELD_SHOW = LC019_IN_FIELD_SHOW;
	this.CSP_SHOW = CSP_SHOW;
	this.COD_H_NODE_STR = COD_H_NODE_STR;
	this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
	this.PRIORITY_ID = PRIORITY_ID;
	this.PRIORITY_DESC = PRIORITY_DESC;
	this.USER_CODE = USER_CODE;
	this.HI_STATE_SHOW = HI_STATE_SHOW;
	this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
}
   
public long getLC003_ID() {
 	return LC003_ID;
 }  

    
public void setLC003_ID(long LC003_ID) {
    this.LC003_ID = LC003_ID;
  }
  
public String getLC003_LEC_NUMBER() {
 	return Utiles.esNulo(LC003_LEC_NUMBER);
 }  

    
public void setLC003_LEC_NUMBER(String LC003_LEC_NUMBER) {
    this.LC003_LEC_NUMBER = LC003_LEC_NUMBER;
  }
  
public long getLC003_HI_STATE_ID() {
 	return LC003_HI_STATE_ID;
 }  

    
public void setLC003_HI_STATE_ID(long LC003_HI_STATE_ID) {
    this.LC003_HI_STATE_ID = LC003_HI_STATE_ID;
  }
  
public Timestamp getLC003_CREATION_DATE() {
 	return LC003_CREATION_DATE;
 }  

    
public void setLC003_CREATION_DATE(Timestamp LC003_CREATION_DATE) {
    this.LC003_CREATION_DATE = LC003_CREATION_DATE;
  }
  
public long getLC003_FLOW_STATE_ID() {
 	return LC003_FLOW_STATE_ID;
 }  

    
public void setLC003_FLOW_STATE_ID(long LC003_FLOW_STATE_ID) {
    this.LC003_FLOW_STATE_ID = LC003_FLOW_STATE_ID;
  }
  
public Timestamp getLC003_START_DATE() {
 	return LC003_START_DATE;
 }  

    
public void setLC003_START_DATE(Timestamp LC003_START_DATE) {
    this.LC003_START_DATE = LC003_START_DATE;
  }
  
public Timestamp getLC003_END_DATE() {
 	return LC003_END_DATE;
 }  

    
public void setLC003_END_DATE(Timestamp LC003_END_DATE) {
    this.LC003_END_DATE = LC003_END_DATE;
  }
  
public long getLC003_IS_DELETED() {
 	return LC003_IS_DELETED;
 }  

    
public void setLC003_IS_DELETED(long LC003_IS_DELETED) {
    this.LC003_IS_DELETED = LC003_IS_DELETED;
  }
  
public long getLC003_AD_H_NODE_ID() {
 	return LC003_AD_H_NODE_ID;
 }  

    
public void setLC003_AD_H_NODE_ID(long LC003_AD_H_NODE_ID) {
    this.LC003_AD_H_NODE_ID = LC003_AD_H_NODE_ID;
  }
  
public long getLC002_ID() {
 	return LC002_ID;
 }  

    
public void setLC002_ID(long LC002_ID) {
    this.LC002_ID = LC002_ID;
  }
  
public String getLC002_OFICIO_XML_ID() {
 	return Utiles.esNulo(LC002_OFICIO_XML_ID);
 }  

    
public void setLC002_OFICIO_XML_ID(String LC002_OFICIO_XML_ID) {
    this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
  }
  
public String getLC002_PROC_NUMBER() {
 	return Utiles.esNulo(LC002_PROC_NUMBER);
 }  

    
public void setLC002_PROC_NUMBER(String LC002_PROC_NUMBER) {
    this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
  }
  
public String getLC019_IN_FIELD_VALUE() {
 	return Utiles.esNulo(LC019_IN_FIELD_VALUE);
 }  

    
public void setLC019_IN_FIELD_VALUE(String LC019_IN_FIELD_VALUE) {
    this.LC019_IN_FIELD_VALUE = LC019_IN_FIELD_VALUE;
  }
  
public String getLC019_IN_FIELD_SHOW() {
 	return Utiles.esNulo(LC019_IN_FIELD_SHOW);
 }  

    
public void setLC019_IN_FIELD_SHOW(String LC019_IN_FIELD_SHOW) {
    this.LC019_IN_FIELD_SHOW = LC019_IN_FIELD_SHOW;
  }
  
public String getCSP_SHOW() {
 	return Utiles.esNulo(CSP_SHOW);
 }  

    
public void setCSP_SHOW(String CSP_SHOW) {
    this.CSP_SHOW = CSP_SHOW;
  }
  
public String getCOD_H_NODE_STR() {
 	return Utiles.esNulo(COD_H_NODE_STR);
 }  

    
public void setCOD_H_NODE_STR(String COD_H_NODE_STR) {
    this.COD_H_NODE_STR = COD_H_NODE_STR;
  }
  
public String getIN_FIELD_TYPE_VALUE() {
 	return Utiles.esNulo(IN_FIELD_TYPE_VALUE);
 }  

    
public void setIN_FIELD_TYPE_VALUE(String IN_FIELD_TYPE_VALUE) {
    this.IN_FIELD_TYPE_VALUE = IN_FIELD_TYPE_VALUE;
  }
  
public long getPRIORITY_ID() {
 	return PRIORITY_ID;
 }  

    
public void setPRIORITY_ID(long PRIORITY_ID) {
    this.PRIORITY_ID = PRIORITY_ID;
  }
  
public String getPRIORITY_DESC() {
 	return Utiles.esNulo(PRIORITY_DESC);
 }  

    
public void setPRIORITY_DESC(String PRIORITY_DESC) {
    this.PRIORITY_DESC = PRIORITY_DESC;
  }
  
public String getUSER_CODE() {
 	return Utiles.esNulo(USER_CODE);
 }  

    
public void setUSER_CODE(String USER_CODE) {
    this.USER_CODE = USER_CODE;
  }
  
public String getHI_STATE_SHOW() {
 	return Utiles.esNulo(HI_STATE_SHOW);
 }  

    
public void setHI_STATE_SHOW(String HI_STATE_SHOW) {
    this.HI_STATE_SHOW = HI_STATE_SHOW;
  }
  
public String getFLOW_STATE_SHOW() {
 	return Utiles.esNulo(FLOW_STATE_SHOW);
 }  

    
public void setFLOW_STATE_SHOW(String FLOW_STATE_SHOW) {
    this.FLOW_STATE_SHOW = FLOW_STATE_SHOW;
  }
  



public void load(ResultSet r) throws RdhiDAOException{
		try {
					LC003_ID=r.getLong("LC003_ID");
			LC003_LEC_NUMBER=r.getString("LC003_LEC_NUMBER");
			LC003_HI_STATE_ID=r.getLong("LC003_HI_STATE_ID");
			LC003_CREATION_DATE=r.getTimestamp("LC003_CREATION_DATE");
			LC003_FLOW_STATE_ID=r.getLong("LC003_FLOW_STATE_ID");
			LC003_START_DATE=r.getTimestamp("LC003_START_DATE");
			LC003_END_DATE=r.getTimestamp("LC003_END_DATE");
			LC003_IS_DELETED=r.getLong("LC003_IS_DELETED");
			LC003_AD_H_NODE_ID=r.getLong("LC003_AD_H_NODE_ID");
			LC002_ID=r.getLong("LC002_ID");
			LC002_OFICIO_XML_ID=r.getString("LC002_OFICIO_XML_ID");
			LC002_PROC_NUMBER=r.getString("LC002_PROC_NUMBER");
			LC019_IN_FIELD_VALUE=r.getString("LC019_IN_FIELD_VALUE");
			LC019_IN_FIELD_SHOW=r.getString("LC019_IN_FIELD_SHOW");
			CSP_SHOW=r.getString("CSP_SHOW");
			COD_H_NODE_STR=r.getString("COD_H_NODE_STR");
			IN_FIELD_TYPE_VALUE=r.getString("IN_FIELD_TYPE_VALUE");
			PRIORITY_ID=r.getLong("PRIORITY_ID");
			PRIORITY_DESC=r.getString("PRIORITY_DESC");
			USER_CODE=r.getString("USER_CODE");
			HI_STATE_SHOW=r.getString("HI_STATE_SHOW");
			FLOW_STATE_SHOW=r.getString("FLOW_STATE_SHOW");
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
insert = "Insert into "+TABLA+" ( LC003_ID, LC003_LEC_NUMBER, LC003_HI_STATE_ID, LC003_CREATION_DATE, LC003_FLOW_STATE_ID, LC003_START_DATE, LC003_END_DATE, LC003_IS_DELETED, LC003_AD_H_NODE_ID, LC002_ID, LC002_OFICIO_XML_ID, LC002_PROC_NUMBER, LC019_IN_FIELD_VALUE, LC019_IN_FIELD_SHOW, CSP_SHOW, COD_H_NODE_STR, IN_FIELD_TYPE_VALUE, PRIORITY_ID, PRIORITY_DESC, USER_CODE, HI_STATE_SHOW, FLOW_STATE_SHOW ) Values ( '"+this.getLC003_ID()+"', '"+escapeString(this.getLC003_LEC_NUMBER())+"', '"+this.getLC003_HI_STATE_ID()+"', '"+this.getLC003_CREATION_DATE()+"', '"+this.getLC003_FLOW_STATE_ID()+"', '"+this.getLC003_START_DATE()+"', '"+this.getLC003_END_DATE()+"', '"+this.getLC003_IS_DELETED()+"', '"+this.getLC003_AD_H_NODE_ID()+"', '"+this.getLC002_ID()+"', '"+escapeString(this.getLC002_OFICIO_XML_ID())+"', '"+escapeString(this.getLC002_PROC_NUMBER())+"', '"+escapeString(this.getLC019_IN_FIELD_VALUE())+"', '"+escapeString(this.getLC019_IN_FIELD_SHOW())+"', '"+escapeString(this.getCSP_SHOW())+"', '"+escapeString(this.getCOD_H_NODE_STR())+"', '"+escapeString(this.getIN_FIELD_TYPE_VALUE())+"', '"+this.getPRIORITY_ID()+"', '"+escapeString(this.getPRIORITY_DESC())+"', '"+escapeString(this.getUSER_CODE())+"', '"+escapeString(this.getHI_STATE_SHOW())+"', '"+escapeString(this.getFLOW_STATE_SHOW())+"' )";	return insert;
}



/**
* Método que devuelve la query necesaria para la eliminación de un objeto de
* esta clase.
* @return Consulta sql por la que borrará el objeto en base de datos.
*/
public String getDelete() {
delete = "Delete from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC003_ID='"+this.getLC003_ID()+"'";	
	return delete;
}


/**
* Método que devuelve la query necesaria para la selección de un objeto de
* esta clase.
* @return Consulta sql por la que se seleccionará el objeto en base de datos.
*/
public String getSelect() {
select = "Select "+ALIAS+".* from "+TABLA+" "+ALIAS+" where "+ALIAS+".LC003_ID='"+this.getLC003_ID()+"'";	
	return select;
}


/**
* Método que devuelve la query necesaria para la actualización de un objeto de
* esta clase.
* @return Consulta sql por la que actualizará el objeto en base de datos.
*/
public String getUpdate() {

	update = "Update "+TABLA+" "+ALIAS+" set "+ 
	
	   ALIAS+".LC003_ID='"+this.getLC003_ID()+"',"+
	      
	   ALIAS+".LC003_LEC_NUMBER='"+escapeString(this.getLC003_LEC_NUMBER())+"', "+
	    
	   ALIAS+".LC003_HI_STATE_ID='"+this.getLC003_HI_STATE_ID()+"',"+
	      
	   ALIAS+".LC003_CREATION_DATE='"+this.getLC003_CREATION_DATE()+"',"+
	      
	   ALIAS+".LC003_FLOW_STATE_ID='"+this.getLC003_FLOW_STATE_ID()+"',"+
	      
	   ALIAS+".LC003_START_DATE='"+this.getLC003_START_DATE()+"',"+
	      
	   ALIAS+".LC003_END_DATE='"+this.getLC003_END_DATE()+"',"+
	      
	   ALIAS+".LC003_IS_DELETED='"+this.getLC003_IS_DELETED()+"',"+
	      
	   ALIAS+".LC003_AD_H_NODE_ID='"+this.getLC003_AD_H_NODE_ID()+"',"+
	      
	   ALIAS+".LC002_ID='"+this.getLC002_ID()+"',"+
	      
	   ALIAS+".LC002_OFICIO_XML_ID='"+escapeString(this.getLC002_OFICIO_XML_ID())+"', "+
	    
	   ALIAS+".LC002_PROC_NUMBER='"+escapeString(this.getLC002_PROC_NUMBER())+"', "+
	    
	   ALIAS+".LC019_IN_FIELD_VALUE='"+escapeString(this.getLC019_IN_FIELD_VALUE())+"', "+
	    
	   ALIAS+".LC019_IN_FIELD_SHOW='"+escapeString(this.getLC019_IN_FIELD_SHOW())+"', "+
	    
	   ALIAS+".CSP_SHOW='"+escapeString(this.getCSP_SHOW())+"', "+
	    
	   ALIAS+".COD_H_NODE_STR='"+escapeString(this.getCOD_H_NODE_STR())+"', "+
	    
	   ALIAS+".IN_FIELD_TYPE_VALUE='"+escapeString(this.getIN_FIELD_TYPE_VALUE())+"', "+
	    
	   ALIAS+".PRIORITY_ID='"+this.getPRIORITY_ID()+"',"+
	      
	   ALIAS+".PRIORITY_DESC='"+escapeString(this.getPRIORITY_DESC())+"', "+
	    
	   ALIAS+".USER_CODE='"+escapeString(this.getUSER_CODE())+"', "+
	    
	   ALIAS+".HI_STATE_SHOW='"+escapeString(this.getHI_STATE_SHOW())+"', "+
	    
	   ALIAS+".FLOW_STATE_SHOW='"+escapeString(this.getFLOW_STATE_SHOW())+"' "+
	    
	" where "+ALIAS+".LC003_ID='"+this.getLC003_ID()+"' ";
	return update;
}


public String getFiltro(String filtro){
	return " where "+ALIAS+".LC003_ID like '%"+filtro+"%' or"+ALIAS+".LC003_LEC_NUMBER like '%"+filtro+"%' or"+ALIAS+".LC003_HI_STATE_ID like '%"+filtro+"%' or"+ALIAS+".LC003_CREATION_DATE like '%"+filtro+"%' or"+ALIAS+".LC003_FLOW_STATE_ID like '%"+filtro+"%' or"+ALIAS+".LC003_START_DATE like '%"+filtro+"%' or"+ALIAS+".LC003_END_DATE like '%"+filtro+"%' or"+ALIAS+".LC003_IS_DELETED like '%"+filtro+"%' or"+ALIAS+".LC003_AD_H_NODE_ID like '%"+filtro+"%' or"+ALIAS+".LC002_ID like '%"+filtro+"%' or"+ALIAS+".LC002_OFICIO_XML_ID like '%"+filtro+"%' or"+ALIAS+".LC002_PROC_NUMBER like '%"+filtro+"%' or"+ALIAS+".LC019_IN_FIELD_VALUE like '%"+filtro+"%' or"+ALIAS+".LC019_IN_FIELD_SHOW like '%"+filtro+"%' or"+ALIAS+".CSP_SHOW like '%"+filtro+"%' or"+ALIAS+".COD_H_NODE_STR like '%"+filtro+"%' or"+ALIAS+".IN_FIELD_TYPE_VALUE like '%"+filtro+"%' or"+ALIAS+".PRIORITY_ID like '%"+filtro+"%' or"+ALIAS+".PRIORITY_DESC like '%"+filtro+"%' or"+ALIAS+".USER_CODE like '%"+filtro+"%' or"+ALIAS+".HI_STATE_SHOW like '%"+filtro+"%' or"+ALIAS+".FLOW_STATE_SHOW like '%"+filtro+"%' ";  } 


public V001LecrimRequestsBean toBean() throws RdhiDAOException{
		try{
			V001LecrimRequestsBean obj = new V001LecrimRequestsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		}catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "+this.getClass().getName());
		}
	}

}


