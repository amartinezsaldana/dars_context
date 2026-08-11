package servlets.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import managers.WarrantAttachmentsMgr;
import utilities.services.AbstractServlet;

/**
 * Servlet implementation class LoadPDFContentServlet
 */
public class LoadPDFContentServlet extends AbstractServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void delegateToSon(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		
		byte[] pdfContent = null;
		
		try{
			WarrantAttachmentsMgr warrantAttMgr = new WarrantAttachmentsMgr();
			pdfContent = warrantAttMgr.getWarrantAttData(req, res);
			
		}catch(Exception er){
			errorLog("Error en clase "+getServletName()+" al cargar el PDF adjunto del mandamiento -- "+ er.getMessage(), er);
		}
		finally
		{
			returnPDF(res,pdfContent);
		}
		
	} 
}
