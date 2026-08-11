// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class FilesWithAckBean {

	private int FILENAME_ID;
	private String FILENAME;

	public FilesWithAckBean() {
	}

	public FilesWithAckBean(int FILENAME_ID, String FILENAME) {
		this.FILENAME_ID = FILENAME_ID;
		this.FILENAME = FILENAME;
	}

	public int getFILENAME_ID() {
		return FILENAME_ID;

	}

	public void setFILENAME_ID(int FILENAME_ID) {
		this.FILENAME_ID = FILENAME_ID;
	}

	public String getFILENAME() {
		return Utiles.esNulo(FILENAME);

	}

	public void setFILENAME(String FILENAME) {
		this.FILENAME = FILENAME;
	}

	public boolean compare(FilesWithAckBean Object) throws Exception {
		if (this.getFILENAME_ID() != Object.getFILENAME_ID()) {
			return false;
		}
		if (!this.getFILENAME().equals(Object.getFILENAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			FILENAME_ID = Utiles.getParameterInt(req,
					"FILENAME_ID" + Utiles.esNulo(sufix), 0);
			FILENAME = Utiles.getParameter(req,
					"FILENAME" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
