// Generated 12-jun-2019 15:58:12 by Hibernate Tools 3.5.0.Final
package hibernateLecDaos;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;

import java.sql.ResultSet;

import org.json.JSONObject;

import utilities.Utiles;
import exceptions.RdhiDAOException;
import utilities.constants.DBConstants;

//import utilities.WriteLog;
public class Lc010CspsImpCrDAOID

{

	public static final String TABLA = "LC010_CSPS_IMP_CR";
	public static final String ALIAS = "lc010_csps_imp_cr";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private long LC010_CSP_PK_ID;
	private long LC010_LC009_ID;

	public long getLC010_CSP_PK_ID() {
		return LC010_CSP_PK_ID;
	}

	public void setLC010_CSP_PK_ID(long LC010_CSP_PK_ID) {
		this.LC010_CSP_PK_ID = LC010_CSP_PK_ID;
	}

	public long getLC010_LC009_ID() {
		return LC010_LC009_ID;
	}

	public void setLC010_LC009_ID(long LC010_LC009_ID) {
		this.LC010_LC009_ID = LC010_LC009_ID;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof Lc010CspsImpCrDAOID))
			return false;
		Lc010CspsImpCrDAOID castOther = (Lc010CspsImpCrDAOID) other;

		return (this.getLC010_CSP_PK_ID() == castOther.getLC010_CSP_PK_ID())
				&& (this.getLC010_LC009_ID() == castOther.getLC010_LC009_ID());
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (int) this.getLC010_CSP_PK_ID();
		result = 37 * result + (int) this.getLC010_LC009_ID();
		return result;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			LC010_CSP_PK_ID = r.getLong("LC010_CSP_PK_ID");
			LC010_LC009_ID = r.getLong("LC010_LC009_ID");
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
			if (jsonData.has("LC010_CSP_PK_ID")) {
				LC010_CSP_PK_ID = jsonData.getLong("LC010_CSP_PK_ID");
			}

			if (jsonData.has("LC010_LC009_ID")) {
				LC010_LC009_ID = jsonData.getLong("LC010_LC009_ID");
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
		String[] var = { "LC010_CSP_PK_ID", "LC010_LC009_ID" };
		return var;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithAlias() {

		String where = " " + ALIAS + ".LC010_CSP_PK_ID = :LC010_CSP_PK_ID AND " + ALIAS
				+ ".LC010_LC009_ID = :LC010_LC009_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdWhereWithoutAlias() {

		String where = " LC010_CSP_PK_ID = :LC010_CSP_PK_ID AND LC010_LC009_ID = :LC010_LC009_ID ";
		return where;
	}

	/**
	* Método que devuelve el update de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdUpdateWithoutAlias() {

		String where = " LC010_CSP_PK_ID = :LC010_CSP_PK_ID , LC010_LC009_ID = :LC010_LC009_ID ";
		return where;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdParamsList() {

		String list = " LC010_CSP_PK_ID, LC010_LC009_ID ";
		return list;
	}

	/**
	* Método que devuelve el where de todos los ids para la clave compuesta
	* 
	* @return Where para añadir a las querys que requeiran de un id.
	*/
	public String getCompositeIdBindParamsList() {

		String list = " :LC010_CSP_PK_ID, :LC010_LC009_ID ";
		return list;
	}

	/**
	* 
	* @return 
	*/
	public MapSqlParameterSource getCompositeSqlParameterSource() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();

		namedParameters.addValue("LC010_CSP_PK_ID", getLC010_CSP_PK_ID());
		namedParameters.addValue("LC010_LC009_ID", getLC010_LC009_ID());

		return namedParameters;
	}

}
