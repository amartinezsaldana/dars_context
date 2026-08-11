// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;

//import utilities.WriteLog;
public class Lc006PermissionsDAOID

{

	public static final String TABLA = "LC006_PERMISSIONS";
	public static final String ALIAS = "lc006_permissions";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private long LC006_USER_ID;
	private long LC006_LC003_ID;

	public long getLC006_USER_ID() {
		return LC006_USER_ID;
	}

	public void setLC006_USER_ID(long LC006_USER_ID) {
		this.LC006_USER_ID = LC006_USER_ID;
	}

	public long getLC006_LC003_ID() {
		return LC006_LC003_ID;
	}

	public void setLC006_LC003_ID(long LC006_LC003_ID) {
		this.LC006_LC003_ID = LC006_LC003_ID;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof Lc006PermissionsDAOID))
			return false;
		Lc006PermissionsDAOID castOther = (Lc006PermissionsDAOID) other;

		return (this.getLC006_USER_ID() == castOther.getLC006_USER_ID())
				&& (this.getLC006_LC003_ID() == castOther.getLC006_LC003_ID());
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (int) this.getLC006_USER_ID();
		result = 37 * result + (int) this.getLC006_LC003_ID();
		return result;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC006_USER_ID = r.getLong("LC006_USER_ID");
			LC006_LC003_ID = r.getLong("LC006_LC003_ID");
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
			if (jsonData.has("LC006_USER_ID")) {
				LC006_USER_ID = jsonData.getLong("LC006_USER_ID");
			}

			if (jsonData.has("LC006_LC003_ID")) {
				LC006_LC003_ID = jsonData.getLong("LC006_LC003_ID");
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
	public String[] getCompositePkColumnNames() {
		String[] var = { "LC006_USER_ID", "LC006_LC003_ID" };
		return var;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithAlias() {

		String where = " " + ALIAS + ".LC006_USER_ID = :LC006_USER_ID AND " + ALIAS
				+ ".LC006_LC003_ID = :LC006_LC003_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithoutAlias() {

		String where = " LC006_USER_ID = :LC006_USER_ID AND LC006_LC003_ID = :LC006_LC003_ID ";
		return where;
	}

	/**
	* Método que devuelve el update de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdUpdateWithoutAlias() {

		String where = " LC006_USER_ID = :LC006_USER_ID , LC006_LC003_ID = :LC006_LC003_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdParamsList() {

		String list = " LC006_USER_ID, LC006_LC003_ID ";
		return list;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdBindParamsList() {

		String list = " :LC006_USER_ID, :LC006_LC003_ID ";
		return list;
	}

	/**
	* 
	* @return 
	*/
	public MapSqlParameterSource getCompositeSqlParameterSource() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();

		namedParameters.addValue("LC006_USER_ID", getLC006_USER_ID());
		namedParameters.addValue("LC006_LC003_ID", getLC006_LC003_ID());

		return namedParameters;
	}

}
