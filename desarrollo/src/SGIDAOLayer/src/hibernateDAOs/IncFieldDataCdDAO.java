// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.IncFieldDataCdBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class IncFieldDataCdDAO extends AbstractDAO {

	public static final String TABLA = "INC_FIELD_DATA_CD";
	public static final String ALIAS = "inc_field_data_cd";
	public static final String PRIMARY_KEY_COLUMN_NAME = "CD_IN_FIELD_DATA_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int CD_IN_FIELD_DATA_PK_ID;
	private String CD_REQUEST_NUMBER;
	private int CD_REQUEST_ID;
	private int CSP_ID;
	private int LEA_ID;
	private int PROCEDURE_TYPE_ID;
	private String PROCEDURE_NUMBER;
	private int COURT_ID;

	public IncFieldDataCdDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public IncFieldDataCdDAO(int CD_IN_FIELD_DATA_PK_ID,
			String CD_REQUEST_NUMBER, int CD_REQUEST_ID, int CSP_ID,
			int LEA_ID, int PROCEDURE_TYPE_ID, String PROCEDURE_NUMBER,
			int COURT_ID) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.CD_IN_FIELD_DATA_PK_ID = CD_IN_FIELD_DATA_PK_ID;
		this.CD_REQUEST_NUMBER = CD_REQUEST_NUMBER;
		this.CD_REQUEST_ID = CD_REQUEST_ID;
		this.CSP_ID = CSP_ID;
		this.LEA_ID = LEA_ID;
		this.PROCEDURE_TYPE_ID = PROCEDURE_TYPE_ID;
		this.PROCEDURE_NUMBER = PROCEDURE_NUMBER;
		this.COURT_ID = COURT_ID;
	}

	public int getCD_IN_FIELD_DATA_PK_ID() {
		return CD_IN_FIELD_DATA_PK_ID;
	}

	public void setCD_IN_FIELD_DATA_PK_ID(int CD_IN_FIELD_DATA_PK_ID) {
		this.CD_IN_FIELD_DATA_PK_ID = CD_IN_FIELD_DATA_PK_ID;
	}

	public String getCD_REQUEST_NUMBER() {
		return Utiles.esNulo(CD_REQUEST_NUMBER);
	}

	public void setCD_REQUEST_NUMBER(String CD_REQUEST_NUMBER) {
		this.CD_REQUEST_NUMBER = CD_REQUEST_NUMBER;
	}

	public int getCD_REQUEST_ID() {
		return CD_REQUEST_ID;
	}

	public void setCD_REQUEST_ID(int CD_REQUEST_ID) {
		this.CD_REQUEST_ID = CD_REQUEST_ID;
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
			CD_IN_FIELD_DATA_PK_ID = r.getInt("CD_IN_FIELD_DATA_PK_ID");
			CD_REQUEST_NUMBER = r.getString("CD_REQUEST_NUMBER");
			CD_REQUEST_ID = r.getInt("CD_REQUEST_ID");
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
			if (jsonData.containsKey(CD_IN_FIELD_DATA_PK_ID)) {
				CD_IN_FIELD_DATA_PK_ID = jsonData
						.getInt("CD_IN_FIELD_DATA_PK_ID");
			}
			if (jsonData.containsKey(CD_REQUEST_NUMBER)) {
				CD_REQUEST_NUMBER = jsonData.getString("CD_REQUEST_NUMBER");
			}
			if (jsonData.containsKey(CD_REQUEST_ID)) {
				CD_REQUEST_ID = jsonData.getInt("CD_REQUEST_ID");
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
				+ " ( CD_IN_FIELD_DATA_PK_ID, CD_REQUEST_NUMBER, CD_REQUEST_ID, CSP_ID, LEA_ID, PROCEDURE_TYPE_ID, PROCEDURE_NUMBER, COURT_ID ) Values ( :CD_IN_FIELD_DATA_PK_ID, :CD_REQUEST_NUMBER, :CD_REQUEST_ID, :CSP_ID, :LEA_ID, :PROCEDURE_TYPE_ID, :PROCEDURE_NUMBER, :COURT_ID )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".CD_IN_FIELD_DATA_PK_ID=:CD_IN_FIELD_DATA_PK_ID";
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
				+ ".CD_IN_FIELD_DATA_PK_ID= :CD_IN_FIELD_DATA_PK_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".CD_IN_FIELD_DATA_PK_ID= :CD_IN_FIELD_DATA_PK_ID ," + ALIAS
				+ ".CD_REQUEST_NUMBER= :CD_REQUEST_NUMBER ," + ALIAS
				+ ".CD_REQUEST_ID= :CD_REQUEST_ID ," + ALIAS
				+ ".CSP_ID= :CSP_ID ," + ALIAS + ".LEA_ID= :LEA_ID ," + ALIAS
				+ ".PROCEDURE_TYPE_ID= :PROCEDURE_TYPE_ID ," + ALIAS
				+ ".PROCEDURE_NUMBER= :PROCEDURE_NUMBER ," + ALIAS
				+ ".COURT_ID= :COURT_ID " + " where " + ALIAS
				+ ".CD_IN_FIELD_DATA_PK_ID= :CD_IN_FIELD_DATA_PK_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".CD_IN_FIELD_DATA_PK_ID like '%" + filtro
				+ "%' or" + ALIAS + ".CD_REQUEST_NUMBER like '%" + filtro
				+ "%' or" + ALIAS + ".CD_REQUEST_ID like '%" + filtro + "%' or"
				+ ALIAS + ".CSP_ID like '%" + filtro + "%' or" + ALIAS
				+ ".LEA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PROCEDURE_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PROCEDURE_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".COURT_ID like '%" + filtro + "%' ";
	}

	public IncFieldDataCdBean toBean() throws RdhiDAOException {
		try {
			IncFieldDataCdBean obj = new IncFieldDataCdBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
