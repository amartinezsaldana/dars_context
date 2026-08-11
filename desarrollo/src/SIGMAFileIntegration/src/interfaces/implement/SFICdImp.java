package interfaces.implement;

import java.util.Vector;

import customDaos.CustomSentRequestsDAO;
import hibernateBeans.CspsBean;
import hibernateBeans.SentRequestsBean;
import hibernateBeans.WarrantsBean;
import hibernateDaos.SentRequestsDAO;
import interfaces.SFIInterface;
import managers.CspsMgr;
import managers.OmvsMgr;
import managers.XmlGenerationMgr;
import managers.send.SendRequestFileMgr;
import managers.warrantModule.WarrantsModuleMgr;
import messageTypes.SFIMessage;
import utilities.constants.Constants;
import utilities.constants.SFIConstants;

public class SFICdImp implements SFIInterface{

		public void sendRequests(SFIMessage msg) throws Exception {
			WarrantsModuleMgr warrantModuleMgr = new WarrantsModuleMgr();
			SendRequestFileMgr sendReqFileMgr = new SendRequestFileMgr();
			WarrantsBean warrantData = new WarrantsBean();
			
			try {
				/* Obtenemos el WARRANT_XML_ID del mandamiento */
				warrantData = warrantModuleMgr.getWarrantDataFromWarrantPkId(msg.getPayloadId());
				
				/* Enviamos el fichero de la peticion a su ruta correspondiente */
				sendReqFileMgr.moveRequestFiles(warrantData.getWARRANT_ID_XML());
			}
			catch(Exception e) {
				throw e;
			}		
		}
		
		
		public void signRequests(SFIMessage msg) throws Exception {
			CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			XmlGenerationMgr xmlGenMgr = new XmlGenerationMgr();
			WarrantsModuleMgr warrantsModuleMgr = new WarrantsModuleMgr();
			CspsMgr cspsMgr = new CspsMgr();
			boolean isOmv = false; 
			boolean isTrafico = false;
			boolean isFteOmv = false;
			
			try {
				/* Obtenemos las peticiones en Pendiente de firmar del Mandamiento */
				String query = customSentReqDao.getRequestsByStateFromWarrantPkId(msg.getPayloadId(), Constants.CONFIRMED, Constants.CO001_PENDING_SIGNATURE);
				Vector<SentRequestsBean> requestbeans = sentReqDao.getVectorBeans(query, 0);
				
				//Obtenemos los datos del mandamiento para sacar su CSP_ID
				WarrantsBean warrantData = warrantsModuleMgr.getWarrantDataFromWarrantPkId(msg.getPayloadId());
				
				// Comprobamos si es una OMV
				OmvsMgr omvMgr = new OmvsMgr();
				isOmv = omvMgr.checkCspIsOmvFromCspId(warrantData.getCSP_ID());
				
				/* Obtenemos los datos de la petición hiA */
				CspsBean cspsData = cspsMgr.getCspBeanFromId(warrantData.getCSP_ID());
				
				/* Comprobamos si la omv tiene de host a FTE */
				isFteOmv = cspsData.getCSP_HOST_ALIAS().equals("FTE");
				
				for(SentRequestsBean requestToSign : requestbeans) {
					
					// Comprobamos si, siendo OMV y FTEOMV, también es una petición de tráfico
					if (isOmv && isFteOmv) {
						isTrafico = omvMgr.checkCatalogReqIsTraficoByPkId(requestToSign.getSENT_REQUEST_PK_ID());
					}
					
					// Si es una OMV, FTEOMV y Tráfico, se firma. Si no es OMV, también se firma.
					if (isTrafico || !isOmv) {
						String fileName = requestToSign.getFILENAME();
						String filePath = requestToSign.getFILEPATH();
						
						/* Firmamos el fichero de la peticion recogida */
						xmlGenMgr.signXml(filePath, fileName);
						
						/* Validamos el fichero firmado */
						xmlGenMgr.validateXml(filePath, fileName);
						
					}	
					
					/* Actualizamos el estado de la peticion a Pendiente de enviar */
					String update = customSentReqDao.getUpdateProcessIdFromReqNumberQuery(Constants.CO001_PENDING_SEND, requestToSign.getREQUEST_NUMBER());
					sentReqDao.getBeanObject(update, 0);
				}
			}
			catch(Exception e) {
				throw e;
			}
		}

	}
