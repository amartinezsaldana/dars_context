// Generated 01-ago-2019 13:28:52 by Hibernate Tools 3.5.0.Final
package core;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;

//import utilities.WriteLog;
public class Lc004RequestFilesDAOID

{

	public static final String TABLA = "LC004_REQUEST_FILES";
	public static final String ALIAS = "lc004_request_files";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private long LC004_LC003_ID;
	private long LC004_FC002_ID;
	private String LC004_FILE_NAME;
	private String LC004_FILE_PATH;
	private long LC004_FC001_ID;
	private long LC004_CO001_ID;

	public long getLC004_LC003_ID() {
		return LC004_LC003_ID;
	}

	public void setLC004_LC003_ID(long LC004_LC003_ID) {
		this.LC004_LC003_ID = LC004_LC003_ID;
	}

	public long getLC004_FC002_ID() {
		return LC004_FC002_ID;
	}

	public void setLC004_FC002_ID(long LC004_FC002_ID) {
		this.LC004_FC002_ID = LC004_FC002_ID;
	}

	public String getLC004_FILE_NAME() {
		return Utiles.esNulo(LC004_FILE_NAME);
	}

	public void setLC004_FILE_NAME(String LC004_FILE_NAME) {
		this.LC004_FILE_NAME = LC004_FILE_NAME;
	}

	public String getLC004_FILE_PATH() {
		return Utiles.esNulo(LC004_FILE_PATH);
	}

	public void setLC004_FILE_PATH(String LC004_FILE_PATH) {
		this.LC004_FILE_PATH = LC004_FILE_PATH;
	}

	public long getLC004_FC001_ID() {
		return LC004_FC001_ID;
	}

	public void setLC004_FC001_ID(long LC004_FC001_ID) {
		this.LC004_FC001_ID = LC004_FC001_ID;
	}

	public long getLC004_CO001_ID() {
		return LC004_CO001_ID;
	}

