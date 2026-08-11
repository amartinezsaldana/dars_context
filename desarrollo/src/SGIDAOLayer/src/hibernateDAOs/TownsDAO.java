// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.TownsBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class TownsDAO extends AbstractDAO {

	public static final String TABLA = "TOWNS";
	public static final String ALIAS = "towns";
	public static final String PRIMARY_KEY_COLUMN_NAME = "TOWN_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int TOWN_ID;
	private String TOWN_NAME;
	private int HAS_COURT;
	private String TOWN_SHOW;
	private String PROVINCE_CODE;
	private String TOWN_CODE;
	private String TOWN_CODE_XML;

	public TownsDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public TownsDAO(int TOWN_ID, String TOWN_NAME, int HAS_COURT,
			String TOWN_SHOW, String PROVINCE_CODE, String TOWN_CODE) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.TOWN_ID = TOWN_ID;
		this.TOWN_NAME = TOWN_NAME;
		this.HAS_COURT = HAS_COURT;
		this.TOWN_SHOW = TOWN_SHOW;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
	}

	public TownsDAO(int TOWN_ID, String TOWN_NAME, int HAS_COURT,
			String TOWN_SHOW, String PROVINCE_CODE, String TOWN_CODE,
			String TOWN_CODE_XML) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.TOWN_ID = TOWN_ID;
		this.TOWN_NAME = TOWN_NAME;
		this.HAS_COURT = HAS_COURT;
		this.TOWN_SHOW = TOWN_SHOW;
		this.PROVINCE_CODE = PROVINCE_CODE;
		this.TOWN_CODE = TOWN_CODE;
		this.TOWN_CODE_XML = TOWN_CODE_XML;
	}

	public int getTOWN_ID() {
		return TOWN_ID;
	}

	public void setTOWN_ID(int TOWN_ID) {
		this.TOWN_ID = TOWN_ID;
	}

	public String getTOWN_NAME() {
		return Utiles.esNulo(TOWN_NAME);
	}

	public void setTOWN_NAME(String TOWN_NAME) {
		this.TOWN_NAME = TOWN_NAME;
	}

	public int getHAS_COURT() {
		return HAS_COURT;
	}

	public void setHAS_COURT(int HAS_COURT) {
		this.HAS_COURT = HAS_COURT;
	}

	public String getTOWN_SHOW() {
		return Utiles.esNulo(TOWN_SHOW);
	}

	public void setTOWN_SHOW(String TOWN_SHOW) {
		this.TOWN_SHOW = TOWN_SHOW;
	}

	public String getPROVINCE_CODE() {
		return Utiles.esNulo(PROVINCE_CODE);
	}

	public void setPROVINCE_CODE(String PROVINCE_CODE) {
		this.PROVINCE_CODE = PROVINCE_CODE;
	}

	public String getTOWN_CODE() {
		return Utiles.esNulo(TOWN_CODE);
	}

	public void setTOWN_CODE(String TOWN_CODE) {
		this.TOWN_CODE = TOWN_CODE;
	}

	public String getTOWN_CODE_XML() {
		return Utiles.esNulo(TOWN_CODE_XML);
	}

	public void setTOWN_CODE_XML(String TOWN_CODE_XML) {
		this.TOWN_CODE_XML = TOWN_CODE_XML;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			TOWN_ID = r.getInt("TOWN_ID");
			TOWN_NAME = r.getString("TOWN_NAME");
			HAS_COURT = r.getInt("HAS_COURT");
			TOWN_SHOW = r.getString("TOWN_SHOW");
			PROVINCE_CODE = r.getString("PROVINCE_CODE");
			TOWN_CODE = r.getString("TOWN_CODE");
			TOWN_CODE_XML = r.getString("TOWN_CODE_XML");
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
			if (jsonData.containsKey(TOWN_ID)) {
				TOWN_ID = jsonData.getInt("TOWN_ID");
			}
			if (jsonData.containsKey(TOWN_NAME)) {
				TOWN_NAME = jsonData.getString("TOWN_NAME");
			}
			if (jsonData.containsKey(HAS_COURT)) {
				HAS_COURT = jsonData.getInt("HAS_COURT");
			}
			if (jsonData.containsKey(TOWN_SHOW)) {
				TOWN_SHOW = jsonData.getString("TOWN_SHOW");
			}
			if (jsonData.containsKey(PROVINCE_CODE)) {
				PROVINCE_CODE = jsonData.getString("PROVINCE_CODE");
			}
			if (jsonData.containsKey(TOWN_CODE)) {
				TOWN_CODE = jsonData.getString("TOWN_CODE");
			}
			if (jsonData.containsKey(TOWN_CODE_XML)) {
				TOWN_CODE_XML = jsonData.getString("TOWN_CODE_XML");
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
				+ " ( TOWN_ID, TOWN_NAME, HAS_COURT, TOWN_SHOW, PROVINCE_CODE, TOWN_CODE, TOWN_CODE_XML ) Values ( :TOWN_ID, :TOWN_NAME, :HAS_COURT, :TOWN_SHOW, :PROVINCE_CODE, :TOWN_CODE, :TOWN_CODE_XML )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".TOWN_ID=:TOWN_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".TOWN_ID= :TOWN_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".TOWN_ID= :TOWN_ID ," + ALIAS + ".TOWN_NAME= :TOWN_NAME ,"
				+ ALIAS + ".HAS_COURT= :HAS_COURT ," + ALIAS
				+ ".TOWN_SHOW= :TOWN_SHOW ," + ALIAS
				+ ".PROVINCE_CODE= :PROVINCE_CODE ," + ALIAS
				+ ".TOWN_CODE= :TOWN_CODE ," + ALIAS
				+ ".TOWN_CODE_XML= :TOWN_CODE_XML " + " where " + ALIAS
				+ ".TOWN_ID= :TOWN_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".TOWN_ID like '%" + filtro + "%' or"
				+ ALIAS + ".TOWN_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".HAS_COURT like '%" + filtro + "%' or" + ALIAS
				+ ".TOWN_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".PROVINCE_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".TOWN_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".TOWN_CODE_XML like '%" + filtro + "%' ";
	}

	public TownsBean toBean() throws RdhiDAOException {
		try {
			TownsBean obj = new TownsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
