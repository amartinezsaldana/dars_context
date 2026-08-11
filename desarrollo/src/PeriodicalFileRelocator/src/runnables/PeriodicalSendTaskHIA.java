package runnables;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

import org.xml.sax.SAXException;

import customDaos.CustomSentRequestsDAO;
import customDaos.CustomWarrantsDAO;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiDAOException;
import exceptions.RdhiDigitalSignException;
import exceptions.RdhiManagerException;
import exceptions.RdhiSQLConnectionException;
import exceptions.RdhiSignatureWebServiceException;
import hibernateDaos.SentRequestsDAO;
import managers.SFIAqMgr;
import managers.send.SendRequestFileMgr;
import utilities.AbstractRunnableMgr;
import utilities.Utiles;
import utilities.constants.Constants;
import utilities.constants.DBConstants;

public class PeriodicalSendTaskHIA extends AbstractRunnableMgr {

	public PeriodicalSendTaskHIA(String keyMap) {
		super(keyMap);
	}

	@Override
	public void startTask() {
		
		CustomWarrantsDAO customWarrantDao = new CustomWarrantsDAO();
		String queryWarrant = customWarrantDao.getWarrantPendingToSendHiaQuery();
		CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
		SentRequestsDAO sentReqDao = new SentRequestsDAO();
		try {
			Utiles.log.infoLog(" -- Comprobamos si existen peticiones pendientes de enviar en algun mandamiento. -- ");
			while(customWarrantDao.getBeanObject(queryWarrant, 0) != null){				
				//Desarrollo SFI
				
				try {
					int sentReqPkId = 0;
					//Utiles.log.infoLog(" -- Comprobamos las peticiones pendientes de enviar. -- ");
					while((sentReqPkId = customSentReqDao.executeProcedureReturnHiaPkIdToSend(customWarrantDao.getWARRANT_PK_ID()))>0){
						
						sentReqDao.setSENT_REQUEST_PK_ID(sentReqPkId);
						sentReqDao.select(null, 0);
						
						File fFile = new File(sentReqDao.getFILEPATH().concat(sentReqDao.getFILENAME()));
						
						SendRequestFileMgr sendReqFileManager = new SendRequestFileMgr();
						sendReqFileManager.moveRequestMsgFile(fFile);
						
						sentReqDao.setCO001_PROCESS_ID(Constants.CO001_SENT);
						sentReqDao.setRDHI_STATE(Constants.SENT_TO_CSP);
						sentReqDao.update(null, 0);
					}
				}
					catch (RdhiCopyFileException e) {
//						errorLog(e.getMessage(), e);
//						Utiles.logError()
//						throw new RdhiCopyFileException(e.getMessage());
						System.out.println("pete 1");
					}
					catch (SAXException e) {
//						errorLog("Error en la VALIDACIÓN del XML. "+e.getMessage(), e);
//						throw new RdhiManagerException(e.getMessage());
						System.out.println("pete 2");
					}
					catch (RdhiDigitalSignException e) {
//						errorLog("Error en la generaciï¿½n de la firma del XML. "+e.getMessage(), e);
//						throw new RdhiManagerException(e.getMessage());
						System.out.println("pete 3");
					}
					catch (IOException e) {
//						errorLog("Error en la VALIDACIÓN del XML. "+e.getMessage(), e);
//						throw new RdhiManagerException(e.getMessage());
						System.out.println("pete 4");
					}
					catch(RdhiSignatureWebServiceException e) {
//						errorLog("Error en la comunicaciï¿½n con el servicio de firma. " + e.getMessage(), e);
//						throw new RdhiManagerException(e.getMessage());
						System.out.println("pete 5");
					}
				 catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (RdhiManagerException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		} catch (RdhiSQLConnectionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (RdhiDAOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
