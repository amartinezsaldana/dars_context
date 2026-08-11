// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateDAOs;

import hibernateBeans.IncCommentsBean;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class IncCommentsDAO extends AbstractDAO {

	public static final String TABLA = "INC_COMMENTS";
	public static final String ALIAS = "inc_comments";
	public static final String PRIMARY_KEY_COLUMN_NAME = "COMMENTS_PK_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int COMMENTS_PK_ID;
	private String COMMENT_DATA;
	private String COMMENT_DATE;
	private int INC_ID;
	private int COM_TYPE_ID;
	private String COM_USER_CODE;
	private String COM_COD_GRUPO;

	public IncCommentsDAO() {
		super(DBConstants.DB_CONNECTION_SGI);
	}

	public IncCommentsDAO(int COMMENTS_PK_ID, String COMMENT_DATA,
			String COMMENT_DATE, int INC_ID, int COM_TYPE_ID,
			String COM_USER_CODE, String COM_COD_GRUPO) {
		super(DBConstants.DB_CONNECTION_SGI);
		this.COMMENTS_PK_ID = COMMENTS_PK_ID;
		this.COMMENT_DATA = COMMENT_DATA;
		this.COMMENT_DATE = COMMENT_DATE;
		this.INC_ID = INC_ID;
		this.COM_TYPE_ID = COM_TYPE_ID;
		this.COM_USER_CODE = COM_USER_CODE;
		this.COM_COD_GRUPO = COM_COD_GRUPO;
	}

	public int getCOMMENTS_PK_ID() {
		return COMMENTS_PK_ID;
	}

	public void setCOMMENTS_PK_ID(int COMMENTS_PK_ID) {
		this.COMMENTS_PK_ID = COMMENTS_PK_ID;
	}

	public String getCOMMENT_DATA() {
		return Utiles.esNulo(COMMENT_DATA);
	}

	public void setCOMMENT_DATA(String COMMENT_DATA) {
		this.COMMENT_DATA = COMMENT_DATA;
	}

	public String getCOMMENT_DATE() {
		return Utiles.esNulo(COMMENT_DATE);
	}

	public void setCOMMENT_DATE(String COMMENT_DATE) {
		this.COMMENT_DATE = COMMENT_DATE;
	}

	public int getINC_ID() {
		return INC_ID;
	}

	public void setINC_ID(int INC_ID) {
		this.INC_ID = INC_ID;
	}

	public int getCOM_TYPE_ID() {
		return COM_TYPE_ID;
	}

	public void setCOM_TYPE_ID(int COM_TYPE_ID) {
		this.COM_TYPE_ID = COM_TYPE_ID;
	}

	public String getCOM_USER_CODE() {
		return Utiles.esNulo(COM_USER_CODE);
	}

	public void setCOM_USER_CODE(String COM_USER_CODE) {
		this.COM_USER_CODE = COM_USER_CODE;
	}

	public String getCOM_COD_GRUPO() {
		return Utiles.esNulo(COM_COD_GRUPO);
	}

	public void setCOM_COD_GRUPO(String COM_COD_GRUPO) {
		this.COM_COD_GRUPO = COM_COD_GRUPO;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			COMMENTS_PK_ID = r.getInt("COMMENTS_PK_ID");
			COMMENT_DATA = r.getString("COMMENT_DATA");
			COMMENT_DATE = r.getString("COMMENT_DATE");
			INC_ID = r.getInt("INC_ID");
			COM_TYPE_ID = r.getInt("COM_TYPE_ID");
			COM_USER_CODE = r.getString("COM_USER_CODE");
			COM_COD_GRUPO = r.getString("COM_COD_GRUPO");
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
			if (jsonData.containsKey(COMMENTS_PK_ID)) {
				COMMENTS_PK_ID = jsonData.getInt("COMMENTS_PK_ID");
			}
			if (jsonData.containsKey(COMMENT_DATA)) {
				COMMENT_DATA = jsonData.getString("COMMENT_DATA");
			}
			if (jsonData.containsKey(COMMENT_DATE)) {
				COMMENT_DATE = jsonData.getString("COMMENT_DATE");
			}
			if (jsonData.containsKey(INC_ID)) {
				INC_ID = jsonData.getInt("INC_ID");
			}
			if (jsonData.containsKey(COM_TYPE_ID)) {
				COM_TYPE_ID = jsonData.getInt("COM_TYPE_ID");
			}
			if (jsonData.containsKey(COM_USER_CODE)) {
				COM_USER_CODE = jsonData.getString("COM_USER_CODE");
			}
			if (jsonData.containsKey(COM_COD_GRUPO)) {
				COM_COD_GRUPO = jsonData.getString("COM_COD_GRUPO");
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
				+ " ( COMMENTS_PK_ID, COMMENT_DATA, COMMENT_DATE, INC_ID, COM_TYPE_ID, COM_USER_CODE, COM_COD_GRUPO ) Values ( :COMMENTS_PK_ID, :COMMENT_DATA, :COMMENT_DATE, :INC_ID, :COM_TYPE_ID, :COM_USER_CODE, :COM_COD_GRUPO )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".COMMENTS_PK_ID=:COMMENTS_PK_ID";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".COMMENTS_PK_ID= :COMMENTS_PK_ID";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".COMMENTS_PK_ID= :COMMENTS_PK_ID ," + ALIAS
				+ ".COMMENT_DATA= :COMMENT_DATA ," + ALIAS
				+ ".COMMENT_DATE= :COMMENT_DATE ," + ALIAS
				+ ".INC_ID= :INC_ID ," + ALIAS + ".COM_TYPE_ID= :COM_TYPE_ID ,"
				+ ALIAS + ".COM_USER_CODE= :COM_USER_CODE ," + ALIAS
				+ ".COM_COD_GRUPO= :COM_COD_GRUPO " + " where " + ALIAS
				+ ".COMMENTS_PK_ID= :COMMENTS_PK_ID";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".COMMENTS_PK_ID like '%" + filtro + "%' or"
				+ ALIAS + ".COMMENT_DATA like '%" + filtro + "%' or" + ALIAS
				+ ".COMMENT_DATE like '%" + filtro + "%' or" + ALIAS
				+ ".INC_ID like '%" + filtro + "%' or" + ALIAS
				+ ".COM_TYPE_ID like '%" + filtro + "%' or" + ALIAS
				+ ".COM_USER_CODE like '%" + filtro + "%' or" + ALIAS
				+ ".COM_COD_GRUPO like '%" + filtro + "%' ";
	}

	public IncCommentsBean toBean() throws RdhiDAOException {
		try {
			IncCommentsBean obj = new IncCommentsBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
