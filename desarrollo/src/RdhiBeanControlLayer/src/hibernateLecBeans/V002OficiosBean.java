// Generated 18-nov-2019 17:12:53 by Hibernate Tools 4.0.1.Final
package hibernateLecBeans;

import java.util.Date;

//import util.Utiles;
import utilities.Utiles;

public class V002OficiosBean {

	private long LC002_ID;
	private long LC002_AD_H_NODE_ID;
	private String COD_H_NODE_STR;
	private long LC034_ID;
	private String LC034_REQUEST_TYPE_NAME;
	private long LC033_ID;
	private String LC033_STATE_NAME;
	private String LC002_PROC_NUMBER;
	private Date LC002_DOCUMENT_DATE;
	private String CSP_SHOW;
	private String LC002_OFICIO_XML_ID;
	private String COURT_SHOW;
	private Date LC002_CREATION_DATE;
	private String PROCEDURE_TYPE_SHOW;
	private long LC002_IS_DELETED;

	public V002OficiosBean() {
	}

	public V002OficiosBean(long LC002_ID, String COD_H_NODE_STR, long LC034_ID, long LC033_ID) {
		this.LC002_ID = LC002_ID;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
		this.LC034_ID = LC034_ID;
		this.LC033_ID = LC033_ID;
	}

	public V002OficiosBean(long LC002_ID, long LC002_AD_H_NODE_ID, String COD_H_NODE_STR, long LC034_ID,
			String LC034_REQUEST_TYPE_NAME, long LC033_ID, String LC033_STATE_NAME, String LC002_PROC_NUMBER,
			Date LC002_DOCUMENT_DATE, String CSP_SHOW, String LC002_OFICIO_XML_ID, String COURT_SHOW,
			Date LC002_CREATION_DATE, String PROCEDURE_TYPE_SHOW, long LC002_IS_DELETED) {
		this.LC002_ID = LC002_ID;
		this.LC002_AD_H_NODE_ID = LC002_AD_H_NODE_ID;
		this.COD_H_NODE_STR = COD_H_NODE_STR;
		this.LC034_ID = LC034_ID;
		this.LC034_REQUEST_TYPE_NAME = LC034_REQUEST_TYPE_NAME;
		this.LC033_ID = LC033_ID;
		this.LC033_STATE_NAME = LC033_STATE_NAME;
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
		this.LC002_DOCUMENT_DATE = LC002_DOCUMENT_DATE;
		this.CSP_SHOW = CSP_SHOW;
		this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
		this.COURT_SHOW = COURT_SHOW;
		this.LC002_CREATION_DATE = LC002_CREATION_DATE;
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
		this.LC002_IS_DELETED = LC002_IS_DELETED;
	}

	public long getLC002_ID() {
		return LC002_ID;

	}

	public void setLC002_ID(long LC002_ID) {
		this.LC002_ID = LC002_ID;
	}

	public long getLC002_AD_H_NODE_ID() {
		return LC002_AD_H_NODE_ID;

	}

	public void setLC002_AD_H_NODE_ID(long LC002_AD_H_NODE_ID) {
		this.LC002_AD_H_NODE_ID = LC002_AD_H_NODE_ID;
	}

	public String getCOD_H_NODE_STR() {
		return Utiles.esNulo(COD_H_NODE_STR);

	}

	public void setCOD_H_NODE_STR(String COD_H_NODE_STR) {
		this.COD_H_NODE_STR = COD_H_NODE_STR;
	}

	public long getLC034_ID() {
		return LC034_ID;

	}

	public void setLC034_ID(long LC034_ID) {
		this.LC034_ID = LC034_ID;
	}

	public String getLC034_REQUEST_TYPE_NAME() {
		return Utiles.esNulo(LC034_REQUEST_TYPE_NAME);

	}

	public void setLC034_REQUEST_TYPE_NAME(String LC034_REQUEST_TYPE_NAME) {
		this.LC034_REQUEST_TYPE_NAME = LC034_REQUEST_TYPE_NAME;
	}

	public long getLC033_ID() {
		return LC033_ID;

	}

	public void setLC033_ID(long LC033_ID) {
		this.LC033_ID = LC033_ID;
	}

