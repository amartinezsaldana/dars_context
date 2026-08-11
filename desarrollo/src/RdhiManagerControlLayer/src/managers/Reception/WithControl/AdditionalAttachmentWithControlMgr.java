package managers.Reception.WithControl;

import hibernateRspWithControlBeans.AdditionalAttachmentsBean;
import hibernateRspWithControlDaos.AdditionalAttachmentsDAO;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.manager.AbstractMgr;

public class AdditionalAttachmentWithControlMgr extends AbstractMgr {
	
	/**
	 * Metodo que inserta un nuevo registro en la tabla ADDITIONAL_ATTACHMENTS
	 * 
	 * @param attachmentPath
	 * @param attachFileName
	 * @param responseId
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertAdditionalAttachment(String attachmentPath, String attachFileName, int responseId, int signatureId) throws RdhiManagerException {

		int additionalAttachmentId = 0;
		try 
		{  	
			AdditionalAttachmentsDAO attachmentDao = new AdditionalAttachmentsDAO();
			attachmentDao.setADDITIONAL_ATTACHMENT_PATH(attachmentPath);
			attachmentDao.setADDITIONAL_ATTACHMENT_FILENAME(attachFileName);
			attachmentDao.setRESPONSE_ID(responseId);
			attachmentDao.setSIGNATURE_ID(signatureId);
			additionalAttachmentId = attachmentDao.insert(null, 0);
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

		return additionalAttachmentId;
	}
	
	
	/**
	 * Metodo que actializa un registro de la tabla ADDITIONAL_ATTACHMENTS
	 * @param attachmentPath
	 * @param attachFileName
	 * @param responseId
	 * @param signatureId
	 * @throws RdhiManagerException
	 */
	public void updateAdditionalAttachment(String attachmentPath, String attachFileName, int responseId, int signatureId, int attachmentId) throws RdhiManagerException {

		try 
		{  	
			AdditionalAttachmentsDAO attachmentDao = new AdditionalAttachmentsDAO();
			attachmentDao.setADDITIONAL_ATTACHMENT_PATH(attachmentPath);
			attachmentDao.setADDITIONAL_ATTACHMENT_FILENAME(attachFileName);
			attachmentDao.setRESPONSE_ID(responseId);
			attachmentDao.setSIGNATURE_ID(signatureId);
			attachmentDao.setADDITIONAL_ATTACHMENT_ID(attachmentId);
			attachmentDao.update(null, 0);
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
	}

	
	/**
	 * Método para recuperar los datos de un adjunto de la BBDD de respuestas.
	 * @param attachmentId
	 * @return
	 * @throws RdhiManagerException
	 */
	public AdditionalAttachmentsBean selectAdditionalAttachment(int attachmentId) throws RdhiManagerException {

		try 
		{  	
			AdditionalAttachmentsDAO attachmentDao = new AdditionalAttachmentsDAO();			
			attachmentDao.setADDITIONAL_ATTACHMENT_ID(attachmentId);
			attachmentDao.select(null, 0);
			
			return attachmentDao.toBean();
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
	}
	
	/**
	 * Método para borrar un registro de la tabla de adjuntos de la BBDD de datos de respuestas.
	 * @param attachmentId
	 * @return
	 * @throws RdhiManagerException
	 */
	public void deleteAdditionalAttachment(int attachmentId) throws RdhiManagerException {

		try 
		{  	
			AdditionalAttachmentsDAO attachmentDao = new AdditionalAttachmentsDAO();			
			attachmentDao.setADDITIONAL_ATTACHMENT_ID(attachmentId);
			attachmentDao.delete(null, 0);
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
	}
}
