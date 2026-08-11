// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.IncFieldDataHi1Bean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class IncFieldDataHi1DAO extends AbstractDAO {

	public static final String TABLA = "INC_FIELD_DATA_HI1";
	public static final String ALIAS = "inc_field_data_hi1";
	public static final String PRIMARY_KEY_COLUMN_NAME = "HI1_IN_FIELD_DATA_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int HI1_IN_FIELD_DATA_PK_ID;
	private String HI1_REQUEST_NUMBER;
	private int HI1_REQUEST_ID;
	private int CSP_ID;
	private int LEA_ID;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private int COURT_ID;

	public IncFieldDataHi1DAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public IncFieldDataHi1DAO(int HI1_IN_FIELD_DATA_PK_ID,
			String HI1_REQUEST_NUMBER, int HI1_REQUEST_ID, int CSP_ID,
			int LEA_ID, int PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER,
			int COURT_ID) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.HI1_IN_FIELD_DATA_PK_ID = HI1_IN_FIELD_DATA_PK_ID;
		this.HI1_REQUEST_NUMBER = HI1_REQUEST_NUMBER;
		this.HI1_REQUEST_ID = HI1_REQUEST_ID;
		this.CSP_ID = CSP_ID;
		this.LEA_ID = LEA_ID;
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
		this.COURT_ID = COURT_ID;
	}

	public int getHI1_IN_FIELD_DATA_PK_ID() {
		return HI1_IN_FIELD_DATA_PK_ID;
	}

	public void setHI1_IN_FIELD_DATA_PK_ID(int HI1_IN_FIELD_DATA_PK_ID) {
		this.HI1_IN_FIELD_DATA_PK_ID = HI1_IN_FIELD_DATA_PK_ID;
	}

	public String getHI1_REQUEST_NUMBER() {
		return Utiles.esNulo(HI1_REQUEST_NUMBER);
	}

	public void setHI1_REQUEST_NUMBER(String HI1_REQUEST_NUMBER) {
		this.HI1_REQUEST_NUMBER = HI1_REQUEST_NUMBER;
	}

	public int getHI1_REQUEST_ID() {
		return HI1_REQUEST_ID;
	}

	public void setHI1_REQUEST_ID(int HI1_REQUEST_ID) {
		this.HI1_REQUEST_ID = HI1_REQUEST_ID;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public int getLEA_ID() {
		return LEA_ID;
	}

	public void setLEA_ID(int LEA_ID) {
		this.LEA_ID = LEA_ID;
	}

	public int getPROCEDURE_TYPE_ID() {
		return PROCEDURE_TYPE_ID;
	}

	public void setPROCEDURE_TYPE_ID(int PROCEDURE_TYPE_ID) {
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
	}

	public String getPROCEDURE_NUMBER() {
		return Utiles.esNulo(PROCEDURE_NUMBER);
	}

	public void setPROCEDURE_NUMBER(String PROCEDURE_NUMBER) {
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
	}

	public int getCOURT_ID() {
		return COURT_ID;
	}

	public void setCOURT_ID(int COURT_ID) {
		this.COURT_ID = COURT_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_IN_FIELD_DATA_PK_ID = r.getInt("HI1_IN_FIELD_DATA_PK_ID");
			HI1_REQUEST_NUMBER = r.getString("HI1_REQUEST_NUMBER");
			HI1_REQUEST_ID = r.getInt("HI1_REQUEST_ID");
			CSP_ID = r.getInt("CSP_ID");
			LEA_ID = r.getInt("LEA_ID");
			PROCEDURE_TYPE_ID = r.getInt("PROCEDURE_TYPE_ID");
			PROCEDURE_NUMBER = r.getString("PROCEDURE_NUMBER");
			COURT_ID = r.getInt("COURT_ID");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
					+ this.getClass().getName());
		}
	}

	/**  
	 * Este metodo solo será válido si la key de los datos contenidos en el json tienen el mismo nombre que los atributos del DAO
	 */
	public void loadJson(JSONObject jsonData) throws RdhiDAOException {
		try {
			if (jsonData.containsKey(HI1_IN_FIELD_DATA_PK_ID)) {
				HI1_IN_FIELD_DATA_PK_ID = jsonData
						.getInt("HI1_IN_FIELD_DATA_PK_ID");
			}
			if (jsonData.containsKey(HI1_REQUEST_NUMBER)) {
				HI1_REQUEST_NUMBER = jsonData.getString("HI1_REQUEST_NUMBER");
			}
			if (jsonData.containsKey(HI1_REQUEST_ID)) {
				HI1_REQUEST_ID = jsonData.getInt("HI1_REQUEST_ID");
			}
			if (jsonData.containsKey(CSP_ID)) {
				CSP_ID = jsonData.getInt("CSP_ID");
			}
			if (jsonData.containsKey(LEA_ID)) {
				LEA_ID = jsonData.getInt("LEA_ID");
			}
			if (jsonData.containsKey(PROCEDURE_TYPE_ID)) {
				PROCEDURE_TYPE_ID = jsonData.getInt("PROCEDURE_TYPE_ID");
			}
			if (jsonData.containsKey(PROCEDURE_NUMBER)) {
				PROCEDURE_NUMBER = jsonData.getString("PROCEDURE_NUMBER");
			}
			if (jsonData.containsKey(COURT_ID)) {
				COURT_ID = jsonData.getInt("COURT_ID");
			}
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo loadJson de "
					+ this.getClass().getName());
		}
	}

	/**
	 * Método que devuelve la query necesaria para la inserción de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que insertará el objeto en base de datos.
	 */
	public String getInsert() {
		insert = "Insert into "
				+ TABLA
				+ " ( HI1_IN_FIELD_DATA_PK_ID, HI1_REQUEST_NUMBER, HI1_REQUEST_ID, CSP_ID, LEA_ID, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER, COURT_ID ) Values ( :HI1_IN_FIELD_DATA_PK_ID, :HI1_REQUEST_NUMBER, :HI1_REQUEST_ID, :CSP_ID, :LEA_ID, :PROCEDURE_TYPE_ID, :PROCEDURE_NUMBER, :COURT_ID )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_IN_FIELD_DATA_PK_ID=:HI1_IN_FIELD_DATA_PK_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS
				+ ".HI1_IN_FIELD_DATA_PK_ID= :HI1_IN_FIELD_DATA_PK_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI1_IN_FIELD_DATA_PK_ID= :HI1_IN_FIELD_DATA_PK_ID ," + ALIAS
				+ ".HI1_REQUEST_NUMBER= :HI1_REQUEST_NUMBER ," + ALIAS
				+ ".HI1_REQUEST_ID= :HI1_REQUEST_ID ," + ALIAS
				+ ".CSP_ID= :CSP_ID ," + ALIAS + ".LEA_ID= :LEA_ID ," + ALIAS
				+ ".PROCEDURE_TYPE_ID= :PROCEDURE_TYPE_ID ," + ALIAS
				+ ".PROCEDURE_NUMBER= :PROCEDURE_NUMBER ," + ALIAS
				+ ".COURT_ID= :COURT_ID " + " where " + ALIAS
				+ ".HI1_IN_FIELD_DATA_PK_ID= :HI1_IN_FIELD_DATA_PK_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI1_IN_FIELD_DATA_PK_ID like '%" + filtro
				+ "%' or" + ALIAS + ".HI1_REQUEST_NUMBER like '%" + filtro
				+ "%' or" + ALIAS + ".HI1_REQUEST_ID like '%" + filtro
				+ "%' or" + ALIAS + ".CSP_ID like '%" + filtro + "%' or"
				+ ALIAS + ".LEA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PROCEDURE_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PROCEDURE_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_ID like '%" + filtro + "%' ";
	}

	public IncFieldDataHi1Bean toBean() throws RdhiDAOException {
		try {
			IncFieldDataHi1Bean obj = new IncFieldDataHi1Bean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
