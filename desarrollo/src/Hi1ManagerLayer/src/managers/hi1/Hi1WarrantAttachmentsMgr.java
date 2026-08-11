package managers.hi1;

import java.io.File;
import java.sql.Blob;

import org.apache.commons.codec.binary.Base64;

import customDaos.CustomHi1RequestsDAO;
import customDaos.CustomWarrantAttachmentsDAO;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;
import hibernateBeans.Hi1RequestsBean;
import hibernateBeans.WarrantAttachmentsBean;
import hibernateDaos.Hi1RequestsDAO;
import hibernateDaos.WarrantAttachmentsDAO;
import hibernateDaos.WarrantsDAO;

/**
 * 
 * Manager encargado de operaciones sobre la tabla WARRANTS_ATTACHMENTS
 *
 */
public class Hi1WarrantAttachmentsMgr extends AbstractMgr {
	
	/**
	 * Método que inserta el adjunto del Mandamiento en BBDD
	 * @param pathFile
	 * @param fileName
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertWarrantAttachment(String pathFile, String fileName) throws RdhiManagerException {
		
		int warrantAttachmentId = 0;

		try 
		{  	
			//Insertamos el Warrant Attachment en BD
			WarrantAttachmentsDAO warrantAttachmentsDAO = new WarrantAttachmentsDAO(warrantAttachmentId, pathFile, fileName);
			warrantAttachmentId = warrantAttachmentsDAO.insert(null, 0);			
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
	
	public byte[] readFilefromDatabase(Blob filecontent) throws RdhiManagerException {
		
		byte[] fileContentByteArray = null;

		try 
		{  	
			int blobLength = (int) filecontent.length();
			
			//Decodificamos el contenido ya que en la BBDD viene almacenado como Base64.
			//Lo decodificamos porque posteriormente el JAXB al hacer el marshal lo codifica automaticamente a Base64,
			// y por ello es necesario tenerlo en este punto sin codificar
			fileContentByteArray = Base64.decodeBase64(filecontent.getBytes(1, blobLength));
					
		} 
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return fileContentByteArray;
	}
	
	/**
	 * Metodo utilizado para poder extraer la ruta al fichero de un WARRANT_ATTACHMENT
	 * @param req
	 * @return
	 * @throws RdhiManagerException 
	 */
	public File getWarrantAttachmentPathByLiid(String requestId) throws RdhiManagerException {
		try {
			
			CustomHi1RequestsDAO customHi1ReqDao = new CustomHi1RequestsDAO();
			Hi1RequestsDAO hi1ReqDao = new Hi1RequestsDAO();
			
			CustomWarrantAttachmentsDAO customWarrantAttachDao = new CustomWarrantAttachmentsDAO();
			WarrantAttachmentsDAO warrantAttachDao = new WarrantAttachmentsDAO();
			WarrantAttachmentsBean warrantAttachBean = new WarrantAttachmentsBean();
			
			String query = customHi1ReqDao.getSelectFromApiRequestId(requestId);
			Hi1RequestsBean hi1ReqBean = (Hi1RequestsBean) hi1ReqDao.getBeanObject(query, 0);
			
			WarrantsDAO warrantsDAO = new WarrantsDAO();
			warrantsDAO.setWARRANT_PK_ID(hi1ReqBean.getWARRANT_ID());
			warrantsDAO.select(null, 0);
			
						
			if(warrantsDAO.getWARRANT_ATTACHMENT_ID()!=0){
				query = customWarrantAttachDao.getSelectById(warrantsDAO.getWARRANT_ATTACHMENT_ID());

				warrantAttachBean = (WarrantAttachmentsBean) warrantAttachDao.getBeanObject(query, 0);
				
				if(warrantAttachBean.getWARRANT_ATTACHMENT_PATH() != null && warrantAttachBean.getWARRANT_FILENAME() != null){		
					
					Utiles.log.infoLog("Recuperamos el fichero de la ruta especificada");
					return new File(warrantAttachBean.getWARRANT_ATTACHMENT_PATH()+""+warrantAttachBean.getWARRANT_FILENAME());
				}
			}
			return null;
			
		}catch(Exception e) {
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
	}


}
