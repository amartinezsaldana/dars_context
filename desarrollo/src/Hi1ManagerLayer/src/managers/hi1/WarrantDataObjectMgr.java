package managers.hi1;

import files.FileUtilities;
import generatedAPIClasses.WarrantData;
import hibernateDaos.WarrantAttachmentsDAO;
import hibernateDaos.WarrantsDAO;

import javax.xml.datatype.XMLGregorianCalendar;

import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import utilities.Utiles;
import utilities.manager.AbstractMgr;

public class WarrantDataObjectMgr extends AbstractMgr {
	
	/**
	 * Método en el que obtenemos el objeto WarrantData
	 * @param warrantId
	 * @return
	 * @throws Exception
	 */
	public WarrantData getWarrantData(int warrantId) throws Exception {
		
		WarrantData warrantData = new WarrantData();
		byte[] fileContent = null;
		FileUtilities fileUtil = new FileUtilities();
		
		try {
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(warrantId);
			warrantsDAO.select(null, 0);
			
			/**TICKET 0003176*/
			/*XMLGregorianCalendar warrantCreationDate = Utiles.getXMLGregorianCalendarFormat(warrantsDAO.getWARRANT_CREATION_DATE());
			warrantData.setWarrantCreationDate(warrantCreationDate);*/
			XMLGregorianCalendar warrantDocCreationDate = Utiles.getXMLGregorianCalendarFormat(warrantsDAO.getWARRANT_DOCUMENT_DATE());
			warrantData.setWarrantCreationDate(warrantDocCreationDate);
			warrantData.setWarrantID(warrantsDAO.getWARRANT_ID_XML());
			
			WarrantAttachmentsDAO warrantAttachmentDAO = new WarrantAttachmentsDAO();
			warrantAttachmentDAO.setWARRANT_ATTACHMENT_ID(warrantsDAO.getWARRANT_ATTACHMENT_ID());
			warrantAttachmentDAO.select(null,0);
			
			String warrantAttachmentName = warrantAttachmentDAO.getWARRANT_FILENAME();
			String path = warrantAttachmentDAO.getWARRANT_ATTACHMENT_PATH();
			fileContent =  fileUtil.getFileContentByPath(path, warrantAttachmentName);
			
			warrantData.setWarrantAttachment(fileContent);
			
			warrantData.setWarrantAttachmentFileName(warrantAttachmentDAO.getWARRANT_FILENAME());
			
			
		}
		catch (RdhiDAOException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return warrantData;
		
	}

}
