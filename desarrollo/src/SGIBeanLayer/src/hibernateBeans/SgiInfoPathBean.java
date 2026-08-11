// Generated 20-mar-2018 15:54:52 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class SgiInfoPathBean {

	private int SGI_INFO_PATH_ID;
	private int SGI_INFO_FTP_ID;
	private String SGI_PATH_STRING;
	private int SGI_PATH_TYPE_ID;

	public SgiInfoPathBean() {
	}

	public SgiInfoPathBean(int SGI_INFO_PATH_ID, int SGI_PATH_TYPE_ID) {
		this.SGI_INFO_PATH_ID = SGI_INFO_PATH_ID;
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public SgiInfoPathBean(int SGI_INFO_PATH_ID, int SGI_INFO_FTP_ID,
			String SGI_PATH_STRING, int SGI_PATH_TYPE_ID) {
		this.SGI_INFO_PATH_ID = SGI_INFO_PATH_ID;
		this.SGI_INFO_FTP_ID = SGI_INFO_FTP_ID;
		this.SGI_PATH_STRING = SGI_PATH_STRING;
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public int getSGI_INFO_PATH_ID() {
		return SGI_INFO_PATH_ID;

	}

	public void setSGI_INFO_PATH_ID(int SGI_INFO_PATH_ID) {
		this.SGI_INFO_PATH_ID = SGI_INFO_PATH_ID;
	}

	public int getSGI_INFO_FTP_ID() {
		return SGI_INFO_FTP_ID;

	}

	public void setSGI_INFO_FTP_ID(int SGI_INFO_FTP_ID) {
		this.SGI_INFO_FTP_ID = SGI_INFO_FTP_ID;
	}

	public String getSGI_PATH_STRING() {
		return Utiles.esNulo(SGI_PATH_STRING);

	}

	public void setSGI_PATH_STRING(String SGI_PATH_STRING) {
		this.SGI_PATH_STRING = SGI_PATH_STRING;
	}

	public int getSGI_PATH_TYPE_ID() {
		return SGI_PATH_TYPE_ID;

	}

	public void setSGI_PATH_TYPE_ID(int SGI_PATH_TYPE_ID) {
		this.SGI_PATH_TYPE_ID = SGI_PATH_TYPE_ID;
	}

	public boolean compare(SgiInfoPathBean Object) throws Exception {
		if (this.getSGI_INFO_PATH_ID() != Object.getSGI_INFO_PATH_ID()) {
			return false;
		}
		if (this.getSGI_INFO_FTP_ID() != Object.getSGI_INFO_FTP_ID()) {
			return false;
		}
		if (!this.getSGI_PATH_STRING().equals(Object.getSGI_PATH_STRING())) {
			return false;
		}
		if (this.getSGI_PATH_TYPE_ID() != Object.getSGI_PATH_TYPE_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			SGI_INFO_PATH_ID = Utiles.getParameterInt(req, "SGI_INFO_PATH_ID"
					+ Utiles.esNulo(sufix), 0);
			SGI_INFO_FTP_ID = Utiles.getParameterInt(req, "SGI_INFO_FTP_ID"
					+ Utiles.esNulo(sufix), 0);
			SGI_PATH_STRING = Utiles.getParameter(req, "SGI_PATH_STRING"
					+ Utiles.esNulo(sufix));
			SGI_PATH_TYPE_ID = Utiles.getParameterInt(req, "SGI_PATH_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
