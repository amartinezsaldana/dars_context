// Generated 21-oct-2019 17:17:37 by Hibernate Tools 4.0.1.Final
package hibernateDaos;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;

//import utilities.WriteLog;
public class Li500RequestFilesDAOID

{

	public static final String TABLA = "LI500_REQUEST_FILES";
	public static final String ALIAS = "li500_request_files";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private long LI500_HI1_REQUEST_PK_ID;
	private long LI500_FC002_ID;

	public long getLI500_HI1_REQUEST_PK_ID() {
		return LI500_HI1_REQUEST_PK_ID;
	}

	public void setLI500_HI1_REQUEST_PK_ID(long LI500_HI1_REQUEST_PK_ID) {
		this.LI500_HI1_REQUEST_PK_ID = LI500_HI1_REQUEST_PK_ID;
	}

	public long getLI500_FC002_ID() {
		return LI500_FC002_ID;
	}

	public void setLI500_FC002_ID(long LI500_FC002_ID) {
		this.LI500_FC002_ID = LI500_FC002_ID;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof Li500RequestFilesDAOID))
			return false;
		Li500RequestFilesDAOID castOther = (Li500RequestFilesDAOID) other;

		return (this.getLI500_HI1_REQUEST_PK_ID() == castOther.getLI500_HI1_REQUEST_PK_ID())
				&& (this.getLI500_FC002_ID() == castOther.getLI500_FC002_ID());
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (int) this.getLI500_HI1_REQUEST_PK_ID();
		result = 37 * result + (int) this.getLI500_FC002_ID();
		return result;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LI500_HI1_REQUEST_PK_ID = r.getLong("LI500_HI1_REQUEST_PK_ID");
			LI500_FC002_ID = r.getLong("LI500_FC002_ID");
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
			if (jsonData.has("LI500_HI1_REQUEST_PK_ID")) {
				LI500_HI1_REQUEST_PK_ID = jsonData.getLong("LI500_HI1_REQUEST_PK_ID");
			}

			if (jsonData.has("LI500_FC002_ID")) {
				LI500_FC002_ID = jsonData.getLong("LI500_FC002_ID");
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
		String[] var = { "LI500_HI1_REQUEST_PK_ID", "LI500_FC002_ID" };
		return var;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithAlias() {

		String where = " " + ALIAS + ".LI500_HI1_REQUEST_PK_ID = :LI500_HI1_REQUEST_PK_ID AND " + ALIAS
				+ ".LI500_FC002_ID = :LI500_FC002_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithoutAlias() {

		String where = " LI500_HI1_REQUEST_PK_ID = :LI500_HI1_REQUEST_PK_ID AND LI500_FC002_ID = :LI500_FC002_ID ";
		return where;
	}

	/**
	* Método que devuelve el update de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdUpdateWithoutAlias() {

		String where = " LI500_HI1_REQUEST_PK_ID = :LI500_HI1_REQUEST_PK_ID , LI500_FC002_ID = :LI500_FC002_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdParamsList() {

		String list = " LI500_HI1_REQUEST_PK_ID, LI500_FC002_ID ";
		return list;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdBindParamsList() {

		String list = " :LI500_HI1_REQUEST_PK_ID, :LI500_FC002_ID ";
		return list;
	}

	/**
	* 
	* @return 
	*/
	public MapSqlParameterSource getCompositeSqlParameterSource() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();

		namedParameters.addValue("LI500_HI1_REQUEST_PK_ID", getLI500_HI1_REQUEST_PK_ID());
		namedParameters.addValue("LI500_FC002_ID", getLI500_FC002_ID());

		return namedParameters;
	}

}
