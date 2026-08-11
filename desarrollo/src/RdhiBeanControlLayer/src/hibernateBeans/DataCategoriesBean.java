// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class DataCategoriesBean {

	private int DATA_CATEGORY_ID;
	private String DATA_CATEGORY_VALUE;
	private String DATA_CATEGORY_SHOW;
	private String DATA_CATEGORY_DESC;

	public DataCategoriesBean() {
	}

	public DataCategoriesBean(int DATA_CATEGORY_ID, String DATA_CATEGORY_VALUE,
			String DATA_CATEGORY_SHOW) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
	}

	public DataCategoriesBean(int DATA_CATEGORY_ID, String DATA_CATEGORY_VALUE,
			String DATA_CATEGORY_SHOW, String DATA_CATEGORY_DESC) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
		this.DATA_CATEGORY_DESC = DATA_CATEGORY_DESC;
	}

	public int getDATA_CATEGORY_ID() {
		return DATA_CATEGORY_ID;

	}

	public void setDATA_CATEGORY_ID(int DATA_CATEGORY_ID) {
		this.DATA_CATEGORY_ID = DATA_CATEGORY_ID;
	}

	public String getDATA_CATEGORY_VALUE() {
		return Utiles.esNulo(DATA_CATEGORY_VALUE);

	}

	public void setDATA_CATEGORY_VALUE(String DATA_CATEGORY_VALUE) {
		this.DATA_CATEGORY_VALUE = DATA_CATEGORY_VALUE;
	}

	public String getDATA_CATEGORY_SHOW() {
		return Utiles.esNulo(DATA_CATEGORY_SHOW);

	}

	public void setDATA_CATEGORY_SHOW(String DATA_CATEGORY_SHOW) {
		this.DATA_CATEGORY_SHOW = DATA_CATEGORY_SHOW;
	}

	public String getDATA_CATEGORY_DESC() {
		return Utiles.esNulo(DATA_CATEGORY_DESC);

	}

	public void setDATA_CATEGORY_DESC(String DATA_CATEGORY_DESC) {
		this.DATA_CATEGORY_DESC = DATA_CATEGORY_DESC;
	}

	public boolean compare(DataCategoriesBean Object) throws Exception {
		if (this.getDATA_CATEGORY_ID() != Object.getDATA_CATEGORY_ID()) {
			return false;
		}
		if (!this.getDATA_CATEGORY_VALUE().equals(
				Object.getDATA_CATEGORY_VALUE())) {
			return false;
		}
		if (!this.getDATA_CATEGORY_SHOW()
				.equals(Object.getDATA_CATEGORY_SHOW())) {
			return false;
		}
		if (!this.getDATA_CATEGORY_DESC()
				.equals(Object.getDATA_CATEGORY_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			DATA_CATEGORY_ID = Utiles.getParameterInt(req, "DATA_CATEGORY_ID"
					+ Utiles.esNulo(sufix), 0);
			DATA_CATEGORY_VALUE = Utiles.getParameter(req,
					"DATA_CATEGORY_VALUE" + Utiles.esNulo(sufix));
			DATA_CATEGORY_SHOW = Utiles.getParameter(req, "DATA_CATEGORY_SHOW"
					+ Utiles.esNulo(sufix));
			DATA_CATEGORY_DESC = Utiles.getParameter(req, "DATA_CATEGORY_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
