// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.SgiPathTypesBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class SgiPathTypesDAO extends AbstractDAO {

	public static final String TABLA = "SGI_PATH_TYPES";
	public static final String ALIAS = "sgi_path_types";
	public static final String PRIMARY_KEY_COLUMN_NAME = "SGI_PATH_TYPE_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int SGI_PATH_TYPE_ID;
	private String DESCRIPTION;

	public SgiPathTypesDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public SgiPathTypesDAO(int SGI_PATH_TYPE_ID) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public SgiPathTypesDAO(int SGI_PATH_TYPE_ID, String DESCRIPTION) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
		this.DESCRIPTION = DESCRIPTION;
	}

	public int getSGI_PATH_TYPE_ID() {
		return SGI_PATH_TYPE_ID;
	}

	public void setSGI_PATH_TYPE_ID(int SGI_PATH_TYPE_ID) {
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public String getDESCRIPTION() {
		return Utiles.esNulo(DESCRIPTION);
	}

	public void setDESCRIPTION(String DESCRIPTION) {
		this.DESCRIPTION = DESCRIPTION;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SGI_PATH_TYPE_ID = r.getInt("SGI_PATH_TYPE_ID");
			DESCRIPTION = r.getString("DESCRIPTION");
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
			if (jsonData.containsKey(SGI_PATH_TYPE_ID)) {
				SGI_PATH_TYPE_ID = jsonData.getInt("SGI_PATH_TYPE_ID");
			}
			if (jsonData.containsKey(DESCRIPTION)) {
				DESCRIPTION = jsonData.getString("DESCRIPTION");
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
				+ " ( SGI_PATH_TYPE_ID, DESCRIPTION ) Values ( :SGI_PATH_TYPE_ID, :DESCRIPTION )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".SGI_PATH_TYPE_ID=:SGI_PATH_TYPE_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".SGI_PATH_TYPE_ID= :SGI_PATH_TYPE_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".SGI_PATH_TYPE_ID= :SGI_PATH_TYPE_ID ," + ALIAS
				+ ".DESCRIPTION= :DESCRIPTION " + " where " + ALIAS
				+ ".SGI_PATH_TYPE_ID= :SGI_PATH_TYPE_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".SGI_PATH_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".DESCRIPTION like '%" + filtro + "%' ";
	}

	public SgiPathTypesBean toBean() throws RdhiDAOException {
		try {
			SgiPathTypesBean obj = new SgiPathTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
