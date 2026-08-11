package periodicClasses;

import managers.AQMgr;
import managers.SFIAqMgr;
import messageTypes.SFIMessage;
import utilities.AbstractRunnableMgr;
import utilities.DBConfigObject;
import utilities.Utiles;
import utilities.constants.AQConstants;
import utilities.constants.SFIConstants;

public class SFIErrorRunnable extends AbstractRunnableMgr{
	
	public SFIErrorRunnable(String keyMapExecutor){
		super(keyMapExecutor);	
	}
	
	
	/**
	 * Tarea periodica encargada de insertar las peticiones que hayan provocado un error
	 * en las colas de mensajes correspondientes para reintentar su procesamiento
	 */
	
	@Override
	public void startTask() {
		try {
			SFIAqMgr sfiAqMgr = new SFIAqMgr(); 
			AQMgr aqMgr = new AQMgr();
			
			/* Creamos el objeto de conexion a BBDD con los datos recogidos del fichero de propiedades */
			String url = Utiles.readConfig("DB_URL", "DwmsConfig");
			String username = Utiles.readConfig("DB_USERNAME", "DwmsConfig");
			String password = Utiles.readConfig("DB_PASSWORD", "DwmsConfig");
			
			DBConfigObject dbConfigObj = new DBConfigObject(username, password, url);
			
			/* Creamos el consumidor de la cola de errores */
			sfiAqMgr.createConsumerSFI(AQConstants.QN_SFI_ERROR, dbConfigObj);
			
			/* Consumimos los mensajes de la cola de errores */
			Utiles.log.infoLog("******** Comienza la consumición de mensajes de la cola de errores ********");
			
			/* Recuperamos el numero de registros existentes en la cola de errores */
			int errCount = aqMgr.getCountRegFromAQTable(AQConstants.QT_SFI_ERROR);
			
			/* Consumimos tantos mensajes de la cola como registros hay en el momento de la ejecucion */
			if(errCount > 0) {
				for(int i = 0; i < errCount; i++) {
					SFIMessage sfiMessage = sfiAqMgr.consumeMessageSFI(SFIConstants.ERROR_STRING);
					
					try {
						String moduleName = null;
						String queueName = null;
						
						if(sfiMessage != null) {
							Utiles.log.infoLog("Mensaje "+sfiMessage.getPayloadId()+" consumido con exito en el proceso de errores");
							
							/* Comprobamos para que cola tenemos que reinsertar el mensaje*/
							switch(sfiMessage.getProcessType()) {
								case SFIConstants.PROCESS_SFI_SIGN: queueName = AQConstants.QN_SFI_SIGN; break;
								case SFIConstants.PROCESS_SFI_SEND: queueName = AQConstants.QN_SFI_SEND; break;
							}
							
							/* Comprobamos el destinatario que consumirá los mensajes */
							switch(sfiMessage.getModuleId()) {
								case SFIConstants.CD_MODULE_ID: moduleName = SFIConstants.CD_MODULE_NAME; break;
								case SFIConstants.LECRIM_MODULE_ID: moduleName = SFIConstants.LECRIM_MODULE_NAME; break;
								case SFIConstants.ILC_MODULE_ID: moduleName = SFIConstants.ILC_MODULE_NAME; break;
							}						
							
							if(moduleName == null) {
								Utiles.log.infoLog("No se ha podido determinar el destinatario del mensaje");
								throw new Exception("No se ha podido determinar el destinatario del mensaje");
							}
							
							if(queueName == null) {
								Utiles.log.infoLog("No se ha podido determinar la cola en la que debe reinsertarse el mensaje");
								throw new Exception("No se ha podido determinar la cola en la que debe reinsertarse el mensaje");
							}
							
							/* Creamos el publicador para la cola que corresponda */
							sfiAqMgr.createPublisherSFI(moduleName, queueName, dbConfigObj);
							
							sfiAqMgr.publishMessageSFI(sfiMessage.getPayloadId(), sfiMessage.getModuleId(), sfiMessage.getProcessType());						
						}
					}
					catch(Exception e) {
						Utiles.log.infoErrorLog("!- Error en el procesamiento de peticiones erróneas -!");
						Utiles.log.infoErrorLog("!- Error en el modulo: "+ sfiMessage.getModuleId() +" para el id de objeto: "+sfiMessage.getPayloadId());
						
						/* Creamos el publicador para la cola de errores */
						sfiAqMgr.createPublisherSFI(SFIConstants.ERROR_STRING, AQConstants.QN_SFI_ERROR, dbConfigObj);
						
						/* Procedemos a insertar el mensaje en la cola de errores */
						sfiAqMgr.publishMessageSFI(sfiMessage.getPayloadId(), sfiMessage.getModuleId(), sfiMessage.getProcessType());
						
						throw e;
					}
				}		
			}else {
				Utiles.log.infoLog("-- No hay mensajes disponibles para consumir en la cola de errores --");
			}		
			
			Utiles.log.infoLog("******** Fin de la consumición de mensajes de la cola de errores ********");
		}
		catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		}
		catch(Throwable t) {
			Utiles.logError.errorLog(this.getClass(), t.getMessage(), new Exception(t));
		}
	}
}
