package customBeans;

public class CustomRequestsTreeBean {
	private String COD_GRUPO;
	private String REQUEST_ID;
	
	public CustomRequestsTreeBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public CustomRequestsTreeBean(String cOD_GRUPO, String rEQUEST_ID) {
		super();
		COD_GRUPO = cOD_GRUPO;
		REQUEST_ID = rEQUEST_ID;
	}
	
	public String getCOD_GRUPO() {
		return COD_GRUPO;
	}
	public void setCOD_GRUPO(String cOD_GRUPO) {
		COD_GRUPO = cOD_GRUPO;
	}
	public String getREQUEST_ID() {
		return REQUEST_ID;
	}
	public void setREQUEST_ID(String rEQUEST_ID) {
		REQUEST_ID = rEQUEST_ID;
	}
}
