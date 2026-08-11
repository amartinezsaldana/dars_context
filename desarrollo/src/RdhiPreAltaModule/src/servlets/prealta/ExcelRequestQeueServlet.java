package servlets.prealta;

import java.io.InputStream;
import java.text.ParseException;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import adBeans.ADUsersBean;
import managers.UserSessionMgr;
import managers.PreAlta.excel.ExcelRequestGenMgr;
import utilities.ObjectSerializer;
import utilities.services.AbstractServlet;
import utilities.services.Parametro;
import utilities.services.Respuesta;

/**
 * Servlet implementation class ExcelRequestQeueServlet
 */
public class ExcelRequestQeueServlet extends AbstractServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {

		Respuesta ret = new Respuesta();
	
		try {
			// Creamos un nuevo DiskFileItemFactory, que gestiona la
			// configuracion relacionada con la subida del fichero
			DiskFileItemFactory dfactory = new DiskFileItemFactory();

			// Obtencion del nombre de usuario y el grupo
			ADUsersBean userBean = UserSessionMgr.getUserBean(req);

			// Creamos la clase para cargar el fichero
			ServletFileUpload upload = new ServletFileUpload(dfactory);
			/*
			 * ticket: 0002378: Problema con la codificación de adjuntos y pdf de
			 * mandamiento al incluir carácteres especiales en el nombre.
			 */
			upload.setHeaderEncoding("UTF-8");
			// Obtenemos todos los items que vienen en la ServletRequest
			List<FileItem> items = upload.parseRequest(req);

			// Iteramos todos los parametros recuperados de la request.
			Iterator<FileItem> fIter = items.iterator();
			
			int inputTypeId = 0;
			int preAltaId = 0;
			int crId = 0;
			InputStream excelFile = null;
			String excelFileName = null;
			
			//Iteramos los parametros de la request para obtener los valores necesarios para el procesamiento de los ficheros.
			while (fIter.hasNext()) {
				FileItem item = fIter.next();
			
				if(item.getFieldName().equals("INPUT_TYPE")) {
					inputTypeId = Integer.parseInt(item.getString());
				}
				else if(item.getFieldName().equals("PREALTA_PK_ID")) {
					preAltaId = Integer.parseInt(item.getString());
				}
				else if(item.getFieldName().equals("excel_file")) {
					excelFile = item.getInputStream();
					excelFileName = item.getName();
				}
				else if(item.getFieldName().equals("CATALOG_REQUEST")) {
					crId = Integer.parseInt(item.getString());;
				}
			}			
			ExcelRequestGenMgr excelReqMgr = new ExcelRequestGenMgr();
			boolean processOk = excelReqMgr.preAltaExcelProc(preAltaId, inputTypeId, excelFile, excelFileName, userBean.getUSER_NAME(), crId);
			
			if(processOk) {
				ret.setSuccess(true);
			}else {
				ret.setSuccess(true);
				
				Parametro validError = new Parametro("validationError", "error");
				ret.addParametro(validError);
			}
			
		}catch(ParseException e) {
			ret.setSuccess(false);
			
			Parametro validError = new Parametro("validationError", "error");
			ret.addParametro(validError);
			
			errorLog("Error en clase "+getServletName()+" al procesar el excel adjunto -- "+ e.getMessage(),e);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al procesar el excel adjunto -- "+ e.getMessage(),e);
		}finally{
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
