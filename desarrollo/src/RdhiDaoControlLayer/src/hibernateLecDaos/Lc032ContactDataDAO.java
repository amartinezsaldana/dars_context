// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc032ContactDataBean;
import org.apache.commons.beanutils.BeanUtils;

import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class Lc032ContactDataDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC032_CONTACT_DATA";
	public static final String ALIAS = "lc032_contact_data";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC032_LC003_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC032_LC003_ID;
	private String LC032_CONTACT_PHONE;
	private String LC032_CONTACT_EMAIL;

	public Lc032ContactDataDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc032ContactDataDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc032ContactDataDAO(String dbConnection, long LC032_LC003_ID) {
		super(dbConnection);
		this.LC032_LC003_ID = LC032_LC003_ID;
	}

	public Lc032ContactDataDAO(String dbConnection, long LC032_LC003_ID, String LC032_CONTACT_PHONE,
			String LC032_CONTACT_EMAIL) {
		super(dbConnection);
		this.LC032_LC003_ID = LC032_LC003_ID;
		this.LC032_CONTACT_PHONE = LC032_CONTACT_PHONE;
		this.LC032_CONTACT_EMAIL = LC032_CONTACT_EMAIL;
	}

	public long getLC032_LC003_ID() {
		return LC032_LC003_ID;
	}

	public void setLC032_LC003_ID(long LC032_LC003_ID) {
		this.LC032_LC003_ID = LC032_LC003_ID;
	}

	public String getLC032_CONTACT_PHONE() {
		return Utiles.esNulo(LC032_CONTACT_PHONE);
	}

	public void setLC032_CONTACT_PHONE(String LC032_CONTACT_PHONE) {
		this.LC032_CONTACT_PHONE = LC032_CONTACT_PHONE;
	}

	public String getLC032_CONTACT_EMAIL() {
		return Utiles.esNulo(LC032_CONTACT_EMAIL);
	}

	public void setLC032_CONTACT_EMAIL(String LC032_CONTACT_EMAIL) {
		this.LC032_CONTACT_EMAIL = LC032_CONTACT_EMAIL;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC032_LC003_ID = r.getLong("LC032_LC003_ID");
			LC032_CONTACT_PHONE = r.getString("LC032_CONTACT_PHONE");
			LC032_CONTACT_EMAIL = r.getString("LC032_CONTACT_EMAIL");
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de " + this.getClass().getName());
		}
	}

	/**  
	* Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
	*/
	public void loadJson(JSONObject jsonData) throws RdhiDAOException {
		try {
			if (jsonData.has("LC032_LC003_ID")) {
				LC032_LC003_ID = jsonData.getLong("LC032_LC003_ID");
			}

			if (jsonData.has("LC032_CONTACT_PHONE")) {
				LC032_CONTACT_PHONE = jsonData.getString("LC032_CONTACT_PHONE");
			}

			if (jsonData.has("LC032_CONTACT_EMAIL")) {
				LC032_CONTACT_EMAIL = jsonData.getString("LC032_CONTACT_EMAIL");
			}

		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de " + this.getClass().getName());
		}
	}

	/**
	* 
	* @return 
	*/
	public String[] getPkColumnNames() {

		String[] var = { "LC032_LC003_ID" };
		return var;
	}

	/**
	* Funcion quedevolverá la estructura necesaria para poder realizar las querys a través de spring
	* No deberíamos utilizarla manualmente nunca
	* 
	* @return 
	*/
	protected SqlParameterSource getSqlParameterSource() {
		SqlParameterSource namedParameters = new BeanPropertySqlParameterSource(this);
		return namedParameters;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase sin utilizar los ids. Esta query esta pensada para las tablas que tienen
	* una clave secuencial autogenerada. no enviamos el id y es la bd la que la genera
	* 
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsert() {
		insert = "Insert into " + TABLA
				+ " ( LC032_CONTACT_PHONE, LC032_CONTACT_EMAIL ) Values ( :LC032_CONTACT_PHONE, :LC032_CONTACT_EMAIL )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC032_LC003_ID, LC032_CONTACT_PHONE, LC032_CONTACT_EMAIL ) Values ( :LC032_LC003_ID, :LC032_CONTACT_PHONE, :LC032_CONTACT_EMAIL )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC032_LC003_ID=:LC032_LC003_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".LC032_LC003_ID=:LC032_LC003_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC032_LC003_ID=:LC032_LC003_ID," + ALIAS
				+ ".LC032_CONTACT_PHONE= :LC032_CONTACT_PHONE ," + ALIAS + ".LC032_CONTACT_EMAIL= :LC032_CONTACT_EMAIL "
				+ " where " + ALIAS + ".LC032_LC003_ID=:LC032_LC003_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc032ContactDataBean
	 */
	public Lc032ContactDataBean toBean() throws RdhiDAOException {
		try {
			Lc032ContactDataBean obj = new Lc032ContactDataBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
