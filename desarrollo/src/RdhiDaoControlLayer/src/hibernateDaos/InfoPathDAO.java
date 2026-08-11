// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InfoPathBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InfoPathDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INFO_PATH";
	public static final String ALIAS = "info_path";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INFO_PATH_ID;
	private int INFO_FTP_ID;
	private String PATH_STRING;
	private int PATH_TYPE_ID;

	public InfoPathDAO() {
	}

	public InfoPathDAO(int INFO_PATH_ID, int PATH_TYPE_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public InfoPathDAO(int INFO_PATH_ID, int INFO_FTP_ID, String PATH_STRING,
			int PATH_TYPE_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
		this.INFO_FTP_ID = INFO_FTP_ID;
		this.PATH_STRING = PATH_STRING;
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public int getINFO_PATH_ID() {
		return INFO_PATH_ID;
	}

	public void setINFO_PATH_ID(int INFO_PATH_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
	}

	public int getINFO_FTP_ID() {
		return INFO_FTP_ID;
	}

	public void setINFO_FTP_ID(int INFO_FTP_ID) {
		this.INFO_FTP_ID = INFO_FTP_ID;
	}

	public String getPATH_STRING() {
		return Utiles.esNulo(PATH_STRING);
	}

	public void setPATH_STRING(String PATH_STRING) {
		this.PATH_STRING = PATH_STRING;
	}

	public int getPATH_TYPE_ID() {
		return PATH_TYPE_ID;
	}

	public void setPATH_TYPE_ID(int PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INFO_PATH_ID = r.getInt("INFO_PATH_ID");
			INFO_FTP_ID = r.getInt("INFO_FTP_ID");
			PATH_STRING = r.getString("PATH_STRING");
			PATH_TYPE_ID = r.getInt("PATH_TYPE_ID");
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo load de "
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
				+ " ( INFO_PATH_ID, INFO_FTP_ID, PATH_STRING, PATH_TYPE_ID ) Values ( '"
				+ this.getINFO_PATH_ID() + "', '" + this.getINFO_FTP_ID()
				+ "', '" + escapeString(this.getPATH_STRING()) + "', '"
				+ this.getPATH_TYPE_ID() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INFO_PATH_ID='" + this.getINFO_PATH_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INFO_PATH_ID='"
				+ this.getINFO_PATH_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INFO_PATH_ID='" + this.getINFO_PATH_ID() + "'," +

		ALIAS + ".INFO_FTP_ID='" + this.getINFO_FTP_ID() + "'," +

		ALIAS + ".PATH_STRING='" + escapeString(this.getPATH_STRING()) + "', " +

		ALIAS + ".PATH_TYPE_ID='" + this.getPATH_TYPE_ID() + "'" +

		" where " + ALIAS + ".INFO_PATH_ID='" + this.getINFO_PATH_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INFO_PATH_ID like '%" + filtro + "%' or"
				+ ALIAS + ".INFO_FTP_ID like '%" + filtro + "%' or" + ALIAS
				+ ".PATH_STRING like '%" + filtro + "%' or" + ALIAS
				+ ".PATH_TYPE_ID like '%" + filtro + "%' ";
	}

	public InfoPathBean toBean() throws RdhiDAOException {
		try {
			InfoPathBean obj = new InfoPathBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
