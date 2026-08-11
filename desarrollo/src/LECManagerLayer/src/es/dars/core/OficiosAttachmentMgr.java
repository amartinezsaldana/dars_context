package es.dars.core;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;

import beans.DatoAportadoBean;
import beans.ReportHIABean;
import beans.ReportOficioBean;
import es.dars.lecrim.managers.LecInFieldsMgr;
import es.dars.lecrim.managers.LecRequestMgr;
import es.dars.sigma.generic.managers.RemoteSystemMgr;
import es.dars.utiles.UtilesMgr;
import exceptions.RdhiManagerException;
import files.FileUtilities;
import files.PathItem;
import hibernateBeans.CspsBean;
import hibernateBeans.LeasBean;
import hibernateLecBeans.Lc002OficiosBean;
import hibernateLecBeans.Lc003RequestsBean;
import hibernateLecBeans.Lc009CatalogueBean;
import hibernateLecBeans.Lc019InFieldCoreBean;
import hibernateLecBeans.Lc022OficioAttachmentBean;
import hibernateLecDaos.custom.CustomLc022OficioAttachmentDAO;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JasperRunManager;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import utiles.operations.JasperGeneratorMgr;
import utilities.constants.Constants;
import utilities.constants.OmvConstants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;

public class OficiosAttachmentMgr extends AbstractMgr {

	
	/**
	 * Metodo que comprueba si el fichero PDF del Oficio existe
	 * 
	 * @param oficioId
	 * @return
	 * @throws Exception
	 */
	public String checkIfOficioFileExist(long oficioId) throws Exception{

		String oficioPath = null;
		
		try {
			String filePath = getOficioAttachmentPathByOficioId(oficioId);
			
			if(filePath == null || filePath.equals("")) {
				throw new Exception("No se ha podido obtener la ruta del Archivo del Oficio en el sistema de ficheros");
			}

			/* Comprobamos que el fichero PDF existe y tiene contenido */
			File oficioAttachment = new File(filePath);
			byte[] pdfContentByteArray = FileUtils.readFileToByteArray(oficioAttachment);
			
			if(pdfContentByteArray.length > 0){
				oficioPath = filePath;
			}
			
			/*Codifiamos la ruta del Oficio al pasarla como parametro para evitar errores con caracteres especiales 
			 * al recuperarlo para cargar el contenido.*/
			oficioPath = URLEncoder.encode(oficioPath, "UTF-8");
					
			return oficioPath;		
		}catch(Exception e){
			infoErrorLog("Error al comprobar la existencia del fichero PDF del Oficio " + oficioId + ": " + e.getMessage());
			throw e;
		}
	}	
	
	
	
	/**
	 * Metodo que devuelve un String con la ruta del fichero PDF del Oficio
	 * 
	 * @param oficioId
	 * @return
	 * @throws Exception
	 */
	public String getOficioAttachmentPathByOficioId(long oficioId) throws Exception {
		CustomLc022OficioAttachmentDAO customLc022OficioAttachmentDao = new CustomLc022OficioAttachmentDAO();
		Lc022OficioAttachmentBean lc022OficioAttachmentBean = new Lc022OficioAttachmentBean();
		String oficioFilePath = null;
			
		try {
			if(oficioId == 0) {
				throw new Exception("No se ha podido obtener el id del Oficio");
			}
			
			/* Buscamos la ubicacion del fichero en la tabla de adjuntos del Oficio */
			String query = customLc022OficioAttachmentDao.getSelectAttachmentByOficioId();
			
			customLc022OficioAttachmentDao.setHashMapValue("P_LC022_LC002_ID", oficioId);
			lc022OficioAttachmentBean = (Lc022OficioAttachmentBean)customLc022OficioAttachmentDao.selectObjectWithHash(query, lc022OficioAttachmentBean);
			
			/* Obtenemos el FILEPATH y el FILENAME del fichero PDF */
			if(lc022OficioAttachmentBean.getLC022_ATT_FILEPATH() != null && !lc022OficioAttachmentBean.getLC022_ATT_FILEPATH().equals("")) {
				if(lc022OficioAttachmentBean.getLC022_ATT_FILENAME() != null && !lc022OficioAttachmentBean.getLC022_ATT_FILENAME().equals("")) {
					infoLog("Recuperamos el fichero de la ruta especificada");
					oficioFilePath = lc022OficioAttachmentBean.getLC022_ATT_FILEPATH() + lc022OficioAttachmentBean.getLC022_ATT_FILENAME();
				}
				else {
					throw new Exception("No se ha podido obtener el nombre del fichero PDF del Oficio");
				}
			}
			else{
				throw new Exception("No se ha podido obtener la ruta del fichero PDF del Oficio");
			}
			
			return oficioFilePath;
		}catch(Exception e) {
			infoErrorLog("Error al obtener los datos del fichero del Oficio " + oficioId + ": " + e.getMessage());
			throw e;
		}
	}
	
	
	
