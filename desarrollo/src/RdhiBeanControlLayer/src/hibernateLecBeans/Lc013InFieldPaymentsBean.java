// Generated 12-jun-2019 15:59:41 by Hibernate Tools 3.5.0.Final
package hibernateLecBeans;

import java.sql.Timestamp;

//import util.Utiles;
import utilities.Utiles;

public class Lc013InFieldPaymentsBean {

	private long LC013_LC019_ID;
	private String LC013_PAYMENT_METHOD_NUM;
	private String LC013_PAYMENT_AMOUNT;
	private Timestamp LC013_PAYMENT_DATE;

	public Lc013InFieldPaymentsBean() {
	}

	public Lc013InFieldPaymentsBean(long LC013_LC019_ID) {
		this.LC013_LC019_ID = LC013_LC019_ID;
	}

	public Lc013InFieldPaymentsBean(long LC013_LC019_ID, String LC013_PAYMENT_METHOD_NUM, String LC013_PAYMENT_AMOUNT,
			Timestamp LC013_PAYMENT_DATE) {
		this.LC013_LC019_ID = LC013_LC019_ID;
		this.LC013_PAYMENT_METHOD_NUM = LC013_PAYMENT_METHOD_NUM;
		this.LC013_PAYMENT_AMOUNT = LC013_PAYMENT_AMOUNT;
		this.LC013_PAYMENT_DATE = LC013_PAYMENT_DATE;
	}

	public long getLC013_LC019_ID() {
		return LC013_LC019_ID;

	}

	public void setLC013_LC019_ID(long LC013_LC019_ID) {
		this.LC013_LC019_ID = LC013_LC019_ID;
	}

	public String getLC013_PAYMENT_METHOD_NUM() {
		return Utiles.esNulo(LC013_PAYMENT_METHOD_NUM);

	}

	public void setLC013_PAYMENT_METHOD_NUM(String LC013_PAYMENT_METHOD_NUM) {
		this.LC013_PAYMENT_METHOD_NUM = LC013_PAYMENT_METHOD_NUM;
	}

	public String getLC013_PAYMENT_AMOUNT() {
		return Utiles.esNulo(LC013_PAYMENT_AMOUNT);

	}

	public void setLC013_PAYMENT_AMOUNT(String LC013_PAYMENT_AMOUNT) {
		this.LC013_PAYMENT_AMOUNT = LC013_PAYMENT_AMOUNT;
	}

	public Timestamp getLC013_PAYMENT_DATE() {
		return LC013_PAYMENT_DATE;

	}

	public void setLC013_PAYMENT_DATE(Timestamp LC013_PAYMENT_DATE) {
		this.LC013_PAYMENT_DATE = LC013_PAYMENT_DATE;
	}

	public boolean compare(Lc013InFieldPaymentsBean Object) throws Exception {
		if (this.getLC013_LC019_ID() != Object.getLC013_LC019_ID()) {
			return false;
		}
		if (!this.getLC013_PAYMENT_METHOD_NUM().equals(Object.getLC013_PAYMENT_METHOD_NUM())) {
			return false;
		}
		if (!this.getLC013_PAYMENT_AMOUNT().equals(Object.getLC013_PAYMENT_AMOUNT())) {
			return false;
		}
		return true;
	}

}
