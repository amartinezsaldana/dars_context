// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldCoordinatesBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldCoordinatesDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELD_COORDINATES";
	public static final String ALIAS = "input_field_coordinates";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_COORD_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String LATITUDE;
	private String LONGITUDE;
	private String MAP_DATUM;
	private String AZIMUTH;

	public InputFieldCoordinatesDAO() {
	}

	public InputFieldCoordinatesDAO(int INPUT_FIELD_COORD_ID,
			int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldCoordinatesDAO(int INPUT_FIELD_COORD_ID,
			int INPUT_FIELD_TYPE_ID, String LATITUDE, String LONGITUDE,
			String MAP_DATUM, String AZIMUTH) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.LATITUDE = LATITUDE;
		this.LONGITUDE = LONGITUDE;
		this.MAP_DATUM = MAP_DATUM;
		this.AZIMUTH = AZIMUTH;
	}

	public int getINPUT_FIELD_COORD_ID() {
		return INPUT_FIELD_COORD_ID;
	}

	public void setINPUT_FIELD_COORD_ID(int INPUT_FIELD_COORD_ID) {
		this.INPUT_FIELD_COORD_ID = INPUT_FIELD_COORD_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getLATITUDE() {
		return Utiles.esNulo(LATITUDE);
	}

	public void setLATITUDE(String LATITUDE) {
		this.LATITUDE = LATITUDE;
	}

	public String getLONGITUDE() {
		return Utiles.esNulo(LONGITUDE);
	}

	public void setLONGITUDE(String LONGITUDE) {
		this.LONGITUDE = LONGITUDE;
	}

	public String getMAP_DATUM() {
		return Utiles.esNulo(MAP_DATUM);
	}

	public void setMAP_DATUM(String MAP_DATUM) {
		this.MAP_DATUM = MAP_DATUM;
	}

	public String getAZIMUTH() {
		return Utiles.esNulo(AZIMUTH);
	}

	public void setAZIMUTH(String AZIMUTH) {
		this.AZIMUTH = AZIMUTH;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_COORD_ID = r.getInt("INPUT_FIELD_COORD_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			LATITUDE = r.getString("LATITUDE");
			LONGITUDE = r.getString("LONGITUDE");
			MAP_DATUM = r.getString("MAP_DATUM");
			AZIMUTH = r.getString("AZIMUTH");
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
				+ " ( INPUT_FIELD_COORD_ID, INPUT_FIELD_TYPE_ID, LATITUDE, LONGITUDE, MAP_DATUM, AZIMUTH ) Values ( '"
				+ this.getINPUT_FIELD_COORD_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getLATITUDE()) + "', '"
				+ escapeString(this.getLONGITUDE()) + "', '"
				+ escapeString(this.getMAP_DATUM()) + "', '"
				+ escapeString(this.getAZIMUTH()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_COORD_ID='" + this.getINPUT_FIELD_COORD_ID()
				+ "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INPUT_FIELD_COORD_ID='"
				+ this.getINPUT_FIELD_COORD_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_COORD_ID='" + this.getINPUT_FIELD_COORD_ID()
				+ "'," +

				ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "'," +

				ALIAS + ".LATITUDE='" + escapeString(this.getLATITUDE())
				+ "', " +

				ALIAS + ".LONGITUDE='" + escapeString(this.getLONGITUDE())
				+ "', " +

				ALIAS + ".MAP_DATUM='" + escapeString(this.getMAP_DATUM())
				+ "', " +

				ALIAS + ".AZIMUTH='" + escapeString(this.getAZIMUTH()) + "' " +

				" where " + ALIAS + ".INPUT_FIELD_COORD_ID='"
				+ this.getINPUT_FIELD_COORD_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_COORD_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".LATITUDE like '%" + filtro + "%' or"
				+ ALIAS + ".LONGITUDE like '%" + filtro + "%' or" + ALIAS
				+ ".MAP_DATUM like '%" + filtro + "%' or" + ALIAS
				+ ".AZIMUTH like '%" + filtro + "%' ";
	}

	public InputFieldCoordinatesBean toBean() throws RdhiDAOException {
		try {
			InputFieldCoordinatesBean obj = new InputFieldCoordinatesBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
