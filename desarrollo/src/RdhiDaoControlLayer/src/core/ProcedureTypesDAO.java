// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import core.ProcedureTypesBean;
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

public class ProcedureTypesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "PROCEDURE_TYPES";
	public static final String ALIAS = "procedure_types";

	public static final String PRIMARY_KEY_COLUMN_NAME = "PROCEDURE_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long PROCEDURE_TYPE_ID;
	private String PROCEDURE_TYPE_DESC;
	private String PROCEDURE_TYPE_SHOW;
	private String PROCEDURE_TYPES_INITIALS;

	public ProcedureTypesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public ProcedureTypesDAO(String dbConnection) {
		super(dbConnection);
	}

	public ProcedureTypesDAO(String dbConnection, long PROCEDURE_TYPE_ID, String PROCEDURE_TYPE_DESC) {
		super(dbConnection);
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
	}

	public ProcedureTypesDAO(String dbConnection, long PROCEDURE_TYPE_ID, String PROCEDURE_TYPE_DESC,
			String PROCEDURE_TYPE_SHOW, String PROCEDURE_TYPES_INITIALS) {
		super(dbConnection);
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
		this.PROCEDURE_TYPES_INITIALS = PROCEDURE_TYPES_INITIALS;
	}

	public long getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;
	}

	public void setPROCEDURE_TYPE_ID(long PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_TYPE_DESC() {
		return Utiles.esNulo(PROCEDURE_TYPE_DESC);
	}

	public void setPROCEDURE_TYPE_DESC(String PROCEDURE_TYPE_DESC) {
		this.PROCEDURE_TYPE_DESC = PROCEDURE_TYPE_DESC;
	}

	public String getPROCEDURE_TYPE_SHOW() {
		return Utiles.esNulo(PROCEDURE_TYPE_SHOW);
	}

	public void setPROCEDURE_TYPE_SHOW(String PROCEDURE_TYPE_SHOW) {
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
	}

	public String getPROCEDURE_TYPES_INITIALS() {
		return Utiles.esNulo(PROCEDURE_TYPES_INITIALS);
	}

	public void setPROCEDURE_TYPES_INITIALS(String PROCEDURE_TYPES_INITIALS) {
		this.PROCEDURE_TYPES_INITIALS = PROCEDURE_TYPES_INITIALS;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			PROCEDURE_TYPE_ID = r.getLong("PROCEDURE_TYPE_ID");
			PROCEDURE_TYPE_DESC = r.getString("PROCEDURE_TYPE_DESC");
			PROCEDURE_TYPE_SHOW = r.getString("PROCEDURE_TYPE_SHOW");
			PROCEDURE_TYPES_INITIALS = r.getString("PROCEDURE_TYPES_INITIALS");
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
			if (jsonData.has("PROCEDURE_TYPE_ID")) {
				PROCEDURE_TYPE_ID = jsonData.getLong("PROCEDURE_TYPE_ID");
			}

			if (jsonData.has("PROCEDURE_TYPE_DESC")) {
				PROCEDURE_TYPE_DESC = jsonData.getString("PROCEDURE_TYPE_DESC");
			}

			if (jsonData.has("PROCEDURE_TYPE_SHOW")) {
				PROCEDURE_TYPE_SHOW = jsonData.getString("PROCEDURE_TYPE_SHOW");
			}

			if (jsonData.has("PROCEDURE_TYPES_INITIALS")) {
				PROCEDURE_TYPES_INITIALS = jsonData.getString("PROCEDURE_TYPES_INITIALS");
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

		String[] var = { "PROCEDURE_TYPE_ID" };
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
				+ " ( PROCEDURE_TYPE_DESC, PROCEDURE_TYPE_SHOW, PROCEDURE_TYPES_INITIALS ) Values ( :PROCEDURE_TYPE_DESC, :PROCEDURE_TYPE_SHOW, :PROCEDURE_TYPES_INITIALS )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( PROCEDURE_TYPE_ID, PROCEDURE_TYPE_DESC, PROCEDURE_TYPE_SHOW, PROCEDURE_TYPES_INITIALS ) Values ( :PROCEDURE_TYPE_ID, :PROCEDURE_TYPE_DESC, :PROCEDURE_TYPE_SHOW, :PROCEDURE_TYPES_INITIALS )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where PROCEDURE_TYPE_ID=:PROCEDURE_TYPE_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".PROCEDURE_TYPE_ID=:PROCEDURE_TYPE_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".PROCEDURE_TYPE_ID=:PROCEDURE_TYPE_ID," + ALIAS
				+ ".PROCEDURE_TYPE_DESC= :PROCEDURE_TYPE_DESC ," + ALIAS
				+ ".PROCEDURE_TYPE_SHOW= :PROCEDURE_TYPE_SHOW ," + ALIAS
				+ ".PROCEDURE_TYPES_INITIALS= :PROCEDURE_TYPES_INITIALS " + " where " + ALIAS
				+ ".PROCEDURE_TYPE_ID=:PROCEDURE_TYPE_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return ProcedureTypesBean
	 */
	public ProcedureTypesBean toBean() throws RdhiDAOException {
		try {
			ProcedureTypesBean obj = new ProcedureTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
