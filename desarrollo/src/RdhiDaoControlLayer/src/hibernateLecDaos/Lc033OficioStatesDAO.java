// Generated 12-nov-2019 16:41:11 by Hibernate Tools 4.0.1.Final
package hibernateLecDaos;



import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;
import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import hibernateLecBeans.Lc033OficioStatesBean;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class Lc033OficioStatesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC033_OFICIO_STATES";
	public static final String ALIAS = "lc033_oficio_states";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC033_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC033_ID;
	private String LC033_STATE_NAME;
	private String LC033_STATE_DESC;

	public Lc033OficioStatesDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}

	public Lc033OficioStatesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc033OficioStatesDAO(String dbConnection, long LC033_ID) {
		super(dbConnection);
		this.LC033_ID = LC033_ID;
	}

	public Lc033OficioStatesDAO(String dbConnection, long LC033_ID, String LC033_STATE_NAME, String LC033_STATE_DESC) {
		super(dbConnection);
		this.LC033_ID = LC033_ID;
		this.LC033_STATE_NAME = LC033_STATE_NAME;
		this.LC033_STATE_DESC = LC033_STATE_DESC;
	}

	public long getLC033_ID() {
		return LC033_ID;
	}

	public void setLC033_ID(long LC033_ID) {
		this.LC033_ID = LC033_ID;
	}

	public String getLC033_STATE_NAME() {
		return Utiles.esNulo(LC033_STATE_NAME);
	}

	public void setLC033_STATE_NAME(String LC033_STATE_NAME) {
		this.LC033_STATE_NAME = LC033_STATE_NAME;
	}

	public String getLC033_STATE_DESC() {
		return Utiles.esNulo(LC033_STATE_DESC);
	}

	public void setLC033_STATE_DESC(String LC033_STATE_DESC) {
		this.LC033_STATE_DESC = LC033_STATE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC033_ID = r.getLong("LC033_ID");
			LC033_STATE_NAME = r.getString("LC033_STATE_NAME");
			LC033_STATE_DESC = r.getString("LC033_STATE_DESC");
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
			if (jsonData.has("LC033_ID")) {
				LC033_ID = jsonData.getLong("LC033_ID");
			}

			if (jsonData.has("LC033_STATE_NAME")) {
				LC033_STATE_NAME = jsonData.getString("LC033_STATE_NAME");
			}

			if (jsonData.has("LC033_STATE_DESC")) {
				LC033_STATE_DESC = jsonData.getString("LC033_STATE_DESC");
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

		String[] var = { "LC033_ID" };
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
				+ " ( LC033_STATE_NAME, LC033_STATE_DESC ) Values ( :LC033_STATE_NAME, :LC033_STATE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC033_ID, LC033_STATE_NAME, LC033_STATE_DESC ) Values ( :LC033_ID, :LC033_STATE_NAME, :LC033_STATE_DESC )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC033_ID=:LC033_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC033_ID=:LC033_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC033_ID=:LC033_ID," + ALIAS
				+ ".LC033_STATE_NAME= :LC033_STATE_NAME ," + ALIAS + ".LC033_STATE_DESC= :LC033_STATE_DESC " + " where "
				+ ALIAS + ".LC033_ID=:LC033_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc033OficioStatesBean
	 */
	public Lc033OficioStatesBean toBean() throws RdhiDAOException {
		try {
			Lc033OficioStatesBean obj = new Lc033OficioStatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
