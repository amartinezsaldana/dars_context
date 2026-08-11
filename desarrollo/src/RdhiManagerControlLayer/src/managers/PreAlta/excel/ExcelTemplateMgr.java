package managers.PreAlta.excel;

import java.io.Serializable;

import core.Rs001TemplatesBean;
import core.Rs001TemplatesDAO;


public class ExcelTemplateMgr implements Serializable {

	/**
	 * Metodo que devuelve un objeto con los datos de una plantilla Excel de Prealta a partir de su id
	 * 
	 * @param templateId
	 * @return
	 */
	public Rs001TemplatesBean getTemplateDataById(long templateId) throws Exception{
		Rs001TemplatesDAO rs001TemplatesDao = new Rs001TemplatesDAO();
		Rs001TemplatesBean rs001TemplatesBean = new Rs001TemplatesBean();
		
		try {
			rs001TemplatesDao.setRS001_ID(templateId);
			rs001TemplatesBean = (Rs001TemplatesBean)rs001TemplatesDao.SelectData(rs001TemplatesBean);
			
			return rs001TemplatesBean;
		}catch(Exception e) {
			throw e;
		}
	}
}
