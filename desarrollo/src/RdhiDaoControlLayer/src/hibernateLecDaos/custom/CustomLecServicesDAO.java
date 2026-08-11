// Generated 11-abr-2018 11:07:56 by Hibernate Tools 3.4.0.CR1
package hibernateLecDaos.custom;

import exceptions.RdhiDAOException;
import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;

public class CustomLecServicesDAO extends AbstractDAO {

	private static final long serialVersionUID = 1L;

	public static final String TABLA = "SERVICES";
	public static final String ALIAS = "SERVICES";

	public static final String PRIMARY_KEY_COLUMN_NAME = "SERVICE_ID";
	
	private int SERVICE_ID;
	private String SERVICE_VALUE;
	private String SERVICE_SHOW;
	private String SERVICE_DESC;
	
	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}	
	
	public CustomLecServicesDAO() {
		super(DBConstants.DB_CONNECTION_LEC);
	}

	public CustomLecServicesDAO(String dbConnection) {
		super(dbConnection);
	}

	public CustomLecServicesDAO(String dbConnection, int SERVICE_ID, String SERVICE_VALUE) {
		super(dbConnection);
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public CustomLecServicesDAO(String dbConnection, int SERVICE_ID, String SERVICE_VALUE,
			String SERVICE_SHOW, String SERVICE_DESC) {
		super(dbConnection);
		this.SERVICE_ID = SERVICE_ID;
		this.SERVICE_VALUE = SERVICE_VALUE;
		this.SERVICE_SHOW = SERVICE_SHOW;
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(int SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_VALUE() {
		return Utiles.esNulo(SERVICE_VALUE);
	}

	public void setSERVICE_VALUE(String SERVICE_VALUE) {
		this.SERVICE_VALUE = SERVICE_VALUE;
	}

	public String getSERVICE_SHOW() {
		return Utiles.esNulo(SERVICE_SHOW);
	}

	public void setSERVICE_SHOW(String SERVICE_SHOW) {
		this.SERVICE_SHOW = SERVICE_SHOW;
	}

	public String getSERVICE_DESC() {
		return Utiles.esNulo(SERVICE_DESC);
	}

	public void setSERVICE_DESC(String SERVICE_DESC) {
		this.SERVICE_DESC = SERVICE_DESC;
	}

	public String getServicesByCsp() {
		return SERVICE_DESC;
	}
	
	@Override
	public String getUpdate() {
		return null;
	}

	@Override
	public String getInsert() {
		return null;
	}

	@Override
	public String getSelect() {
		return "SELECT * FROM " + TABLA;
	}

	@Override
	public String getDelete() {
		return null;
	}

	@Override
	public Object toBean() throws RdhiDAOException {
		return null;
	}
	
}
