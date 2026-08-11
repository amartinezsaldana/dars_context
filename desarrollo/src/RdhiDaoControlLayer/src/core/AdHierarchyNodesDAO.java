// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.AdHierarchyNodesBean;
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

public class AdHierarchyNodesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "AD_HIERARCHY_NODES";
	public static final String ALIAS = "ad_hierarchy_nodes";

	public static final String PRIMARY_KEY_COLUMN_NAME = "AD_H_NODE_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long AD_H_NODE_PK_ID;
	private String AD_H_NODE_STR;
	private String COD_H_NODE_STR;

	public AdHierarchyNodesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public AdHierarchyNodesDAO(String dbConnection) {
		super(dbConnection);
	}

	public AdHierarchyNodesDAO(String dbConnection, long AD_H_NODE_PK_ID, String AD_H_NODE_STR, String COD_H_NODE_STR) {
		super(dbConnection);
		this.AD_H_NODE_PK_ID = AD_H_NODE_PK_ID;
		this.AD_H_NODE_STR = AD_H_NODE_STR;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public long getAD_H_NODE_PK_ID() {
		return AD_H_NODE_PK_ID;
	}

	public void setAD_H_NODE_PK_ID(long AD_H_NODE_PK_ID) {
		this.AD_H_NODE_PK_ID = AD_H_NODE_PK_ID;
	}

	public String getAD_H_NODE_STR() {
		return Utiles.esNulo(AD_H_NODE_STR);
	}

	public void setAD_H_NODE_STR(String AD_H_NODE_STR) {
		this.AD_H_NODE_STR = AD_H_NODE_STR;
	}

	public String getCOD_H_NODE_STR() {
		return Utiles.esNulo(COD_H_NODE_STR);
	}

	public void setCOD_H_NODE_STR(String COD_H_NODE_STR) {
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			AD_H_NODE_PK_ID = r.getLong("AD_H_NODE_PK_ID");
			AD_H_NODE_STR = r.getString("AD_H_NODE_STR");
			COD_H_NODE_STR = r.getString("COD_H_NODE_STR");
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
			if (jsonData.has("AD_H_NODE_PK_ID")) {
				AD_H_NODE_PK_ID = jsonData.getLong("AD_H_NODE_PK_ID");
			}

			if (jsonData.has("AD_H_NODE_STR")) {
				AD_H_NODE_STR = jsonData.getString("AD_H_NODE_STR");
			}

			if (jsonData.has("COD_H_NODE_STR")) {
				COD_H_NODE_STR = jsonData.getString("COD_H_NODE_STR");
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

		String[] var = { "AD_H_NODE_PK_ID" };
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
				+ " ( AD_H_NODE_STR, COD_H_NODE_STR ) Values ( :AD_H_NODE_STR, :COD_H_NODE_STR )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( AD_H_NODE_PK_ID, AD_H_NODE_STR, COD_H_NODE_STR ) Values ( :AD_H_NODE_PK_ID, :AD_H_NODE_STR, :COD_H_NODE_STR )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where AD_H_NODE_PK_ID=:AD_H_NODE_PK_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".AD_H_NODE_PK_ID=:AD_H_NODE_PK_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".AD_H_NODE_PK_ID=:AD_H_NODE_PK_ID," + ALIAS
				+ ".AD_H_NODE_STR= :AD_H_NODE_STR ," + ALIAS + ".COD_H_NODE_STR= :COD_H_NODE_STR " + " where " + ALIAS
				+ ".AD_H_NODE_PK_ID=:AD_H_NODE_PK_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return AdHierarchyNodesBean
	 */
	public AdHierarchyNodesBean toBean() throws RdhiDAOException {
		try {
			AdHierarchyNodesBean obj = new AdHierarchyNodesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
