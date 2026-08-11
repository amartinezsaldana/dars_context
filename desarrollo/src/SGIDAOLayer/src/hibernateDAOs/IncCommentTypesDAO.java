// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.IncCommentTypesBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class IncCommentTypesDAO extends AbstractDAO {

	public static final String TABLA = "INC_COMMENT_TYPES";
	public static final String ALIAS = "inc_comment_types";
	public static final String PRIMARY_KEY_COLUMN_NAME = "COM_TYPE_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int COM_TYPE_PK_ID;
	private String COM_TYPE_DESC;
	private String COM_TYPE_SHOW;

	public IncCommentTypesDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public IncCommentTypesDAO(int COM_TYPE_PK_ID) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.COM_TYPE_PK_ID = COM_TYPE_PK_ID;
	}

	public IncCommentTypesDAO(int COM_TYPE_PK_ID, String COM_TYPE_DESC,
			String COM_TYPE_SHOW) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.COM_TYPE_PK_ID = COM_TYPE_PK_ID;
		this.COM_TYPE_DESC = COM_TYPE_DESC;
		this.COM_TYPE_SHOW = COM_TYPE_SHOW;
	}

	public int getCOM_TYPE_PK_ID() {
		return COM_TYPE_PK_ID;
	}

	public void setCOM_TYPE_PK_ID(int COM_TYPE_PK_ID) {
		this.COM_TYPE_PK_ID = COM_TYPE_PK_ID;
	}

	public String getCOM_TYPE_DESC() {
		return Utiles.esNulo(COM_TYPE_DESC);
	}

	public void setCOM_TYPE_DESC(String COM_TYPE_DESC) {
		this.COM_TYPE_DESC = COM_TYPE_DESC;
	}

	public String getCOM_TYPE_SHOW() {
		return Utiles.esNulo(COM_TYPE_SHOW);
	}

	public void setCOM_TYPE_SHOW(String COM_TYPE_SHOW) {
		this.COM_TYPE_SHOW = COM_TYPE_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COM_TYPE_PK_ID = r.getInt("COM_TYPE_PK_ID");
			COM_TYPE_DESC = r.getString("COM_TYPE_DESC");
			COM_TYPE_SHOW = r.getString("COM_TYPE_SHOW");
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
			if (jsonData.containsKey(COM_TYPE_PK_ID)) {
				COM_TYPE_PK_ID = jsonData.getInt("COM_TYPE_PK_ID");
			}
			if (jsonData.containsKey(COM_TYPE_DESC)) {
				COM_TYPE_DESC = jsonData.getString("COM_TYPE_DESC");
			}
			if (jsonData.containsKey(COM_TYPE_SHOW)) {
				COM_TYPE_SHOW = jsonData.getString("COM_TYPE_SHOW");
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
				+ " ( COM_TYPE_PK_ID, COM_TYPE_DESC, COM_TYPE_SHOW ) Values ( :COM_TYPE_PK_ID, :COM_TYPE_DESC, :COM_TYPE_SHOW )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".COM_TYPE_PK_ID=:COM_TYPE_PK_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".COM_TYPE_PK_ID= :COM_TYPE_PK_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".COM_TYPE_PK_ID= :COM_TYPE_PK_ID ," + ALIAS
				+ ".COM_TYPE_DESC= :COM_TYPE_DESC ," + ALIAS
				+ ".COM_TYPE_SHOW= :COM_TYPE_SHOW " + " where " + ALIAS
				+ ".COM_TYPE_PK_ID= :COM_TYPE_PK_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".COM_TYPE_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".COM_TYPE_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".COM_TYPE_SHOW like '%" + filtro + "%' ";
	}

	public IncCommentTypesBean toBean() throws RdhiDAOException {
		try {
			IncCommentTypesBean obj = new IncCommentTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
