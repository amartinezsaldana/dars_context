// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateLecDaos.custom;

import hibernateBeans.CspsBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class CO000CspDAO extends AbstractDAO {

	public static final String TABLA = "CSPS";
	public static final String ALIAS = "csps";
	public static final String PRIMARY_KEY_COLUMN_NAME = "CSP_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int CSP_ID;
	private String CSP_DESC;
	private String CSP_SHOW;
	private String CSP_ALIAS;
	private String CSP_HOST_ALIAS;
	private int CSP_HIDDEN;
	private int CSP_HIDDEN_HI1;
	private int CSP_STANDARD;
	private String CSP_ADDRESS;
	private int CSP_STANDARD_HI1;
	private String CSP_HOST_ALIAS_HI1;

	public CO000CspDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public CO000CspDAO(int CSP_ID, String CSP_DESC, int CSP_HIDDEN) {
		super(DBConstants.DB_CONNECTION_LEC);
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public CO000CspDAO(int CSP_ID, String CSP_DESC, String CSP_SHOW,
			String CSP_ALIAS, String CSP_HOST_ALIAS, int CSP_HIDDEN,
			int CSP_HIDDEN_HI1, int CSP_STANDARD, String CSP_ADDRESS,
			int CSP_STANDARD_HI1, String CSP_HOST_ALIAS_HI1) {
		super(DBConstants.DB_CONNECTION_LEC);
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_SHOW = CSP_SHOW;
		this.CSP_ALIAS = CSP_ALIAS;
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
		this.CSP_HIDDEN = CSP_HIDDEN;
		this.CSP_HIDDEN_HI1 = CSP_HIDDEN_HI1;
		this.CSP_STANDARD = CSP_STANDARD;
		this.CSP_ADDRESS = CSP_ADDRESS;
		this.CSP_STANDARD_HI1 = CSP_STANDARD_HI1;
		this.CSP_HOST_ALIAS_HI1 = CSP_HOST_ALIAS_HI1;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public String getCSP_DESC() {
		return Utiles.esNulo(CSP_DESC);
	}

	public void setCSP_DESC(String CSP_DESC) {
		this.CSP_DESC = CSP_DESC;
	}

	public String getCSP_SHOW() {
		return Utiles.esNulo(CSP_SHOW);
	}

	public void setCSP_SHOW(String CSP_SHOW) {
		this.CSP_SHOW = CSP_SHOW;
	}

	public String getCSP_ALIAS() {
		return Utiles.esNulo(CSP_ALIAS);
	}

	public void setCSP_ALIAS(String CSP_ALIAS) {
		this.CSP_ALIAS = CSP_ALIAS;
	}

	public String getCSP_HOST_ALIAS() {
		return Utiles.esNulo(CSP_HOST_ALIAS);
	}

	public void setCSP_HOST_ALIAS(String CSP_HOST_ALIAS) {
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
	}

	public int getCSP_HIDDEN() {
		return CSP_HIDDEN;
	}

	public void setCSP_HIDDEN(int CSP_HIDDEN) {
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public int getCSP_HIDDEN_HI1() {
		return CSP_HIDDEN_HI1;
	}

	public void setCSP_HIDDEN_HI1(int CSP_HIDDEN_HI1) {
		this.CSP_HIDDEN_HI1 = CSP_HIDDEN_HI1;
	}

	public int getCSP_STANDARD() {
		return CSP_STANDARD;
	}

	public void setCSP_STANDARD(int CSP_STANDARD) {
		this.CSP_STANDARD = CSP_STANDARD;
	}

	public String getCSP_ADDRESS() {
		return Utiles.esNulo(CSP_ADDRESS);
	}

	public void setCSP_ADDRESS(String CSP_ADDRESS) {
		this.CSP_ADDRESS = CSP_ADDRESS;
	}

	public int getCSP_STANDARD_HI1() {
		return CSP_STANDARD_HI1;
	}

	public void setCSP_STANDARD_HI1(int CSP_STANDARD_HI1) {
		this.CSP_STANDARD_HI1 = CSP_STANDARD_HI1;
	}

	public String getCSP_HOST_ALIAS_HI1() {
		return Utiles.esNulo(CSP_HOST_ALIAS_HI1);
	}

	public void setCSP_HOST_ALIAS_HI1(String CSP_HOST_ALIAS_HI1) {
		this.CSP_HOST_ALIAS_HI1 = CSP_HOST_ALIAS_HI1;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CSP_ID = r.getInt("CSP_ID");
			CSP_DESC = r.getString("CSP_DESC");
			CSP_SHOW = r.getString("CSP_SHOW");
			CSP_ALIAS = r.getString("CSP_ALIAS");
			CSP_HOST_ALIAS = r.getString("CSP_HOST_ALIAS");
			CSP_HIDDEN = r.getInt("CSP_HIDDEN");
			CSP_HIDDEN_HI1 = r.getInt("CSP_HIDDEN_HI1");
			CSP_STANDARD = r.getInt("CSP_STANDARD");
			CSP_ADDRESS = r.getString("CSP_ADDRESS");
			CSP_STANDARD_HI1 = r.getInt("CSP_STANDARD_HI1");
			CSP_HOST_ALIAS_HI1 = r.getString("CSP_HOST_ALIAS_HI1");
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
			if (jsonData.containsKey(CSP_ID)) {
				CSP_ID = jsonData.getInt("CSP_ID");
			}
			if (jsonData.containsKey(CSP_DESC)) {
				CSP_DESC = jsonData.getString("CSP_DESC");
			}
			if (jsonData.containsKey(CSP_SHOW)) {
				CSP_SHOW = jsonData.getString("CSP_SHOW");
			}
			if (jsonData.containsKey(CSP_ALIAS)) {
				CSP_ALIAS = jsonData.getString("CSP_ALIAS");
			}
			if (jsonData.containsKey(CSP_HOST_ALIAS)) {
				CSP_HOST_ALIAS = jsonData.getString("CSP_HOST_ALIAS");
			}
			if (jsonData.containsKey(CSP_HIDDEN)) {
				CSP_HIDDEN = jsonData.getInt("CSP_HIDDEN");
			}
			if (jsonData.containsKey(CSP_HIDDEN_HI1)) {
				CSP_HIDDEN_HI1 = jsonData.getInt("CSP_HIDDEN_HI1");
			}
			if (jsonData.containsKey(CSP_STANDARD)) {
				CSP_STANDARD = jsonData.getInt("CSP_STANDARD");
			}
			if (jsonData.containsKey(CSP_ADDRESS)) {
				CSP_ADDRESS = jsonData.getString("CSP_ADDRESS");
			}
			if (jsonData.containsKey(CSP_STANDARD_HI1)) {
				CSP_STANDARD_HI1 = jsonData.getInt("CSP_STANDARD_HI1");
			}
			if (jsonData.containsKey(CSP_HOST_ALIAS_HI1)) {
				CSP_HOST_ALIAS_HI1 = jsonData.getString("CSP_HOST_ALIAS_HI1");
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
				+ " ( CSP_ID, CSP_DESC, CSP_SHOW, CSP_ALIAS, CSP_HOST_ALIAS, CSP_HIDDEN, CSP_HIDDEN_HI1, CSP_STANDARD, CSP_ADDRESS, CSP_STANDARD_HI1, CSP_HOST_ALIAS_HI1 ) Values ( :CSP_ID, :CSP_DESC, :CSP_SHOW, :CSP_ALIAS, :CSP_HOST_ALIAS, :CSP_HIDDEN, :CSP_HIDDEN_HI1, :CSP_STANDARD, :CSP_ADDRESS, :CSP_STANDARD_HI1, :CSP_HOST_ALIAS_HI1 )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CSP_ID=:CSP_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".CSP_ID= :CSP_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".CSP_ID= :CSP_ID ," + ALIAS + ".CSP_DESC= :CSP_DESC ," + ALIAS
				+ ".CSP_SHOW= :CSP_SHOW ," + ALIAS + ".CSP_ALIAS= :CSP_ALIAS ,"
				+ ALIAS + ".CSP_HOST_ALIAS= :CSP_HOST_ALIAS ," + ALIAS
				+ ".CSP_HIDDEN= :CSP_HIDDEN ," + ALIAS
				+ ".CSP_HIDDEN_HI1= :CSP_HIDDEN_HI1 ," + ALIAS
				+ ".CSP_STANDARD= :CSP_STANDARD ," + ALIAS
				+ ".CSP_ADDRESS= :CSP_ADDRESS ," + ALIAS
				+ ".CSP_STANDARD_HI1= :CSP_STANDARD_HI1 ," + ALIAS
				+ ".CSP_HOST_ALIAS_HI1= :CSP_HOST_ALIAS_HI1 " + " where "
				+ ALIAS + ".CSP_ID= :CSP_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".CSP_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_SHOW like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_ALIAS like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_HOST_ALIAS like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_HIDDEN like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_HIDDEN_HI1 like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_STANDARD like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_ADDRESS like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_STANDARD_HI1 like '%" + filtro + "%' or" + ALIAS
				+ ".CSP_HOST_ALIAS_HI1 like '%" + filtro + "%' ";
	}

	public CspsBean toBean() throws RdhiDAOException {
		try {
			CspsBean obj = new CspsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}
	
	/**
	 * Query para cargar los csps filtrados por configuracion
	 * @return
	 */
	public String getConfigCspQuery() {
		String query = this.getQuerySelectAllData()+" INNER JOIN Co004_Module_csp_config ON CSPS.CSP_ID = CO004_CSP_ID AND CO004_CO003_ID = :CO004_CO003_ID";
		return query;
	}

}