	public String getLC033_STATE_NAME() {
		return Utiles.esNulo(LC033_STATE_NAME);

	}

	public void setLC033_STATE_NAME(String LC033_STATE_NAME) {
		this.LC033_STATE_NAME = LC033_STATE_NAME;
	}

	public String getLC002_PROC_NUMBER() {
		return Utiles.esNulo(LC002_PROC_NUMBER);

	}

	public void setLC002_PROC_NUMBER(String LC002_PROC_NUMBER) {
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
	}

	public Date getLC002_DOCUMENT_DATE() {
		return LC002_DOCUMENT_DATE;

	}

	public void setLC002_DOCUMENT_DATE(Date LC002_DOCUMENT_DATE) {
		this.LC002_DOCUMENT_DATE = LC002_DOCUMENT_DATE;
	}

	public String getCSP_SHOW() {
		return Utiles.esNulo(CSP_SHOW);

	}

	public void setCSP_SHOW(String CSP_SHOW) {
		this.CSP_SHOW = CSP_SHOW;
	}

	public String getLC002_OFICIO_XML_ID() {
		return Utiles.esNulo(LC002_OFICIO_XML_ID);

	}

	public void setLC002_OFICIO_XML_ID(String LC002_OFICIO_XML_ID) {
		this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
	}

	public String getCOURT_SHOW() {
		return Utiles.esNulo(COURT_SHOW);

	}

	public void setCOURT_SHOW(String COURT_SHOW) {
		this.COURT_SHOW = COURT_SHOW;
	}

	public Date getLC002_CREATION_DATE() {
		return LC002_CREATION_DATE;

	}

	public void setLC002_CREATION_DATE(Date LC002_CREATION_DATE) {
		this.LC002_CREATION_DATE = LC002_CREATION_DATE;
	}

	public String getPROCEDURE_TYPE_SHOW() {
		return Utiles.esNulo(PROCEDURE_TYPE_SHOW);

	}

	public void setPROCEDURE_TYPE_SHOW(String PROCEDURE_TYPE_SHOW) {
		this.PROCEDURE_TYPE_SHOW = PROCEDURE_TYPE_SHOW;
	}

	public long getLC002_IS_DELETED() {
		return LC002_IS_DELETED;

	}

	public void setLC002_IS_DELETED(long LC002_IS_DELETED) {
		this.LC002_IS_DELETED = LC002_IS_DELETED;
	}

	public boolean compare(V002OficiosBean Object) throws Exception {
		if (this.getLC002_ID() != Object.getLC002_ID()) {
			return false;
		}
		if (this.getLC002_AD_H_NODE_ID() != Object.getLC002_AD_H_NODE_ID()) {
			return false;
		}
		if (!this.getCOD_H_NODE_STR().equals(Object.getCOD_H_NODE_STR())) {
			return false;
		}
		if (this.getLC034_ID() != Object.getLC034_ID()) {
			return false;
		}
		if (!this.getLC034_REQUEST_TYPE_NAME().equals(Object.getLC034_REQUEST_TYPE_NAME())) {
			return false;
		}
		if (this.getLC033_ID() != Object.getLC033_ID()) {
			return false;
		}
		if (!this.getLC033_STATE_NAME().equals(Object.getLC033_STATE_NAME())) {
			return false;
		}
		if (!this.getLC002_PROC_NUMBER().equals(Object.getLC002_PROC_NUMBER())) {
			return false;
		}
		if (!this.getCSP_SHOW().equals(Object.getCSP_SHOW())) {
			return false;
		}
		if (!this.getLC002_OFICIO_XML_ID().equals(Object.getLC002_OFICIO_XML_ID())) {
			return false;
		}
		if (!this.getCOURT_SHOW().equals(Object.getCOURT_SHOW())) {
			return false;
		}
		if (!this.getPROCEDURE_TYPE_SHOW().equals(Object.getPROCEDURE_TYPE_SHOW())) {
			return false;
		}
		if (this.getLC002_IS_DELETED() != Object.getLC002_IS_DELETED()) {
			return false;
		}
		return true;
	}

}
