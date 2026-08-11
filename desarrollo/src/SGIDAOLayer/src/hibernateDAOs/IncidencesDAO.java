// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.IncidencesBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class IncidencesDAO extends AbstractDAO {

	public static final String TABLA = "INCIDENCES";
	public static final String ALIAS = "incidences";
	public static final String PRIMARY_KEY_COLUMN_NAME = "INC_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int INC_PK_ID;
	private String REFERENCE_NUMBER;
	private String CREATION_DATE;
	private String LAST_UPDATED_DATE;
	private String CLOSE_DATE;
	private String WORKING_DATE;
	private int INC_TYPE_ID;
	private int INC_FIEL_DATA_ID;
	private String CREATION_USER_CODE;
	private String EDITING_USER_CODE;
	private String CREATION_COD_GRUPO;
	private int STATE_ID;
	private String PHONE_NUMBER;
	private String EMAIL;
	private String WORKING_USER_CODE;
	private String CLOSE_USER_CODE;
	private String WORKING_COD_GRUPO;
	private String CLOSE_COD_GRUPO;
	private String SHORT_DESC;
	private String REJECT_DATE;
	private int AD_H_NODE_ID;

	public IncidencesDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public IncidencesDAO(int INC_PK_ID, String REFERENCE_NUMBER,
			String CREATION_DATE, int INC_TYPE_ID, int INC_FIEL_DATA_ID,
			String CREATION_USER_CODE, String CREATION_COD_GRUPO, int STATE_ID,
			String PHONE_NUMBER, String EMAIL, String SHORT_DESC) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.INC_PK_ID = INC_PK_ID;
		this.REFERENCE_NUMBER = REFERENCE_NUMBER;
		this.CREATION_DATE = CREATION_DATE;
		this.INC_TYPE_ID = INC_TYPE_ID;
		this.INC_FIEL_DATA_ID = INC_FIEL_DATA_ID;
		this.CREATION_USER_CODE = CREATION_USER_CODE;
		this.CREATION_COD_GRUPO = CREATION_COD_GRUPO;
		this.STATE_ID = STATE_ID;
		this.PHONE_NUMBER = PHONE_NUMBER;
		this.EMAIL = EMAIL;
		this.SHORT_DESC = SHORT_DESC;
	}

	public IncidencesDAO(int INC_PK_ID, String REFERENCE_NUMBER,
			String CREATION_DATE, String LAST_UPDATED_DATE, String CLOSE_DATE,
			String WORKING_DATE, int INC_TYPE_ID, int INC_FIEL_DATA_ID,
			String CREATION_USER_CODE, String EDITING_USER_CODE,
			String CREATION_COD_GRUPO, int STATE_ID, String PHONE_NUMBER,
			String EMAIL, String WORKING_USER_CODE, String CLOSE_USER_CODE,
			String WORKING_COD_GRUPO, String CLOSE_COD_GRUPO,
			String SHORT_DESC, String REJECT_DATE, int AD_H_NODE_ID) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.INC_PK_ID = INC_PK_ID;
		this.REFERENCE_NUMBER = REFERENCE_NUMBER;
		this.CREATION_DATE = CREATION_DATE;
		this.LAST_UPDATED_DATE = LAST_UPDATED_DATE;
		this.CLOSE_DATE = CLOSE_DATE;
		this.WORKING_DATE = WORKING_DATE;
		this.INC_TYPE_ID = INC_TYPE_ID;
		this.INC_FIEL_DATA_ID = INC_FIEL_DATA_ID;
		this.CREATION_USER_CODE = CREATION_USER_CODE;
		this.EDITING_USER_CODE = EDITING_USER_CODE;
		this.CREATION_COD_GRUPO = CREATION_COD_GRUPO;
		this.STATE_ID = STATE_ID;
		this.PHONE_NUMBER = PHONE_NUMBER;
		this.EMAIL = EMAIL;
		this.WORKING_USER_CODE = WORKING_USER_CODE;
		this.CLOSE_USER_CODE = CLOSE_USER_CODE;
		this.WORKING_COD_GRUPO = WORKING_COD_GRUPO;
		this.CLOSE_COD_GRUPO = CLOSE_COD_GRUPO;
		this.SHORT_DESC = SHORT_DESC;
		this.REJECT_DATE = REJECT_DATE;
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public int getINC_PK_ID() {
		return INC_PK_ID;
	}

	public void setINC_PK_ID(int INC_PK_ID) {
		this.INC_PK_ID = INC_PK_ID;
	}

	public String getREFERENCE_NUMBER() {
		return Utiles.esNulo(REFERENCE_NUMBER);
	}

	public void setREFERENCE_NUMBER(String REFERENCE_NUMBER) {
		this.REFERENCE_NUMBER = REFERENCE_NUMBER;
	}

	public String getCREATION_DATE() {
		return Utiles.esNulo(CREATION_DATE);
	}

	public void setCREATION_DATE(String CREATION_DATE) {
		this.CREATION_DATE = CREATION_DATE;
	}

	public String getLAST_UPDATED_DATE() {
		return Utiles.esNulo(LAST_UPDATED_DATE);
	}

	public void setLAST_UPDATED_DATE(String LAST_UPDATED_DATE) {
		this.LAST_UPDATED_DATE = LAST_UPDATED_DATE;
	}

	public String getCLOSE_DATE() {
		return Utiles.esNulo(CLOSE_DATE);
	}

	public void setCLOSE_DATE(String CLOSE_DATE) {
		this.CLOSE_DATE = CLOSE_DATE;
	}

	public String getWORKING_DATE() {
		return Utiles.esNulo(WORKING_DATE);
	}

	public void setWORKING_DATE(String WORKING_DATE) {
		this.WORKING_DATE = WORKING_DATE;
	}

	public int getINC_TYPE_ID() {
		return INC_TYPE_ID;
	}

	public void setINC_TYPE_ID(int INC_TYPE_ID) {
		this.INC_TYPE_ID = INC_TYPE_ID;
	}

	public int getINC_FIEL_DATA_ID() {
		return INC_FIEL_DATA_ID;
	}

	public void setINC_FIEL_DATA_ID(int INC_FIEL_DATA_ID) {
		this.INC_FIEL_DATA_ID = INC_FIEL_DATA_ID;
	}

	public String getCREATION_USER_CODE() {
		return Utiles.esNulo(CREATION_USER_CODE);
	}

	public void setCREATION_USER_CODE(String CREATION_USER_CODE) {
		this.CREATION_USER_CODE = CREATION_USER_CODE;
	}

	public String getEDITING_USER_CODE() {
		return Utiles.esNulo(EDITING_USER_CODE);
	}

	public void setEDITING_USER_CODE(String EDITING_USER_CODE) {
		this.EDITING_USER_CODE = EDITING_USER_CODE;
	}

	public String getCREATION_COD_GRUPO() {
		return Utiles.esNulo(CREATION_COD_GRUPO);
	}

	public void setCREATION_COD_GRUPO(String CREATION_COD_GRUPO) {
		this.CREATION_COD_GRUPO = CREATION_COD_GRUPO;
	}

	public int getSTATE_ID() {
		return STATE_ID;
	}

	public void setSTATE_ID(int STATE_ID) {
		this.STATE_ID = STATE_ID;
	}

	public String getPHONE_NUMBER() {
		return Utiles.esNulo(PHONE_NUMBER);
	}

	public void setPHONE_NUMBER(String PHONE_NUMBER) {
		this.PHONE_NUMBER = PHONE_NUMBER;
	}

	public String getEMAIL() {
		return Utiles.esNulo(EMAIL);
	}

	public void setEMAIL(String EMAIL) {
		this.EMAIL = EMAIL;
	}

	public String getWORKING_USER_CODE() {
		return Utiles.esNulo(WORKING_USER_CODE);
	}

	public void setWORKING_USER_CODE(String WORKING_USER_CODE) {
		this.WORKING_USER_CODE = WORKING_USER_CODE;
	}

	public String getCLOSE_USER_CODE() {
		return Utiles.esNulo(CLOSE_USER_CODE);
	}

	public void setCLOSE_USER_CODE(String CLOSE_USER_CODE) {
		this.CLOSE_USER_CODE = CLOSE_USER_CODE;
	}

	public String getWORKING_COD_GRUPO() {
		return Utiles.esNulo(WORKING_COD_GRUPO);
	}

	public void setWORKING_COD_GRUPO(String WORKING_COD_GRUPO) {
		this.WORKING_COD_GRUPO = WORKING_COD_GRUPO;
	}

	public String getCLOSE_COD_GRUPO() {
		return Utiles.esNulo(CLOSE_COD_GRUPO);
	}

	public void setCLOSE_COD_GRUPO(String CLOSE_COD_GRUPO) {
		this.CLOSE_COD_GRUPO = CLOSE_COD_GRUPO;
	}

	public String getSHORT_DESC() {
		return Utiles.esNulo(SHORT_DESC);
	}

	public void setSHORT_DESC(String SHORT_DESC) {
		this.SHORT_DESC = SHORT_DESC;
	}

	public String getREJECT_DATE() {
		return Utiles.esNulo(REJECT_DATE);
	}

	public void setREJECT_DATE(String REJECT_DATE) {
		this.REJECT_DATE = REJECT_DATE;
	}

	public int getAD_H_NODE_ID() {
		return AD_H_NODE_ID;
	}

	public void setAD_H_NODE_ID(int AD_H_NODE_ID) {
		this.AD_H_NODE_ID = AD_H_NODE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INC_PK_ID = r.getInt("INC_PK_ID");
			REFERENCE_NUMBER = r.getString("REFERENCE_NUMBER");
			CREATION_DATE = r.getString("CREATION_DATE");
			LAST_UPDATED_DATE = r.getString("LAST_UPDATED_DATE");
			CLOSE_DATE = r.getString("CLOSE_DATE");
			WORKING_DATE = r.getString("WORKING_DATE");
			INC_TYPE_ID = r.getInt("INC_TYPE_ID");
			INC_FIEL_DATA_ID = r.getInt("INC_FIEL_DATA_ID");
			CREATION_USER_CODE = r.getString("CREATION_USER_CODE");
			EDITING_USER_CODE = r.getString("EDITING_USER_CODE");
			CREATION_COD_GRUPO = r.getString("CREATION_COD_GRUPO");
			STATE_ID = r.getInt("STATE_ID");
			PHONE_NUMBER = r.getString("PHONE_NUMBER");
			EMAIL = r.getString("EMAIL");
			WORKING_USER_CODE = r.getString("WORKING_USER_CODE");
			CLOSE_USER_CODE = r.getString("CLOSE_USER_CODE");
			WORKING_COD_GRUPO = r.getString("WORKING_COD_GRUPO");
			CLOSE_COD_GRUPO = r.getString("CLOSE_COD_GRUPO");
			SHORT_DESC = r.getString("SHORT_DESC");
			REJECT_DATE = r.getString("REJECT_DATE");
			AD_H_NODE_ID = r.getInt("AD_H_NODE_ID");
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
			if (jsonData.containsKey(INC_PK_ID)) {
				INC_PK_ID = jsonData.getInt("INC_PK_ID");
			}
			if (jsonData.containsKey(REFERENCE_NUMBER)) {
				REFERENCE_NUMBER = jsonData.getString("REFERENCE_NUMBER");
			}
			if (jsonData.containsKey(CREATION_DATE)) {
				CREATION_DATE = jsonData.getString("CREATION_DATE");
			}
			if (jsonData.containsKey(LAST_UPDATED_DATE)) {
				LAST_UPDATED_DATE = jsonData.getString("LAST_UPDATED_DATE");
			}
			if (jsonData.containsKey(CLOSE_DATE)) {
				CLOSE_DATE = jsonData.getString("CLOSE_DATE");
			}
			if (jsonData.containsKey(WORKING_DATE)) {
				WORKING_DATE = jsonData.getString("WORKING_DATE");
			}
			if (jsonData.containsKey(INC_TYPE_ID)) {
				INC_TYPE_ID = jsonData.getInt("INC_TYPE_ID");
			}
			if (jsonData.containsKey(INC_FIEL_DATA_ID)) {
				INC_FIEL_DATA_ID = jsonData.getInt("INC_FIEL_DATA_ID");
			}
			if (jsonData.containsKey(CREATION_USER_CODE)) {
				CREATION_USER_CODE = jsonData.getString("CREATION_USER_CODE");
			}
			if (jsonData.containsKey(EDITING_USER_CODE)) {
				EDITING_USER_CODE = jsonData.getString("EDITING_USER_CODE");
			}
			if (jsonData.containsKey(CREATION_COD_GRUPO)) {
				CREATION_COD_GRUPO = jsonData.getString("CREATION_COD_GRUPO");
			}
			if (jsonData.containsKey(STATE_ID)) {
				STATE_ID = jsonData.getInt("STATE_ID");
			}
			if (jsonData.containsKey(PHONE_NUMBER)) {
				PHONE_NUMBER = jsonData.getString("PHONE_NUMBER");
			}
			if (jsonData.containsKey(EMAIL)) {
				EMAIL = jsonData.getString("EMAIL");
			}
			if (jsonData.containsKey(WORKING_USER_CODE)) {
				WORKING_USER_CODE = jsonData.getString("WORKING_USER_CODE");
			}
			if (jsonData.containsKey(CLOSE_USER_CODE)) {
				CLOSE_USER_CODE = jsonData.getString("CLOSE_USER_CODE");
			}
			if (jsonData.containsKey(WORKING_COD_GRUPO)) {
				WORKING_COD_GRUPO = jsonData.getString("WORKING_COD_GRUPO");
			}
			if (jsonData.containsKey(CLOSE_COD_GRUPO)) {
				CLOSE_COD_GRUPO = jsonData.getString("CLOSE_COD_GRUPO");
			}
			if (jsonData.containsKey(SHORT_DESC)) {
				SHORT_DESC = jsonData.getString("SHORT_DESC");
			}
			if (jsonData.containsKey(REJECT_DATE)) {
				REJECT_DATE = jsonData.getString("REJECT_DATE");
			}
			if (jsonData.containsKey(AD_H_NODE_ID)) {
				AD_H_NODE_ID = jsonData.getInt("AD_H_NODE_ID");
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
				+ " ( INC_PK_ID, REFERENCE_NUMBER, CREATION_DATE, LAST_UPDATED_DATE, CLOSE_DATE, WORKING_DATE, INC_TYPE_ID, INC_FIEL_DATA_ID, CREATION_USER_CODE, EDITING_USER_CODE, CREATION_COD_GRUPO, STATE_ID, PHONE_NUMBER, EMAIL, WORKING_USER_CODE, CLOSE_USER_CODE, WORKING_COD_GRUPO, CLOSE_COD_GRUPO, SHORT_DESC, REJECT_DATE, AD_H_NODE_ID ) Values ( :INC_PK_ID, :REFERENCE_NUMBER, :CREATION_DATE, :LAST_UPDATED_DATE, :CLOSE_DATE, :WORKING_DATE, :INC_TYPE_ID, :INC_FIEL_DATA_ID, :CREATION_USER_CODE, :EDITING_USER_CODE, :CREATION_COD_GRUPO, :STATE_ID, :PHONE_NUMBER, :EMAIL, :WORKING_USER_CODE, :CLOSE_USER_CODE, :WORKING_COD_GRUPO, :CLOSE_COD_GRUPO, :SHORT_DESC, :REJECT_DATE, :AD_H_NODE_ID )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INC_PK_ID=:INC_PK_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INC_PK_ID= :INC_PK_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INC_PK_ID= :INC_PK_ID ," + ALIAS
				+ ".REFERENCE_NUMBER= :REFERENCE_NUMBER ," + ALIAS
				+ ".CREATION_DATE= :CREATION_DATE ," + ALIAS
				+ ".LAST_UPDATED_DATE= :LAST_UPDATED_DATE ," + ALIAS
				+ ".CLOSE_DATE= :CLOSE_DATE ," + ALIAS
				+ ".WORKING_DATE= :WORKING_DATE ," + ALIAS
				+ ".INC_TYPE_ID= :INC_TYPE_ID ," + ALIAS
				+ ".INC_FIEL_DATA_ID= :INC_FIEL_DATA_ID ," + ALIAS
				+ ".CREATION_USER_CODE= :CREATION_USER_CODE ," + ALIAS
				+ ".EDITING_USER_CODE= :EDITING_USER_CODE ," + ALIAS
				+ ".CREATION_COD_GRUPO= :CREATION_COD_GRUPO ," + ALIAS
				+ ".STATE_ID= :STATE_ID ," + ALIAS
				+ ".PHONE_NUMBER= :PHONE_NUMBER ," + ALIAS + ".EMAIL= :EMAIL ,"
				+ ALIAS + ".WORKING_USER_CODE= :WORKING_USER_CODE ," + ALIAS
				+ ".CLOSE_USER_CODE= :CLOSE_USER_CODE ," + ALIAS
				+ ".WORKING_COD_GRUPO= :WORKING_COD_GRUPO ," + ALIAS
				+ ".CLOSE_COD_GRUPO= :CLOSE_COD_GRUPO ," + ALIAS
				+ ".SHORT_DESC= :SHORT_DESC ," + ALIAS
				+ ".REJECT_DATE= :REJECT_DATE ," + ALIAS
				+ ".AD_H_NODE_ID= :AD_H_NODE_ID " + " where " + ALIAS
				+ ".INC_PK_ID= :INC_PK_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INC_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".REFERENCE_NUMBER like '%" + filtro + "%' or"
				+ ALIAS + ".CREATION_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".LAST_UPDATED_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".CLOSE_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".WORKING_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".INC_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".INC_FIEL_DATA_ID like '%" + filtro + "%' or" + ALIAS
				+ ".CREATION_USER_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".EDITING_USER_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".CREATION_COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".STATE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PHONE_NUMBER like '%" + filtro + "%' or" + ALIAS
				+ ".EMAIL like '%" + filtro + "%' or" + ALIAS
				+ ".WORKING_USER_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".CLOSE_USER_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".WORKING_COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".CLOSE_COD_GRUPO like '%" + filtro + "%' or" + ALIAS
				+ ".SHORT_DESC like '%" + filtro + "%' or" + ALIAS
				+ ".REJECT_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".AD_H_NODE_ID like '%" + filtro + "%' ";
	}

	public IncidencesBean toBean() throws RdhiDAOException {
		try {
			IncidencesBean obj = new IncidencesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
