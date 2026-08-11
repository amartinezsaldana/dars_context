package dars.sigma.generic.impl;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.regex.Pattern;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import core.Pa002ExcelFileBean;
import dars.sigma.generic.interfaces.ExcelRequestInterface;
import hibernateBeans.PrealtasBean;
import managers.AuditManager;
import managers.SentRequestsMgr;
import managers.PreAlta.PreAltaMgr;
import net.sf.json.JSONObject;
import utilities.Utiles;
import utilities.constants.Constants;

public class ExcelInputIpImpl implements ExcelRequestInterface{

	@Override
	public boolean validateExcel(Workbook excelWorkbook) throws Exception {
		Sheet sheet = excelWorkbook.getSheetAt(0);
		Iterator<Row> iterator = sheet.iterator();
		String dateFormat = "dd/MM/yyyy";
		String timeFormat = "HH:mm:ss";

		Row nextRow = iterator.next();
		//Iteramos las filas del excel
		while(iterator.hasNext()){
			nextRow = iterator.next();
			Utiles.log.infoLog("Numero de fila: "+ nextRow.getRowNum());

			Cell iniDateCell = nextRow.getCell(0);
			Cell iniTimeCell = nextRow.getCell(1);
			Cell endDateCell = nextRow.getCell(2);
			Cell endTimeCell = nextRow.getCell(3);
			Cell ipDataCell = nextRow.getCell(4);
			Cell nivCell = nextRow.getCell(5);
			
			/** FECHA_INI **/
			try {		
				/* Recuperamos la fecha de inicio y comprobamos si tiene el formato correcto */
				if(iniDateCell.getStringCellValue() != null && !iniDateCell.getStringCellValue().isEmpty()) {
					String iniDate = iniDateCell.getStringCellValue();
					SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		            Date testDate = sdf.parse(iniDate);	
		            
		            if(!iniDate.equals(sdf.format(testDate))) {
		            	return false;
		            }
				}else {
					return false;
				}         
			}catch(ParseException e) {
				Utiles.log.infoErrorLog("Se ha producido un error comprobando un valor de la columna FECHA_INI");
				throw e;
			}
							
			/** HORA_INI **/
			try {
				/* Recuperamos la hora de inicio y comprobamos si tiene el formato correcto */
				if(iniTimeCell.getStringCellValue() != null && !iniTimeCell.getStringCellValue().isEmpty()) {
					String iniTime = iniTimeCell.getStringCellValue();
					SimpleDateFormat sdf = new SimpleDateFormat(timeFormat);
		            Date testTime = sdf.parse(iniTime);	
		            
		            if(!iniTime.equals(sdf.format(testTime))) {
		            	return false;
		            }
				}else {
					return false;
				}
			}catch(ParseException e) {
				Utiles.log.infoErrorLog("Se ha producido un error comprobando un valor de la columna HORA_INI");
				throw e;
			}
							
			/** FECHA_FIN **/
			try {
				/* Recuperamos la fecha de fin y comprobamos si tiene el formato correcto */
				if(endDateCell.getStringCellValue() != null && !endDateCell.getStringCellValue().isEmpty()) {
					String endDate = endDateCell.getStringCellValue();
					SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		            Date testDate = sdf.parse(endDate);	
		            
		            if(!endDate.equals(sdf.format(testDate))) {
		            	return false;
		            }
				}else {
					return false;
				}
			}catch(ParseException e) {
				Utiles.log.infoErrorLog("Se ha producido un error comprobando un valor de la columna FECHA_FIN");
				throw e;
			}			
			
			/** HORA_FIN **/
			try {
				/* Recuperamos la hora de fin y comprobamos si tiene el formato correcto */
				if(endTimeCell.getStringCellValue() != null && !endTimeCell.getStringCellValue().isEmpty()) {
					String endTime = endTimeCell.getStringCellValue();
					SimpleDateFormat sdf = new SimpleDateFormat(timeFormat);
		            Date testTime = sdf.parse(endTime);	
		            
		            if(!endTime.equals(sdf.format(testTime))) {
		            	return false;
		            }
				}else {
					return false;
				}
			}catch(ParseException e) {
				Utiles.log.infoErrorLog("Se ha producido un error comprobando un valor de la columna HORA_FIN");
				throw e;
			}
			
			
			/** FECHA_INI < FECHA_FIN **/
			/* Comprobamos que la fecha completa de inicio es anterior a la fecha completa de fin */
			try {
				SimpleDateFormat dateTime = new SimpleDateFormat(dateFormat+" "+timeFormat);
				Date iniDateTime = dateTime.parse(iniDateCell.getStringCellValue() + " " + iniTimeCell.getStringCellValue());
				Date endDateTime = dateTime.parse(endDateCell.getStringCellValue() + " " + endTimeCell.getStringCellValue());
			    
			    if(iniDateTime.compareTo(endDateTime) > 0) {
			    	return false;
			    }			    
			}
			catch(Exception e) {
				Utiles.log.infoErrorLog("Se ha producido un error comparando las fechas de la peticion");
				throw e;
			}
				
			
			/** IP **/
			/* Recuperamos el valor del dato de celda y comprobamos si tiene el formato correcto */			
			if(ipDataCell.getStringCellValue() != null && !ipDataCell.getStringCellValue().isEmpty()) {
				String ipData = ipDataCell.getStringCellValue();
				Pattern p1 = Pattern.compile("^(([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\.){3}([01]?\\d\\d?|2[0-4]\\d|25[0-5])$");
				Pattern p2 = Pattern.compile("^([0-9A-F]{4}:){7}[0-9A-F]{4}$");
				Pattern p3 = Pattern.compile("^[\\W\\w\\d]{7,45}$");
				
				if(!p1.matcher(ipData).matches()) {
					if(!p2.matcher(ipData).matches()) {
						if(!p3.matcher(ipData).matches()) {
							return false;
						}
					}
				}
			}else {
				return false;
			}
					
			
			/* La validacion del NIV solo se aplicara para CNP */		
			if(Utiles.readConfig("organization", "DWMSConfig").equals(Constants.ORG_DGP)) {
				/** NIV **/
				/* Recuperamos el valor del NIV y comprobamos que tiene el formato correcto */
				if(nivCell.getStringCellValue() != null && !nivCell.getStringCellValue().isEmpty()) {
					String nivValue = nivCell.getStringCellValue();
					Pattern p = Pattern.compile("^[a-zA-Z\\xF1\\xD1]{1}[a-zA-Z\\xF1\\xD1/]{1}[0-9]{5}[/]{1}[0-9]{2}$");
					
					if(nivValue.length() != 10 || !p.matcher(nivValue).matches()) {
						return false;
					}
				}else {
					return false;
				}
			}
		}
		
		Utiles.log.infoLog("El fichero Excel es correcto");		
		return true;	
	}


