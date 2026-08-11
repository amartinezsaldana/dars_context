package customDAOs;

import hibernateDAOs.IncAttachmentsDAO;

public class CustomIncAttachmentDAO extends IncAttachmentsDAO {

	
	private String REJECT_ATTACH_ID;
	private String CLOSE_ATTACH_ID;
	
	protected String query;
	
	public String getREJECT_ATTACH_ID() {
		return REJECT_ATTACH_ID;
	}
	public void setREJECT_ATTACH_ID(String rEJECT_ATTACH_ID) {
		REJECT_ATTACH_ID = rEJECT_ATTACH_ID;
	}
	public String getCLOSE_ATTACH_ID() {
		return CLOSE_ATTACH_ID;
	}
	public void setCLOSE_ATTACH_ID(String cLOSE_ATTACH_ID) {
		CLOSE_ATTACH_ID = cLOSE_ATTACH_ID;
	}
	
	/**
	 * Metodo para recuperar el comentario más reciente de un tipo en concreto para mostrarlos en lso campos 
	 * correspondientes del formulario de la incidencia.
	 * @param mapComment (propiedad del DAO que tendremos que mapear)
	 * @return
	 */
	public String getQueryAttachmentByType(){
		
		//query = "SELECT ATTACH_PK_ID, ATTACH_FILE_NAME FROM INC_ATTACHMENTS WHERE INC_ID = :INC_ID AND ATTACH_TYPE_ID = :ATTACH_TYPE_ID";
		
		query = "SELECT * FROM  (SELECT ATTACH_PK_ID, ATTACH_FILE_NAME, ATTACH_PATH "+
		" FROM INC_ATTACHMENTS  WHERE INC_ID = :INC_ID AND ATTACH_TYPE_ID = :ATTACH_TYPE_ID "+
		" ORDER BY ATTACH_PATH DESC ) WHERE ROWNUM = 1";
		
		return query;
	}
	
	public String getQueryLoadIncAttach(){
		
		query = "SELECT * FROM INC_ATTACHMENTS WHERE INC_ID = :INC_ID AND ATTACH_TYPE_ID = :ATTACH_TYPE_ID";
		return query;
	}
	
	public String getQuerySelectCountLoadIncAttach(){
		
		query = "SELECT COUNT(*) FROM INC_ATTACHMENTS WHERE INC_ID = :INC_ID";
		return query;
	}
}
