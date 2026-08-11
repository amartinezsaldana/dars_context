package customDaos;

import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;
import exceptions.RdhiDAOException;

public class CustomHi1InputFields extends AbstractDAO {

	private static final long serialVersionUID = 1L;
	//beanParam
	private int warrantPkId;
	private int hi1TelephonyId;

	
	public CustomHi1InputFields() {
		super(DBConstants.DB_CONNECTION_RDHI);
	}
	
	public CustomHi1InputFields(String dbConnection) {
		super(dbConnection);
	}

	
	/**
	 * devuelve la query para borrar de la tabla de HI1_INPUT_FIELD_TELEPHONY el dato aportado de las hi1request de un mandamiento
	 * @return
	 */
	public String getDeleteTelephonyByWarrantPkId(){
		String query= "delete " +
				"from HI1_INPUT_FIELD_TELEPHONY " +
				"where HI1_INPUT_FIELD_TELEPHONY_ID in " +
				"(select INPUT_FIELD_ID from HI1_REQUESTS where WARRANT_ID=:warrantPkId)";
		
		return query;
	}
	
	/**
	 * devuelve la query para borrar de la tabla de HI1_INPUT_FIELD_VALUES el dato aportado de las hi1request de un mandamiento
	 * @return
	 */
	public String getDeleteValuesByWarrantPkId(){
		
		String query = "delete " +
				"from HI1_INPUT_FIELD_VALUES " +
				"where INPUT_FIELD_ID in " +
				"(select INPUT_FIELD_ID from HI1_REQUESTS where WARRANT_ID=:warrantPkId)";
		return query;
	}
	/**
	 * devuelve la query para contar el numero de registros de HI1_INPUT_FIELD_TELEPHONY con un hi1TelephonyId
	 * @return
	 */
	public String getCountTelephonyByTelephonyId(){
		String query = "select count(HI1_INPUT_FIELD_TELEPHONY_ID) from HI1_INPUT_FIELD_TELEPHONY where HI1_INPUT_FIELD_TELEPHONY_ID=:hi1TelephonyId ";
		
		return query;
	}
	/**
	 * devuelve el beanParam
	 * @return
	 */
	public int getWarrantPkId() {
		return warrantPkId;
	}


	/**
	 * settea el beanParam
	 * @param warrantPkId
	 */
	public void setWarrantPkId(int warrantPkId) {
		this.warrantPkId = warrantPkId;
	}

	/**
	 * devuelve el beanParam
	 * @return hi1TelephonyId
	 */
	public int getHi1TelephonyId() {
		return hi1TelephonyId;
	}

	/**
	 * settea el beanParam
	 * @param hi1TelephonyId
	 */
	public void setHi1TelephonyId(int hi1TelephonyId) {
		this.hi1TelephonyId = hi1TelephonyId;
	}


	@Override
	public String getUpdate() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getInsert() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getSelect() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getDelete() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getTabla() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getAlias() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getPkColumnName() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object toBean() throws RdhiDAOException {
		// TODO Auto-generated method stub
		return null;
	}

	
}
