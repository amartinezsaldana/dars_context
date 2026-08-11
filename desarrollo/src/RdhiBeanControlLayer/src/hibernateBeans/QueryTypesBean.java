// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class QueryTypesBean {

	private int QUERY_TYPE_ID;
	private String QUERY_TYPE_VALUE;
	private String QUERY_TYPE_SHOW;
	private String QUERY_TYPE_DESC;

	public QueryTypesBean() {
	}

	public QueryTypesBean(int QUERY_TYPE_ID, String QUERY_TYPE_VALUE) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
	}

	public QueryTypesBean(int QUERY_TYPE_ID, String QUERY_TYPE_VALUE,
			String QUERY_TYPE_SHOW, String QUERY_TYPE_DESC) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
		this.QUERY_TYPE_SHOW = QUERY_TYPE_SHOW;
		this.QUERY_TYPE_DESC = QUERY_TYPE_DESC;
	}

	public int getQUERY_TYPE_ID() {
		return QUERY_TYPE_ID;

	}

	public void setQUERY_TYPE_ID(int QUERY_TYPE_ID) {
		this.QUERY_TYPE_ID = QUERY_TYPE_ID;
	}

	public String getQUERY_TYPE_VALUE() {
		return Utiles.esNulo(QUERY_TYPE_VALUE);

	}

	public void setQUERY_TYPE_VALUE(String QUERY_TYPE_VALUE) {
		this.QUERY_TYPE_VALUE = QUERY_TYPE_VALUE;
	}

	public String getQUERY_TYPE_SHOW() {
		return Utiles.esNulo(QUERY_TYPE_SHOW);

	}

	public void setQUERY_TYPE_SHOW(String QUERY_TYPE_SHOW) {
		this.QUERY_TYPE_SHOW = QUERY_TYPE_SHOW;
	}

	public String getQUERY_TYPE_DESC() {
		return Utiles.esNulo(QUERY_TYPE_DESC);

	}

	public void setQUERY_TYPE_DESC(String QUERY_TYPE_DESC) {
		this.QUERY_TYPE_DESC = QUERY_TYPE_DESC;
	}

	public boolean compare(QueryTypesBean Object) throws Exception {
		if (this.getQUERY_TYPE_ID() != Object.getQUERY_TYPE_ID()) {
			return false;
		}
		if (!this.getQUERY_TYPE_VALUE().equals(Object.getQUERY_TYPE_VALUE())) {
			return false;
		}
		if (!this.getQUERY_TYPE_SHOW().equals(Object.getQUERY_TYPE_SHOW())) {
			return false;
		}
		if (!this.getQUERY_TYPE_DESC().equals(Object.getQUERY_TYPE_DESC())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			QUERY_TYPE_ID = Utiles.getParameterInt(req, "QUERY_TYPE_ID"
					+ Utiles.esNulo(sufix), 0);
			QUERY_TYPE_VALUE = Utiles.getParameter(req, "QUERY_TYPE_VALUE"
					+ Utiles.esNulo(sufix));
			QUERY_TYPE_SHOW = Utiles.getParameter(req, "QUERY_TYPE_SHOW"
					+ Utiles.esNulo(sufix));
			QUERY_TYPE_DESC = Utiles.getParameter(req, "QUERY_TYPE_DESC"
					+ Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
