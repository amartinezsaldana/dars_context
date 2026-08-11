// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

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

	private long LC004_FC002_ID;
	private long LC004_LC003_ID;

	public long getLC004_FC002_ID() {
		return LC004_FC002_ID;
	}

	public void setLC004_FC002_ID(long LC004_FC002_ID) {
		this.LC004_FC002_ID = LC004_FC002_ID;
	}

	public long getLC004_LC003_ID() {
		return LC004_LC003_ID;
	}

	public void setLC004_LC003_ID(long LC004_LC003_ID) {
		this.LC004_LC003_ID = LC004_LC003_ID;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof Lc004RequestFilesDAOID))
			return false;
		Lc004RequestFilesDAOID castOther = (Lc004RequestFilesDAOID) other;

		return (this.getLC004_FC002_ID() == castOther.getLC004_FC002_ID())
				&& (this.getLC004_LC003_ID() == castOther.getLC004_LC003_ID());
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (int) this.getLC004_FC002_ID();
		result = 37 * result + (int) this.getLC004_LC003_ID();
		return result;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC004_FC002_ID = r.getLong("LC004_FC002_ID");
			LC004_LC003_ID = r.getLong("LC004_LC003_ID");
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
			if (jsonData.has("LC004_FC002_ID")) {
				LC004_FC002_ID = jsonData.getLong("LC004_FC002_ID");
			}

			if (jsonData.has("LC004_LC003_ID")) {
				LC004_LC003_ID = jsonData.getLong("LC004_LC003_ID");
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
		String[] var = { "LC004_FC002_ID", "LC004_LC003_ID" };
		return var;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithAlias() {

		String where = " " + ALIAS + ".LC004_FC002_ID = :LC004_FC002_ID AND " + ALIAS
				+ ".LC004_LC003_ID = :LC004_LC003_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithoutAlias() {

		String where = " LC004_FC002_ID = :LC004_FC002_ID AND LC004_LC003_ID = :LC004_LC003_ID ";
		return where;
	}

	/**
	* Método que devuelve el update de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdUpdateWithoutAlias() {

		String where = " LC004_FC002_ID = :LC004_FC002_ID , LC004_LC003_ID = :LC004_LC003_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdParamsList() {

		String list = " LC004_FC002_ID, LC004_LC003_ID ";
		return list;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdBindParamsList() {

		String list = " :LC004_FC002_ID, :LC004_LC003_ID ";
		return list;
	}

	/**
	* 
	* @return 
	*/
	public MapSqlParameterSource getCompositeSqlParameterSource() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();

		namedParameters.addValue("LC004_FC002_ID", getLC004_FC002_ID());
		namedParameters.addValue("LC004_LC003_ID", getLC004_LC003_ID());

		return namedParameters;
	}

}
