// Generated 13-nov-2019 17:38:28 by Hibernate Tools 4.0.1.Final
package hibernateLecBeans;

import java.util.Date;

//import util.Utiles;
import utilities.Utiles;

public class Lc002OficiosBean {

	private long LC002_ID;
	private String LC002_OFICIO_XML_ID;
	private Date LC002_CREATION_DATE;
	private Date LC002_DOCUMENT_DATE;
	private long LC002_CSP_ID;
	private long LC002_LC001_ID;
	private long LC002_COURT_ID;
	private String LC002_PROC_NUMBER;
	private long LC002_PROC_TYPE_PK_ID;
	private long LC002_EDITING_USER;
	private long LC002_IS_DELETED;
	private Date LC002_PARTITION_DATE;
	private long LC002_AD_H_NODE_ID;
	private long LC002_LEA_ID;
	private long LC002_LC033_ID;
	private long LC002_LC034_ID;

	public Lc002OficiosBean() {
	}

	public Lc002OficiosBean(long LC002_ID, long LC002_CSP_ID, long LC002_LC001_ID, long LC002_COURT_ID,
			long LC002_PROC_TYPE_PK_ID, Date LC002_PARTITION_DATE, long LC002_LC033_ID, long LC002_LC034_ID) {
		this.LC002_ID = LC002_ID;
		this.LC002_CSP_ID = LC002_CSP_ID;
		this.LC002_LC001_ID = LC002_LC001_ID;
		this.LC002_COURT_ID = LC002_COURT_ID;
		this.LC002_PROC_TYPE_PK_ID = LC002_PROC_TYPE_PK_ID;
		this.LC002_PARTITION_DATE = LC002_PARTITION_DATE;
		this.LC002_LC033_ID = LC002_LC033_ID;
		this.LC002_LC034_ID = LC002_LC034_ID;
	}

	public Lc002OficiosBean(long LC002_ID, String LC002_OFICIO_XML_ID, Date LC002_CREATION_DATE,
			Date LC002_DOCUMENT_DATE, long LC002_CSP_ID, long LC002_LC001_ID, long LC002_COURT_ID,
			String LC002_PROC_NUMBER, long LC002_PROC_TYPE_PK_ID, long LC002_EDITING_USER, long LC002_IS_DELETED,
			Date LC002_PARTITION_DATE, long LC002_AD_H_NODE_ID, long LC002_LEA_ID, long LC002_LC033_ID,
			long LC002_LC034_ID) {
		this.LC002_ID = LC002_ID;
		this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
		this.LC002_CREATION_DATE = LC002_CREATION_DATE;
		this.LC002_DOCUMENT_DATE = LC002_DOCUMENT_DATE;
		this.LC002_CSP_ID = LC002_CSP_ID;
		this.LC002_LC001_ID = LC002_LC001_ID;
		this.LC002_COURT_ID = LC002_COURT_ID;
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
		this.LC002_PROC_TYPE_PK_ID = LC002_PROC_TYPE_PK_ID;
		this.LC002_EDITING_USER = LC002_EDITING_USER;
		this.LC002_IS_DELETED = LC002_IS_DELETED;
		this.LC002_PARTITION_DATE = LC002_PARTITION_DATE;
		this.LC002_AD_H_NODE_ID = LC002_AD_H_NODE_ID;
		this.LC002_LEA_ID = LC002_LEA_ID;
		this.LC002_LC033_ID = LC002_LC033_ID;
		this.LC002_LC034_ID = LC002_LC034_ID;
	}

	public long getLC002_ID() {
		return LC002_ID;

	}

	public void setLC002_ID(long LC002_ID) {
		this.LC002_ID = LC002_ID;
	}

	public String getLC002_OFICIO_XML_ID() {
		return Utiles.esNulo(LC002_OFICIO_XML_ID);

	}

	public void setLC002_OFICIO_XML_ID(String LC002_OFICIO_XML_ID) {
		this.LC002_OFICIO_XML_ID = LC002_OFICIO_XML_ID;
	}

	public Date getLC002_CREATION_DATE() {
		return LC002_CREATION_DATE;

	}

	public void setLC002_CREATION_DATE(Date LC002_CREATION_DATE) {
		this.LC002_CREATION_DATE = LC002_CREATION_DATE;
	}

	public Date getLC002_DOCUMENT_DATE() {
		return LC002_DOCUMENT_DATE;

	}

	public void setLC002_DOCUMENT_DATE(Date LC002_DOCUMENT_DATE) {
		this.LC002_DOCUMENT_DATE = LC002_DOCUMENT_DATE;
	}

	public long getLC002_CSP_ID() {
		return LC002_CSP_ID;

	}

