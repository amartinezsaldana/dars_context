package customDaos.core;

import exceptions.RdhiDAOException;
import utilities.Utiles;
import utilities.DAOs.AbstractDAO;
import utilities.constants.DBConstants;

public class CustomCatalogDrDAO extends AbstractDAO {
	public static final String TABLA = "CATALOGUE_REQUESTS";
	public static final String ALIAS = "catalogue_requests";

	public static final String PRIMARY_KEY_COLUMN_NAME = "CR_ID";

	public String getTabla() {
		return TABLA;
	}

	public String getAlias() {
		return ALIAS;
	}

	public String getPkColumnName() {
		return PRIMARY_KEY_COLUMN_NAME;
	}

	private int CR_ID;
	private int CATALOGUE_REQUEST_ID;
	private String CATALOGUE_REQUEST_VALUE;
	private String CATALOGUE_REQUEST_SHOW;
	private int IN_FIELD_TYPE_ID;
	private String CATALOGUE_REQUEST_DESC;
	private int SERVICE_ID;
	private String SERVICE_BLOCK_ID;
	private int DATA_CATEGORY_ID;
	private int QUERY_TYPE_ID;
	private int REQ_FIELD_TYPE_ID;
	private int REQ_RSP_DATA_TYPE_ID;
	private String CR_PREALTA;

	public CustomCatalogDrDAO() {
		super(DBConstants.DB_CONNECTION_RDHI);		
	}

	public int getCR_ID() {
		return CR_ID;
	}

	public void setCR_ID(int CR_ID) {
		this.CR_ID = CR_ID;
	}

	public int getCATALOGUE_REQUEST_ID() {
		return CATALOGUE_REQUEST_ID;
	}

	public void setCATALOGUE_REQUEST_ID(int CATALOGUE_REQUEST_ID) {
		this.CATALOGUE_REQUEST_ID = CATALOGUE_REQUEST_ID;
	}

	public String getCATALOGUE_REQUEST_VALUE() {
		return Utiles.esNulo(CATALOGUE_REQUEST_VALUE);
	}

	public void setCATALOGUE_REQUEST_VALUE(String CATALOGUE_REQUEST_VALUE) {
		this.CATALOGUE_REQUEST_VALUE = CATALOGUE_REQUEST_VALUE;
	}

	public String getCATALOGUE_REQUEST_SHOW() {
		return Utiles.esNulo(CATALOGUE_REQUEST_SHOW);
	}

	public void setCATALOGUE_REQUEST_SHOW(String CATALOGUE_REQUEST_SHOW) {
		this.CATALOGUE_REQUEST_SHOW = CATALOGUE_REQUEST_SHOW;
	}

	public int getIN_FIELD_TYPE_ID() {
		return IN_FIELD_TYPE_ID;
	}

	public void setIN_FIELD_TYPE_ID(int IN_FIELD_TYPE_ID) {
		this.IN_FIELD_TYPE_ID = IN_FIELD_TYPE_ID;
	}

	public String getCATALOGUE_REQUEST_DESC() {
		return Utiles.esNulo(CATALOGUE_REQUEST_DESC);
	}

	public void setCATALOGUE_REQUEST_DESC(String CATALOGUE_REQUEST_DESC) {
		this.CATALOGUE_REQUEST_DESC = CATALOGUE_REQUEST_DESC;
	}

	public int getSERVICE_ID() {
		return SERVICE_ID;
	}

	public void setSERVICE_ID(int SERVICE_ID) {
		this.SERVICE_ID = SERVICE_ID;
	}

	public String getSERVICE_BLOCK_ID() {
		return Utiles.esNulo(SERVICE_BLOCK_ID);
	}

	public void setSERVICE_BLOCK_ID(String SERVICE_BLOCK_ID) {
		this.SERVICE_BLOCK_ID = SERVICE_BLOCK_ID;
	}

	public int getDATA_CATEGORY_ID() {
		return DATA_CATEGORY_ID;
	}

	public void setDATA_CATEGORY_ID(int DATA_CATEGORY_ID) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
	}

	public int getQUERY_TYPE_ID() {
		return QUERY_TYPE_ID;
	}

	public void setQUERY_TYPE_ID(int QUERY_TYPE_ID) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
	}

	public int getREQ_FIELD_TYPE_ID() {
		return REQ_FIELD_TYPE_ID;
	}

	//Modificado a mano para la carga de datos.
	public void setREQ_FIELD_TYPE_ID(Integer REQ_FIELD_TYPE_ID) {
		this.REQ_FIELD_TYPE_ID = 0;
		if(REQ_FIELD_TYPE_ID !=null) {
			this.REQ_FIELD_TYPE_ID = REQ_FIELD_TYPE_ID;
		}
	}

	public int getREQ_RSP_DATA_TYPE_ID() {
		return REQ_RSP_DATA_TYPE_ID;
	}

	public void setREQ_RSP_DATA_TYPE_ID(int REQ_RSP_DATA_TYPE_ID) {
		this.REQ_RSP_DATA_TYPE_ID = REQ_RSP_DATA_TYPE_ID;
	}

	public String getCR_PREALTA() {
		return Utiles.esNulo(CR_PREALTA);
	}

	public void setCR_PREALTA(String CR_PREALTA) {
		this.CR_PREALTA = CR_PREALTA;
	}
	
	public String getQueryLoadData(int serviceId, int inputId, int cspId) {
		String query = "select CATALOGUE_REQUESTS.* from CATALOGUE_REQUESTS INNER JOIN "
				+ " (SELECT CR_ID FROM CSP_IMPLEMENTS_CR WHERE CSP_ID = "+cspId+" AND CSP_IMPLEMENTS_CR.CR_IMPLEMENTED = 1) "
				+ " CRCSP ON CATALOGUE_REQUESTS.CR_ID = CRCSP.CR_ID "
				//Unimos con la tabla de configuracion de excels de prealta.
				+ " INNER JOIN pa001_input_impl_excel ON CATALOGUE_REQUESTS.IN_FIELD_TYPE_ID = pa001_input_impl_excel.PA001_INPUT_TYPE_ID"
				+ " where 1=1 and SERVICE_ID = "+ serviceId
				+ " and IN_FIELD_TYPE_ID = " + inputId;
		return query;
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
	public Object toBean() throws RdhiDAOException {
		// TODO Auto-generated method stub
		return null;
	}
}
