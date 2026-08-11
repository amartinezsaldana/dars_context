package servlets.test;

import java.io.File;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import generatedClasses.RetainedDataMessage;
import managers.xml.LecXmlGenerationMgr;
import utilities.Utiles;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class GenerateXmlServlet
 */
@WebServlet(name = "GenerateXml", urlPatterns = { "/GenerateXml" })
public class GenerateXmlServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res) throws Exception {
		// String outFilePath = "E:/SIGMA/RUTAS/LECRIM/lecGenerationMBEAN/";
		LecXmlGenerationMgr lecXmlMgr = new LecXmlGenerationMgr();
		RetainedDataMessage retDataMsg = new RetainedDataMessage();
		JSONObject jso = new JSONObject();
		String fileName = "ERROR";

		try {
			// Obtenemos el parámetro del id de la peticion
			String outFilePath = Utiles.readConfig("xml_generate_file_path_fromDB");
			String lecIdStr = Utiles.getParameter(req, "LEC_REQ_ID");
			long lecId = Integer.valueOf(lecIdStr);
			LecXmlGenerationMgr lecMgr = new LecXmlGenerationMgr();
			// retDataMsg = lecMgr.mapJaxBDataFromDB(39811);
			retDataMsg = lecMgr.mapJaxBDataFromDB(lecId);

			Calendar todayCalendar = Calendar.getInstance();
			Date date = todayCalendar.getTime();
			String dateToSec = Utiles.formatDateToSecLec(date);

			fileName = retDataMsg.getRetainedDataHeader().getRequestID().getRequestNumber() + "_" + dateToSec + "_"
					+ "rqmsg" + ".xml";
			String filePath = outFilePath;

			String fullPath = lecXmlMgr.generateXmlOnPath(retDataMsg, fileName, filePath);

			// Actualizamos la petición con el fichero generado
			File generatedFile = new File(fullPath);
			// Lc003RequestsDAO lec003 = new Lc003RequestsDAO();
			// Lc004ReqFilesDAO lec004 = new Lc004ReqFilesDAO();
			String insertQuery = " INSERT INTO LC004_REQ_FILES VALUES(:LC004_LC003_ID ,:LC004_FILENAME ,:LC004_FILEPATH )";
			// String insertQuery = " INSERT INTO LC004_REQ_FILES VALUES("+lecId+",
			// '"+generatedFile.getName()+"' ,'"+generatedFile.getAbsolutePath()+"')";
			// String updatQuery = "UPDATE LC003_REQUESTS SET LC004_FILENAME, LC004_FILEPATH
			// VALUE("+generatedFile.getName()+","+generatedFile.getAbsolutePath()+")";
			// lec004.setLC004_LC003_ID(lecId);
			// lec004.setLC004_FILENAME(generatedFile.getName());
			// lec004.setLC004_FILEPATH(FilenameUtils.getPath(generatedFile.getAbsolutePath()));
			// //lec004.executeUpdateDDBB(updatQuery);
			// lec004.insertObjectDDBB(insertQuery);
			// return fileName;
			jso.put("fichero generado", fileName);
		} catch (Exception e) {
			e.printStackTrace();
			jso.put("Se ha producido un error", e.getMessage());
		} finally {
			returnUTF(res, jso.toString());
		}

	}

}
