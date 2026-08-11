// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.InputFieldIpPortBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class InputFieldIpPortDAO extends AbstractRdhiDAO {

	public static final String TABLA = "INPUT_FIELD_IP_PORT";
	public static final String ALIAS = "input_field_ip_port";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int INPUT_FIELD_IP_PORT_ID;
	private int INPUT_FIELD_TYPE_ID;
	private String IP_V4_BINARY_ADD;
	private String IP_V6_BINARY_ADD;
	private String IP_TEXT_ADD;
	private int PORT_NUMBER;

	public InputFieldIpPortDAO() {
	}

	public InputFieldIpPortDAO(int INPUT_FIELD_IP_PORT_ID,
			int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public InputFieldIpPortDAO(int INPUT_FIELD_IP_PORT_ID,
			int INPUT_FIELD_TYPE_ID, String IP_V4_BINARY_ADD,
			String IP_V6_BINARY_ADD, String IP_TEXT_ADD, int PORT_NUMBER) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
		this.IP_V4_BINARY_ADD = IP_V4_BINARY_ADD;
		this.IP_V6_BINARY_ADD = IP_V6_BINARY_ADD;
		this.IP_TEXT_ADD = IP_TEXT_ADD;
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public int getINPUT_FIELD_IP_PORT_ID() {
		return INPUT_FIELD_IP_PORT_ID;
	}

	public void setINPUT_FIELD_IP_PORT_ID(int INPUT_FIELD_IP_PORT_ID) {
		this.INPUT_FIELD_IP_PORT_ID = INPUT_FIELD_IP_PORT_ID;
	}

	public int getINPUT_FIELD_TYPE_ID() {
		return INPUT_FIELD_TYPE_ID;
	}

	public void setINPUT_FIELD_TYPE_ID(int INPUT_FIELD_TYPE_ID) {
		this.INPUT_FIELD_TYPE_ID = INPUT_FIELD_TYPE_ID;
	}

	public String getIP_V4_BINARY_ADD() {
		return Utiles.esNulo(IP_V4_BINARY_ADD);
	}

	public void setIP_V4_BINARY_ADD(String IP_V4_BINARY_ADD) {
		this.IP_V4_BINARY_ADD = IP_V4_BINARY_ADD;
	}

	public String getIP_V6_BINARY_ADD() {
		return Utiles.esNulo(IP_V6_BINARY_ADD);
	}

	public void setIP_V6_BINARY_ADD(String IP_V6_BINARY_ADD) {
		this.IP_V6_BINARY_ADD = IP_V6_BINARY_ADD;
	}

	public String getIP_TEXT_ADD() {
		return Utiles.esNulo(IP_TEXT_ADD);
	}

	public void setIP_TEXT_ADD(String IP_TEXT_ADD) {
		this.IP_TEXT_ADD = IP_TEXT_ADD;
	}

	public int getPORT_NUMBER() {
		return PORT_NUMBER;
	}

	public void setPORT_NUMBER(int PORT_NUMBER) {
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			INPUT_FIELD_IP_PORT_ID = r.getInt("INPUT_FIELD_IP_PORT_ID");
			INPUT_FIELD_TYPE_ID = r.getInt("INPUT_FIELD_TYPE_ID");
			IP_V4_BINARY_ADD = r.getString("IP_V4_BINARY_ADD");
			IP_V6_BINARY_ADD = r.getString("IP_V6_BINARY_ADD");
			IP_TEXT_ADD = r.getString("IP_TEXT_ADD");
			PORT_NUMBER = r.getInt("PORT_NUMBER");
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
				+ " ( INPUT_FIELD_IP_PORT_ID, INPUT_FIELD_TYPE_ID, IP_V4_BINARY_ADD, IP_V6_BINARY_ADD, IP_TEXT_ADD, PORT_NUMBER ) Values ( '"
				+ this.getINPUT_FIELD_IP_PORT_ID() + "', '"
				+ this.getINPUT_FIELD_TYPE_ID() + "', '"
				+ escapeString(this.getIP_V4_BINARY_ADD()) + "', '"
				+ escapeString(this.getIP_V6_BINARY_ADD()) + "', '"
				+ escapeString(this.getIP_TEXT_ADD()) + "', '"
				+ this.getPORT_NUMBER() + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".INPUT_FIELD_IP_PORT_ID='"
				+ this.getINPUT_FIELD_IP_PORT_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".INPUT_FIELD_IP_PORT_ID='"
				+ this.getINPUT_FIELD_IP_PORT_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".INPUT_FIELD_IP_PORT_ID='" + this.getINPUT_FIELD_IP_PORT_ID()
				+ "'," +

				ALIAS + ".INPUT_FIELD_TYPE_ID='"
				+ this.getINPUT_FIELD_TYPE_ID() + "'," +

				ALIAS + ".IP_V4_BINARY_ADD='"
				+ escapeString(this.getIP_V4_BINARY_ADD()) + "', " +

				ALIAS + ".IP_V6_BINARY_ADD='"
				+ escapeString(this.getIP_V6_BINARY_ADD()) + "', " +

				ALIAS + ".IP_TEXT_ADD='" + escapeString(this.getIP_TEXT_ADD())
				+ "', " +

				ALIAS + ".PORT_NUMBER='" + this.getPORT_NUMBER() + "'" +

				" where " + ALIAS + ".INPUT_FIELD_IP_PORT_ID='"
				+ this.getINPUT_FIELD_IP_PORT_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".INPUT_FIELD_IP_PORT_ID like '%" + filtro
				+ "%' or" + ALIAS + ".INPUT_FIELD_TYPE_ID like '%" + filtro
				+ "%' or" + ALIAS + ".IP_V4_BINARY_ADD like '%" + filtro
				+ "%' or" + ALIAS + ".IP_V6_BINARY_ADD like '%" + filtro
				+ "%' or" + ALIAS + ".IP_TEXT_ADD like '%" + filtro + "%' or"
				+ ALIAS + ".PORT_NUMBER like '%" + filtro + "%' ";
	}

	public InputFieldIpPortBean toBean() throws RdhiDAOException {
		try {
			InputFieldIpPortBean obj = new InputFieldIpPortBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
