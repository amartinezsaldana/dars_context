// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Lc010CspsImpCrBean;
import org.apache.commons.beanutils.BeanUtils;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;
//import utilities.WriteLog;
import utilities.DAOs.AbstractDAO;

public class Lc010CspsImpCrDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "LC010_CSPS_IMP_CR";
	public static final String ALIAS = "lc010_csps_imp_cr";

	public static final String PRIMARY_KEY_COLUMN_NAME = "Id";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private Lc010CspsImpCrDAOID id;
	private long LC010_IMPLEMENTS;

	public Lc010CspsImpCrDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Lc010CspsImpCrDAO(String dbConnection) {
		super(dbConnection);
	}

	public Lc010CspsImpCrDAO(String dbConnection, Lc010CspsImpCrDAOID id) {
		super(dbConnection);
		this.id = id;
	}

	public Lc010CspsImpCrDAO(String dbConnection, Lc010CspsImpCrDAOID id, long LC010_IMPLEMENTS) {
		super(dbConnection);
		this.id = id;
		this.LC010_IMPLEMENTS = LC010_IMPLEMENTS;
	}

	public Lc010CspsImpCrDAOID getId() {
		return id;
	}

	public void setId(Lc010CspsImpCrDAOID id) {
		this.id = id;
	}

	public long getLC010_IMPLEMENTS() {
		return LC010_IMPLEMENTS;
	}

	public void setLC010_IMPLEMENTS(long LC010_IMPLEMENTS) {
		this.LC010_IMPLEMENTS = LC010_IMPLEMENTS;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			id.load(r);
			LC010_IMPLEMENTS = r.getLong("LC010_IMPLEMENTS");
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
			id.loadJson(jsonData);

			if (jsonData.has("LC010_IMPLEMENTS")) {
				LC010_IMPLEMENTS = jsonData.getLong("LC010_IMPLEMENTS");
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

		String[] var = id.getCompositePkColumnNames();
		return var;
	}

	/**
	* Funcion quedevolverá la estructura necesaria para poder realizar las querys a través de spring
	* No deberíamos utilizarla manualmente nunca
	* 
	* @return 
	*/
	protected SqlParameterSource getSqlParameterSource() {
		MapSqlParameterSource namedParameters = id.getCompositeSqlParameterSource();
		namedParameters.addValue("LC010_IMPLEMENTS", getLC010_IMPLEMENTS());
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
		insert = "Insert into " + TABLA + " ( LC010_IMPLEMENTS ) Values ( :LC010_IMPLEMENTS )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( " + id.getCompositeIdParamsList() + ", LC010_IMPLEMENTS ) Values ( "
				+ id.getCompositeIdBindParamsList() + ", :LC010_IMPLEMENTS )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la eliminación de un objeto de
	* esta clase.
	* @return Consulta sql por la que borrará el objeto en base de datos.
	*/
	public String getDelete() {
		delete = "Delete from " + TABLA + " where " + id.getCompositeIdWhereWithoutAlias() + " ";
		return delete;
	}

	/**
	* Método que devuelve la query necesaria para la selección de un objeto de
	* esta clase.
	* @return Consulta sql por la que se seleccionará el objeto en base de datos.
	*/
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS + " where " + id.getCompositeIdWhereWithAlias()
				+ " ";
		return select;
	}

	/**
	* Método que devuelve la query necesaria para la actualización de un objeto de
	* esta clase.
	* @return Consulta sql por la que actualizará el objeto en base de datos.
	*/
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " + id.getCompositeIdUpdateWithoutAlias() + "," + ALIAS
				+ ".LC010_IMPLEMENTS= :LC010_IMPLEMENTS " + " where " + id.getCompositeIdWhereWithAlias() + " ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Lc010CspsImpCrBean
	 */
	public Lc010CspsImpCrBean toBean() throws RdhiDAOException {
		try {
			Lc010CspsImpCrBean obj = new Lc010CspsImpCrBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
