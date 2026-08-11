package managers.PreAlta.excel;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Date;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import core.InfoPathBean;
import core.InfoPathDAO;
import core.Pa001InputImplExcelDAO;
import core.Pa002ExcelFileBean;
import core.Pa002ExcelFileDAO;
import core.PrealtasDAO;
import dars.sigma.generic.factories.ExcelRequestFactory;
import dars.sigma.generic.interfaces.ExcelRequestInterface;
import exceptions.JmsAqException;
import files.FileUtilities;
import hibernateBeans.AdUsersBean;
import managers.ADDBMgr;
import managers.PreAlta.PreAltaMgr;
import utilities.DBConfigObject;
import utilities.Utiles;
import utilities.constants.AQConstants;
import utilities.constants.Constants;
import utilities.constants.ExcelConstants;
import utilities.constants.SFIConstants;
import utilities.manager.AbstractMgr;

public class ExcelRequestGenMgr extends AbstractMgr {
	
	public boolean preAltaExcelProc(int preAltaId, int inputTypeId, InputStream excelFile, String excelFileName, String userName, int crId) throws ParseException, Exception{		
		PreAltaMgr prealtaMgr = new PreAltaMgr();
		
		try {
			/* Obtenemos la implementacion correspondiente a partir del inputTypeId */
			ExcelRequestFactory excelReqFactory = new ExcelRequestFactory();
			ExcelRequestInterface excelReqInterface = excelReqFactory.getMgr(inputTypeId);
			
			/* Creamos un workbook con POI a partir del InputStream */
			Workbook excelWorkbook = WorkbookFactory.create(excelFile);
			
			/**PASO 1 validar excels, para validar el excel hay que validar que el formato de las celdas y sus valores sean correctos.*/			
			/*El primer paso es validar el excel */
			boolean isValid = excelReqInterface.validateExcel(excelWorkbook);

			if(isValid) {
				//recuperamos los datos de la prealta
				PrealtasDAO prealtaDao = new PrealtasDAO();
				prealtaDao.setPREALTA_PK_ID(preAltaId);
				prealtaDao = (PrealtasDAO) prealtaDao.SelectData(prealtaDao);
				
				//recuperamos el id del usuario conectado
				AdUsersBean dbUserBean = new AdUsersBean();
				ADDBMgr addbMgr = new ADDBMgr();
				Utiles.log.debugLog("Recuperamos el id de usuario de la tabla AD_USERS");
				dbUserBean = addbMgr.getUser(userName);
				
				/**PASO 2 recuperamos el id de la plantilla en funcion del tipo de datos */
				/*Si el excel es válido, lo insertamos en la tabla de excels */			
				long templateId = getExcelTemplateId(inputTypeId);
			
				/**Paso 3 recuperamos la ruta en la que se deberá almacenar el excel añadido por el usuario.*/
				//Cargamos la ruta de excel pendientes de procesar de la tabla de inforPath
				String path = getExcelPendingPath(prealtaDao.getPREALTA_ID(), Utiles.getTodayDateString(Utiles.DATE_FORMAT_DDMMYYYYHHMMSS));
				
				/**Paso 4 escribimos el excel de la request en la ruta a almacenar*/
				//Escribimos el excel en la ruta correspondiente de la tabla de rutas
				writeExcelLocalPath(path, excelFileName, excelWorkbook);
				
				/**Paso 5 insertamos el excel correctamente almacenado en la BBDD */
				//insertamos los datos del excel
				long excelId = insertExcel(preAltaId, templateId, path, excelFileName, dbUserBean.getAD_USER_PK_ID(), prealtaDao.getAD_H_NODE_ID());
				
				/**Paso 6*/
				//Encolamos el excel en la tabla de colas con consumidor de pte
				publishExcel(excelId, inputTypeId, crId);
				
				//Actualizamos la Prealta a Generando Peticiones
				prealtaMgr.updatePrealtaState(preAltaId, Constants.PREALTA_GENERANDO_PETICIONES);
				
				excelWorkbook.close();
				return true;
			}else {
				infoErrorLog("El fichero Excel no es valido");
				return false;
			}
			
		}catch(ParseException e) {
			throw e;
		}catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Método para insertar el excel en la tabla correspondiente para su posterior procesamiento.
	 * @param preAltaId
	 * @param templateId
	 * @param filePath
	 * @param FileName
	 * @param userId
	 * @param hNodeId
	 * @return
	 * @throws Exception
	 */
	private long insertExcel(long preAltaId, long templateId, String filePath, String fileName, long userId, long hNodeId) throws Exception{
		
		try {
			Pa002ExcelFileDAO xlsFileDao = new Pa002ExcelFileDAO();
			
			xlsFileDao.setPA002_PREALTA_ID(preAltaId);
			xlsFileDao.setPA002_RS001_ID(templateId);
			xlsFileDao.setPA002_FILE_PATH(filePath);
			xlsFileDao.setPA002_FILE_NAME(fileName);
			xlsFileDao.setPA002_USER_ID(userId);
			xlsFileDao.setPA002_AD_NODE_ID(hNodeId);
			xlsFileDao.setPA002_DATE(new Timestamp(new Date().getTime()));
			xlsFileDao.setPA002_PA003_ID(ExcelConstants.EXCEL_STATE_PENDING);
			
			return xlsFileDao.InsertData();
			
		}catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Método para recuperar el id de la plantilla en funcion del tipo de dato aportado.
	 * @param inFieldId
	 * @return
	 * @throws Exception
	 */
	private long getExcelTemplateId(long inFieldId) throws Exception{
		
		try {
			Pa001InputImplExcelDAO excelImplDao = new Pa001InputImplExcelDAO();
			excelImplDao.setPA001_INPUT_TYPE_ID(inFieldId);
			excelImplDao = (Pa001InputImplExcelDAO) excelImplDao.SelectData(excelImplDao);
			
			return excelImplDao.getPA001_RS001_ID();
		}catch(Exception e) {
			throw e;
		}		
	}
	
	/**
	 * Método de 
	 * @return
	 * @throws Exception
	 */
	private String getExcelPendingPath(String preAltaNumber, String date)throws Exception{
		try {
			String path = null;
			InfoPathDAO ifpDao = new InfoPathDAO();
			ifpDao.setINFO_PATH_ID(69);
			InfoPathBean infoPathBean =  (InfoPathBean) ifpDao.SelectData(new InfoPathBean());
			
			path = infoPathBean.getPATH_STRING();
			path = path.replace("#PREALTA_NUMBER#", preAltaNumber);
			path = path.replace("#DATE#", date);
			
			return path;
			
		}catch(Exception e) {
			throw e;	
		}
	}
	
	
	/**
	 * 
	 * @param destPath
	 * @param fileName
	 * @param excelData
	 * @throws Exception
	 */
	private void writeExcelLocalPath(String destPath, String fileName, Workbook excelWorkbook) throws Exception {
		
		try {
			Path path = Paths.get(destPath);
			
			Files.createDirectories(path);
			
			File excelF = new File(destPath+fileName);
			excelF.createNewFile();
			
			FileOutputStream out = new FileOutputStream(excelF);
			
			excelWorkbook.write(out);
			out.close();
		}catch(Exception e) {
			throw e;
		}
	}
	
	
	/**
	 * Publicamos un mensaje en la tabla de colas para procesamiento de Excel de preAltas
	 * @param excelId
	 * @param inFieldTypeId
	 * @throws Exception
	 */
	public void publishExcel(long excelId, long inFieldTypeId, int crId) throws Exception{
		PAExcelAqMgr excelAqMgr = new PAExcelAqMgr();		
		try {
			/** Publicamos un mensaje con el id del fichero excel de la BBDD (qn_pa_excel_request) **/
			
			//Recogemos los datos de la conexion a BBDD
			String url = Utiles.readConfig("DB_URL", "DwmsConfig");
			String username = Utiles.readConfig("DB_USERNAME", "DwmsConfig");
			String password = Utiles.readConfig("DB_PASSWORD", "DwmsConfig");
			
			//Creamos el objeto de conexion a BBDD
			DBConfigObject dbConfigObj = new DBConfigObject(username, password, url);
				//Creamos el publisher para la cola de firma
			excelAqMgr.createPublisher(AQConstants.QN_PA_EXCEL_REQUEST, dbConfigObj);
			
			infoLog("Publicando excel en la cola de procesamiento");
			excelAqMgr.publishMessage((int) excelId, (int) inFieldTypeId, crId);			
		}
		catch(JmsAqException e) {
			infoErrorLog("Error al publicar el mensaje desde el módulo "+SFIConstants.PREALTA_MODULE_NAME);
			throw e;
		}
		catch(Exception e) {
			throw e;
		}
	}

	
	/**
	 * Metodo que devuelve un objeto con la informacion del fichero Excel a aprtir de su id
	 * 
	 * @param excelId
	 * @return
	 * @throws Exception
	 */
	public Pa002ExcelFileBean getExcelDataFromId(long excelId) throws Exception{
		Pa002ExcelFileDAO pa002ExcelFileDao = new Pa002ExcelFileDAO();
		Pa002ExcelFileBean pa002ExcelFileBean = new Pa002ExcelFileBean();
		
		try {
			pa002ExcelFileDao.setPA002_ID(excelId);
			pa002ExcelFileBean = (Pa002ExcelFileBean)pa002ExcelFileDao.SelectData(pa002ExcelFileBean);
			
			return pa002ExcelFileBean;
		}
		catch(Exception e) {
			throw e;
		}
	}
	
	
}
