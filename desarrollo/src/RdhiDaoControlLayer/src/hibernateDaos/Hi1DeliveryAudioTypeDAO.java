// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateDaos;

import hibernateBeans.Hi1DeliveryAudioTypeBean;
import dao.AbstractRdhiDAO;

import java.sql.ResultSet;

import org.apache.commons.beanutils.BeanUtils;

import utilities.Utiles;
import exceptions.RdhiDAOException;

public class Hi1DeliveryAudioTypeDAO extends AbstractRdhiDAO {

	public static final String TABLA = "HI1_DELIVERY_AUDIO_TYPE";
	public static final String ALIAS = "hi1_delivery_audio_type";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	private int HI1_DELIVERY_AUDIO_TYPE_ID;
	private String HI1_DELIVERY_AUDIO_TYPE_SHOW;
	private String HI1_DELIVERY_AUDIO_TYPE_DESC;

	public Hi1DeliveryAudioTypeDAO() {
	}

	public Hi1DeliveryAudioTypeDAO(int HI1_DELIVERY_AUDIO_TYPE_ID,
			String HI1_DELIVERY_AUDIO_TYPE_SHOW) {
		this.HI1_DELIVERY_AUDIO_TYPE_ID = HI1_DELIVERY_AUDIO_TYPE_ID;
		this.HI1_DELIVERY_AUDIO_TYPE_SHOW = HI1_DELIVERY_AUDIO_TYPE_SHOW;
	}

	public Hi1DeliveryAudioTypeDAO(int HI1_DELIVERY_AUDIO_TYPE_ID,
			String HI1_DELIVERY_AUDIO_TYPE_SHOW,
			String HI1_DELIVERY_AUDIO_TYPE_DESC) {
		this.HI1_DELIVERY_AUDIO_TYPE_ID = HI1_DELIVERY_AUDIO_TYPE_ID;
		this.HI1_DELIVERY_AUDIO_TYPE_SHOW = HI1_DELIVERY_AUDIO_TYPE_SHOW;
		this.HI1_DELIVERY_AUDIO_TYPE_DESC = HI1_DELIVERY_AUDIO_TYPE_DESC;
	}

	public int getHI1_DELIVERY_AUDIO_TYPE_ID() {
		return HI1_DELIVERY_AUDIO_TYPE_ID;
	}

	public void setHI1_DELIVERY_AUDIO_TYPE_ID(int HI1_DELIVERY_AUDIO_TYPE_ID) {
		this.HI1_DELIVERY_AUDIO_TYPE_ID = HI1_DELIVERY_AUDIO_TYPE_ID;
	}

	public String getHI1_DELIVERY_AUDIO_TYPE_SHOW() {
		return Utiles.esNulo(HI1_DELIVERY_AUDIO_TYPE_SHOW);
	}

	public void setHI1_DELIVERY_AUDIO_TYPE_SHOW(
			String HI1_DELIVERY_AUDIO_TYPE_SHOW) {
		this.HI1_DELIVERY_AUDIO_TYPE_SHOW = HI1_DELIVERY_AUDIO_TYPE_SHOW;
	}

	public String getHI1_DELIVERY_AUDIO_TYPE_DESC() {
		return Utiles.esNulo(HI1_DELIVERY_AUDIO_TYPE_DESC);
	}

	public void setHI1_DELIVERY_AUDIO_TYPE_DESC(
			String HI1_DELIVERY_AUDIO_TYPE_DESC) {
		this.HI1_DELIVERY_AUDIO_TYPE_DESC = HI1_DELIVERY_AUDIO_TYPE_DESC;
	}

	public void load(ResultSet r) throws RdhiDAOException {
		try {
			HI1_DELIVERY_AUDIO_TYPE_ID = r.getInt("HI1_DELIVERY_AUDIO_TYPE_ID");
			HI1_DELIVERY_AUDIO_TYPE_SHOW = r
					.getString("HI1_DELIVERY_AUDIO_TYPE_SHOW");
			HI1_DELIVERY_AUDIO_TYPE_DESC = r
					.getString("HI1_DELIVERY_AUDIO_TYPE_DESC");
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
				+ " ( HI1_DELIVERY_AUDIO_TYPE_ID, HI1_DELIVERY_AUDIO_TYPE_SHOW, HI1_DELIVERY_AUDIO_TYPE_DESC ) Values ( '"
				+ this.getHI1_DELIVERY_AUDIO_TYPE_ID() + "', '"
				+ escapeString(this.getHI1_DELIVERY_AUDIO_TYPE_SHOW()) + "', '"
				+ escapeString(this.getHI1_DELIVERY_AUDIO_TYPE_DESC()) + "' )";
		return insert;
	}

	/**
	 * Método que devuelve la query necesaria para la eliminación de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que borrará el objeto en base de datos.
	 */
	public String getDelete() {
		delete = "Delete from " + TABLA + " " + ALIAS + " where " + ALIAS
				+ ".HI1_DELIVERY_AUDIO_TYPE_ID='"
				+ this.getHI1_DELIVERY_AUDIO_TYPE_ID() + "'";
		return delete;
	}

	/**
	 * Método que devuelve la query necesaria para la selección de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que se seleccionará el objeto en base de datos.
	 */
	public String getSelect() {
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".HI1_DELIVERY_AUDIO_TYPE_ID='"
				+ this.getHI1_DELIVERY_AUDIO_TYPE_ID() + "'";
		return select;
	}

	/**
	 * Método que devuelve la query necesaria para la actualización de un objeto de
	 * esta clase.
	 * @return Consulta sql por la que actualizará el objeto en base de datos.
	 */
	public String getUpdate() {

		update = "Update " + TABLA + " " + ALIAS + " set " +

		ALIAS + ".HI1_DELIVERY_AUDIO_TYPE_ID='"
				+ this.getHI1_DELIVERY_AUDIO_TYPE_ID() + "'," +

				ALIAS + ".HI1_DELIVERY_AUDIO_TYPE_SHOW='"
				+ escapeString(this.getHI1_DELIVERY_AUDIO_TYPE_SHOW()) + "', " +

				ALIAS + ".HI1_DELIVERY_AUDIO_TYPE_DESC='"
				+ escapeString(this.getHI1_DELIVERY_AUDIO_TYPE_DESC()) + "' " +

				" where " + ALIAS + ".HI1_DELIVERY_AUDIO_TYPE_ID='"
				+ this.getHI1_DELIVERY_AUDIO_TYPE_ID() + "' ";
		return update;
	}

	public String getFiltro(String filtro) {
		return " where " + ALIAS + ".HI1_DELIVERY_AUDIO_TYPE_ID like '%"
				+ filtro + "%' or" + ALIAS
				+ ".HI1_DELIVERY_AUDIO_TYPE_SHOW like '%" + filtro + "%' or"
				+ ALIAS + ".HI1_DELIVERY_AUDIO_TYPE_DESC like '%" + filtro
				+ "%' ";
	}

	public Hi1DeliveryAudioTypeBean toBean() throws RdhiDAOException {
		try {
			Hi1DeliveryAudioTypeBean obj = new Hi1DeliveryAudioTypeBean();
			BeanUtils.copyProperties(obj, this);
			return obj;
		} catch (Exception e) {
			logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiDAOException("Error en metodo toBean de "
					+ this.getClass().getName());
		}
	}

}