	public void setLC004_CO001_ID(long LC004_CO001_ID) {
		this.LC004_CO001_ID = LC004_CO001_ID;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof Lc004RequestFilesDAOID))
			return false;
		Lc004RequestFilesDAOID castOther = (Lc004RequestFilesDAOID) other;

		return (this.getLC004_LC003_ID() == castOther.getLC004_LC003_ID())
				&& (this.getLC004_FC002_ID() == castOther.getLC004_FC002_ID())
				&& ((this.getLC004_FILE_NAME() == castOther.getLC004_FILE_NAME())
						|| (this.getLC004_FILE_NAME() != null && castOther.getLC004_FILE_NAME() != null
								&& this.getLC004_FILE_NAME().equals(castOther.getLC004_FILE_NAME())))
				&& ((this.getLC004_FILE_PATH() == castOther.getLC004_FILE_PATH())
						|| (this.getLC004_FILE_PATH() != null && castOther.getLC004_FILE_PATH() != null
								&& this.getLC004_FILE_PATH().equals(castOther.getLC004_FILE_PATH())))
				&& (this.getLC004_FC001_ID() == castOther.getLC004_FC001_ID())
				&& (this.getLC004_CO001_ID() == castOther.getLC004_CO001_ID());
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (int) this.getLC004_LC003_ID();
		result = 37 * result + (int) this.getLC004_FC002_ID();
		result = 37 * result + (getLC004_FILE_NAME() == null ? 0 : this.getLC004_FILE_NAME().hashCode());
		result = 37 * result + (getLC004_FILE_PATH() == null ? 0 : this.getLC004_FILE_PATH().hashCode());
		result = 37 * result + (int) this.getLC004_FC001_ID();
		result = 37 * result + (int) this.getLC004_CO001_ID();
		return result;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC004_LC003_ID = r.getLong("LC004_LC003_ID");
			LC004_FC002_ID = r.getLong("LC004_FC002_ID");
			LC004_FILE_NAME = r.getString("LC004_FILE_NAME");
			LC004_FILE_PATH = r.getString("LC004_FILE_PATH");
			LC004_FC001_ID = r.getLong("LC004_FC001_ID");
			LC004_CO001_ID = r.getLong("LC004_CO001_ID");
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
			if (jsonData.has("LC004_LC003_ID")) {
				LC004_LC003_ID = jsonData.getLong("LC004_LC003_ID");
			}

			if (jsonData.has("LC004_FC002_ID")) {
				LC004_FC002_ID = jsonData.getLong("LC004_FC002_ID");
			}

			if (jsonData.has("LC004_FILE_NAME")) {
				LC004_FILE_NAME = jsonData.getString("LC004_FILE_NAME");
			}

			if (jsonData.has("LC004_FILE_PATH")) {
				LC004_FILE_PATH = jsonData.getString("LC004_FILE_PATH");
			}

			if (jsonData.has("LC004_FC001_ID")) {
				LC004_FC001_ID = jsonData.getLong("LC004_FC001_ID");
			}

			if (jsonData.has("LC004_CO001_ID")) {
				LC004_CO001_ID = jsonData.getLong("LC004_CO001_ID");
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
		String[] var = { "LC004_LC003_ID", "LC004_FC002_ID", "LC004_FILE_NAME", "LC004_FILE_PATH", "LC004_FC001_ID",
				"LC004_CO001_ID" };
		return var;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithAlias() {

		String where = " " + ALIAS + ".LC004_LC003_ID = :LC004_LC003_ID AND " + ALIAS
				+ ".LC004_FC002_ID = :LC004_FC002_ID AND " + ALIAS + ".LC004_FILE_NAME = :LC004_FILE_NAME AND " + ALIAS
				+ ".LC004_FILE_PATH = :LC004_FILE_PATH AND " + ALIAS + ".LC004_FC001_ID = :LC004_FC001_ID AND " + ALIAS
				+ ".LC004_CO001_ID = :LC004_CO001_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithoutAlias() {

		String where = " LC004_LC003_ID = :LC004_LC003_ID AND LC004_FC002_ID = :LC004_FC002_ID AND LC004_FILE_NAME = :LC004_FILE_NAME AND LC004_FILE_PATH = :LC004_FILE_PATH AND LC004_FC001_ID = :LC004_FC001_ID AND LC004_CO001_ID = :LC004_CO001_ID ";
		return where;
	}

	/**
	* Método que devuelve el update de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdUpdateWithoutAlias() {

		String where = " LC004_LC003_ID = :LC004_LC003_ID , LC004_FC002_ID = :LC004_FC002_ID , LC004_FILE_NAME = :LC004_FILE_NAME , LC004_FILE_PATH = :LC004_FILE_PATH , LC004_FC001_ID = :LC004_FC001_ID , LC004_CO001_ID = :LC004_CO001_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdParamsList() {

		String list = " LC004_LC003_ID, LC004_FC002_ID, LC004_FILE_NAME, LC004_FILE_PATH, LC004_FC001_ID, LC004_CO001_ID ";
		return list;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdBindParamsList() {

		String list = " :LC004_LC003_ID, :LC004_FC002_ID, :LC004_FILE_NAME, :LC004_FILE_PATH, :LC004_FC001_ID, :LC004_CO001_ID ";
		return list;
	}

	/**
	* 
	* @return 
	*/
	public MapSqlParameterSource getCompositeSqlParameterSource() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();

		namedParameters.addValue("LC004_LC003_ID", getLC004_LC003_ID());
		namedParameters.addValue("LC004_FC002_ID", getLC004_FC002_ID());
		namedParameters.addValue("LC004_FILE_NAME", getLC004_FILE_NAME());
		namedParameters.addValue("LC004_FILE_PATH", getLC004_FILE_PATH());
		namedParameters.addValue("LC004_FC001_ID", getLC004_FC001_ID());
		namedParameters.addValue("LC004_CO001_ID", getLC004_CO001_ID());

		return namedParameters;
	}

}
