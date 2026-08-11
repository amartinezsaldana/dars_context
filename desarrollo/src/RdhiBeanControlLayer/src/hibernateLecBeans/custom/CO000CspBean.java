// Generated 20-mar-2018 15:52:44 by Hibernate Tools 3.4.0.CR1
package hibernateLecBeans.custom;

import utilities.Utiles;

public class CO000CspBean  {



	private int CSP_ID;
	private String CSP_DESC;
	private String CSP_SHOW;
	private String CSP_ALIAS;
	private String CSP_HOST_ALIAS;
	private int CSP_HIDDEN;
	private int CSP_HIDDEN_HI1;
	private int CSP_STANDARD;
	private String CSP_ADDRESS;
	private int CSP_STANDARD_HI1;
	private String CSP_HOST_ALIAS_HI1;

	public CO000CspBean() {
	}

	public CO000CspBean(int CSP_ID, String CSP_DESC, int CSP_HIDDEN) {
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public CO000CspBean(int CSP_ID, String CSP_DESC, String CSP_SHOW,
			String CSP_ALIAS, String CSP_HOST_ALIAS, int CSP_HIDDEN,
			int CSP_HIDDEN_HI1, int CSP_STANDARD, String CSP_ADDRESS,
			int CSP_STANDARD_HI1, String CSP_HOST_ALIAS_HI1) {
		this.CSP_ID = CSP_ID;
		this.CSP_DESC = CSP_DESC;
		this.CSP_SHOW = CSP_SHOW;
		this.CSP_ALIAS = CSP_ALIAS;
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
		this.CSP_HIDDEN = CSP_HIDDEN;
		this.CSP_HIDDEN_HI1 = CSP_HIDDEN_HI1;
		this.CSP_STANDARD = CSP_STANDARD;
		this.CSP_ADDRESS = CSP_ADDRESS;
		this.CSP_STANDARD_HI1 = CSP_STANDARD_HI1;
		this.CSP_HOST_ALIAS_HI1 = CSP_HOST_ALIAS_HI1;
	}

	public int getCSP_ID() {
		return CSP_ID;
	}

	public void setCSP_ID(int CSP_ID) {
		this.CSP_ID = CSP_ID;
	}

	public String getCSP_DESC() {
		return Utiles.esNulo(CSP_DESC);
	}

	public void setCSP_DESC(String CSP_DESC) {
		this.CSP_DESC = CSP_DESC;
	}

	public String getCSP_SHOW() {
		return Utiles.esNulo(CSP_SHOW);
	}

	public void setCSP_SHOW(String CSP_SHOW) {
		this.CSP_SHOW = CSP_SHOW;
	}

	public String getCSP_ALIAS() {
		return Utiles.esNulo(CSP_ALIAS);
	}

	public void setCSP_ALIAS(String CSP_ALIAS) {
		this.CSP_ALIAS = CSP_ALIAS;
	}

	public String getCSP_HOST_ALIAS() {
		return Utiles.esNulo(CSP_HOST_ALIAS);
	}

	public void setCSP_HOST_ALIAS(String CSP_HOST_ALIAS) {
		this.CSP_HOST_ALIAS = CSP_HOST_ALIAS;
	}

	public int getCSP_HIDDEN() {
		return CSP_HIDDEN;
	}

	public void setCSP_HIDDEN(int CSP_HIDDEN) {
		this.CSP_HIDDEN = CSP_HIDDEN;
	}

	public int getCSP_HIDDEN_HI1() {
		return CSP_HIDDEN_HI1;
	}

	public void setCSP_HIDDEN_HI1(int CSP_HIDDEN_HI1) {
		this.CSP_HIDDEN_HI1 = CSP_HIDDEN_HI1;
	}

	public int getCSP_STANDARD() {
		return CSP_STANDARD;
	}

	public void setCSP_STANDARD(int CSP_STANDARD) {
		this.CSP_STANDARD = CSP_STANDARD;
	}

	public String getCSP_ADDRESS() {
		return Utiles.esNulo(CSP_ADDRESS);
	}

	public void setCSP_ADDRESS(String CSP_ADDRESS) {
		this.CSP_ADDRESS = CSP_ADDRESS;
	}

	public int getCSP_STANDARD_HI1() {
		return CSP_STANDARD_HI1;
	}

	public void setCSP_STANDARD_HI1(int CSP_STANDARD_HI1) {
		this.CSP_STANDARD_HI1 = CSP_STANDARD_HI1;
	}

	public String getCSP_HOST_ALIAS_HI1() {
		return Utiles.esNulo(CSP_HOST_ALIAS_HI1);
	}

	public void setCSP_HOST_ALIAS_HI1(String CSP_HOST_ALIAS_HI1) {
		this.CSP_HOST_ALIAS_HI1 = CSP_HOST_ALIAS_HI1;
	}

}
