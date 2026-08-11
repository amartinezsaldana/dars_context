// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.LeasBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class LeasDAO extends AbstractDAO {

	public static final String TABLA = "LEAS";
	public static final String ALIAS = "leas";
	public static final String PRIMARY_KEY_COLUMN_NAME = "LEA_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int LEA_ID;
	private String LEA_DESC;
	private String LEA_SHOW;
	private String LEA_ALIAS;
	private int MODULE_ID;
	private int ROOT_ID;

	public LeasDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public LeasDAO(int LEA_ID, String LEA_ALIAS) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.LEA_ID = LEA_ID;
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public LeasDAO(int LEA_ID, String LEA_DESC, String LEA_SHOW,
			String LEA_ALIAS, int MODULE_ID, int ROOT_ID) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.LEA_ID = LEA_ID;
		this.LEA_DESC = LEA_DESC;
		this.LEA_SHOW = LEA_SHOW;
		this.LEA_ALIAS = LEA_ALIAS;
		this.MODULE_ID = MODULE_ID;
		this.ROOT_ID = ROOT_ID;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public String getLEA_DESC() {
		return Utiles.esNulo(LEA_DESC);
	}

	public void setLEA_DESC(String LEA_DESC) {
		this.LEA_DESC = LEA_DESC;
	}

	public String getLEA_SHOW() {
		return Utiles.esNulo(LEA_SHOW);
	}

	public void setLEA_SHOW(String LEA_SHOW) {
		this.LEA_SHOW = LEA_SHOW;
	}

	public String getLEA_ALIAS() {
		return Utiles.esNulo(LEA_ALIAS);
	}

	public void setLEA_ALIAS(String LEA_ALIAS) {
		this.LEA_ALIAS = LEA_ALIAS;
	}

	public int getMODULE_ID() {
		return MODULE_ID;
	}

	public void setMODULE_ID(int MODULE_ID) {
		this.MODULE_ID = MODULE_ID;
	}

	public int getROOT_ID() {
		return ROOT_ID;
	}

	public void setROOT_ID(int ROOT_ID) {
		this.ROOT_ID = ROOT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LEA_ID = r.getInt("LEA_ID");
			LEA_DESC = r.getString("LEA_DESC");
			LEA_SHOW = r.getString("LEA_SHOW");
			LEA_ALIAS = r.getString("LEA_ALIAS");
			MODULE_ID = r.getInt("MODULE_ID");
			ROOT_ID = r.getInt("ROOT_ID");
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
			if (jsonData.containsKey(LEA_ID)) {
				LEA_ID = jsonData.getInt("LEA_ID");
			}
			if (jsonData.containsKey(LEA_DESC)) {
				LEA_DESC = jsonData.getString("LEA_DESC");
			}
			if (jsonData.containsKey(LEA_SHOW)) {
				LEA_SHOW = jsonData.getString("LEA_SHOW");
			}
			if (jsonData.containsKey(LEA_ALIAS)) {
				LEA_ALIAS = jsonData.getString("LEA_ALIAS");
			}
			if (jsonData.containsKey(MODULE_ID)) {
				MODULE_ID = jsonData.getInt("MODULE_ID");
			}
			if (jsonData.containsKey(ROOT_ID)) {
				ROOT_ID = jsonData.getInt("ROOT_ID");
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
				+ " ( LEA_ID, LEA_DESC, LEA_SHOW, LEA_ALIAS, MODULE_ID, ROOT_ID ) Values ( :LEA_ID, :LEA_DESC, :LEA_SHOW, :LEA_ALIAS, :MODULE_ID, :ROOT_ID )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LEA_ID=:LEA_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".LEA_ID= :LEA_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".LEA_ID= :LEA_ID ," + ALIAS + ".LEA_DESC= :LEA_DESC ," + ALIAS
				+ ".LEA_SHOW= :LEA_SHOW ," + ALIAS + ".LEA_ALIAS= :LEA_ALIAS ,"
				+ ALIAS + ".MODULE_ID= :MODULE_ID ," + ALIAS
				+ ".ROOT_ID= :ROOT_ID " + " where " + ALIAS
				+ ".LEA_ID= :LEA_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".LEA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_ALIAS like '%" + filtro + "%' or" + ALIAS
				+ ".MODULE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".ROOT_ID like '%" + filtro + "%' ";
	}

	public LeasBean toBean() throws RdhiDAOException {
		try {
			LeasBean obj = new LeasBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
