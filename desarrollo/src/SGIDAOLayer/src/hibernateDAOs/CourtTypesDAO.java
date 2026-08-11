// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.CourtTypesBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class CourtTypesDAO extends AbstractDAO {

	public static final String TABLA = "COURT_TYPES";
	public static final String ALIAS = "court_types";
	public static final String PRIMARY_KEY_COLUMN_NAME = "COURT_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int COURT_TYPE_ID;
	private String COURT_TYPE_NAME;
	private String COURT_TYPE_CODE;
	private String COURT_INITIALS;

	public CourtTypesDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public CourtTypesDAO(int COURT_TYPE_ID, String COURT_TYPE_NAME) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
	}

	public CourtTypesDAO(int COURT_TYPE_ID, String COURT_TYPE_NAME,
			String COURT_TYPE_CODE, String COURT_INITIALS) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.COURT_TYPE_ID = COURT_TYPE_ID;
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
		this.COURT_TYPE_CODE = COURT_TYPE_CODE;
		this.COURT_INITIALS = COURT_INITIALS;
	}

	public int getCOURT_TYPE_ID() {
		return COURT_TYPE_ID;
	}

	public void setCOURT_TYPE_ID(int COURT_TYPE_ID) {
		this.COURT_TYPE_ID = COURT_TYPE_ID;
	}

	public String getCOURT_TYPE_NAME() {
		return Utiles.esNulo(COURT_TYPE_NAME);
	}

	public void setCOURT_TYPE_NAME(String COURT_TYPE_NAME) {
		this.COURT_TYPE_NAME = COURT_TYPE_NAME;
	}

	public String getCOURT_TYPE_CODE() {
		return Utiles.esNulo(COURT_TYPE_CODE);
	}

	public void setCOURT_TYPE_CODE(String COURT_TYPE_CODE) {
		this.COURT_TYPE_CODE = COURT_TYPE_CODE;
	}

	public String getCOURT_INITIALS() {
		return Utiles.esNulo(COURT_INITIALS);
	}

	public void setCOURT_INITIALS(String COURT_INITIALS) {
		this.COURT_INITIALS = COURT_INITIALS;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COURT_TYPE_ID = r.getInt("COURT_TYPE_ID");
			COURT_TYPE_NAME = r.getString("COURT_TYPE_NAME");
			COURT_TYPE_CODE = r.getString("COURT_TYPE_CODE");
			COURT_INITIALS = r.getString("COURT_INITIALS");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
					+ this.getClass().getName());
		}
	}

	/**  
	 * Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
	 */
	public void loadJson(JSONObject jsonData) throws RdhiDAOException {
		try {
			if (jsonData.containsKey(COURT_TYPE_ID)) {
				COURT_TYPE_ID = jsonData.getInt("COURT_TYPE_ID");
			}
			if (jsonData.containsKey(COURT_TYPE_NAME)) {
				COURT_TYPE_NAME = jsonData.getString("COURT_TYPE_NAME");
			}
			if (jsonData.containsKey(COURT_TYPE_CODE)) {
				COURT_TYPE_CODE = jsonData.getString("COURT_TYPE_CODE");
			}
			if (jsonData.containsKey(COURT_INITIALS)) {
				COURT_INITIALS = jsonData.getString("COURT_INITIALS");
			}
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de "
					+ this.getClass().getName());
		}
	}

	/**
	 * Método que devuelve la query necesaria para la inserción de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que insertará el objeto en base de datos.
	 */
	public String getInsert() {
		insert = "Insert into "
				+ TABLA
				+ " ( COURT_TYPE_ID, COURT_TYPE_NAME, COURT_TYPE_CODE, COURT_INITIALS ) Values ( :COURT_TYPE_ID, :COURT_TYPE_NAME, :COURT_TYPE_CODE, :COURT_INITIALS )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".COURT_TYPE_ID=:COURT_TYPE_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".COURT_TYPE_ID= :COURT_TYPE_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".COURT_TYPE_ID= :COURT_TYPE_ID ," + ALIAS
				+ ".COURT_TYPE_NAME= :COURT_TYPE_NAME ," + ALIAS
				+ ".COURT_TYPE_CODE= :COURT_TYPE_CODE ," + ALIAS
				+ ".COURT_INITIALS= :COURT_INITIALS " + " where " + ALIAS
				+ ".COURT_TYPE_ID= :COURT_TYPE_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".COURT_TYPE_ID like '%" + filtro + "%' or"
				+ ALIAS + ".COURT_TYPE_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_TYPE_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_INITIALS like '%" + filtro + "%' ";
	}

	public CourtTypesBean toBean() throws RdhiDAOException {
		try {
			CourtTypesBean obj = new CourtTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
