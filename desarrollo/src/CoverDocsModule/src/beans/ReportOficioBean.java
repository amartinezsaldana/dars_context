package beans;

import java.util.List;

import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

public class ReportOficioBean {

	private String IMAGE_HEADER_LEFT_URL;
	private String IMAGE_HEADER_RIGHT_URL;
	private String IMAGE_FIRMA_URL;
	private String IMAGE_FOOTER_RIGHT_URL;	
	private String PROC_NUM;
	private String CREATION_DATE;
	private String CSP_SHOW;
	private String PATH_JASPER;
	
	
	public String getIMAGE_HEADER_LEFT_URL() {
		return IMAGE_HEADER_LEFT_URL;
	}
	public void setIMAGE_HEADER_LEFT_URL(String iMAGE_HEADER_LEFT_URL) {
		IMAGE_HEADER_LEFT_URL = iMAGE_HEADER_LEFT_URL;
	}
	public String getIMAGE_HEADER_RIGHT_URL() {
		return IMAGE_HEADER_RIGHT_URL;
	}
	public void setIMAGE_HEADER_RIGHT_URL(String iMAGE_HEADER_RIGHT_URL) {
		IMAGE_HEADER_RIGHT_URL = iMAGE_HEADER_RIGHT_URL;
	}
	public String getIMAGE_FIRMA_URL() {
		return IMAGE_FIRMA_URL;
	}
	public void setIMAGE_FIRMA_URL(String iMAGE_FIRMA_URL) {
		IMAGE_FIRMA_URL = iMAGE_FIRMA_URL;
	}
	public String getIMAGE_FOOTER_RIGHT_URL() {
		return IMAGE_FOOTER_RIGHT_URL;
	}
	public void setIMAGE_FOOTER_RIGHT_URL(String iMAGE_FOOTER_RIGHT_URL) {
		IMAGE_FOOTER_RIGHT_URL = iMAGE_FOOTER_RIGHT_URL;
	}
	public String getPROC_NUM() {
		return PROC_NUM;
	}
	public void setPROC_NUM(String pROC_NUM) {
		PROC_NUM = pROC_NUM;
	}
	public String getCREATION_DATE() {
		return CREATION_DATE;
	}
	public void setCREATION_DATE(String cREATION_DATE) {
		CREATION_DATE = cREATION_DATE;
	}
	public String getCSP_SHOW() {
		return CSP_SHOW;
	}
	public void setCSP_SHOW(String cSP_SHOW) {
		CSP_SHOW = cSP_SHOW;
	}
	public String getPATH_JASPER() {
		return PATH_JASPER;
	}
	public void setPATH_JASPER(String pATH_JASPER) {
		PATH_JASPER = pATH_JASPER;
	}
	
}
