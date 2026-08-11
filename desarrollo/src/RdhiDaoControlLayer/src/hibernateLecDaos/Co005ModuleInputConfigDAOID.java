// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;

//import utilities.WriteLog;
public class Co005ModuleInputConfigDAOID

{

	public static final String TABLA = "CO005_MODULE_INPUT_CONFIG";
	public static final String ALIAS = "co005_module_input_config";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private long CO005_CO003_ID;
	private long CO005_INPUT_ID;

	public long getCO005_CO003_ID() {
		return CO005_CO003_ID;
	}

	public void setCO005_CO003_ID(long CO005_CO003_ID) {
		this.CO005_CO003_ID = CO005_CO003_ID;
	}

	public long getCO005_INPUT_ID() {
		return CO005_INPUT_ID;
	}

	public void setCO005_INPUT_ID(long CO005_INPUT_ID) {
		this.CO005_INPUT_ID = CO005_INPUT_ID;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof Co005ModuleInputConfigDAOID))
			return false;
		Co005ModuleInputConfigDAOID castOther = (Co005ModuleInputConfigDAOID) other;

		return (this.getCO005_CO003_ID() == castOther.getCO005_CO003_ID())
				&& (this.getCO005_INPUT_ID() == castOther.getCO005_INPUT_ID());
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (int) this.getCO005_CO003_ID();
		result = 37 * result + (int) this.getCO005_INPUT_ID();
		return result;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			CO005_CO003_ID = r.getLong("CO005_CO003_ID");
			CO005_INPUT_ID = r.getLong("CO005_INPUT_ID");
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
			if (jsonData.has("CO005_CO003_ID")) {
				CO005_CO003_ID = jsonData.getLong("CO005_CO003_ID");
			}

			if (jsonData.has("CO005_INPUT_ID")) {
				CO005_INPUT_ID = jsonData.getLong("CO005_INPUT_ID");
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
		String[] var = { "CO005_CO003_ID", "CO005_INPUT_ID" };
		return var;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithAlias() {

		String where = " " + ALIAS + ".CO005_CO003_ID = :CO005_CO003_ID AND " + ALIAS
				+ ".CO005_INPUT_ID = :CO005_INPUT_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithoutAlias() {

		String where = " CO005_CO003_ID = :CO005_CO003_ID AND CO005_INPUT_ID = :CO005_INPUT_ID ";
		return where;
	}

	/**
	* Método que devuelve el update de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdUpdateWithoutAlias() {

		String where = " CO005_CO003_ID = :CO005_CO003_ID , CO005_INPUT_ID = :CO005_INPUT_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdParamsList() {

		String list = " CO005_CO003_ID, CO005_INPUT_ID ";
		return list;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdBindParamsList() {

		String list = " :CO005_CO003_ID, :CO005_INPUT_ID ";
		return list;
	}

	/**
	* 
	* @return 
	*/
	public MapSqlParameterSource getCompositeSqlParameterSource() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();

		namedParameters.addValue("CO005_CO003_ID", getCO005_CO003_ID());
		namedParameters.addValue("CO005_INPUT_ID", getCO005_INPUT_ID());

		return namedParameters;
	}

}
