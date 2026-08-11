// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.IncAttachmentsBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class IncAttachmentsDAO extends AbstractDAO {

	public static final String TABLA = "INC_ATTACHMENTS";
	public static final String ALIAS = "inc_attachments";
	public static final String PRIMARY_KEY_COLUMN_NAME = "ATTACH_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int ATTACH_PK_ID;
	private String ATTACH_PATH;
	private String ATTACH_FILE_NAME;
	private int INC_ID;
	private int ATTACH_TYPE_ID;
	private String ATTACH_USER_CODE;
	private String ATTACH_COD_GRUPO;

	public IncAttachmentsDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public IncAttachmentsDAO(int ATTACH_PK_ID, String ATTACH_PATH,
			String ATTACH_FILE_NAME, int INC_ID, int ATTACH_TYPE_ID,
			String ATTACH_USER_CODE, String ATTACH_COD_GRUPO) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.ATTACH_PK_ID = ATTACH_PK_ID;
		this.ATTACH_PATH = ATTACH_PATH;
		this.ATTACH_FILE_NAME = ATTACH_FILE_NAME;
		this.INC_ID = INC_ID;
		this.ATTACH_TYPE_ID = ATTACH_TYPE_ID;
		this.ATTACH_USER_CODE = ATTACH_USER_CODE;
		this.ATTACH_COD_GRUPO = ATTACH_COD_GRUPO;
	}

	public int getATTACH_PK_ID() {
		return ATTACH_PK_ID;
	}

	public void setATTACH_PK_ID(int ATTACH_PK_ID) {
		this.ATTACH_PK_ID = ATTACH_PK_ID;
	}

	public String getATTACH_PATH() {
		return Utiles.esNulo(ATTACH_PATH);
	}

	public void setATTACH_PATH(String ATTACH_PATH) {
		this.ATTACH_PATH = ATTACH_PATH;
	}

	public String getATTACH_FILE_NAME() {
		return Utiles.esNulo(ATTACH_FILE_NAME);
	}

	public void setATTACH_FILE_NAME(String ATTACH_FILE_NAME) {
		this.ATTACH_FILE_NAME = ATTACH_FILE_NAME;
	}

	public int getINC_ID() {
		return INC_ID;
	}

	public void setINC_ID(int INC_ID) {
		this.INC_ID = INC_ID;
	}

	public int getATTACH_TYPE_ID() {
		return ATTACH_TYPE_ID;
	}

	public void setATTACH_TYPE_ID(int ATTACH_TYPE_ID) {
		this.ATTACH_TYPE_ID = ATTACH_TYPE_ID;
	}

	public String getATTACH_USER_CODE() {
		return Utiles.esNulo(ATTACH_USER_CODE);
	}

	public void setATTACH_USER_CODE(String ATTACH_USER_CODE) {
		this.ATTACH_USER_CODE = ATTACH_USER_CODE;
	}

	public String getATTACH_COD_GRUPO() {
		return Utiles.esNulo(ATTACH_COD_GRUPO);
	}

	public void setATTACH_COD_GRUPO(String ATTACH_COD_GRUPO) {
		this.ATTACH_COD_GRUPO = ATTACH_COD_GRUPO;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			ATTACH_PK_ID = r.getInt("ATTACH_PK_ID");
			ATTACH_PATH = r.getString("ATTACH_PATH");
			ATTACH_FILE_NAME = r.getString("ATTACH_FILE_NAME");
			INC_ID = r.getInt("INC_ID");
			ATTACH_TYPE_ID = r.getInt("ATTACH_TYPE_ID");
			ATTACH_USER_CODE = r.getString("ATTACH_USER_CODE");
			ATTACH_COD_GRUPO = r.getString("ATTACH_COD_GRUPO");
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
			if (jsonData.containsKey(ATTACH_PK_ID)) {
				ATTACH_PK_ID = jsonData.getInt("ATTACH_PK_ID");
			}
			if (jsonData.containsKey(ATTACH_PATH)) {
				ATTACH_PATH = jsonData.getString("ATTACH_PATH");
			}
			if (jsonData.containsKey(ATTACH_FILE_NAME)) {
				ATTACH_FILE_NAME = jsonData.getString("ATTACH_FILE_NAME");
			}
			if (jsonData.containsKey(INC_ID)) {
				INC_ID = jsonData.getInt("INC_ID");
			}
			if (jsonData.containsKey(ATTACH_TYPE_ID)) {
				ATTACH_TYPE_ID = jsonData.getInt("ATTACH_TYPE_ID");
			}
			if (jsonData.containsKey(ATTACH_USER_CODE)) {
				ATTACH_USER_CODE = jsonData.getString("ATTACH_USER_CODE");
			}
			if (jsonData.containsKey(ATTACH_COD_GRUPO)) {
				ATTACH_COD_GRUPO = jsonData.getString("ATTACH_COD_GRUPO");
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
				+ " ( ATTACH_PK_ID, ATTACH_PATH, ATTACH_FILE_NAME, INC_ID, ATTACH_TYPE_ID, ATTACH_USER_CODE, ATTACH_COD_GRUPO ) Values ( :ATTACH_PK_ID, :ATTACH_PATH, :ATTACH_FILE_NAME, :INC_ID, :ATTACH_TYPE_ID, :ATTACH_USER_CODE, :ATTACH_COD_GRUPO )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".ATTACH_PK_ID=:ATTACH_PK_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".ATTACH_PK_ID= :ATTACH_PK_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".ATTACH_PK_ID= :ATTACH_PK_ID ," + ALIAS
				+ ".ATTACH_PATH= :ATTACH_PATH ," + ALIAS
				+ ".ATTACH_FILE_NAME= :ATTACH_FILE_NAME ," + ALIAS
				+ ".INC_ID= :INC_ID ," + ALIAS
				+ ".ATTACH_TYPE_ID= :ATTACH_TYPE_ID ," + ALIAS
				+ ".ATTACH_USER_CODE= :ATTACH_USER_CODE ," + ALIAS
				+ ".ATTACH_COD_GRUPO= :ATTACH_COD_GRUPO " + " where " + ALIAS
				+ ".ATTACH_PK_ID= :ATTACH_PK_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".ATTACH_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".ATTACH_PATH like '%" + filtro + "%' or" + ALIAS
				+ ".ATTACH_FILE_NAME like '%" + filtro + "%' or" + ALIAS
				+ ".INC_ID like '%" + filtro + "%' or" + ALIAS
				+ ".ATTACH_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".ATTACH_USER_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".ATTACH_COD_GRUPO like '%" + filtro + "%' ";
	}

	public IncAttachmentsBean toBean() throws RdhiDAOException {
		try {
			IncAttachmentsBean obj = new IncAttachmentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
