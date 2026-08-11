// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.SgiInfoPathBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class SgiInfoPathDAO extends AbstractDAO {

	public static final String TABLA = "SGI_INFO_PATH";
	public static final String ALIAS = "sgi_info_path";
	public static final String PRIMARY_KEY_COLUMN_NAME = "SGI_INFO_PATH_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int SGI_INFO_PATH_ID;
	private int SGI_INFO_FTP_ID;
	private String SGI_PATH_STRING;
	private int SGI_PATH_TYPE_ID;

	public SgiInfoPathDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public SgiInfoPathDAO(int SGI_INFO_PATH_ID, int SGI_PATH_TYPE_ID) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.SGI_INFO_PATH_ID = SGI_INFO_PATH_ID;
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public SgiInfoPathDAO(int SGI_INFO_PATH_ID, int SGI_INFO_FTP_ID,
			String SGI_PATH_STRING, int SGI_PATH_TYPE_ID) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.SGI_INFO_PATH_ID = SGI_INFO_PATH_ID;
		this.SGI_INFO_FTP_ID = SGI_INFO_FTP_ID;
		this.SGI_PATH_STRING = SGI_PATH_STRING;
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public int getSGI_INFO_PATH_ID() {
		return SGI_INFO_PATH_ID;
	}

	public void setSGI_INFO_PATH_ID(int SGI_INFO_PATH_ID) {
		this.SGI_INFO_PATH_ID = SGI_INFO_PATH_ID;
	}

	public int getSGI_INFO_FTP_ID() {
		return SGI_INFO_FTP_ID;
	}

	public void setSGI_INFO_FTP_ID(int SGI_INFO_FTP_ID) {
		this.SGI_INFO_FTP_ID = SGI_INFO_FTP_ID;
	}

	public String getSGI_PATH_STRING() {
		return Utiles.esNulo(SGI_PATH_STRING);
	}

	public void setSGI_PATH_STRING(String SGI_PATH_STRING) {
		this.SGI_PATH_STRING = SGI_PATH_STRING;
	}

	public int getSGI_PATH_TYPE_ID() {
		return SGI_PATH_TYPE_ID;
	}

	public void setSGI_PATH_TYPE_ID(int SGI_PATH_TYPE_ID) {
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			SGI_INFO_PATH_ID = r.getInt("SGI_INFO_PATH_ID");
			SGI_INFO_FTP_ID = r.getInt("SGI_INFO_FTP_ID");
			SGI_PATH_STRING = r.getString("SGI_PATH_STRING");
			SGI_PATH_TYPE_ID = r.getInt("SGI_PATH_TYPE_ID");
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
			if (jsonData.containsKey(SGI_INFO_PATH_ID)) {
				SGI_INFO_PATH_ID = jsonData.getInt("SGI_INFO_PATH_ID");
			}
			if (jsonData.containsKey(SGI_INFO_FTP_ID)) {
				SGI_INFO_FTP_ID = jsonData.getInt("SGI_INFO_FTP_ID");
			}
			if (jsonData.containsKey(SGI_PATH_STRING)) {
				SGI_PATH_STRING = jsonData.getString("SGI_PATH_STRING");
			}
			if (jsonData.containsKey(SGI_PATH_TYPE_ID)) {
				SGI_PATH_TYPE_ID = jsonData.getInt("SGI_PATH_TYPE_ID");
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
				+ " ( SGI_INFO_PATH_ID, SGI_INFO_FTP_ID, SGI_PATH_STRING, SGI_PATH_TYPE_ID ) Values ( :SGI_INFO_PATH_ID, :SGI_INFO_FTP_ID, :SGI_PATH_STRING, :SGI_PATH_TYPE_ID )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".SGI_INFO_PATH_ID=:SGI_INFO_PATH_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".SGI_INFO_PATH_ID= :SGI_INFO_PATH_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".SGI_INFO_PATH_ID= :SGI_INFO_PATH_ID ," + ALIAS
				+ ".SGI_INFO_FTP_ID= :SGI_INFO_FTP_ID ," + ALIAS
				+ ".SGI_PATH_STRING= :SGI_PATH_STRING ," + ALIAS
				+ ".SGI_PATH_TYPE_ID= :SGI_PATH_TYPE_ID " + " where " + ALIAS
				+ ".SGI_INFO_PATH_ID= :SGI_INFO_PATH_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".SGI_INFO_PATH_ID like '%" + filtro
				+ "%' or" + ALIAS + ".SGI_INFO_FTP_ID like '%" + filtro
				+ "%' or" + ALIAS + ".SGI_PATH_STRING like '%" + filtro
				+ "%' or" + ALIAS + ".SGI_PATH_TYPE_ID like '%" + filtro
				+ "%' ";
	}

	public SgiInfoPathBean toBean() throws RdhiDAOException {
		try {
			SgiInfoPathBean obj = new SgiInfoPathBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
