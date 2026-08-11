package managers;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.TimeZone;

import net.sf.json.JSONObject;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import exceptions.ParamRequestException;
import exceptions.RdhiManagerException;

import hibernateBeans.InputFieldTypesBean;
import hibernateDAOs.AuditDrDAO;
import hibernateDAOs.AuditLeDAO;
import hibernateDAOs.AuditLiDAO;
import hibernateDAOs.AuditPrealtaDAO;
import hibernateDAOs.AuditSgiDAO;
import hibernateDAOs.AuditSystemDAO;
import hibernateDAOs.AuditUsersManagementDAO;
import hibernateDAOs.AuditUsersPermissionsDAO;
import hibernateDAOs.AuditWarrantDAO;
import hibernateDaos.PrealtaRequestsDAO;
import utilities.Utiles;
import utilities.constants.AuditConstants;
import utilities.constants.Constants;
import utilities.manager.AbstractMgr;

public class PreAltaRequestLoaderMgr extends AbstractMgr{

	private static final String LOAD_FILE_DIR = "LOAD_FILE_DIR";
	//private static final String USER = "usuarioDars";

	public int generateRequestFromFile()throws RdhiManagerException, Exception{
		int peticionesCreadas = 0;
		try
		{

			/*********************************************************************/
			/** mandamiento del cual recuperaremos los datos **/
			/*********************************************************************/
			//Recuperamos el id de la preAlta
			String prealtaId = Utiles.readConfig("PREALTA_ID", "RequestLoaderUtils"); 
			String cspId = Utiles.readConfig("cspId", "RequestLoaderUtils");


			//String excelFilePath = "D:/PruebasRequestLoader/ExcelEjemplo.xls";
			String excelPath = Utiles.readConfig(LOAD_FILE_DIR, "RequestLoaderUtils");


			String usuario = Utiles.readConfig("usuario", "RequestLoaderUtils");
			String codGrupo = Utiles.readConfig("cod_grupo", "RequestLoaderUtils");
			int crIdConfig = Integer.parseInt( Utiles.readConfig("catalogId", "RequestLoaderUtils") );

			Workbook workbook = WorkbookFactory.create(new File(excelPath));
			Sheet sheet = workbook.getSheetAt(0);
			Iterator<Row> iterator = sheet.iterator();

			Row nextRow = iterator.next();
			//Iteramos las filas del excel
			while(iterator.hasNext()){
				nextRow = iterator.next();
				infoLog("Numero de celda: "+ nextRow.getRowNum());
				//infoLog("Recuperamos la celda de celda: ");
				Cell valueCell = nextRow.getCell(0);
				//infoLog("Recuperamos la celda de dia inicio: ");
				Cell dateCell = nextRow.getCell(1);
				//infoLog("Recuperamos la celda de horas inicio: ");
				Cell timeCell = nextRow.getCell(2);
				//infoLog("Recuperamos la celda de dia fin: ");
				Cell dateCellEnd = nextRow.getCell(3);
				//infoLog("Recuperamos la celda de horas fin: ");
				Cell timeCellEnd = nextRow.getCell(4);

				infoLog("Datos del excel recuperados sin errores: ");
				if(valueCell.getStringCellValue()!= null && !valueCell.getStringCellValue().isEmpty()){
					//Recorremos el excel para recuperar los datos
					infoLog("Recuperamos el valor de la CELDA: ");
					String data = valueCell.getStringCellValue();
					//infoLog("valor IP: "+ data);
					//int crId = 178; //2A01

					/**INSERTAMOS EL DATO APORTADO**/
					JSONObject rowData = new JSONObject();
					rowData.put("cellId", data);
					int inputId = insertInputField( crIdConfig, rowData);
					/*******************************/
					infoLog("Recuperamos el valor del dia: ");
					Date fecha = dateCell.getDateCellValue();
					infoLog("valor dia: "+fecha);
					infoLog("Recuperamos el valor de la hora inicio: ");
					Date hora = timeCell.getDateCellValue();
					infoLog("valor hora inicio: "+hora);

					/*******************************/
					Date fechaFin = dateCellEnd.getDateCellValue();
					infoLog("valor dia: "+fecha);
					infoLog("Recuperamos el valor de la hora inicio: ");
					Date horaFin = timeCellEnd.getDateCellValue();
					infoLog("valor hora inicio: "+hora);
					/*******************************/					

					/**INSERTAMOS LA Peticion de prealta**/
					//int pr_Id = insertPrealtaRequest(inputId, cspId, Integer.parseInt(prealtaId), formattedDate, timeCell.getStringCellValue());
					infoLog("Procedemos a insertar la petición ");
					int pr_Id = insertPrealtaRequest(inputId, cspId, Integer.parseInt(prealtaId), fecha, hora, fechaFin, horaFin, crIdConfig);

					/**********************************/
					infoLog("--Peticion de preAlta insetada correctamente con el id: " +pr_Id);

					//Auditamos la creacion de la peticion
					JSONObject jsonAuditData = new JSONObject();

					SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
					dateFormatGmt.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));

					//insertamos la auditoria de la peticion
					infoLog("--Insertamos la auditoria de la peticion.");
					jsonAuditData.put("pre_alta_code", pr_Id);
					jsonAuditData.put("module_id", 2);
					jsonAuditData.put("audit_date", dateFormatGmt.format(new Date()));
					jsonAuditData.put("audit_action", 3);
					jsonAuditData.put("user_code", usuario);
					jsonAuditData.put("group_code", codGrupo);
					infoLog("insertamos la auditoria de la peticion de prealta: "+ pr_Id);
					insertAuditData(jsonAuditData);
					infoLog("Fin auditoria ");

					peticionesCreadas++;

				}
			}
			infoLog("--Fin de la ejecución del PreAltaRequestLoader --Todo el proceso se ha realizado correctamente");
			System.out.println("Fin de la ejecucion del requestLoader");

