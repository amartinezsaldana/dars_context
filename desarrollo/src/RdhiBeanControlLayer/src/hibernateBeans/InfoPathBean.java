// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class InfoPathBean {

	private int INFO_PATH_ID;
	private int INFO_FTP_ID;
	private String PATH_STRING;
	private int PATH_TYPE_ID;

	public InfoPathBean() {
	}

	public InfoPathBean(int INFO_PATH_ID, int PATH_TYPE_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public InfoPathBean(int INFO_PATH_ID, int INFO_FTP_ID, String PATH_STRING,
			int PATH_TYPE_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
		this.INFO_FTP_ID = INFO_FTP_ID;
		this.PATH_STRING = PATH_STRING;
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public int getINFO_PATH_ID() {
		return INFO_PATH_ID;

	}

	public void setINFO_PATH_ID(int INFO_PATH_ID) {
		this.INFO_PATH_ID = INFO_PATH_ID;
	}

	public int getINFO_FTP_ID() {
		return INFO_FTP_ID;

	}

	public void setINFO_FTP_ID(int INFO_FTP_ID) {
		this.INFO_FTP_ID = INFO_FTP_ID;
	}

	public String getPATH_STRING() {
		return Utiles.esNulo(PATH_STRING);

	}

	public void setPATH_STRING(String PATH_STRING) {
		this.PATH_STRING = PATH_STRING;
	}

	public int getPATH_TYPE_ID() {
		return PATH_TYPE_ID;

	}

	public void setPATH_TYPE_ID(int PATH_TYPE_ID) {
		this.PATH_TYPE_ID = PATH_TYPE_ID;
	}

	public boolean compare(InfoPathBean Object) throws Exception {
		if (this.getINFO_PATH_ID() != Object.getINFO_PATH_ID()) {
			return false;
		}
		if (this.getINFO_FTP_ID() != Object.getINFO_FTP_ID()) {
			return false;
		}
		if (!this.getPATH_STRING().equals(Object.getPATH_STRING())) {
			return false;
		}
		if (this.getPATH_TYPE_ID() != Object.getPATH_TYPE_ID()) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			INFO_PATH_ID = Utiles.getParameterInt(req,
					"INFO_PATH_ID" + Utiles.esNulo(sufix), 0);
			INFO_FTP_ID = Utiles.getParameterInt(req,
					"INFO_FTP_ID" + Utiles.esNulo(sufix), 0);
			PATH_STRING = Utiles.getParameter(req,
					"PATH_STRING" + Utiles.esNulo(sufix));
			PATH_TYPE_ID = Utiles.getParameterInt(req,
					"PATH_TYPE_ID" + Utiles.esNulo(sufix), 0);
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
