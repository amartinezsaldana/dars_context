// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.IncTypesBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class IncTypesDAO extends AbstractDAO {

	public static final String TABLA = "INC_TYPES";
	public static final String ALIAS = "inc_types";
	public static final String PRIMARY_KEY_COLUMN_NAME = "INC_TYPE_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int INC_TYPE_PK_ID;
	private String INC_TYPE_DESC;
	private String INC_TYPE_SHOW;
	private String INC_TYPE_ALIAS;
	private int INC_TYPE_VISIBLE;

	public IncTypesDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public IncTypesDAO(int INC_TYPE_PK_ID, String INC_TYPE_DESC,
			String INC_TYPE_SHOW, int INC_TYPE_VISIBLE) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.INC_TYPE_PK_ID = INC_TYPE_PK_ID;
		this.INC_TYPE_DESC = INC_TYPE_DESC;
		this.INC_TYPE_SHOW = INC_TYPE_SHOW;
		this.INC_TYPE_VISIBLE = INC_TYPE_VISIBLE;
	}

	public IncTypesDAO(int INC_TYPE_PK_ID, String INC_TYPE_DESC,
			String INC_TYPE_SHOW, String INC_TYPE_ALIAS, int INC_TYPE_VISIBLE) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.INC_TYPE_PK_ID = INC_TYPE_PK_ID;
		this.INC_TYPE_DESC = INC_TYPE_DESC;
		this.INC_TYPE_SHOW = INC_TYPE_SHOW;
		this.INC_TYPE_ALIAS = INC_TYPE_ALIAS;
		this.INC_TYPE_VISIBLE = INC_TYPE_VISIBLE;
	}

	public int getINC_TYPE_PK_ID() {
		return INC_TYPE_PK_ID;
	}

	public void setINC_TYPE_PK_ID(int INC_TYPE_PK_ID) {
		this.INC_TYPE_PK_ID = INC_TYPE_PK_ID;
	}

	public String getINC_TYPE_DESC() {
		return Utiles.esNulo(INC_TYPE_DESC);
	}

	public void setINC_TYPE_DESC(String INC_TYPE_DESC) {
		this.INC_TYPE_DESC = INC_TYPE_DESC;
	}

	public String getINC_TYPE_SHOW() {
		return Utiles.esNulo(INC_TYPE_SHOW);
	}

	public void setINC_TYPE_SHOW(String INC_TYPE_SHOW) {
		this.INC_TYPE_SHOW = INC_TYPE_SHOW;
	}

	public String getINC_TYPE_ALIAS() {
		return Utiles.esNulo(INC_TYPE_ALIAS);
	}

	public void setINC_TYPE_ALIAS(String INC_TYPE_ALIAS) {
		this.INC_TYPE_ALIAS = INC_TYPE_ALIAS;
	}

	public int getINC_TYPE_VISIBLE() {
		return INC_TYPE_VISIBLE;
	}

	public void setINC_TYPE_VISIBLE(int INC_TYPE_VISIBLE) {
		this.INC_TYPE_VISIBLE = INC_TYPE_VISIBLE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INC_TYPE_PK_ID = r.getInt("INC_TYPE_PK_ID");
			INC_TYPE_DESC = r.getString("INC_TYPE_DESC");
			INC_TYPE_SHOW = r.getString("INC_TYPE_SHOW");
			INC_TYPE_ALIAS = r.getString("INC_TYPE_ALIAS");
			INC_TYPE_VISIBLE = r.getInt("INC_TYPE_VISIBLE");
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
			if (jsonData.containsKey(INC_TYPE_PK_ID)) {
				INC_TYPE_PK_ID = jsonData.getInt("INC_TYPE_PK_ID");
			}
			if (jsonData.containsKey(INC_TYPE_DESC)) {
				INC_TYPE_DESC = jsonData.getString("INC_TYPE_DESC");
			}
			if (jsonData.containsKey(INC_TYPE_SHOW)) {
				INC_TYPE_SHOW = jsonData.getString("INC_TYPE_SHOW");
			}
			if (jsonData.containsKey(INC_TYPE_ALIAS)) {
				INC_TYPE_ALIAS = jsonData.getString("INC_TYPE_ALIAS");
			}
			if (jsonData.containsKey(INC_TYPE_VISIBLE)) {
				INC_TYPE_VISIBLE = jsonData.getInt("INC_TYPE_VISIBLE");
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
				+ " ( INC_TYPE_PK_ID, INC_TYPE_DESC, INC_TYPE_SHOW, INC_TYPE_ALIAS, INC_TYPE_VISIBLE ) Values ( :INC_TYPE_PK_ID, :INC_TYPE_DESC, :INC_TYPE_SHOW, :INC_TYPE_ALIAS, :INC_TYPE_VISIBLE )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INC_TYPE_PK_ID=:INC_TYPE_PK_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INC_TYPE_PK_ID= :INC_TYPE_PK_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INC_TYPE_PK_ID= :INC_TYPE_PK_ID ," + ALIAS
				+ ".INC_TYPE_DESC= :INC_TYPE_DESC ," + ALIAS
				+ ".INC_TYPE_SHOW= :INC_TYPE_SHOW ," + ALIAS
				+ ".INC_TYPE_ALIAS= :INC_TYPE_ALIAS ," + ALIAS
				+ ".INC_TYPE_VISIBLE= :INC_TYPE_VISIBLE " + " where " + ALIAS
				+ ".INC_TYPE_PK_ID= :INC_TYPE_PK_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INC_TYPE_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".INC_TYPE_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".INC_TYPE_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".INC_TYPE_ALIAS like '%" + filtro + "%' or" + ALIAS
				+ ".INC_TYPE_VISIBLE like '%" + filtro + "%' ";
	}

	public IncTypesBean toBean() throws RdhiDAOException {
		try {
			IncTypesBean obj = new IncTypesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
