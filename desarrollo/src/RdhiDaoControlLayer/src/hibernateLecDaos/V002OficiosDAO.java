// Generated 18-nov-2019 17:11:48 by Hibernate Tools 4.0.1.Final
package hibernateLecDaos;

import java.util.Date;

import org.apache.commons.beanutils.BeanUtils;

import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import hibernateLecBeans.V002OficiosBean;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class V002OficiosDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "V002_OFICIOS";
	public static final String ALIAS = "v002_oficios";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC002_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC002_ID;
	private long LC002_AD_H_NODE_ID;
	private String COD_H_NODE_STR;
	private long LC034_ID;
	private String LC034_REQUEST_TYPE_NAME;
	private long LC033_ID;
	private String LC033_STATE_NAME;
	private String LC002_PROC_NUMBER;
	private Date LC002_DOCUMENT_DATE;
	private String CSP_SHOW;
	private String LC002_OFICIO_XML_ID;
	private String COURT_SHOW;
	private Date LC002_CREATION_DATE;
	private String PROCEDURE_TYPE_SHOW;
	private long LC002_IS_DELETED;

	public V002OficiosDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public V002OficiosDAO(String dbConnection) {
		super(dbConnection);
	}

	public V002OficiosDAO(String dbConnection, long LC002_ID, String COD_H_NODE_STR, long LC034_ID, long LC033_ID) {
		super(dbConnection);
		this.LC002_ID = LC002_ID;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
		this.LC034_ID = LC034_ID;
		this.LC033_ID = LC033_ID;
	}

	public V002OficiosDAO(String dbConnection, long LC002_ID, long LC002_AD_H_NODE_ID, String COD_H_NODE_STR,
			long LC034_ID, String LC034_REQUEST_TYPE_NAME, long LC033_ID, String LC033_STATE_NAME,
			String LC002_PROC_NUMBER, Date LC002_DOCUMENT_DATE, String CSP_SHOW, String LC002_OFICIO_XML_ID,
			String COURT_SHOW, Date LC002_CREATION_DATE, String PROCEDURE_TYPE_SHOW, long LC002_IS_DELETED) {
		super(dbConnection);
		this.LC002_ID = LC002_ID;
		this.LC002_AD_H_NODE_ID = LC002_AD_H_NODE_ID;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
		this.LC034_ID = LC034_ID;
		this.LC034_REQUEST_TYPE_NAME = LC034_REQUEST_TYPE_NAME;
		this.LC033_ID = LC033_ID;
		this.LC033_STATE_NAME = LC033_STATE_NAME;
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
		this.LC002_DOCUMENT_DATE = LC002_DOCUMENT_DATE;
		this.CSP_SHOW = CSP_SHOW;
		this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
		this.COURT_SHOW = COURT_SHOW;
		this.LC002_CREATION_DATE = LC002_CREATION_DATE;
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
		this.LC002_IS_DELETED = LC002_IS_DELETED;
	}

	public long getLC002_ID() {
		return LC002_ID;
	}

	public void setLC002_ID(long LC002_ID) {
		this.LC002_ID = LC002_ID;
	}

	public long getLC002_AD_H_NODE_ID() {
		return LC002_AD_H_NODE_ID;
	}

	public void setLC002_AD_H_NODE_ID(long LC002_AD_H_NODE_ID) {
		this.LC002_AD_H_NODE_ID = LC002_AD_H_NODE_ID;
	}

	public String getCOD_H_NODE_STR() {
		return Utiles.esNulo(COD_H_NODE_STR);
	}

	public void setCOD_H_NODE_STR(String COD_H_NODE_STR) {
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public long getLC034_ID() {
		return LC034_ID;
	}

	public void setLC034_ID(long LC034_ID) {
		this.LC034_ID = LC034_ID;
	}

	public String getLC034_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(LC034_REQUEST_TYPE_NAME);
	}

	public void setLC034_REQUEST_TYPE_NAME(String LC034_REQUEST_TYPE_NAME) {
		this.LC034_REQUEST_TYPE_NAME = LC034_REQUEST_TYPE_NAME;
	}

	public long getLC033_ID() {
		return LC033_ID;
	}

	public void setLC033_ID(long LC033_ID) {
		this.LC033_ID = LC033_ID;
	}

	public String getLC033_STATE_NAME() {
		return Utiles.esNulo(LC033_STATE_NAME);
	}

	public void setLC033_STATE_NAME(String LC033_STATE_NAME) {
		this.LC033_STATE_NAME = LC033_STATE_NAME;
	}

	public String getLC002_PROC_NUMBER() {
		return Utiles.esNulo(LC002_PROC_NUMBER);
	}

	public void setLC002_PROC_NUMBER(String LC002_PROC_NUMBER) {
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
	}

	public Date getLC002_DOCUMENT_DATE() {
		return LC002_DOCUMENT_DATE;
	}

	public void setLC002_DOCUMENT_DATE(Date LC002_DOCUMENT_DATE) {
		this.LC002_DOCUMENT_DATE = LC002_DOCUMENT_DATE;
	}

	public String getCSP_SHOW() {
		return Utiles.esNulo(CSP_SHOW);
	}

	public void setCSP_SHOW(String CSP_SHOW) {
		this.CSP_SHOW = CSP_SHOW;
	}

	public String getLC002_OFICIO_XML_ID() {
		return Utiles.esNulo(LC002_OFICIO_XML_ID);
	}

	public void setLC002_OFICIO_XML_ID(String LC002_OFICIO_XML_ID) {
		this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
	}

	public String getCOURT_SHOW() {
		return Utiles.esNulo(COURT_SHOW);
	}

	public void setCOURT_SHOW(String COURT_SHOW) {
		this.COURT_SHOW = COURT_SHOW;
	}

	public Date getLC002_CREATION_DATE() {
		return LC002_CREATION_DATE;
	}

	public void setLC002_CREATION_DATE(Date LC002_CREATION_DATE) {
		this.LC002_CREATION_DATE = LC002_CREATION_DATE;
	}

	public String getPROCEDURE_TYPE_SHOW() {
		return Utiles.esNulo(PROCEDURE_TYPE_SHOW);
	}

	public void setPROCEDURE_TYPE_SHOW(String PROCEDURE_TYPE_SHOW) {
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
	}

	public long getLC002_IS_DELETED() {
		return LC002_IS_DELETED;
	}

	public void setLC002_IS_DELETED(long LC002_IS_DELETED) {
		this.LC002_IS_DELETED = LC002_IS_DELETED;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC002_ID = r.getLong("LC002_ID");
			LC002_AD_H_NODE_ID = r.getLong("LC002_AD_H_NODE_ID");
			COD_H_NODE_STR = r.getString("COD_H_NODE_STR");
			LC034_ID = r.getLong("LC034_ID");
			LC034_REQUEST_TYPE_NAME = r.getString("LC034_REQUEST_TYPE_NAME");
			LC033_ID = r.getLong("LC033_ID");
			LC033_STATE_NAME = r.getString("LC033_STATE_NAME");
			LC002_PROC_NUMBER = r.getString("LC002_PROC_NUMBER");
			LC002_DOCUMENT_DATE = r.getDate("LC002_DOCUMENT_DATE");
			CSP_SHOW = r.getString("CSP_SHOW");
			LC002_OFICIO_XML_ID = r.getString("LC002_OFICIO_XML_ID");
			COURT_SHOW = r.getString("COURT_SHOW");
			LC002_CREATION_DATE = r.getDate("LC002_CREATION_DATE");
			PROCEDURE_TYPE_SHOW = r.getString("PROCEDURE_TYPE_SHOW");
			LC002_IS_DELETED = r.getLong("LC002_IS_DELETED");
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de " + this.getClass().getName());
		}
	}

	/**  
	* Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
	*/
	public void loadJson(JSONObject jsonData) throws RdhiDAOException {
		try {
			if (jsonData.has("LC002_ID")) {
				LC002_ID = jsonData.getLong("LC002_ID");
			}

			if (jsonData.has("LC002_AD_H_NODE_ID")) {
				LC002_AD_H_NODE_ID = jsonData.getLong("LC002_AD_H_NODE_ID");
			}

			if (jsonData.has("COD_H_NODE_STR")) {
				COD_H_NODE_STR = jsonData.getString("COD_H_NODE_STR");
			}

			if (jsonData.has("LC034_ID")) {
				LC034_ID = jsonData.getLong("LC034_ID");
			}

			if (jsonData.has("LC034_REQUEST_TYPE_NAME")) {
				LC034_REQUEST_TYPE_NAME = jsonData.getString("LC034_REQUEST_TYPE_NAME");
			}

			if (jsonData.has("LC033_ID")) {
				LC033_ID = jsonData.getLong("LC033_ID");
			}

			if (jsonData.has("LC033_STATE_NAME")) {
				LC033_STATE_NAME = jsonData.getString("LC033_STATE_NAME");
			}

			if (jsonData.has("LC002_PROC_NUMBER")) {
				LC002_PROC_NUMBER = jsonData.getString("LC002_PROC_NUMBER");
			}

			if (jsonData.has("LC002_DOCUMENT_DATE")) {
				LC002_DOCUMENT_DATE = Utiles.parseJSONStringToDate(jsonData.getString("LC002_DOCUMENT_DATE"));
			}

			if (jsonData.has("CSP_SHOW")) {
				CSP_SHOW = jsonData.getString("CSP_SHOW");
			}

			if (jsonData.has("LC002_OFICIO_XML_ID")) {
				LC002_OFICIO_XML_ID = jsonData.getString("LC002_OFICIO_XML_ID");
			}

			if (jsonData.has("COURT_SHOW")) {
				COURT_SHOW = jsonData.getString("COURT_SHOW");
			}

			if (jsonData.has("LC002_CREATION_DATE")) {
				LC002_CREATION_DATE = Utiles.parseJSONStringToDate(jsonData.getString("LC002_CREATION_DATE"));
			}

			if (jsonData.has("PROCEDURE_TYPE_SHOW")) {
				PROCEDURE_TYPE_SHOW = jsonData.getString("PROCEDURE_TYPE_SHOW");
			}

			if (jsonData.has("LC002_IS_DELETED")) {
				LC002_IS_DELETED = jsonData.getLong("LC002_IS_DELETED");
			}

		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de " + this.getClass().getName());
		}
	}

	/**
	* 
	* @return 
	*/
	public String[] getPkColumnNames() {

		String[] var = { "LC002_ID" };
		return var;
	}

	/**
	* Funcion quedevolverá la estructura necesaria para poder realizar las querys a través de spring
	* No deberíamos utilizarla manualmente nunca
	* 
	* @return 
	*/
	protected SqlParameterSource getSqlParameterSource() {
		SqlParameterSource namedParameters = new BeanPropertySqlParameterSource(this);
		return namedParameters;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase sin utilizar los ids. Esta query esta pensada para las tablas que tienen
	* una clave secuencial autogenerada. no enviamos el id y es la bd la que la genera
	* 
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsert() {
		insert = "Insert into " + TABLA
				+ " ( LC002_AD_H_NODE_ID, COD_H_NODE_STR, LC034_ID, LC034_REQUEST_TYPE_NAME, LC033_ID, LC033_STATE_NAME, LC002_PROC_NUMBER, LC002_DOCUMENT_DATE, CSP_SHOW, LC002_OFICIO_XML_ID, COURT_SHOW, LC002_CREATION_DATE, PROCEDURE_TYPE_SHOW, LC002_IS_DELETED ) Values ( :LC002_AD_H_NODE_ID, :COD_H_NODE_STR, :LC034_ID, :LC034_REQUEST_TYPE_NAME, :LC033_ID, :LC033_STATE_NAME, :LC002_PROC_NUMBER, :LC002_DOCUMENT_DATE, :CSP_SHOW, :LC002_OFICIO_XML_ID, :COURT_SHOW, :LC002_CREATION_DATE, :PROCEDURE_TYPE_SHOW, :LC002_IS_DELETED )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC002_ID, LC002_AD_H_NODE_ID, COD_H_NODE_STR, LC034_ID, LC034_REQUEST_TYPE_NAME, LC033_ID, LC033_STATE_NAME, LC002_PROC_NUMBER, LC002_DOCUMENT_DATE, CSP_SHOW, LC002_OFICIO_XML_ID, COURT_SHOW, LC002_CREATION_DATE, PROCEDURE_TYPE_SHOW, LC002_IS_DELETED ) Values ( :LC002_ID, :LC002_AD_H_NODE_ID, :COD_H_NODE_STR, :LC034_ID, :LC034_REQUEST_TYPE_NAME, :LC033_ID, :LC033_STATE_NAME, :LC002_PROC_NUMBER, :LC002_DOCUMENT_DATE, :CSP_SHOW, :LC002_OFICIO_XML_ID, :COURT_SHOW, :LC002_CREATION_DATE, :PROCEDURE_TYPE_SHOW, :LC002_IS_DELETED )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC002_ID=:LC002_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC002_ID=:LC002_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {
		return null;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return V002OficiosBean
	 */
	public V002OficiosBean toBean() throws RdhiDAOException {
		try {
			V002OficiosBean obj = new V002OficiosBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
