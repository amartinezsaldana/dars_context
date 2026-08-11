package managers.Reception.WithControl;

import utilities.manager.AbstractMgr;
import customDaos.WithControl.CustomWarrantAttachmentsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class WarrantAttachmentWithControlMgr extends AbstractMgr{
	
	/**
	 * Método que inserta en la tabla WARRANT_ATTACHMENTS (debido a la columna de tipo BLOB es necesario particularizarlo)
	 * @return
	 */
	public int insertWarrantAttachment(String fileContentHex64, String fileName) throws RdhiManagerException {
		
		int warrantAttachmentId = 0;

		try 
		{  	
			//Insertamos el Warrant Attachment en BD
			CustomWarrantAttachmentsDAO customWarrantAttachmentsDAO = new CustomWarrantAttachmentsDAO();
			warrantAttachmentId = customWarrantAttachmentsDAO.insertWarrantAttachments(fileContentHex64,fileName);				
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return warrantAttachmentId;
	}
  }