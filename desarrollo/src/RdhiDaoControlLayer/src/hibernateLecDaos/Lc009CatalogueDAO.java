// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc009CatalogueBean;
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

public class Lc009CatalogueDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC009_CATALOGUE";
	public static final String ALIAS = "lc009_catalogue";

	public static final String PRIMARY_KEY_COLUMN_NAME = "LC009_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private long LC009_ID;
	private long LC009_CATALOG_TYPE_ID;
	private String LC009_CATALOG_VALUE;
	private String LC009_CATALOG_SHOW;
	private String LC009_CATALOG_DESC;
	private long LC009_IN_FIELD_TYP_ID;
	private long LC009_SERVICE_ID;
	private long LC009_SERVICE_BLOCK_ID;
	private long LC009_DATA_CATEGORY_ID;
	private long LC009_QUERY_TYPE_ID;
	private long LC009_REQ_FIELD_TYPE_ID;
	private long LC009_REQ_RSP_DATA_TYPE_ID;
	private String LC009_CATALOGUE_CODE;

	public Lc009CatalogueDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc009CatalogueDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc009CatalogueDAO(String dbConnection, long LC009_ID, long LC009_CATALOG_TYPE_ID) {
		super(dbConnection);
		this.LC009_ID = LC009_ID;
		this.LC009_CATALOG_TYPE_ID = LC009_CATALOG_TYPE_ID;
	}

	public Lc009CatalogueDAO(String dbConnection, long LC009_ID, long LC009_CATALOG_TYPE_ID, String LC009_CATALOG_VALUE,
			String LC009_CATALOG_SHOW, String LC009_CATALOG_DESC, long LC009_IN_FIELD_TYP_ID, long LC009_SERVICE_ID,
			long LC009_SERVICE_BLOCK_ID, long LC009_DATA_CATEGORY_ID, long LC009_QUERY_TYPE_ID,
			long LC009_REQ_FIELD_TYPE_ID, long LC009_REQ_RSP_DATA_TYPE_ID, String LC009_CATALOGUE_CODE) {
		super(dbConnection);
		this.LC009_ID = LC009_ID;
		this.LC009_CATALOG_TYPE_ID = LC009_CATALOG_TYPE_ID;
		this.LC009_CATALOG_VALUE = LC009_CATALOG_VALUE;
		this.LC009_CATALOG_SHOW = LC009_CATALOG_SHOW;
		this.LC009_CATALOG_DESC = LC009_CATALOG_DESC;
		this.LC009_IN_FIELD_TYP_ID = LC009_IN_FIELD_TYP_ID;
		this.LC009_SERVICE_ID = LC009_SERVICE_ID;
		this.LC009_SERVICE_BLOCK_ID = LC009_SERVICE_BLOCK_ID;
		this.LC009_DATA_CATEGORY_ID = LC009_DATA_CATEGORY_ID;
		this.LC009_QUERY_TYPE_ID = LC009_QUERY_TYPE_ID;
		this.LC009_REQ_FIELD_TYPE_ID = LC009_REQ_FIELD_TYPE_ID;
		this.LC009_REQ_RSP_DATA_TYPE_ID = LC009_REQ_RSP_DATA_TYPE_ID;
		this.LC009_CATALOGUE_CODE = LC009_CATALOGUE_CODE;
	}

	public long getLC009_ID() {
		return LC009_ID;
	}

	public void setLC009_ID(long LC009_ID) {
		this.LC009_ID = LC009_ID;
	}

	public long getLC009_CATALOG_TYPE_ID() {
		return LC009_CATALOG_TYPE_ID;
	}

	public void setLC009_CATALOG_TYPE_ID(long LC009_CATALOG_TYPE_ID) {
		this.LC009_CATALOG_TYPE_ID = LC009_CATALOG_TYPE_ID;
	}

	public String getLC009_CATALOG_VALUE() {
		return Utiles.esNulo(LC009_CATALOG_VALUE);
	}

	public void setLC009_CATALOG_VALUE(String LC009_CATALOG_VALUE) {
		this.LC009_CATALOG_VALUE = LC009_CATALOG_VALUE;
	}

	public String getLC009_CATALOG_SHOW() {
		return Utiles.esNulo(LC009_CATALOG_SHOW);
	}

	public void setLC009_CATALOG_SHOW(String LC009_CATALOG_SHOW) {
		this.LC009_CATALOG_SHOW = LC009_CATALOG_SHOW;
	}

	public String getLC009_CATALOG_DESC() {
		return Utiles.esNulo(LC009_CATALOG_DESC);
	}

	public void setLC009_CATALOG_DESC(String LC009_CATALOG_DESC) {
		this.LC009_CATALOG_DESC = LC009_CATALOG_DESC;
	}

	public long getLC009_IN_FIELD_TYP_ID() {
		return LC009_IN_FIELD_TYP_ID;
	}

	public void setLC009_IN_FIELD_TYP_ID(long LC009_IN_FIELD_TYP_ID) {
		this.LC009_IN_FIELD_TYP_ID = LC009_IN_FIELD_TYP_ID;
	}

	public long getLC009_SERVICE_ID() {
		return LC009_SERVICE_ID;
	}

	public void setLC009_SERVICE_ID(long LC009_SERVICE_ID) {
		this.LC009_SERVICE_ID = LC009_SERVICE_ID;
	}

	public long getLC009_SERVICE_BLOCK_ID() {
		return LC009_SERVICE_BLOCK_ID;
	}

	public void setLC009_SERVICE_BLOCK_ID(long LC009_SERVICE_BLOCK_ID) {
		this.LC009_SERVICE_BLOCK_ID = LC009_SERVICE_BLOCK_ID;
	}

	public long getLC009_DATA_CATEGORY_ID() {
		return LC009_DATA_CATEGORY_ID;
	}

	public void setLC009_DATA_CATEGORY_ID(long LC009_DATA_CATEGORY_ID) {
		this.LC009_DATA_CATEGORY_ID = LC009_DATA_CATEGORY_ID;
	}

	public long getLC009_QUERY_TYPE_ID() {
		return LC009_QUERY_TYPE_ID;
	}

	public void setLC009_QUERY_TYPE_ID(long LC009_QUERY_TYPE_ID) {
		this.LC009_QUERY_TYPE_ID = LC009_QUERY_TYPE_ID;
	}

	public long getLC009_REQ_FIELD_TYPE_ID() {
		return LC009_REQ_FIELD_TYPE_ID;
	}

	public void setLC009_REQ_FIELD_TYPE_ID(long LC009_REQ_FIELD_TYPE_ID) {
		this.LC009_REQ_FIELD_TYPE_ID = LC009_REQ_FIELD_TYPE_ID;
	}

	public long getLC009_REQ_RSP_DATA_TYPE_ID() {
		return LC009_REQ_RSP_DATA_TYPE_ID;
	}

	public void setLC009_REQ_RSP_DATA_TYPE_ID(long LC009_REQ_RSP_DATA_TYPE_ID) {
		this.LC009_REQ_RSP_DATA_TYPE_ID = LC009_REQ_RSP_DATA_TYPE_ID;
	}

	public String getLC009_CATALOGUE_CODE() {
		return Utiles.esNulo(LC009_CATALOGUE_CODE);
	}

	public void setLC009_CATALOGUE_CODE(String LC009_CATALOGUE_CODE) {
		this.LC009_CATALOGUE_CODE = LC009_CATALOGUE_CODE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC009_ID = r.getLong("LC009_ID");
			LC009_CATALOG_TYPE_ID = r.getLong("LC009_CATALOG_TYPE_ID");
			LC009_CATALOG_VALUE = r.getString("LC009_CATALOG_VALUE");
			LC009_CATALOG_SHOW = r.getString("LC009_CATALOG_SHOW");
			LC009_CATALOG_DESC = r.getString("LC009_CATALOG_DESC");
			LC009_IN_FIELD_TYP_ID = r.getLong("LC009_IN_FIELD_TYP_ID");
			LC009_SERVICE_ID = r.getLong("LC009_SERVICE_ID");
			LC009_SERVICE_BLOCK_ID = r.getLong("LC009_SERVICE_BLOCK_ID");
			LC009_DATA_CATEGORY_ID = r.getLong("LC009_DATA_CATEGORY_ID");
			LC009_QUERY_TYPE_ID = r.getLong("LC009_QUERY_TYPE_ID");
			LC009_REQ_FIELD_TYPE_ID = r.getLong("LC009_REQ_FIELD_TYPE_ID");
			LC009_REQ_RSP_DATA_TYPE_ID = r.getLong("LC009_REQ_RSP_DATA_TYPE_ID");
			LC009_CATALOGUE_CODE = r.getString("LC009_CATALOGUE_CODE");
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
			if (jsonData.has("LC009_ID")) {
				LC009_ID = jsonData.getLong("LC009_ID");
			}

			if (jsonData.has("LC009_CATALOG_TYPE_ID")) {
				LC009_CATALOG_TYPE_ID = jsonData.getLong("LC009_CATALOG_TYPE_ID");
			}

			if (jsonData.has("LC009_CATALOG_VALUE")) {
				LC009_CATALOG_VALUE = jsonData.getString("LC009_CATALOG_VALUE");
			}

			if (jsonData.has("LC009_CATALOG_SHOW")) {
				LC009_CATALOG_SHOW = jsonData.getString("LC009_CATALOG_SHOW");
			}

			if (jsonData.has("LC009_CATALOG_DESC")) {
				LC009_CATALOG_DESC = jsonData.getString("LC009_CATALOG_DESC");
			}

			if (jsonData.has("LC009_IN_FIELD_TYP_ID")) {
				LC009_IN_FIELD_TYP_ID = jsonData.getLong("LC009_IN_FIELD_TYP_ID");
			}

			if (jsonData.has("LC009_SERVICE_ID")) {
				LC009_SERVICE_ID = jsonData.getLong("LC009_SERVICE_ID");
			}

			if (jsonData.has("LC009_SERVICE_BLOCK_ID")) {
				LC009_SERVICE_BLOCK_ID = jsonData.getLong("LC009_SERVICE_BLOCK_ID");
			}

			if (jsonData.has("LC009_DATA_CATEGORY_ID")) {
				LC009_DATA_CATEGORY_ID = jsonData.getLong("LC009_DATA_CATEGORY_ID");
			}

			if (jsonData.has("LC009_QUERY_TYPE_ID")) {
				LC009_QUERY_TYPE_ID = jsonData.getLong("LC009_QUERY_TYPE_ID");
			}

			if (jsonData.has("LC009_REQ_FIELD_TYPE_ID")) {
				LC009_REQ_FIELD_TYPE_ID = jsonData.getLong("LC009_REQ_FIELD_TYPE_ID");
			}

			if (jsonData.has("LC009_REQ_RSP_DATA_TYPE_ID")) {
				LC009_REQ_RSP_DATA_TYPE_ID = jsonData.getLong("LC009_REQ_RSP_DATA_TYPE_ID");
			}

			if (jsonData.has("LC009_CATALOGUE_CODE")) {
				LC009_CATALOGUE_CODE = jsonData.getString("LC009_CATALOGUE_CODE");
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

		String[] var = { "LC009_ID" };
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
				+ " ( LC009_CATALOG_TYPE_ID, LC009_CATALOG_VALUE, LC009_CATALOG_SHOW, LC009_CATALOG_DESC, LC009_IN_FIELD_TYP_ID, LC009_SERVICE_ID, LC009_SERVICE_BLOCK_ID, LC009_DATA_CATEGORY_ID, LC009_QUERY_TYPE_ID, LC009_REQ_FIELD_TYPE_ID, LC009_REQ_RSP_DATA_TYPE_ID, LC009_CATALOGUE_CODE ) Values ( :LC009_CATALOG_TYPE_ID, :LC009_CATALOG_VALUE, :LC009_CATALOG_SHOW, :LC009_CATALOG_DESC, :LC009_IN_FIELD_TYP_ID, :LC009_SERVICE_ID, :LC009_SERVICE_BLOCK_ID, :LC009_DATA_CATEGORY_ID, :LC009_QUERY_TYPE_ID, :LC009_REQ_FIELD_TYPE_ID, :LC009_REQ_RSP_DATA_TYPE_ID, :LC009_CATALOGUE_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA
				+ " ( LC009_ID, LC009_CATALOG_TYPE_ID, LC009_CATALOG_VALUE, LC009_CATALOG_SHOW, LC009_CATALOG_DESC, LC009_IN_FIELD_TYP_ID, LC009_SERVICE_ID, LC009_SERVICE_BLOCK_ID, LC009_DATA_CATEGORY_ID, LC009_QUERY_TYPE_ID, LC009_REQ_FIELD_TYPE_ID, LC009_REQ_RSP_DATA_TYPE_ID, LC009_CATALOGUE_CODE ) Values ( :LC009_ID, :LC009_CATALOG_TYPE_ID, :LC009_CATALOG_VALUE, :LC009_CATALOG_SHOW, :LC009_CATALOG_DESC, :LC009_IN_FIELD_TYP_ID, :LC009_SERVICE_ID, :LC009_SERVICE_BLOCK_ID, :LC009_DATA_CATEGORY_ID, :LC009_QUERY_TYPE_ID, :LC009_REQ_FIELD_TYPE_ID, :LC009_REQ_RSP_DATA_TYPE_ID, :LC009_CATALOGUE_CODE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where LC009_ID=:LC009_ID ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + ALIAS + ".LC009_ID=:LC009_ID ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + ALIAS + ".LC009_ID=:LC009_ID," + ALIAS
				+ ".LC009_CATALOG_TYPE_ID= :LC009_CATALOG_TYPE_ID ," + ALIAS
				+ ".LC009_CATALOG_VALUE= :LC009_CATALOG_VALUE ," + ALIAS + ".LC009_CATALOG_SHOW= :LC009_CATALOG_SHOW ,"
				+ ALIAS + ".LC009_CATALOG_DESC= :LC009_CATALOG_DESC ," + ALIAS
				+ ".LC009_IN_FIELD_TYP_ID= :LC009_IN_FIELD_TYP_ID ," + ALIAS + ".LC009_SERVICE_ID= :LC009_SERVICE_ID ,"
				+ ALIAS + ".LC009_SERVICE_BLOCK_ID= :LC009_SERVICE_BLOCK_ID ," + ALIAS
				+ ".LC009_DATA_CATEGORY_ID= :LC009_DATA_CATEGORY_ID ," + ALIAS
				+ ".LC009_QUERY_TYPE_ID= :LC009_QUERY_TYPE_ID ," + ALIAS
				+ ".LC009_REQ_FIELD_TYPE_ID= :LC009_REQ_FIELD_TYPE_ID ," + ALIAS
				+ ".LC009_REQ_RSP_DATA_TYPE_ID= :LC009_REQ_RSP_DATA_TYPE_ID ," + ALIAS
				+ ".LC009_CATALOGUE_CODE= :LC009_CATALOGUE_CODE " + " where " + ALIAS + ".LC009_ID=:LC009_ID ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc009CatalogueBean
	 */
	public Lc009CatalogueBean toBean() throws RdhiDAOException {
		try {
			Lc009CatalogueBean obj = new Lc009CatalogueBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