			workbook.close();

		}catch (ParamRequestException e)
		{
			infoErrorLog(e.getCause().getMessage());
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getCause().getMessage(),e);
			//errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getCause().getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		return peticionesCreadas;

	}

	/***********SIMULACION AUDITORIA****************/
	/**
	 * Método que en función del id del modulo del que vaya a insertarse el registro, mapeara las datos de en un jsonArray pasado 
	 * como parametro de la request.
	 * @param req
	 * @throws RdhiManagerException
	 */
	public void insertAuditData(JSONObject jsonAuditData)throws RdhiManagerException{

		try{

			//JSONObject jsonAuditData = new JSONObject();
			MapAuditDataManager mapDataMgr = new MapAuditDataManager();
			AuditManager auditMgr = new AuditManager();
			int moduleId = jsonAuditData.getInt("module_id");

			switch(moduleId)
			{
			case AuditConstants.SYSTEM_MODULE:
				AuditSystemDAO auditSysDao = new AuditSystemDAO();
				auditSysDao = mapDataMgr.mapAuditSystemParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditSysDao);
				break;		

			case AuditConstants.PREALTA_MODULE:
				AuditPrealtaDAO auditPreAltaDao = new AuditPrealtaDAO();
				auditPreAltaDao = mapDataMgr.mapAuditPreAltaParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditPreAltaDao);
				break;

			case AuditConstants.HIA_MODULE:
				AuditDrDAO auditDrDao = new AuditDrDAO();
				auditDrDao = mapDataMgr.mapAuditDataRetParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditDrDao);
				break;

			case AuditConstants.HI1_MODULE:
				AuditLiDAO auditLiDao = new AuditLiDAO();
				auditLiDao = mapDataMgr.mapAuditLIntervParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditLiDao);
				break;

			case AuditConstants.WARRANT_MODULE:
				AuditWarrantDAO auditWarrantDao = new AuditWarrantDAO();
				auditWarrantDao = mapDataMgr.mapAuditWarrantsParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditWarrantDao);
				break;

			case AuditConstants.LE_MODULE:
				AuditLeDAO auditLEDao = new AuditLeDAO();
				auditLEDao = mapDataMgr.mapAuditLegalEvidenceParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditLEDao);
				break;

			case AuditConstants.USERS_PERM_MODULE:
				AuditUsersPermissionsDAO auditUserPermissionDao = new AuditUsersPermissionsDAO();
				auditUserPermissionDao = mapDataMgr.mapAuditUserPermissionParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditUserPermissionDao);
				break;

			case AuditConstants.TICKET_SYSTEM:
				AuditSgiDAO auditSGIDao = new AuditSgiDAO();
				auditSGIDao = mapDataMgr.mapAuditSGIParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditSGIDao);
				break;

			case AuditConstants.USERS_MGMT_MODULE:
				AuditUsersManagementDAO auditUsersMgmtDAO = new AuditUsersManagementDAO();
				auditUsersMgmtDAO = mapDataMgr.mapAuditUserManagementParams(jsonAuditData);
				auditMgr.insertSystemAudit(auditUsersMgmtDAO);
				break;	

			default:
				throw new RdhiManagerException("El id de modulo recibido no existe o es incorrecto.");		
			}

		}catch(RdhiManagerException e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}	
	}	

	/**
	 * Insertamos el dato aportado en BBDD
	 * @param crId
	 * @param rowData
	 * @return
	 * @throws Exception
	 */
	private int insertInputField(int crId, JSONObject rowData) throws Exception{
		int inputId = 0;
		SentRequestsMgr sentRequestsMgr = new SentRequestsMgr();
		try{
			InputFieldTypesBean inputFieldTypesbean = new InputFieldTypesBean();
			InputFieldTypesMgr inputFieldTypesMgr = new InputFieldTypesMgr();

			inputFieldTypesbean = inputFieldTypesMgr.searchInputFieldType(crId);
			int inputFieldTypeId = inputFieldTypesbean.getIN_FIELD_TYPE_ID();

			inputId = sentRequestsMgr.generateInputField(rowData, inputFieldTypeId);
		}catch(Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new Exception(e.getMessage());
		}
		return inputId;
	}

	//private int insertPrealtaRequest(int inputFieldId,String csp_id,int prealtaPkId,String fecha,String hora) throws Exception{
	private int insertPrealtaRequest(int inputFieldId,String csp_id,int prealtaPkId,Date fecha, Date hora, Date fechaFin, Date horaFin, int crID) throws Exception{
		PrealtaRequestsDAO prealtaRequestsDAO = new PrealtaRequestsDAO();

		prealtaRequestsDAO.setINPUT_FIELD_ID(inputFieldId);
		prealtaRequestsDAO.setINPUT_FIELD_TYPE_ID(17);
		prealtaRequestsDAO.setCSP_ID(Integer.parseInt(csp_id));
		prealtaRequestsDAO.setPREALTA_ID(prealtaPkId);
		prealtaRequestsDAO.setCR_ID(crID);
		prealtaRequestsDAO.setIS_HIA(0);
		//Ponemos el estado a 1 porque siempre estará pendiente
		prealtaRequestsDAO.setPREALTA_REQUEST_STATE_ID(Constants.PREALTA_REQUEST_PENDIENTE);

		//Formateamos el dia inicio
		SimpleDateFormat dateFormatDay = new SimpleDateFormat("dd/MM/yyyy");
		dateFormatDay.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));	
		String diaStr = dateFormatDay.format(fecha);

		//Formateamos la hora de inicio
		SimpleDateFormat dateFormatHour = new SimpleDateFormat("HH:mm:ss");
		dateFormatHour.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));					
		String horaStr = dateFormatHour.format(hora);


		//Formateamos el dia
		SimpleDateFormat dateFormatDayEnd = new SimpleDateFormat("dd/MM/yyyy");
		dateFormatDay.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));	
		String diaFinStr = dateFormatDayEnd.format(fechaFin);

		//Formateamos la hora
		SimpleDateFormat dateFormatHourEnd = new SimpleDateFormat("HH:mm:ss");
		dateFormatHour.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));					
		String horaFinStr = dateFormatHourEnd.format(horaFin);


		String formattedDate = Utiles.formatStringtoGeneralizedTimeRDHI(diaStr, horaStr);
		String formattedEndDate = Utiles.formatStringtoGeneralizedTimeRDHI(diaFinStr, horaFinStr);

		prealtaRequestsDAO.setSTART_DATE(formattedDate);
		prealtaRequestsDAO.setEND_DATE(formattedEndDate);


		int prealtaRequestId = prealtaRequestsDAO.insert(null, 0);

		return prealtaRequestId;
	}


}
