// Generated 12-nov-2019 16:41:11 by Hibernate Tools 4.0.1.Final
package hibernateLecDaos;

import java.util.Date;

import core.Lc002OficiosBean;
import org.apache.commons.beanutils.BeanUtils;

import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class Lc002OficiosDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC002_OFICIOS";
	public static final String ALIAS = "lc002_oficios";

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
	private String LC002_OFICIO_XML_ID;
	private Date LC002_CREATION_DATE;
	private Date LC002_DOCUMENT_DATE;
	private long LC002_CSP_ID;
	private long LC002_LC001_ID;
	private long LC002_COURT_ID;
	private String LC002_PROC_NUMBER;
	private long LC002_PROC_TYPE_PK_ID;
	private long LC002_EDITING_USER;
	private long LC002_IS_DELETED;
	private Date LC002_PARTITION_DATE;
	private long LC002_AD_H_NODE_ID;
	private long LC002_LEA_ID;
	private long LC002_LC033_ID;
	private long LC002_LC034_ID;

	public Lc002OficiosDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Lc002OficiosDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc002OficiosDAO(String dbConnection, long LC002_ID, long LC002_CSP_ID, long LC002_LC001_ID,
			long LC002_COURT_ID, long LC002_PROC_TYPE_PK_ID, Date LC002_PARTITION_DATE, long LC002_LC033_ID,
			long LC002_LC034_ID) {
		super(dbConnection);
		this.LC002_ID = LC002_ID;
		this.LC002_CSP_ID = LC002_CSP_ID;
		this.LC002_LC001_ID = LC002_LC001_ID;
		this.LC002_COURT_ID = LC002_COURT_ID;
		this.LC002_PROC_TYPE_PK_ID = LC002_PROC_TYPE_PK_ID;
		this.LC002_PARTITION_DATE = LC002_PARTITION_DATE;
		this.LC002_LC033_ID = LC002_LC033_ID;
		this.LC002_LC034_ID = LC002_LC034_ID;
	}

	public Lc002OficiosDAO(String dbConnection, long LC002_ID, String LC002_OFICIO_XML_ID, Date LC002_CREATION_DATE,
			Date LC002_DOCUMENT_DATE, long LC002_CSP_ID, long LC002_LC001_ID, long LC002_COURT_ID,
			String LC002_PROC_NUMBER, long LC002_PROC_TYPE_PK_ID, long LC002_EDITING_USER, long LC002_IS_DELETED,
			Date LC002_PARTITION_DATE, long LC002_AD_H_NODE_ID, long LC002_LEA_ID, long LC002_LC033_ID,
			long LC002_LC034_ID) {
		super(dbConnection);
		this.LC002_ID = LC002_ID;
		this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
		this.LC002_CREATION_DATE = LC002_CREATION_DATE;
		this.LC002_DOCUMENT_DATE = LC002_DOCUMENT_DATE;
		this.LC002_CSP_ID = LC002_CSP_ID;
		this.LC002_LC001_ID = LC002_LC001_ID;
		this.LC002_COURT_ID = LC002_COURT_ID;
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
		this.LC002_PROC_TYPE_PK_ID = LC002_PROC_TYPE_PK_ID;
		this.LC002_EDITING_USER = LC002_EDITING_USER;
		this.LC002_IS_DELETED = LC002_IS_DELETED;
		this.LC002_PARTITION_DATE = LC002_PARTITION_DATE;
		this.LC002_AD_H_NODE_ID = LC002_AD_H_NODE_ID;
		this.LC002_LEA_ID = LC002_LEA_ID;
		this.LC002_LC033_ID = LC002_LC033_ID;
		this.LC002_LC034_ID = LC002_LC034_ID;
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

	public Date getLC002_CREATION_DATE() {
		return LC002_CREATION_DATE;
	}

	public void setLC002_CREATION_DATE(Date LC002_CREATION_DATE) {
		this.LC002_CREATION_DATE = LC002_CREATION_DATE;
	}

	public Date getLC002_DOCUMENT_DATE() {
		return LC002_DOCUMENT_DATE;
	}

	public void setLC002_DOCUMENT_DATE(Date LC002_DOCUMENT_DATE) {
		this.LC002_DOCUMENT_DATE = LC002_DOCUMENT_DATE;
	}

	public long getLC002_CSP_ID() {
		return LC002_CSP_ID;
	}

	public void setLC002_CSP_ID(long LC002_CSP_ID) {
		this.LC002_CSP_ID = LC002_CSP_ID;
	}

	public long getLC002_LC001_ID() {
		return LC002_LC001_ID;
	}

	public void setLC002_LC001_ID(long LC002_LC001_ID) {
		this.LC002_LC001_ID = LC002_LC001_ID;
	}

	public long getLC002_COURT_ID() {
		return LC002_COURT_ID;
	}

	public void setLC002_COURT_ID(long LC002_COURT_ID) {
		this.LC002_COURT_ID = LC002_COURT_ID;
	}

	public String getLC002_PROC_NUMBER() {
		return Utiles.esNulo(LC002_PROC_NUMBER);
	}

	public void setLC002_PROC_NUMBER(String LC002_PROC_NUMBER) {
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
	}

	public long getLC002_PROC_TYPE_PK_ID() {
		return LC002_PROC_TYPE_PK_ID;
	}

	public void setLC002_PROC_TYPE_PK_ID(long LC002_PROC_TYPE_PK_ID) {
		this.LC002_PROC_TYPE_PK_ID = LC002_PROC_TYPE_PK_ID;
	}

	public long getLC002_EDITING_USER() {
		return LC002_EDITING_USER;
	}

	public void setLC002_EDITING_USER(long LC002_EDITING_USER) {
		this.LC002_EDITING_USER = LC002_EDITING_USER;
	}

	public long getLC002_IS_DELETED() {
		return LC002_IS_DELETED;
	}

	public void setLC002_IS_DELETED(long LC002_IS_DELETED) {
		this.LC002_IS_DELETED = LC002_IS_DELETED;
	}

	public Date getLC002_PARTITION_DATE() {
		return LC002_PARTITION_DATE;
	}

	public void setLC002_PARTITION_DATE(Date LC002_PARTITION_DATE) {
		this.LC002_PARTITION_DATE = LC002_PARTITION_DATE;
	}

	public long getLC002_AD_H_NODE_ID() {
		return LC002_AD_H_NODE_ID;
	}

	public void setLC002_AD_H_NODE_ID(long LC002_AD_H_NODE_ID) {
		this.LC002_AD_H_NODE_ID = LC002_AD_H_NODE_ID;
	}

	public long getLC002_LEA_ID() {
		return LC002_LEA_ID;
	}

	public void setLC002_LEA_ID(long LC002_LEA_ID) {
		this.LC002_LEA_ID = LC002_LEA_ID;
	}

	public long getLC002_LC033_ID() {
		return LC002_LC033_ID;
	}

	public void setLC002_LC033_ID(long LC002_LC033_ID) {
		this.LC002_LC033_ID = LC002_LC033_ID;
	}

	public long getLC002_LC034_ID() {
		return LC002_LC034_ID;
	}

	public void setLC002_LC034_ID(long LC002_LC034_ID) {
		this.LC002_LC034_ID = LC002_LC034_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC002_ID = r.getLong("LC002_ID");
			LC002_OFICIO_XML_ID = r.getString("LC002_OFICIO_XML_ID");
			LC002_CREATION_DATE = r.getDate("LC002_CREATION_DATE");
			LC002_DOCUMENT_DATE = r.getDate("LC002_DOCUMENT_DATE");
			LC002_CSP_ID = r.getLong("LC002_CSP_ID");
			LC002_LC001_ID = r.getLong("LC002_LC001_ID");
			LC002_COURT_ID = r.getLong("LC002_COURT_ID");
			LC002_PROC_NUMBER = r.getString("LC002_PROC_NUMBER");
			LC002_PROC_TYPE_PK_ID = r.getLong("LC002_PROC_TYPE_PK_ID");
			LC002_EDITING_USER = r.getLong("LC002_EDITING_USER");
			LC002_IS_DELETED = r.getLong("LC002_IS_DELETED");
			LC002_PARTITION_DATE = r.getDate("LC002_PARTITION_DATE");
			LC002_AD_H_NODE_ID = r.getLong("LC002_AD_H_NODE_ID");
			LC002_LEA_ID = r.getLong("LC002_LEA_ID");
			LC002_LC033_ID = r.getLong("LC002_LC033_ID");
			LC002_LC034_ID = r.getLong("LC002_LC034_ID");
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

			if (jsonData.has("LC002_OFICIO_XML_ID")) {
				LC002_OFICIO_XML_ID = jsonData.getString("LC002_OFICIO_XML_ID");
			}

			if (jsonData.has("LC002_CREATION_DATE")) {
				LC002_CREATION_DATE = Utiles.parseJSONStringToDate(jsonData.getString("LC002_CREATION_DATE"));
			}

			if (jsonData.has("LC002_DOCUMENT_DATE")) {
				LC002_DOCUMENT_DATE = Utiles.parseJSONStringToDate(jsonData.getString("LC002_DOCUMENT_DATE"));
			}

			if (jsonData.has("LC002_CSP_ID")) {
				LC002_CSP_ID = jsonData.getLong("LC002_CSP_ID");
			}

			if (jsonData.has("LC002_LC001_ID")) {
				LC002_LC001_ID = jsonData.getLong("LC002_LC001_ID");
			}

			if (jsonData.has("LC002_COURT_ID")) {
				LC002_COURT_ID = jsonData.getLong("LC002_COURT_ID");
			}

			if (jsonData.has("LC002_PROC_NUMBER")) {
				LC002_PROC_NUMBER = jsonData.getString("LC002_PROC_NUMBER");
			}

			if (jsonData.has("LC002_PROC_TYPE_PK_ID")) {
				LC002_PROC_TYPE_PK_ID = jsonData.getLong("LC002_PROC_TYPE_PK_ID");
			}

			if (jsonData.has("LC002_EDITING_USER")) {
				LC002_EDITING_USER = jsonData.getLong("LC002_EDITING_USER");
			}

			if (jsonData.has("LC002_IS_DELETED")) {
				LC002_IS_DELETED = jsonData.getLong("LC002_IS_DELETED");
			}

			if (jsonData.has("LC002_PARTITION_DATE")) {
				LC002_PARTITION_DATE = Utiles.parseJSONStringToDate(jsonData.getString("LC002_PARTITION_DATE"));
			}

			if (jsonData.has("LC002_AD_H_NODE_ID")) {
				LC002_AD_H_NODE_ID = jsonData.getLong("LC002_AD_H_NODE_ID");
			}

			if (jsonData.has("LC002_LEA_ID")) {
				LC002_LEA_ID = jsonData.getLong("LC002_LEA_ID");
			}

			if (jsonData.has("LC002_LC033_ID")) {
				LC002_LC033_ID = jsonData.getLong("LC002_LC033_ID");
			}

			if (jsonData.has("LC002_LC034_ID")) {
				LC002_LC034_ID = jsonData.getLong("LC002_LC034_ID");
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
				+ " ( LC002_OFICIO_XML_ID, LC002_CREATION_DATE, LC002_DOCUMENT_DATE, LC002_CSP_ID, LC002_LC001_ID, LC002_COURT_ID, LC002_PROC_NUMBER, LC002_PROC_TYPE_PK_ID, LC002_EDITING_USER, LC002_IS_DELETED, LC002_PARTITION_DATE, LC002_AD_H_NODE_ID, LC002_LEA_ID, LC002_LC033_ID, LC002_LC034_ID ) Values ( :LC002_OFICIO_XML_ID, :LC002_CREATION_DATE, :LC002_DOCUMENT_DATE, :LC002_CSP_ID, :LC002_LC001_ID, :LC002_COURT_ID, :LC002_PROC_NUMBER, :LC002_PROC_TYPE_PK_ID, :LC002_EDITING_USER, :LC002_IS_DELETED, :LC002_PARTITION_DATE, :LC002_AD_H_NODE_ID, :LC002_LEA_ID, :LC002_LC033_ID, :LC002_LC034_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC002_ID, LC002_OFICIO_XML_ID, LC002_CREATION_DATE, LC002_DOCUMENT_DATE, LC002_CSP_ID, LC002_LC001_ID, LC002_COURT_ID, LC002_PROC_NUMBER, LC002_PROC_TYPE_PK_ID, LC002_EDITING_USER, LC002_IS_DELETED, LC002_PARTITION_DATE, LC002_AD_H_NODE_ID, LC002_LEA_ID, LC002_LC033_ID, LC002_LC034_ID ) Values ( :LC002_ID, :LC002_OFICIO_XML_ID, :LC002_CREATION_DATE, :LC002_DOCUMENT_DATE, :LC002_CSP_ID, :LC002_LC001_ID, :LC002_COURT_ID, :LC002_PROC_NUMBER, :LC002_PROC_TYPE_PK_ID, :LC002_EDITING_USER, :LC002_IS_DELETED, :LC002_PARTITION_DATE, :LC002_AD_H_NODE_ID, :LC002_LEA_ID, :LC002_LC033_ID, :LC002_LC034_ID )";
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

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC002_ID=:LC002_ID," + ALIAS
				+ ".LC002_OFICIO_XML_ID= :LC002_OFICIO_XML_ID ," + ALIAS
				+ ".LC002_CREATION_DATE= :LC002_CREATION_DATE ," + ALIAS
				+ ".LC002_DOCUMENT_DATE= :LC002_DOCUMENT_DATE ," + ALIAS + ".LC002_CSP_ID= :LC002_CSP_ID ," + ALIAS
				+ ".LC002_LC001_ID= :LC002_LC001_ID ," + ALIAS + ".LC002_COURT_ID= :LC002_COURT_ID ," + ALIAS
				+ ".LC002_PROC_NUMBER= :LC002_PROC_NUMBER ," + ALIAS
				+ ".LC002_PROC_TYPE_PK_ID= :LC002_PROC_TYPE_PK_ID ," + ALIAS
				+ ".LC002_EDITING_USER= :LC002_EDITING_USER ," + ALIAS + ".LC002_IS_DELETED= :LC002_IS_DELETED ,"
				+ ALIAS + ".LC002_PARTITION_DATE= :LC002_PARTITION_DATE ," + ALIAS
				+ ".LC002_AD_H_NODE_ID= :LC002_AD_H_NODE_ID ," + ALIAS + ".LC002_LEA_ID= :LC002_LEA_ID ," + ALIAS
				+ ".LC002_LC033_ID= :LC002_LC033_ID ," + ALIAS + ".LC002_LC034_ID= :LC002_LC034_ID " + " where " + ALIAS
				+ ".LC002_ID=:LC002_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc002OficiosBean
	 */
	public Lc002OficiosBean toBean() throws RdhiDAOException {
		try {
			Lc002OficiosBean obj = new Lc002OficiosBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
