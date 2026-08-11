package periodicClasses;

import managers.PreAlta.PreAltaMgr;
import managers.PreAlta.excel.ExcelRequestGenMgr;
import managers.PreAlta.excel.PAExcelAqMgr;
import utilities.AbstractRunnableMgr;
import utilities.DBConfigObject;
import utilities.Utiles;
import utilities.constants.AQConstants;

public class ExcelRequestRunnable extends AbstractRunnableMgr{
	

	private String moduleName;
	
	public ExcelRequestRunnable(String keyMapExecutor, String moduleName) {
		super(keyMapExecutor);
		this.moduleName = moduleName;
	}

	/**
	 * Tarea periodica encargada de enviar las peticiones en estado Confirmado
	 * y que se encuentren en Pendiente de Enviar 
	 */
	
	@Override
	public void startTask() {
		try {
			PAExcelAqMgr excelAqMgr = new PAExcelAqMgr();
			//ExcelRequestGenMgr excelReqGenMgr = new ExcelRequestGenMgr();
			//PreAltaMgr prealtaMgr = new PreAltaMgr();
			
			/* Creamos el objeto de conexion a BBDD con los datos recogidos del fichero de propiedades */
			String url = Utiles.readConfig("DB_URL", "DwmsConfig");
			String username = Utiles.readConfig("DB_USERNAME", "DwmsConfig");
			String password = Utiles.readConfig("DB_PASSWORD", "DwmsConfig");
			
			DBConfigObject dbConfigObj = new DBConfigObject(username, password, url);
			
			/* Creamos el consumidor de la cola de envio */
			
			excelAqMgr.createConsumer(AQConstants.QN_PA_EXCEL_REQUEST, dbConfigObj);
			
			while(!isShutingDown()) {				
				/* Consumimos el mensaje de la cola de envio para el modulo correspondiente */
				Utiles.log.infoLog("******** Comienza la consumición de mensajes de la cola de envío para el destinatario "+moduleName+" ********");
				
				try {				
					excelAqMgr.consumeMessage(moduleName);
					
					Utiles.log.infoLog("******** Fin de la consumición de mensajes de la cola de envío para el destinatario "+moduleName+" ********");
				}
				catch(Exception e) {
					Utiles.log.infoErrorLog("!- Error en el proceso de envío para el destinatario "+moduleName+" -!");	
					/* Creamos el publicador para la cola de errores */
					//excelAqMgr.createPublisher(SFIConstants.PREALTA_MODULE_NAME, AQConstants.QN_PA_EXCEL_REQUEST_ERROR, dbConfigObj);
					/* Procedemos a insertar el mensaje en la cola de errores */
					//excelAqMgr.publishMessage((int) excelMessage.getExcelId(), (int) excelMessage.getInputTypeId(), excelMessage.getCrId());
					throw e;
				}
			}
		}
		catch(Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
		}
		catch(Throwable t) {
			Utiles.logError.errorLog(this.getClass(), t.getMessage(), new Exception(t));
		}
	}
}
