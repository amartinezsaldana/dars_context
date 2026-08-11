package managers.Reception.WithControl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiGenerateAttachmentException;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;
import files.local.LocalFileUtilities;
import generatedClasses.AdditionalAttachment;
import generatedClasses.NationalResponsePayload;
import hibernateRspWithControlBeans.AdditionalAttachmentsBean;

public class AttachmentGeneratorWithControlMgr extends AbstractMgr {

	/**
	 * Método que recupera los adjuntos de la respuesta guardandolos en una ruta y 
	 * posteriormente insertando la ruta en BBDD.
	 * 
	 * @param requestNumber
	 * @param xmlFileName
	 * @param nationalResponsePayload
	 * @throws RdhiGenerateAttachmentException
	 */
	public void generateAttachmentsIntoPathAndInsertBD(String requestNumber, String xmlFileName, NationalResponsePayload nationalResponsePayload) throws RdhiGenerateAttachmentException{
		
		List<AdditionalAttachment> listaAttachments = new ArrayList<AdditionalAttachment>();
		ResponsesWithControlMgr responsesWithControlMgr = new ResponsesWithControlMgr();
		AdditionalAttachmentWithControlMgr attachmentControlMgr = new AdditionalAttachmentWithControlMgr();
		FileUtilities fileUtil = new FileUtilities();
		HashMap<String, byte[]> hMapFile = new HashMap<String, byte[]>();
		ArrayList<Integer> generatedAttachmentsList = new ArrayList<>();
		int responseId=0;
		
		try{				
			//Si tenemos adjunto en la respuesta
			if (nationalResponsePayload != null && nationalResponsePayload.getAdditionalAttachment() != null){
				
				// Obtenemos el listado de ficheros adjuntos que contiene el XML 
				listaAttachments = nationalResponsePayload.getAdditionalAttachment();
				responseId = responsesWithControlMgr.getResponseIdByResponseFilename(xmlFileName);
				//Por cada adjunto del XML de la respuesta, lo insertamos en la ruta especificada.
				for (int i = 0; i< listaAttachments.size(); ++i)
				{				
					// Creamos el fichero en la ruta definida.
					if((listaAttachments.get(i).getFileName() != null)&&(listaAttachments.get(i).getAttachment() != null)){
						String attachmentPath = "";
						int attachmentId = 0;
						
						String attachmentFileName = listaAttachments.get(i).getFileName(); 
						hMapFile.put(attachmentFileName, listaAttachments.get(i).getAttachment());
						PathItem pathItems = new PathItem();
						pathItems.loadHiAPathItembyReqNum(requestNumber);
						
						String pathDate = xmlFileName.split("_")[5];
						pathItems.setDate(pathDate);
						
						/*Insertamos el adjunto en BBDD con el attachmentPath vacio*/
						attachmentId = attachmentControlMgr.insertAdditionalAttachment(attachmentPath, attachmentFileName, responseId, 0);
						generatedAttachmentsList.add(attachmentId);
						
						/*Recuperamos la ruta en la que debemos dejar el fichero.*/
						attachmentPath = fileUtil.getPathByPathType(PathConstants.PT_HIA_REC_PROCESADOS, pathItems);
						
						/*ticket 0002985 añadimos a la ruta de los adjuntos el nivel del id del adjunto generado en BBDD, para que en caso de venir adjuntos
						 * con el mismo nombre no se produzca un error al escribirse en la misma ruta.*/
						attachmentPath += "att"+attachmentId+"/";
						infoLog("Generando adjunto: " + listaAttachments.get(i).getFileName() + " en " + attachmentPath);
						/*Escribimos el fichero en la ruta correspondiente*/
						LocalFileUtilities.writeFilesToLocalPath(hMapFile, attachmentPath);						
						
						/*Actualizamos el registro del adjunto en BBDD para incluir la ruta final en la que se ha dejado*/
						attachmentControlMgr.updateAdditionalAttachment(attachmentPath, attachmentFileName, responseId, 0, attachmentId);
						
						/*Es necesario limpiar el hashMap en cada iteración, ya que si no, se intenta procesar un fichero que 
						 * ya se ha procesado, por no haberse eliminado de la lista.
						 * Consultar el ticket 0002905:*/
						hMapFile.clear();
					}
				}
			
			
			}
		} 
		catch (RdhiDAOException e) {
			errorLog(e.getMessage(), e);
			rollBackAttachments(generatedAttachmentsList);
			throw new RdhiGenerateAttachmentException("Error al generar los ficheros adjuntos: " + e.getMessage());
		}catch (Exception e) {
			errorLog(e.getMessage(), e);
			rollBackAttachments(generatedAttachmentsList);
			throw new RdhiGenerateAttachmentException("Error al generar los ficheros adjuntos: " + e.getMessage());
		}
	}
	
	/**
	 * Método para inserta en la tabla de adjunto los mismos datos que el fichero de respuesta en el caso
	 * de que hayamos recibido un fichero zip.
	 * @param fileName
	 * @param responseId
	 * @throws RdhiManagerException
	 */
	public int insertAttachIntoDB(String fileName,int responseId, String filePath,int signatureId) throws RdhiManagerException{
		int attachId = 0;
		try{			
			
			AdditionalAttachmentWithControlMgr attachControMgr = new AdditionalAttachmentWithControlMgr();  
			
			attachId = attachControMgr.insertAdditionalAttachment(filePath, fileName, responseId,signatureId);
			
		}catch (Exception e) {
			errorLog(e.getMessage(), e);
			throw new RdhiManagerException("Error al insertar los datos de adjuntos en BBDD: " + e.getMessage());
		}
		return attachId;
	}
	
	/**
	 * Método para borrar los ficheros adjuntos tanto del sistema como de la BBDD en caso de que se produzca algun error en el procesamiento de los
	 * adjuntos de una respuesta.
	 * @param generatedAttachmentsList
	 */
	public void rollBackAttachments(ArrayList<Integer> generatedAttachmentsList){
		
		AdditionalAttachmentWithControlMgr attachControMgr = new AdditionalAttachmentWithControlMgr();
		try{
			for (int attachId : generatedAttachmentsList){
				AdditionalAttachmentsBean attachBean= attachControMgr.selectAdditionalAttachment(attachId);
				attachControMgr.deleteAdditionalAttachment(attachId);
				/*borramos el fichero del sistema de archivos.*/
				LocalFileUtilities.deleteLocalFileByPathAndName(attachBean.getADDITIONAL_ATTACHMENT_PATH(), attachBean.getADDITIONAL_ATTACHMENT_FILENAME());
			}
		}catch(Exception e){
			errorLog("Error al realizar rollback de los adjuntos tras error en el sistema. ", e);
		}
	}
}
