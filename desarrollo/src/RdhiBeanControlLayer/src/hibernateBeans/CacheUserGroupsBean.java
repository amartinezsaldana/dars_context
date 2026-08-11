// Generated 11-abr-2018 11:06:44 by Hibernate Tools 3.4.0.CR1
package hibernateBeans;

import java.sql.Blob;

import javax.servlet.http.HttpServletRequest;
import utilities.Utiles;
import exceptions.RdhiBeanException;
import exceptions.ParamRequestException;

public class CacheUserGroupsBean {

	private int CACHE_USER_GROUPS_ID;
	private String CACHE_USER_NAME;
	private Blob CACHE_USER_GROUPS;

	public CacheUserGroupsBean() {
	}

	public CacheUserGroupsBean(int CACHE_USER_GROUPS_ID,
			String CACHE_USER_NAME, Blob CACHE_USER_GROUPS) {
		this.CACHE_USER_GROUPS_ID = CACHE_USER_GROUPS_ID;
		this.CACHE_USER_NAME = CACHE_USER_NAME;
		this.CACHE_USER_GROUPS = CACHE_USER_GROUPS;
	}

	public int getCACHE_USER_GROUPS_ID() {
		return CACHE_USER_GROUPS_ID;

	}

	public void setCACHE_USER_GROUPS_ID(int CACHE_USER_GROUPS_ID) {
		this.CACHE_USER_GROUPS_ID = CACHE_USER_GROUPS_ID;
	}

	public String getCACHE_USER_NAME() {
		return Utiles.esNulo(CACHE_USER_NAME);

	}

	public void setCACHE_USER_NAME(String CACHE_USER_NAME) {
		this.CACHE_USER_NAME = CACHE_USER_NAME;
	}

	public Blob getCACHE_USER_GROUPS() {
		return CACHE_USER_GROUPS;

	}

	public void setCACHE_USER_GROUPS(Blob CACHE_USER_GROUPS) {
		this.CACHE_USER_GROUPS = CACHE_USER_GROUPS;
	}

	public boolean compare(CacheUserGroupsBean Object) throws Exception {
		if (this.getCACHE_USER_GROUPS_ID() != Object.getCACHE_USER_GROUPS_ID()) {
			return false;
		}
		if (!this.getCACHE_USER_NAME().equals(Object.getCACHE_USER_NAME())) {
			return false;
		}
		return true;
	}

	public void cargarParametros(HttpServletRequest req, String sufix)
			throws RdhiBeanException {
		try {
			CACHE_USER_GROUPS_ID = Utiles.getParameterInt(req,
					"CACHE_USER_GROUPS_ID" + Utiles.esNulo(sufix), 0);
			CACHE_USER_NAME = Utiles.getParameter(req, "CACHE_USER_NAME"
					+ Utiles.esNulo(sufix));
			CACHE_USER_GROUPS = Utiles.getParameterBlob(req,
					"CACHE_USER_GROUPS" + Utiles.esNulo(sufix));
		} catch (ParamRequestException e) {
			throw new RdhiBeanException(e.getMessage());
		}
	}

}
