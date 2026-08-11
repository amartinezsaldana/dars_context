// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;

//import utilities.WriteLog;
public class Fc004FileGenModesDAOID

{

	public static final String TABLA = "FC004_FILE_GEN_MODES";
	public static final String ALIAS = "fc004_file_gen_modes";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private long FC004_FC001_ID;
	private long FC004_FC002_ID;
	private long FC004_FC005_ID;

	public long getFC004_FC001_ID() {
		return FC004_FC001_ID;
	}

	public void setFC004_FC001_ID(long FC004_FC001_ID) {
		this.FC004_FC001_ID = FC004_FC001_ID;
	}

	public long getFC004_FC002_ID() {
		return FC004_FC002_ID;
	}

	public void setFC004_FC002_ID(long FC004_FC002_ID) {
		this.FC004_FC002_ID = FC004_FC002_ID;
	}

	public long getFC004_FC005_ID() {
		return FC004_FC005_ID;
	}

	public void setFC004_FC005_ID(long FC004_FC005_ID) {
		this.FC004_FC005_ID = FC004_FC005_ID;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof Fc004FileGenModesDAOID))
			return false;
		Fc004FileGenModesDAOID castOther = (Fc004FileGenModesDAOID) other;

		return (this.getFC004_FC001_ID() == castOther.getFC004_FC001_ID())
				&& (this.getFC004_FC002_ID() == castOther.getFC004_FC002_ID())
				&& (this.getFC004_FC005_ID() == castOther.getFC004_FC005_ID());
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (int) this.getFC004_FC001_ID();
		result = 37 * result + (int) this.getFC004_FC002_ID();
		result = 37 * result + (int) this.getFC004_FC005_ID();
		return result;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			FC004_FC001_ID = r.getLong("FC004_FC001_ID");
			FC004_FC002_ID = r.getLong("FC004_FC002_ID");
			FC004_FC005_ID = r.getLong("FC004_FC005_ID");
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
			if (jsonData.has("FC004_FC001_ID")) {
				FC004_FC001_ID = jsonData.getLong("FC004_FC001_ID");
			}

			if (jsonData.has("FC004_FC002_ID")) {
				FC004_FC002_ID = jsonData.getLong("FC004_FC002_ID");
			}

			if (jsonData.has("FC004_FC005_ID")) {
				FC004_FC005_ID = jsonData.getLong("FC004_FC005_ID");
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
		String[] var = { "FC004_FC001_ID", "FC004_FC002_ID", "FC004_FC005_ID" };
		return var;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithAlias() {

		String where = " " + ALIAS + ".FC004_FC001_ID = :FC004_FC001_ID AND " + ALIAS
				+ ".FC004_FC002_ID = :FC004_FC002_ID AND " + ALIAS + ".FC004_FC005_ID = :FC004_FC005_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithoutAlias() {

		String where = " FC004_FC001_ID = :FC004_FC001_ID AND FC004_FC002_ID = :FC004_FC002_ID AND FC004_FC005_ID = :FC004_FC005_ID ";
		return where;
	}

	/**
	* Método que devuelve el update de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdUpdateWithoutAlias() {

		String where = " FC004_FC001_ID = :FC004_FC001_ID , FC004_FC002_ID = :FC004_FC002_ID , FC004_FC005_ID = :FC004_FC005_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdParamsList() {

		String list = " FC004_FC001_ID, FC004_FC002_ID, FC004_FC005_ID ";
		return list;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdBindParamsList() {

		String list = " :FC004_FC001_ID, :FC004_FC002_ID, :FC004_FC005_ID ";
		return list;
	}

	/**
	* 
	* @return 
	*/
	public MapSqlParameterSource getCompositeSqlParameterSource() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();

		namedParameters.addValue("FC004_FC001_ID", getFC004_FC001_ID());
		namedParameters.addValue("FC004_FC002_ID", getFC004_FC002_ID());
		namedParameters.addValue("FC004_FC005_ID", getFC004_FC005_ID());

		return namedParameters;
	}

}
