// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.IncAttachmentTypesBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class IncAttachmentTypesDAO extends AbstractDAO {

	public static final String TABLA = "INC_ATTACHMENT_TYPES";
	public static final String ALIAS = "inc_attachment_types";
	public static final String PRIMARY_KEY_COLUMN_NAME = "ATTACH_TYPE_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int ATTACH_TYPE_PK_ID;
	private String ATTACH_TYPE_DESC;
	private String ATTACH_TYPE_SHOW;

	public IncAttachmentTypesDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public IncAttachmentTypesDAO(int ATTACH_TYPE_PK_ID) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.ATTACH_TYPE_PK_ID = ATTACH_TYPE_PK_ID;
	}

	public IncAttachmentTypesDAO(int ATTACH_TYPE_PK_ID,
			String ATTACH_TYPE_DESC, String ATTACH_TYPE_SHOW) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.ATTACH_TYPE_PK_ID = ATTACH_TYPE_PK_ID;
		this.ATTACH_TYPE_DESC = ATTACH_TYPE_DESC;
		this.ATTACH_TYPE_SHOW = ATTACH_TYPE_SHOW;
	}

	public int getATTACH_TYPE_PK_ID() {
		return ATTACH_TYPE_PK_ID;
	}

	public void setATTACH_TYPE_PK_ID(int ATTACH_TYPE_PK_ID) {
		this.ATTACH_TYPE_PK_ID = ATTACH_TYPE_PK_ID;
	}

	public String getATTACH_TYPE_DESC() {
		return Utiles.esNulo(ATTACH_TYPE_DESC);
	}

	public void setATTACH_TYPE_DESC(String ATTACH_TYPE_DESC) {
		this.ATTACH_TYPE_DESC = ATTACH_TYPE_DESC;
	}

	public String getATTACH_TYPE_SHOW() {
		return Utiles.esNulo(ATTACH_TYPE_SHOW);
	}

	public void setATTACH_TYPE_SHOW(String ATTACH_TYPE_SHOW) {
		this.ATTACH_TYPE_SHOW = ATTACH_TYPE_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ATTACH_TYPE_PK_ID = r.getInt("ATTACH_TYPE_PK_ID");
			ATTACH_TYPE_DESC = r.getString("ATTACH_TYPE_DESC");
			ATTACH_TYPE_SHOW = r.getString("ATTACH_TYPE_SHOW");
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
			if (jsonData.containsKey(ATTACH_TYPE_PK_ID)) {
				ATTACH_TYPE_PK_ID = jsonData.getInt("ATTACH_TYPE_PK_ID");
			}
			if (jsonData.containsKey(ATTACH_TYPE_DESC)) {
				ATTACH_TYPE_DESC = jsonData.getString("ATTACH_TYPE_DESC");
			}
			if (jsonData.containsKey(ATTACH_TYPE_SHOW)) {
				ATTACH_TYPE_SHOW = jsonData.getString("ATTACH_TYPE_SHOW");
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
				+ " ( ATTACH_TYPE_PK_ID, ATTACH_TYPE_DESC, ATTACH_TYPE_SHOW ) Values ( :ATTACH_TYPE_PK_ID, :ATTACH_TYPE_DESC, :ATTACH_TYPE_SHOW )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ATTACH_TYPE_PK_ID=:ATTACH_TYPE_PK_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".ATTACH_TYPE_PK_ID= :ATTACH_TYPE_PK_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".ATTACH_TYPE_PK_ID= :ATTACH_TYPE_PK_ID ," + ALIAS
				+ ".ATTACH_TYPE_DESC= :ATTACH_TYPE_DESC ," + ALIAS
				+ ".ATTACH_TYPE_SHOW= :ATTACH_TYPE_SHOW " + " where " + ALIAS
				+ ".ATTACH_TYPE_PK_ID= :ATTACH_TYPE_PK_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".ATTACH_TYPE_PK_ID like '%" + filtro
				+ "%' or" + ALIAS + ".ATTACH_TYPE_DESC like '%" + filtro
				+ "%' or" + ALIAS + ".ATTACH_TYPE_SHOW like '%" + filtro
				+ "%' ";
	}

	public IncAttachmentTypesBean toBean() throws RdhiDAOException {
		try {
			IncAttachmentTypesBean obj = new IncAttachmentTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
