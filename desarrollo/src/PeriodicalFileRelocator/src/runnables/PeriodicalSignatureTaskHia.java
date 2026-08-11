package runnables;

import customDaos.CustomDataHeadersDAO;
import customDaos.CustomSentRequestsDAO;
import hibernateDaos.SentRequestsDAO;
import hibernateDaos.WarrantsDAO;
import managers.XmlGenerationMgr;
import utilities.AbstractRunnableMgr;
import utilities.constants.Constants;

public class PeriodicalSignatureTaskHia extends AbstractRunnableMgr {

	public PeriodicalSignatureTaskHia(String keyMap) {
		super(keyMap);
	}

	@Override
	public void startTask() {
		try{
//			Vector<Integer> pkIdProcesados = new Vector<>();
		
			//CustomHi1RequestAbstractDao customHi1Dao = new CustomHi1RequestAbstractDao();
			//System.out.println("sent req run run ruuuuuunnnnnn");
			SentRequestsDAO sentReqDao = new SentRequestsDAO();
			
			CustomDataHeadersDAO customDataHeader = new CustomDataHeadersDAO();
			
			WarrantsDAO warrantDao = new WarrantsDAO();
			CustomSentRequestsDAO customSentReqDao = new CustomSentRequestsDAO();
			
			int sentReqPkIdFromProcedure;
			while( (sentReqPkIdFromProcedure = customSentReqDao.executeProcedureReturnHiaPkIdToSignature()) > 0 && !isShutingDown() ){
				
				try{
					
				
					System.out.println("SENT REQ PkId : : : " + sentReqPkIdFromProcedure);
					sentReqDao.setSENT_REQUEST_PK_ID(sentReqPkIdFromProcedure);
					sentReqDao.select(null, 0);
					
					customDataHeader.getBean(null, customDataHeader.getSelectFromReqNumber(sentReqDao.getREQUEST_NUMBER()), 0);
					
					
					warrantDao.setWARRANT_PK_ID(customDataHeader.getWARRANT_ID());
					warrantDao.select(null, 0);
					
					XmlGenerationMgr xmlGenMgr = new XmlGenerationMgr();
					
					xmlGenMgr.signXml(sentReqDao.getFILEPATH(), sentReqDao.getFILENAME());
					
					xmlGenMgr.validateXml(sentReqDao.getFILEPATH(), sentReqDao.getFILENAME());
					
					sentReqDao.setCO001_PROCESS_ID(Constants.CO001_PENDING_SEND);
					//FIXED no se estaba realizando el update en BBDD.
					sentReqDao.update(null, 0); 
//					/*actualizamos los datos en la BD*/
//					savePathGeneratedFile(rdm, filePath, fileName);
//					
//					/*utilizamos como respuesta la ruta del fichero creado*/
//					response = fileName;
//
//					/*Movemos el/los ficheros dependiendo de el tipo y las peticiones confirmadas*/
//					moveRelatedXmls(rdm, filePath, fileName, pi);
					
						
				}catch(Exception e){
					System.out.println(e.getMessage() + "  " + e.getStackTrace() + "  " + e.getCause());
					sentReqDao.setCO001_PROCESS_ID(Constants.CO001_SIGNATURE_ERROR);
				}catch(Throwable t){
					System.out.println(t.getMessage() + "  " + t.getStackTrace().toString() + "  " + t.getCause());
					sentReqDao.setCO001_PROCESS_ID(Constants.CO001_SIGNATURE_ERROR);
				}
			}
//			}
		}catch(Exception e){
			System.out.println(" MURI� ");
			System.out.println(e.getMessage());
		}
		
		
	}

}
