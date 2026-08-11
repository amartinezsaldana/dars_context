package managers.Reception.WithControl;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FilenameUtils;

import managers.FilePathMgr;
import managers.JaxbMgr;
import managers.SentRequestsMgr;
import managers.SequenceMgr;
import utilities.Utiles;
import utilities.constants.ResponseConstants;
import utilities.constants.ResponseProcessStateConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import exceptions.RdhiXmlTechnicalErrorException;
import files.PathItem;
import generatedClasses.ResponseRecord;
import generatedClasses.RetainedDataMessage;

public class FilePendingResultsWithControlMgr extends AbstractMgr{
	/**
	 * Metodo que trata e inserta las respuestas a la BBDD de PFN.
	 * @param receivedFile
	 * @throws RdhiManagerException
	 */
	public void filePendingResultsWithControl(File receivedFile) throws RdhiManagerException{
		
		PathItem pItems = new PathItem();
		FilePathMgr fPathMgr = new FilePathMgr();
		
		try {
			//1º A partir del fichero, recoger el nombre de fichero y le haremos un split("_") , y nos quedaremos con los elementos 3 y 4 concatenados.
			String fileName = receivedFile.getName();

			//Dividimos el nombre del fichero recibido en varias partes.
			String tokensNombreFichero[] = fileName.split("_");
			
			//Formamos el request number  para comprobar el estado de la peticion
			String reqNum = tokensNombreFichero[0]+"_"+tokensNombreFichero[1]+"_"+tokensNombreFichero[2]+"_"+tokensNombreFichero[3]+"_"+tokensNombreFichero[4];
			
			//Verificamos que exista una petición para la respuesta recibida.
			new SentRequestsMgr().getSentRequestIdPKByRequestNumber(receivedFile.getAbsolutePath(),reqNum);
			
			//Cargamos el objeto pItem a partir del reqNum del fichero
			pItems.loadHiAPathItembyReqNum(reqNum);
			//Añadimos como fecha la fecha incluida en el nombre del fichero.
			pItems.setDate(tokensNombreFichero[5]);

			//5º De este objeto ResponseDataHeaderBean tomaremos el status y comprobaremos que es OK, si no lo enviaremos a ERROR.
			//6º Si es ok realizaremos el Unmarshall del fichero que hemos recibido por argumento ( receivedFile).
    		Utiles.log.infoLog("Se realiza el Unmarshall del fichero recibido.");
    		JaxbMgr jaxbMgr = new JaxbMgr();
    		RetainedDataMessage retainedDataMsg = null;
			retainedDataMsg = jaxbMgr.doUnmarshal(receivedFile.getAbsolutePath());
    		List<ResponseRecord> responseRecordList = null;			
    		
			//7º Utilizaremos un método concreto para construir una lista de DAOs.
    		//Para ello primero recogeremos el tipo ETSI con el nombre del tipo de petición.
			int tipoETSI = Utiles.obtainOutputTypefromCrID(tokensNombreFichero[2].replace("R", ""));
			
			//Obtenemos la lista de records si el tipo de respuesta los contiene
			if (tipoETSI < 90 && retainedDataMsg.getRetainedDataPayload().getResponseMessage().getResponsePayload() != null)
			{
				Utiles.log.infoLog("Se recoge la lista de ResponseRecord del fichero recibido");
				responseRecordList =  retainedDataMsg.getRetainedDataPayload().getResponseMessage().getResponsePayload().getResponseRecord();
				
				for(ResponseRecord response : responseRecordList) {
					//Recorte de la informacion global antes de ser insertada en BBDD, estamos limitados a 500 caracteres.
					if(response.getAdditionalInformation() != null && response.getAdditionalInformation().getContactInformation() != null && response.getAdditionalInformation().getContactInformation().length() >500) {
						response.getAdditionalInformation().setContactInformation(response.getAdditionalInformation().getContactInformation().substring(0, 500));

					}
					if(response.getAdditionalInformation() != null && response.getAdditionalInformation().getOtherInformation() != null && response.getAdditionalInformation().getOtherInformation().length() >500) {
						response.getAdditionalInformation().setOtherInformation(response.getAdditionalInformation().getOtherInformation().substring(0, 500));
					}
				}
			}
			
			int ctrlSequenceId = 0;
			Utiles.log.infoLog("Se comienza a procesar el fichero de tipo ETSI "+tipoETSI);
			SequenceMgr sequenceMgr = new SequenceMgr();
			
			
			int responseId = new ResponsesWithControlMgr().getResponseIdByResponseFilename(fileName);
			switch(tipoETSI) {
			//8º Crearemos un bucle y una lista de DAOs del tipo hibernate concreto para este tipo, esto se realizará dentro de un FilePendingETSI
				case 1:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_01_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI01WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 2:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_02_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI02WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 3:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_03_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI03WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 4:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_04_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI04WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 5:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_05_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI05WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 6:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_06_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI06WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 7:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_07_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI07WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 8:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_08_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI08WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 9:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_09_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI09WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId,retainedDataMsg);
					break;
				case 10:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_10_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI10WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId,retainedDataMsg);
					break;
				case 11:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_11_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI11WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId,retainedDataMsg);
					break;
				case 12:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_12_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI12WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId,retainedDataMsg);
					break;
				case 13:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_13_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI13WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId,retainedDataMsg);
					break;
				case 14:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_14_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI14WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId,retainedDataMsg);
					break;
				case 15:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_15_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI15WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 16:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_16_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI16WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 17:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_17_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI17WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 18:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_18_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI18WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 19:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_19_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI19WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 20:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_20_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI20WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 21:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_21_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI21WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 22:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_22_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI22WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 23:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_23_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI23WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				case 24:
					ctrlSequenceId = sequenceMgr.obtainNextValIdNumFromSequence(ResponseConstants.TYPE_24_CONSTANT);
					new managers.Reception.WithControl.MapToDaoAndInsertETSI.MapToDaoAndInsertETSI24WithControl(receivedFile, responseRecordList, ctrlSequenceId, responseId);
					break;
				default:
					break;
			}
			
			//Como se ha procesado correctamente, se actualiza el estado.
			new ResponsesWithControlMgr().updateResponseProcessState(FilenameUtils.getName(receivedFile.getAbsolutePath()), ResponseProcessStateConstants.XML_PROCESSED);
			
			//9. Movemos el XML a procesados.
			fPathMgr.moveXmlToProcessedDir(receivedFile.getAbsolutePath(), pItems);

		} 
		catch (IOException e) {
			Utiles.logError.errorLog(FilePendingResultsWithControlMgr.class, "Error al procesar un fichero XML recibido "+receivedFile.getPath()+". "+ e.getMessage(), e);
			//Movemos el xml al directorio "error"
			fPathMgr.moveXmlToErrorDir(receivedFile.getAbsolutePath(), pItems);
		} catch(RdhiManagerException e) {
			Utiles.logError.errorLog(FilePendingResultsWithControlMgr.class, "Error al procesar un fichero XML recibido "+receivedFile.getPath()+". "+ e.getMessage(), e);
			//Movemos el xml al directorio "error"
			fPathMgr.moveXmlToErrorDir(receivedFile.getAbsolutePath(), pItems);
		} catch (RdhiXmlTechnicalErrorException e) {
			Utiles.logError.errorLog(FilePendingResultsWithControlMgr.class, "Error al procesar un fichero XML recibido "+receivedFile.getPath()+". "+ e.getMessage(), e);
			//Movemos el xml al directorio "procesados"
			
			fPathMgr.moveXmlToProcessedDir(receivedFile.getAbsolutePath(), pItems);
		} catch (Exception e) {
			Utiles.logError.errorLog(FilePendingResultsWithControlMgr.class, "Error al procesar un fichero XML recibido "+receivedFile.getPath()+". "+ e.getMessage(), e);
			//Movemos el xml al directorio "error"
			fPathMgr.moveXmlToErrorDir(receivedFile.getAbsolutePath(), pItems);
		}
	}
}