package servlets.prealta;

import java.io.File;
import java.io.FileInputStream;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import core.Rs001TemplatesBean;
import files.FileUtilities;
import files.PathItem;
import managers.PreAlta.excel.ExcelTemplateMgr;
import utilities.ObjectSerializer;
import utilities.Utiles;
import utilities.constants.CatalogueRequestIdConstants;
import utilities.constants.PrealtaTemplateConstants;
import utilities.services.AbstractServlet;
import utilities.services.Respuesta;

/**
 * Servlet implementation class ExcelRequestQeueServlet
 */
public class ExcelTemplateDownloadServlet extends AbstractServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {

		ExcelTemplateMgr excelTempMgr = new ExcelTemplateMgr();
		Rs001TemplatesBean templateBean = new Rs001TemplatesBean();
		Respuesta ret = new Respuesta();
		ServletOutputStream outputStream = null;
		FileUtilities fu = new FileUtilities();
		PathItem pi = new PathItem();
		long templateId = 0;
		String templatePath = null;
		String templateName = null;
	
		try {
			/* Obtenemos el id de la peticion del catalogo */
			int catalogId = Utiles.getParameterInt(req, "catalog_id");
			
			/* Dependiendo del tipo de peticion se obtendra su plantilla correspondiente */
			if(catalogId == CatalogueRequestIdConstants.REQ_ID_1G01 || catalogId == CatalogueRequestIdConstants.REQ_ID_1G03) {
				templateId = PrealtaTemplateConstants.CELL_TEMP;
			}
			else if(catalogId == CatalogueRequestIdConstants.REQ_ID_2A01){
				templateId = PrealtaTemplateConstants.IP_TEMP;
			}
			
			/* Obtenemos los datos de la plantilla */
			templateBean = excelTempMgr.getTemplateDataById(templateId);
			templateName = templateBean.getRS001_FILE_NAME();
			pi.loadExcelTemplatePathItem();
			fu.loadPathByPathType((int)templateBean.getRS001_INFO_PATH_ID(), pi);
			templatePath = fu.getPathAfterLoad();
			
			/* Convertimos el fichero y devolvemos el contenido al Frontend para que el cliente lo descargue */
			File excelTemplate = new File(templatePath + templateName);
			FileInputStream fip = new FileInputStream(excelTemplate); 
			
			HSSFWorkbook workbook = new HSSFWorkbook(fip); 	
			
			res.setContentType("application/vnd.ms-excel");
			res.addHeader("Content-Disposition","attachment; filename=\"" + templateName + "\"");
			
			workbook.write(res.getOutputStream());
			workbook.close();
			
			ret.setSuccess(true);
		}
		catch (Exception e)
		{
			ret.setSuccess(false);
			errorLog("Error en clase "+getServletName()+" al recuperar la plantilla excel -- "+ e.getMessage(),e);
		}finally{			
			returnUTF(res, ObjectSerializer.BeanToJSON(ret));
		}
	}

}
