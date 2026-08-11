// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.IncStatesBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class IncStatesDAO extends AbstractDAO {

	public static final String TABLA = "INC_STATES";
	public static final String ALIAS = "inc_states";
	public static final String PRIMARY_KEY_COLUMN_NAME = "STATE_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int STATE_PK_ID;
	private String STATE_DESC;
	private String STATE_SHOW;

	public IncStatesDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public IncStatesDAO(int STATE_PK_ID, String STATE_DESC, String STATE_SHOW) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.STATE_PK_ID = STATE_PK_ID;
		this.STATE_DESC = STATE_DESC;
		this.STATE_SHOW = STATE_SHOW;
	}

	public int getSTATE_PK_ID() {
		return STATE_PK_ID;
	}

	public void setSTATE_PK_ID(int STATE_PK_ID) {
		this.STATE_PK_ID = STATE_PK_ID;
	}

	public String getSTATE_DESC() {
		return Utiles.esNulo(STATE_DESC);
	}

	public void setSTATE_DESC(String STATE_DESC) {
		this.STATE_DESC = STATE_DESC;
	}

	public String getSTATE_SHOW() {
		return Utiles.esNulo(STATE_SHOW);
	}

	public void setSTATE_SHOW(String STATE_SHOW) {
		this.STATE_SHOW = STATE_SHOW;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			STATE_PK_ID = r.getInt("STATE_PK_ID");
			STATE_DESC = r.getString("STATE_DESC");
			STATE_SHOW = r.getString("STATE_SHOW");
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
			if (jsonData.containsKey(STATE_PK_ID)) {
				STATE_PK_ID = jsonData.getInt("STATE_PK_ID");
			}
			if (jsonData.containsKey(STATE_DESC)) {
				STATE_DESC = jsonData.getString("STATE_DESC");
			}
			if (jsonData.containsKey(STATE_SHOW)) {
				STATE_SHOW = jsonData.getString("STATE_SHOW");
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
				+ " ( STATE_PK_ID, STATE_DESC, STATE_SHOW ) Values ( :STATE_PK_ID, :STATE_DESC, :STATE_SHOW )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".STATE_PK_ID=:STATE_PK_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".STATE_PK_ID= :STATE_PK_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".STATE_PK_ID= :STATE_PK_ID ," + ALIAS
				+ ".STATE_DESC= :STATE_DESC ," + ALIAS
				+ ".STATE_SHOW= :STATE_SHOW " + " where " + ALIAS
				+ ".STATE_PK_ID= :STATE_PK_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".STATE_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".STATE_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".STATE_SHOW like '%" + filtro + "%' ";
	}

	public IncStatesBean toBean() throws RdhiDAOException {
		try {
			IncStatesBean obj = new IncStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