	@Override
	public void processExcel(int inputTypeId, Pa002ExcelFileBean excelData, int crId) throws Exception {
		int createdRequests = 0;
		SentRequestsMgr sentReqMgr = new SentRequestsMgr();
		AuditManager auditMgr = new AuditManager();
		PreAltaMgr preAltaMgr = new PreAltaMgr();
		int cspId = 0;
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
		
		try {
			String excelPath = excelData.getPA002_FILE_PATH() + excelData.getPA002_FILE_NAME();
			
			/* Obtenemos el id del CSP a partir del id de la prealta */
			PrealtasBean prealtaBean = preAltaMgr.getPrealtaByPkId((int)excelData.getPA002_PREALTA_ID());
			cspId = prealtaBean.getCSP_ID();
			
			
			/* Comenzamos el procesamiento del fichero Excel */
			Workbook workbook = WorkbookFactory.create(new File(excelPath));
			Sheet sheet = workbook.getSheetAt(0);
			Iterator<Row> iterator = sheet.iterator();

			Row nextRow = iterator.next();
			//Iteramos las filas del excel
			while(iterator.hasNext()){
				nextRow = iterator.next();
				Utiles.log.infoLog("Numero de fila: "+ nextRow.getRowNum());
				
				Cell dateCell = nextRow.getCell(0);
				Cell timeCell = nextRow.getCell(1);
				Cell dateCellEnd = nextRow.getCell(2);
				Cell timeCellEnd = nextRow.getCell(3);
				Cell valueCell = nextRow.getCell(4);
				Cell nivCell = nextRow.getCell(5);

				Utiles.log.infoLog("Datos del excel recuperados sin errores: ");
				if(valueCell.getStringCellValue()!= null && !valueCell.getStringCellValue().isEmpty()){
					//Recorremos el excel para recuperar los datos
					Utiles.log.infoLog("Recuperamos el valor de la CELDA: ");
					String data = valueCell.getStringCellValue();
					String niv = "";
					
					if(Utiles.readConfig("organization", "DWMSConfig").equals(Constants.ORG_DGP)) {
						niv = nivCell.getStringCellValue();
					}

					/**INSERTAMOS EL DATO APORTADO**/
					JSONObject rowData = new JSONObject();
					rowData.put("IP", data);
					int inputId = sentReqMgr.generateInputField(rowData, inputTypeId);
					/*******************************/
					Utiles.log.infoLog("Recuperamos el valor del dia: ");
					Date fecha = dateFormat.parse(dateCell.getStringCellValue());
					Utiles.log.infoLog("valor dia: "+fecha);
					Utiles.log.infoLog("Recuperamos el valor de la hora inicio: ");
					Date hora = timeFormat.parse(timeCell.getStringCellValue());
					Utiles.log.infoLog("valor hora inicio: "+hora);

					/*******************************/
					Date fechaFin = dateFormat.parse(dateCellEnd.getStringCellValue());
					Utiles.log.infoLog("valor dia: "+fecha);
					Utiles.log.infoLog("Recuperamos el valor de la hora inicio: ");
					Date horaFin = timeFormat.parse(timeCellEnd.getStringCellValue());
					Utiles.log.infoLog("valor hora inicio: "+hora);
					/*******************************/					

					/**INSERTAMOS LA Peticion de prealta**/
					Utiles.log.infoLog("Procedemos a insertar la petición ");
					int pr_Id = preAltaMgr.insertPrealtaRequest(inputId, Integer.toString(cspId), (int)excelData.getPA002_PREALTA_ID(), fecha, hora, fechaFin, horaFin, crId, inputTypeId, niv);

					/**********************************/
					Utiles.log.infoLog("--Peticion de preAlta insetada correctamente con el id: " +pr_Id);

					//Auditamos la creacion de la peticion
					JSONObject jsonAuditData = new JSONObject();

					SimpleDateFormat dateFormatGmt = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
					dateFormatGmt.setTimeZone(TimeZone.getTimeZone("Europe/Madrid"));

					//insertamos la auditoria de la peticion
					Utiles.log.infoLog("--Insertamos la auditoria de la peticion.");
					jsonAuditData.put("pre_alta_code", pr_Id);
					jsonAuditData.put("module_id", 2);
					jsonAuditData.put("audit_date", dateFormatGmt.format(new Date()));
					jsonAuditData.put("audit_action", 3);
					jsonAuditData.put("user_code", excelData.getPA002_USER_ID());
					jsonAuditData.put("group_code", excelData.getPA002_AD_NODE_ID());
					Utiles.log.infoLog("insertamos la auditoria de la peticion de prealta: "+ pr_Id);
					auditMgr.insertAuditData(jsonAuditData);
					Utiles.log.infoLog("Fin auditoria ");

					createdRequests++;
				}
			}
			Utiles.log.infoLog("--Fin de la ejecución --Todo el proceso se ha realizado correctamente");
			Utiles.log.infoLog("-- Peticiones creadas: "+createdRequests+" --");

			workbook.close();
		}
		catch(Exception e) {
			throw e;
		}
		
	}
}
