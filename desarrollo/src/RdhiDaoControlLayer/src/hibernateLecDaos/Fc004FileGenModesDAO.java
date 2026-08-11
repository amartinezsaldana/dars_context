// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import hibernateLecBeans.Fc004FileGenModesBean;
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

public class Fc004FileGenModesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "FC004_FILE_GEN_MODES";
	public static final String ALIAS = "fc004_file_gen_modes";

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

	private Fc004FileGenModesDAOID id;
	private long FC004_CSP_INFO_VALUE;

	public Fc004FileGenModesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public Fc004FileGenModesDAO(String dbConnection) {
		super(dbConnection);
	}

	public Fc004FileGenModesDAO(String dbConnection, Fc004FileGenModesDAOID id, long FC004_CSP_INFO_VALUE) {
		super(dbConnection);
		this.id = id;
		this.FC004_CSP_INFO_VALUE = FC004_CSP_INFO_VALUE;
	}

	public Fc004FileGenModesDAOID getId() {
		return id;
	}

	public void setId(Fc004FileGenModesDAOID id) {
		this.id = id;
	}

	public long getFC004_CSP_INFO_VALUE() {
		return FC004_CSP_INFO_VALUE;
	}

	public void setFC004_CSP_INFO_VALUE(long FC004_CSP_INFO_VALUE) {
		this.FC004_CSP_INFO_VALUE = FC004_CSP_INFO_VALUE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			id.load(r);
			FC004_CSP_INFO_VALUE = r.getLong("FC004_CSP_INFO_VALUE");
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

			if (jsonData.has("FC004_CSP_INFO_VALUE")) {
				FC004_CSP_INFO_VALUE = jsonData.getLong("FC004_CSP_INFO_VALUE");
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
		namedParameters.addValue("FC004_CSP_INFO_VALUE", getFC004_CSP_INFO_VALUE());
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
		insert = "Insert into " + TABLA + " ( FC004_CSP_INFO_VALUE ) Values ( :FC004_CSP_INFO_VALUE )";
		return insert;
	}

	/**
	* Método que devuelve la query necesaria para la inserción de un objeto de
	* esta clase incluyendo el insert del ID.
	* @return Consulta sql por la que insertará el objeto en base de datos.
	*/
	public String getInsertWithId() {
		insert = "Insert into " + TABLA + " ( " + id.getCompositeIdParamsList() + ", FC004_CSP_INFO_VALUE ) Values ( "
				+ id.getCompositeIdBindParamsList() + ", :FC004_CSP_INFO_VALUE )";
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
				+ ".FC004_CSP_INFO_VALUE= :FC004_CSP_INFO_VALUE " + " where " + id.getCompositeIdWhereWithAlias() + " ";
		return update;
	}

	/**
	 * Funcion encargada de convertir el DAO en un objeto bean, y devolverlo.
	 * @return Fc004FileGenModesBean
	 */
	public Fc004FileGenModesBean toBean() throws RdhiDAOException {
		try {
			Fc004FileGenModesBean obj = new Fc004FileGenModesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			//WriteLog.error(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de " + this.getClass().getName());
		}
	}

}
