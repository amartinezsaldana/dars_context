package customDaos.WithControl;

import hibernateRspWithControlDaos.AdditionalAttachmentsDAO;

public class CustomAdditionalAttachmentDAO extends AdditionalAttachmentsDAO {
	
	public static final String TABLA = "ADDITIONAL_ATTACHMENTS";
	public static final String ALIAS = "additional_attachments";
	
	public CustomAdditionalAttachmentDAO() {
	}
	
	/*Método que recupera todos los adjuntos de las respuesta.*/
	public String getAttachmentIdFromResponseId(){
		select = "Select " + ALIAS + ".* from " + TABLA + " " + ALIAS
				+ " where " + ALIAS + ".RESPONSE_ID='" + this.getRESPONSE_ID()
				+ "'";
		return select;
	}	
 }