	public void setLC002_CSP_ID(long LC002_CSP_ID) {
		this.LC002_CSP_ID = LC002_CSP_ID;
	}

	public long getLC002_LC001_ID() {
		return LC002_LC001_ID;

	}

	public void setLC002_LC001_ID(long LC002_LC001_ID) {
		this.LC002_LC001_ID = LC002_LC001_ID;
	}

	public long getLC002_COURT_ID() {
		return LC002_COURT_ID;

	}

	public void setLC002_COURT_ID(long LC002_COURT_ID) {
		this.LC002_COURT_ID = LC002_COURT_ID;
	}

	public String getLC002_PROC_NUMBER() {
		return Utiles.esNulo(LC002_PROC_NUMBER);

	}

	public void setLC002_PROC_NUMBER(String LC002_PROC_NUMBER) {
		this.LC002_PROC_NUMBER = LC002_PROC_NUMBER;
	}

	public long getLC002_PROC_TYPE_PK_ID() {
		return LC002_PROC_TYPE_PK_ID;

	}

	public void setLC002_PROC_TYPE_PK_ID(long LC002_PROC_TYPE_PK_ID) {
		this.LC002_PROC_TYPE_PK_ID = LC002_PROC_TYPE_PK_ID;
	}

	public long getLC002_EDITING_USER() {
		return LC002_EDITING_USER;

	}

	public void setLC002_EDITING_USER(long LC002_EDITING_USER) {
		this.LC002_EDITING_USER = LC002_EDITING_USER;
	}

	public long getLC002_IS_DELETED() {
		return LC002_IS_DELETED;

	}

	public void setLC002_IS_DELETED(long LC002_IS_DELETED) {
		this.LC002_IS_DELETED = LC002_IS_DELETED;
	}

	public Date getLC002_PARTITION_DATE() {
		return LC002_PARTITION_DATE;

	}

	public void setLC002_PARTITION_DATE(Date LC002_PARTITION_DATE) {
		this.LC002_PARTITION_DATE = LC002_PARTITION_DATE;
	}

	public long getLC002_AD_H_NODE_ID() {
		return LC002_AD_H_NODE_ID;

	}

	public void setLC002_AD_H_NODE_ID(long LC002_AD_H_NODE_ID) {
		this.LC002_AD_H_NODE_ID = LC002_AD_H_NODE_ID;
	}

	public long getLC002_LEA_ID() {
		return LC002_LEA_ID;

	}

	public void setLC002_LEA_ID(long LC002_LEA_ID) {
		this.LC002_LEA_ID = LC002_LEA_ID;
	}

	public long getLC002_LC033_ID() {
		return LC002_LC033_ID;

	}

	public void setLC002_LC033_ID(long LC002_LC033_ID) {
		this.LC002_LC033_ID = LC002_LC033_ID;
	}

	public long getLC002_LC034_ID() {
		return LC002_LC034_ID;

	}

	public void setLC002_LC034_ID(long LC002_LC034_ID) {
		this.LC002_LC034_ID = LC002_LC034_ID;
	}

	public boolean compare(Lc002OficiosBean Object) throws Exception {
		if (this.getLC002_ID() != Object.getLC002_ID()) {
			return false;
		}
		if (!this.getLC002_OFICIO_XML_ID().equals(Object.getLC002_OFICIO_XML_ID())) {
			return false;
		}
		if (this.getLC002_CSP_ID() != Object.getLC002_CSP_ID()) {
			return false;
		}
		if (this.getLC002_LC001_ID() != Object.getLC002_LC001_ID()) {
			return false;
		}
		if (this.getLC002_COURT_ID() != Object.getLC002_COURT_ID()) {
			return false;
		}
		if (!this.getLC002_PROC_NUMBER().equals(Object.getLC002_PROC_NUMBER())) {
			return false;
		}
		if (this.getLC002_PROC_TYPE_PK_ID() != Object.getLC002_PROC_TYPE_PK_ID()) {
			return false;
		}
		if (this.getLC002_EDITING_USER() != Object.getLC002_EDITING_USER()) {
			return false;
		}
		if (this.getLC002_IS_DELETED() != Object.getLC002_IS_DELETED()) {
			return false;
		}
		if (this.getLC002_AD_H_NODE_ID() != Object.getLC002_AD_H_NODE_ID()) {
			return false;
		}
		if (this.getLC002_LEA_ID() != Object.getLC002_LEA_ID()) {
			return false;
		}
		if (this.getLC002_LC033_ID() != Object.getLC002_LC033_ID()) {
			return false;
		}
		if (this.getLC002_LC034_ID() != Object.getLC002_LC034_ID()) {
			return false;
		}
		return true;
	}

}
