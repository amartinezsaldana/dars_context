// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldNumSerieBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldNumSerieDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELD_NUM_SERIE";
	public static final String ALIAS = "input_field_num_serie";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_NUM_SERIE_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String DEVICE_ID_TYPE;
	private String TELEPHONY_DEVICE_ID;
	private String SUBSCRIBER_ID;
	private String NATIONAL_TELEPHONY_DEVICE;

	public InputFieldNumSerieDAO() {
	}

	public InputFieldNumSerieDAO(int INPUT_FIELD_NUM_SERIE_ID,
			int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_NUM_SERIE_ID = INPUT_FIELD_NUM_SERIE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldNumSerieDAO(int INPUT_FIELD_NUM_SERIE_ID,
			int INPUT_FIELD_TYPE_ID, String DEVICE_ID_TYPE,
			String TELEPHONY_DEVICE_ID, String SUBSCRIBER_ID,
			String NATIONAL_TELEPHONY_DEVICE) {
		this.INPUT_FIELD_NUM_SERIE_ID = INPUT_FIELD_NUM_SERIE_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.DEVICE_ID_TYPE = DEVICE_ID_TYPE;
		this.TELEPHONY_DEVICE_ID = TELEPHONY_DEVICE_ID;
		this.SUBSCRIBER_ID = SUBSCRIBER_ID;
		this.NATIONAL_TELEPHONY_DEVICE = NATIONAL_TELEPHONY_DEVICE;
	}

	public int getINPUT_FIELD_NUM_SERIE_ID() {
		return INPUT_FIELD_NUM_SERIE_ID;
	}

	public void setINPUT_FIELD_NUM_SERIE_ID(int INPUT_FIELD_NUM_SERIE_ID) {
		this.INPUT_FIELD_NUM_SERIE_ID = INPUT_FIELD_NUM_SERIE_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getDEVICE_ID_TYPE() {
		return Utiles.esNulo(DEVICE_ID_TYPE);
	}

	public void setDEVICE_ID_TYPE(String DEVICE_ID_TYPE) {
		this.DEVICE_ID_TYPE = DEVICE_ID_TYPE;
	}

	public String getTELEPHONY_DEVICE_ID() {
		return Utiles.esNulo(TELEPHONY_DEVICE_ID);
	}

	public void setTELEPHONY_DEVICE_ID(String TELEPHONY_DEVICE_ID) {
		this.TELEPHONY_DEVICE_ID = TELEPHONY_DEVICE_ID;
	}

	public String getSUBSCRIBER_ID() {
		return Utiles.esNulo(SUBSCRIBER_ID);
	}

	public void setSUBSCRIBER_ID(String SUBSCRIBER_ID) {
		this.SUBSCRIBER_ID = SUBSCRIBER_ID;
	}

	public String getNATIONAL_TELEPHONY_DEVICE() {
		return Utiles.esNulo(NATIONAL_TELEPHONY_DEVICE);
	}

	public void setNATIONAL_TELEPHONY_DEVICE(String NATIONAL_TELEPHONY_DEVICE) {
		this.NATIONAL_TELEPHONY_DEVICE = NATIONAL_TELEPHONY_DEVICE;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_NUM_SERIE_ID = r.getInt("INPUT_FIELD_NUM_SERIE_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			DEVICE_ID_TYPE = r.getString("DEVICE_ID_TYPE");
			TELEPHONY_DEVICE_ID = r.getString("TELEPHONY_DEVICE_ID");
			SUBSCRIBER_ID = r.getString("SUBSCRIBER_ID");
			NATIONAL_TELEPHONY_DEVICE = r
					.getString("NATIONAL_TELEPHONY_DEVICE");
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
				+ " ( INPUT_FIELD_NUM_SERIE_ID, INPUT_FIELD_TYPE_ID, DEVICE_ID_TYPE, TELEPHONY_DEVICE_ID, SUBSCRIBER_ID, NATIONAL_TELEPHONY_DEVICE ) Values ( '"
				+ this.getINPUT_FIELD_NUM_SERIE_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getDEVICE_ID_TYPE()) + "', '"
				+ escapeString(this.getTELEPHONY_DEVICE_ID()) + "', '"
				+ escapeString(this.getSUBSCRIBER_ID()) + "', '"
				+ escapeString(this.getNATIONAL_TELEPHONY_DEVICE()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_NUM_SERIE_ID='"
				+ this.getINPUT_FIELD_NUM_SERIE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INPUT_FIELD_NUM_SERIE_ID='"
				+ this.getINPUT_FIELD_NUM_SERIE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_NUM_SERIE_ID='"
				+ this.getINPUT_FIELD_NUM_SERIE_ID() + "'," +

				ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "'," +

				ALIAS + ".DEVICE_ID_TYPE='"
				+ escapeString(this.getDEVICE_ID_TYPE()) + "', " +

				ALIAS + ".TELEPHONY_DEVICE_ID='"
				+ escapeString(this.getTELEPHONY_DEVICE_ID()) + "', " +

				ALIAS + ".SUBSCRIBER_ID='"
				+ escapeString(this.getSUBSCRIBER_ID()) + "', " +

				ALIAS + ".NATIONAL_TELEPHONY_DEVICE='"
				+ escapeString(this.getNATIONAL_TELEPHONY_DEVICE()) + "' " +

				" where " + ALIAS + ".INPUT_FIELD_NUM_SERIE_ID='"
				+ this.getINPUT_FIELD_NUM_SERIE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_NUM_SERIE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".DEVICE_ID_TYPE like '%" + filtro
				+ "%' or" + ALIAS + ".TELEPHONY_DEVICE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".SUBSCRIBER_ID like '%" + filtro + "%' or"
				+ ALIAS + ".NATIONAL_TELEPHONY_DEVICE like '%" + filtro + "%' ";
	}

	public InputFieldNumSerieBean toBean() throws RdhiDAOException {
		try {
			InputFieldNumSerieBean obj = new InputFieldNumSerieBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
