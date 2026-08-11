// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InfoFtpBean {

	private int INFO_FTP_ID;
	private String URL_DATA;
	private String PORT_NUMBER;
	private String PROTOCOL;
	private String USER_FTP;
	private String PASS_FTP;
	private String FTP_DESCRIPTION;

	public InfoFtpBean() {
	}

	public InfoFtpBean(int INFO_FTP_ID) {
		this.INFO_FTP_ID = INFO_FTP_ID;
	}

	public InfoFtpBean(int INFO_FTP_ID, String URL_DATA, String PORT_NUMBER,
			String PROTOCOL, String USER_FTP, String PASS_FTP,
			String FTP_DESCRIPTION) {
		this.INFO_FTP_ID = INFO_FTP_ID;
		this.URL_DATA = URL_DATA;
		this.PORT_NUMBER = PORT_NUMBER;
		this.PROTOCOL = PROTOCOL;
		this.USER_FTP = USER_FTP;
		this.PASS_FTP = PASS_FTP;
		this.FTP_DESCRIPTION = FTP_DESCRIPTION;
	}

	public int getINFO_FTP_ID() {
		return INFO_FTP_ID;

	}

	public void setINFO_FTP_ID(int INFO_FTP_ID) {
		this.INFO_FTP_ID = INFO_FTP_ID;
	}

	public String getURL_DATA() {
		return Utiles.esNulo(URL_DATA);

	}

	public void setURL_DATA(String URL_DATA) {
		this.URL_DATA = URL_DATA;
	}

	public String getPORT_NUMBER() {
		return Utiles.esNulo(PORT_NUMBER);

	}

	public void setPORT_NUMBER(String PORT_NUMBER) {
		this.PORT_NUMBER = PORT_NUMBER;
	}

	public String getPROTOCOL() {
		return Utiles.esNulo(PROTOCOL);

	}

	public void setPROTOCOL(String PROTOCOL) {
		this.PROTOCOL = PROTOCOL;
	}

	public String getUSER_FTP() {
		return Utiles.esNulo(USER_FTP);

	}

	public void setUSER_FTP(String USER_FTP) {
		this.USER_FTP = USER_FTP;
	}

	public String getPASS_FTP() {
		return Utiles.esNulo(PASS_FTP);

	}

	public void setPASS_FTP(String PASS_FTP) {
		this.PASS_FTP = PASS_FTP;
	}

	public String getFTP_DESCRIPTION() {
		return Utiles.esNulo(FTP_DESCRIPTION);

	}

	public void setFTP_DESCRIPTION(String FTP_DESCRIPTION) {
		this.FTP_DESCRIPTION = FTP_DESCRIPTION;
	}

	public boolean compare(InfoFtpBean Object) throws Exception {
		if (this.getINFO_FTP_ID() != Object.getINFO_FTP_ID()) {
			return false;
		}
		if (!this.getURL_DATA().equals(Object.getURL_DATA())) {
			return false;
		}
		if (!this.getPORT_NUMBER().equals(Object.getPORT_NUMBER())) {
			return false;
		}
		if (!this.getPROTOCOL().equals(Object.getPROTOCOL())) {
			return false;
		}
		if (!this.getUSER_FTP().equals(Object.getUSER_FTP())) {
			return false;
		}
		if (!this.getPASS_FTP().equals(Object.getPASS_FTP())) {
			return false;
		}
		if (!this.getFTP_DESCRIPTION().equals(Object.getFTP_DESCRIPTION())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INFO_FTP_ID = Utiles.getParameterInt(req,
					"INFO_FTP_ID" + Utiles.esNulo(sufix), 0);
			URL_DATA = Utiles.getParameter(req,
					"URL_DATA" + Utiles.esNulo(sufix));
			PORT_NUMBER = Utiles.getParameter(req,
					"PORT_NUMBER" + Utiles.esNulo(sufix));
			PROTOCOL = Utiles.getParameter(req,
					"PROTOCOL" + Utiles.esNulo(sufix));
			USER_FTP = Utiles.getParameter(req,
					"USER_FTP" + Utiles.esNulo(sufix));
			PASS_FTP = Utiles.getParameter(req,
					"PASS_FTP" + Utiles.esNulo(sufix));
			FTP_DESCRIPTION = Utiles.getParameter(req, "FTP_DESCRIPTION"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
