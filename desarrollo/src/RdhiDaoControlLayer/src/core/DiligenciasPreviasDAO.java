// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.DiligenciasPreviasBean;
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

public class DiligenciasPreviasDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "DILIGENCIAS_PREVIAS";
	public static final String ALIAS = "diligencias_previas";

	public static final String PRIMARY_KEY_COLUMN_NAME = "DILIG_PREV_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long DILIG_PREV_ID;
	private String DILIG_PREV_NAME;
	private String COD_GRUPO;
	private long YEAR;
	private long AD_H_NODE_ID;

	public DiligenciasPreviasDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public DiligenciasPreviasDAO(String dbConnection) {
		super(dbConnection);
	}

	public DiligenciasPreviasDAO(String dbConnection, long DILIG_PREV_ID, String DILIG_PREV_NAME) {
		super(dbConnection);
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
	}

	public DiligenciasPreviasDAO(String dbConnection, long DILIG_PREV_ID, String DILIG_PREV_NAME, String COD_GRUPO,
			long YEAR, long AD_H_NODE_ID) {
		super(dbConnection);
		this.DILIG_PREV_ID = DILIG_PREV_ID;
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
		this.COD_GRUPO = COD_GRUPO;
		this.YEAR = YEAR;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public long getDILIG_PREV_ID() {
		return DILIG_PREV_ID;
	}

	public void setDILIG_PREV_ID(long DILIG_PREV_ID) {
		this.DILIG_PREV_ID = DILIG_PREV_ID;
	}

	public String getDILIG_PREV_NAME() {
		return Utiles.esNulo(DILIG_PREV_NAME);
	}

	public void setDILIG_PREV_NAME(String DILIG_PREV_NAME) {
		this.DILIG_PREV_NAME = DILIG_PREV_NAME;
	}

	public String getCOD_GRUPO() {
		return Utiles.esNulo(COD_GRUPO);
	}

	public void setCOD_GRUPO(String COD_GRUPO) {
		this.COD_GRUPO = COD_GRUPO;
	}

	public long getYEAR() {
		return YEAR;
	}

	public void setYEAR(long YEAR) {
		this.YEAR = YEAR;
	}

	public long getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(long AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			DILIG_PREV_ID = r.getLong("DILIG_PREV_ID");
			DILIG_PREV_NAME = r.getString("DILIG_PREV_NAME");
			COD_GRUPO = r.getString("COD_GRUPO");
			YEAR = r.getLong("YEAR");
			AD_H_NODE_ID = r.getLong("AD_H_NODE_ID");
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
			if (jsonData.has("DILIG_PREV_ID")) {
				DILIG_PREV_ID = jsonData.getLong("DILIG_PREV_ID");
			}

			if (jsonData.has("DILIG_PREV_NAME")) {
				DILIG_PREV_NAME = jsonData.getString("DILIG_PREV_NAME");
			}

			if (jsonData.has("COD_GRUPO")) {
				COD_GRUPO = jsonData.getString("COD_GRUPO");
			}

			if (jsonData.has("YEAR")) {
				YEAR = jsonData.getLong("YEAR");
			}

			if (jsonData.has("AD_H_NODE_ID")) {
				AD_H_NODE_ID = jsonData.getLong("AD_H_NODE_ID");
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

		String[] var = { "DILIG_PREV_ID" };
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
				+ " ( DILIG_PREV_NAME, COD_GRUPO, YEAR, AD_H_NODE_ID ) Values ( :DILIG_PREV_NAME, :COD_GRUPO, :YEAR, :AD_H_NODE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( DILIG_PREV_ID, DILIG_PREV_NAME, COD_GRUPO, YEAR, AD_H_NODE_ID ) Values ( :DILIG_PREV_ID, :DILIG_PREV_NAME, :COD_GRUPO, :YEAR, :AD_H_NODE_ID )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where DILIG_PREV_ID=:DILIG_PREV_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".DILIG_PREV_ID=:DILIG_PREV_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".DILIG_PREV_ID=:DILIG_PREV_ID," + ALIAS
				+ ".DILIG_PREV_NAME= :DILIG_PREV_NAME ," + ALIAS + ".COD_GRUPO= :COD_GRUPO ," + ALIAS + ".YEAR= :YEAR ,"
				+ ALIAS + ".AD_H_NODE_ID= :AD_H_NODE_ID " + " where " + ALIAS + ".DILIG_PREV_ID=:DILIG_PREV_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return DiligenciasPreviasBean
	 */
	public DiligenciasPreviasBean toBean() throws RdhiDAOException {
		try {
			DiligenciasPreviasBean obj = new DiligenciasPreviasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