	/**
	 * Metodo que devuelve el contenido del PDF del Oficio como byetArray
	 * 
	 * @param rutaPdf
	 * @return
	 * @throws Exception
	 */
	public byte[] getOficioAttachmentData(String rutaPdf) throws Exception{
		FileUtilities fileUtil = new FileUtilities();
		
		try {	
			String name = FilenameUtils.getName(rutaPdf);
			String path = FilenameUtils.getFullPathNoEndSeparator(rutaPdf);
			byte[] pdfContentByteArray = fileUtil.getFileContentByPath(path, name);
			
			return pdfContentByteArray;
			
		}catch(Exception e){
			infoErrorLog("Error al obtener el contenido del fichero PDF del Oficio ubicado en " + rutaPdf + ": " + e.getMessage());
			throw e;
		}

		
	}
	
	
	/**
	 * Metodo que genera el PDF con los datos del Oficio
	 * 
	 * @param oficioId
	 * @throws Exception
	 */
	public void generatePDFOficio(long oficioId) throws Exception{
		OficiosMgr oficiosMgr = new OficiosMgr();
		LecRequestMgr lecReqMgr = new LecRequestMgr();
		LecInFieldsMgr lecInFieldsMgr = new LecInFieldsMgr();
		JasperGeneratorMgr jasperGenMgr = new JasperGeneratorMgr();
		RemoteSystemMgr rmtSysMgr = new RemoteSystemMgr();
		ArrayList<Lc003RequestsBean> lecRequests = new ArrayList<Lc003RequestsBean>();
		List<DatoAportadoBean> datoAportadoList = new ArrayList<DatoAportadoBean>();
		Lc002OficiosBean oficioBean = new Lc002OficiosBean();
		ReportOficioBean reportOficioBean = new ReportOficioBean();
		CspsBean cspBean = new CspsBean();
		LeasBean leasBean = new LeasBean();
		HashMap<String, Object> mapData = new HashMap<String, Object>();
		HashMap<String, Object> params = new HashMap<String, Object>();
		HashMap<String, byte[]> oficioFile = new HashMap<String, byte[]>();
		PathItem pi = new PathItem();
		FileUtilities fu = new FileUtilities();
		byte[] pdfBytes;
		String fileName = null;
		String filePath = null;
		
		try {
			/* Obtenemos los datos necesarios del Oficio y de sus peticiones */
			oficioBean = oficiosMgr.getOficioById(oficioId);
			lecRequests = oficiosMgr.getLecRequestsFromOficio(oficioId);
			cspBean = rmtSysMgr.getCspBeanFromId((int)oficioBean.getLC002_CSP_ID());
			leasBean = rmtSysMgr.getLeaBeanById((int)oficioBean.getLC002_LEA_ID());
			
			
			/* Obtenemos las imagenes que llevara la plantilla y la ruta donde se encuentran dichas plantillas */  
			mapData.put(OmvConstants.MAP_LEA_ALIAS, leasBean.getLEA_ALIAS());
			mapData = getJasperImages(mapData);
			mapData = getJasperTemplatePath(mapData);			
			
			/*** Comenzamos el mapeo del reportBean para crear el PDF del Oficio ***/
			reportOficioBean.setCSP_SHOW(cspBean.getCSP_SHOW());
			reportOficioBean.setCREATION_DATE(UtilesMgr.getStringFromDate(oficioBean.getLC002_CREATION_DATE(), UtilesMgr.JASPER_DATE_FORMAT));
			reportOficioBean.setPROC_NUM(oficioBean.getLC002_PROC_NUMBER());		
			reportOficioBean.setIMAGE_FIRMA_URL((String)mapData.get(OmvConstants.IMAGE_FIRMA));
			reportOficioBean.setIMAGE_FOOTER_RIGHT_URL((String)mapData.get(OmvConstants.IMAGE_BOTTOM));
			reportOficioBean.setIMAGE_HEADER_LEFT_URL((String)mapData.get(OmvConstants.IMAGE_TOP_LEFT));
			reportOficioBean.setIMAGE_HEADER_RIGHT_URL((String)mapData.get(OmvConstants.IMAGE_TOP_RIGHT));
			reportOficioBean.setPATH_JASPER((String)mapData.get(OmvConstants.PATH_PLANTILLAS));
			
			/* Obtenemos la informacion del dato aportado, se pasara como un JRBeanCollectionDataSource dentro de un hashMap */
			for(Lc003RequestsBean reqBean : lecRequests) {
				DatoAportadoBean datoAportadoBean = new DatoAportadoBean();
				Lc009CatalogueBean catalogueBean = new Lc009CatalogueBean();
				Lc019InFieldCoreBean inputFieldBean = new Lc019InFieldCoreBean();
				
				catalogueBean = lecReqMgr.getCatalogueById(reqBean.getLC003_LC009_ID());
				inputFieldBean = lecInFieldsMgr.getInputFieldBeanById(reqBean.getLC003_ID());
				
				datoAportadoBean.setINIT_DATE(UtilesMgr.getStringFromDate(reqBean.getLC003_START_DATE(), UtilesMgr.JASPER_DATE_FORMAT));
				datoAportadoBean.setFINAL_DATE(UtilesMgr.getStringFromDate(reqBean.getLC003_END_DATE(), UtilesMgr.JASPER_DATE_FORMAT));
				datoAportadoBean.setCATALOGUE_REQUEST_SHOW(catalogueBean.getLC009_CATALOG_SHOW());
				datoAportadoBean.setIN_FIELD_VALUE(inputFieldBean.getLC019_IN_FIELD_SHOW());
				
				datoAportadoList.add(datoAportadoBean);
			}
			
			params.put("DATO_APORTADO", new JRBeanCollectionDataSource(datoAportadoList, false));
			
			/* Generamos el PDF */
			pdfBytes = jasperGenMgr.generatePdfWithHash(reportOficioBean, params, reportOficioBean.getPATH_JASPER() + OmvConstants.PLANTILLA_OFICIO);
			
			/* Escribimos el PDF en la ruta de OficiosDefecto */
			fileName = oficioBean.getLC002_OFICIO_XML_ID() + Constants.DOT + Constants.PDF_EXTENSION;
			oficioFile.put(fileName, pdfBytes);
			
			HashMap<String, String> dateMap = UtilesMgr.getAttachmentDate();
			pi.setYear(dateMap.get("YEAR"));
			pi.setMonth(dateMap.get("MONTH"));
			pi.setDay(dateMap.get("DAY"));
			pi.setId(Long.toString(oficioBean.getLC002_ID()));
				
			filePath = fu.writeFilesToPathByPathType(PathConstants.PT_LEC_REC_OFICIOS_DEFECTO, oficioFile, pi);
			
			/* Actualizamos el nombre del fichero y su ruta en BBDD */
			updateOficioAttachment(oficioBean.getLC002_ID(), fileName, filePath);
		}
		catch(Exception e) {
			infoErrorLog("Error en la generacion del PDF para el Oficio " + oficioId + ": " + e.getMessage());
			throw e;
		}
	}
	
	
	/**
	 * Metodo que actualiza el adjunto del Oficio a partir de su id
	 * 
	 * @param oficioId
	 * @param fileName
	 * @param filePath
	 * @throws Exception
	 */
	public void updateOficioAttachment(long oficioId, String fileName, String filePath) throws Exception{
		CustomLc022OficioAttachmentDAO customLc022OficioAttachmentDao = new CustomLc022OficioAttachmentDAO();
		
		try {
			String query = customLc022OficioAttachmentDao.getUpdateOficioAttachmentByOficioId();
			customLc022OficioAttachmentDao.setHashMapValue("P_FILENAME", fileName);
			customLc022OficioAttachmentDao.setHashMapValue("P_FILEPATH", filePath);
			customLc022OficioAttachmentDao.setHashMapValue("P_OFICIO_ID", oficioId);
			
			customLc022OficioAttachmentDao.selectObjectWithHash(query, customLc022OficioAttachmentDao);
		}
		catch(Exception e) {
			infoErrorLog("Error al actualizar el adjunto del Oficio " + oficioId + ": " + e.getMessage());
			throw e;
		}
	}
	
	
	/**
	 * Metodo que devuelve un hashMap con las imagenes de la plantilla Jasper mapeadas
	 * 
	 * @param mapData
	 * @return
	 * @throws Exception
	 */
	private HashMap<String, Object> getJasperImages(HashMap<String, Object> mapData)  throws Exception{
		
		try{
			String jasperPath ="";
			FileUtilities fileUtilities = new FileUtilities();
			PathItem pathItem = new PathItem();
			  
			fileUtilities.loadPathByPathType(PathConstants.PT_OMV_JASPER_IMAGES, pathItem);
			jasperPath = fileUtilities.getPathAfterLoad();
			
			String lea_id = (String) mapData.get(OmvConstants.MAP_LEA_ALIAS);
			String lea_concat = lea_id.substring(0, 4);
			
			mapData.put(OmvConstants.IMAGE_TOP_LEFT, jasperPath+OmvConstants.IMG_SHIELD+OmvConstants.PNG_EXTENSION);
			mapData.put(OmvConstants.IMAGE_TOP_RIGHT, jasperPath+OmvConstants.IMG_HEAD+"_"+ OmvConstants.IMG_DR +"_"+ lea_concat +OmvConstants.PNG_EXTENSION);
			mapData.put(OmvConstants.IMAGE_FIRMA, jasperPath+OmvConstants.IMG_SIGN+"_"+ OmvConstants.IMG_DR +"_"+ lea_concat +OmvConstants.PNG_EXTENSION);
			mapData.put(OmvConstants.IMAGE_BOTTOM, jasperPath+OmvConstants.IMG_FOOT+"_"+ OmvConstants.IMG_DR +"_"+ lea_concat +OmvConstants.PNG_EXTENSION);
			
			return mapData;
		}catch(Exception e){
			infoErrorLog("Error al mapear las rutas de las imágenes de la plantilla Jasper: " + e.getMessage());
			throw e;
		}
		
	}
	
	
	/**
	 * Metodo que devuelve un hashMap con la ruta donde se encuentran las plantillas Jasper
	 * 
	 * @param mapData
	 * @return
	 * @throws RdhiManagerException
	 */
	private HashMap<String, Object> getJasperTemplatePath(HashMap<String, Object> mapData) throws Exception{
		
		String jasperPath ="";
		
		try{
			FileUtilities fileUtilities = new FileUtilities();
			PathItem pathItem = new PathItem();
			  
			fileUtilities.loadPathByPathType(PathConstants.PT_OMV_JASPER, pathItem);
			jasperPath = fileUtilities.getPathAfterLoad();
			
			mapData.put(OmvConstants.PATH_PLANTILLAS, jasperPath);			
			
			return mapData;	
		}catch(Exception e){
			infoErrorLog("Error al mapear la ruta de las plantillas Jasper: " + e.getMessage());
			throw e;
		}
	}

}
