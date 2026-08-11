// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;

//import utilities.WriteLog;
public class Co004ModuleCspConfigDAOID

{

	public static final String TABLA = "CO004_MODULE_CSP_CONFIG";
	public static final String ALIAS = "co004_module_csp_config";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private long CO004_CO003_ID;
	private long CO004_CSP_ID;

	public long getCO004_CO003_ID() {
		return CO004_CO003_ID;
	}

	public void setCO004_CO003_ID(long CO004_CO003_ID) {
		this.CO004_CO003_ID = CO004_CO003_ID;
	}

	public long getCO004_CSP_ID() {
		return CO004_CSP_ID;
	}

	public void setCO004_CSP_ID(long CO004_CSP_ID) {
		this.CO004_CSP_ID = CO004_CSP_ID;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof Co004ModuleCspConfigDAOID))
			return false;
		Co004ModuleCspConfigDAOID castOther = (Co004ModuleCspConfigDAOID) other;

		return (this.getCO004_CO003_ID() == castOther.getCO004_CO003_ID())
				&& (this.getCO004_CSP_ID() == castOther.getCO004_CSP_ID());
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (int) this.getCO004_CO003_ID();
		result = 37 * result + (int) this.getCO004_CSP_ID();
		return result;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CO004_CO003_ID = r.getLong("CO004_CO003_ID");
			CO004_CSP_ID = r.getLong("CO004_CSP_ID");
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
			if (jsonData.has("CO004_CO003_ID")) {
				CO004_CO003_ID = jsonData.getLong("CO004_CO003_ID");
			}

			if (jsonData.has("CO004_CSP_ID")) {
				CO004_CSP_ID = jsonData.getLong("CO004_CSP_ID");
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
		String[] var = { "CO004_CO003_ID", "CO004_CSP_ID" };
		return var;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithAlias() {

		String where = " " + ALIAS + ".CO004_CO003_ID = :CO004_CO003_ID AND " + ALIAS
				+ ".CO004_CSP_ID = :CO004_CSP_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithoutAlias() {

		String where = " CO004_CO003_ID = :CO004_CO003_ID AND CO004_CSP_ID = :CO004_CSP_ID ";
		return where;
	}

	/**
	* Método que devuelve el update de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdUpdateWithoutAlias() {

		String where = " CO004_CO003_ID = :CO004_CO003_ID , CO004_CSP_ID = :CO004_CSP_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdParamsList() {

		String list = " CO004_CO003_ID, CO004_CSP_ID ";
		return list;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdBindParamsList() {

		String list = " :CO004_CO003_ID, :CO004_CSP_ID ";
		return list;
	}

	/**
	* 
	* @return 
	*/
	public MapSqlParameterSource getCompositeSqlParameterSource() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();

		namedParameters.addValue("CO004_CO003_ID", getCO004_CO003_ID());
		namedParameters.addValue("CO004_CSP_ID", getCO004_CSP_ID());

		return namedParameters;
	}

}
