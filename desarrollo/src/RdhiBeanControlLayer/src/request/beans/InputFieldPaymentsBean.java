/**
 * 
 */
package request.beans;

import java.io.Serializable;


public class InputFieldPaymentsBean implements Serializable{
	
	public InputFieldPaymentsBean(String paymentMethodNumber, String paymentDate, String paymentAmount) {
		super();
		this.paymentMethodNumber = paymentMethodNumber;
		this.paymentDate = paymentDate;
		this.paymentAmount = paymentAmount;
	}

	public InputFieldPaymentsBean() {
		super();
	}

	/* Número de cuenta bancaria / tarjeta de crédito */
	private String paymentMethodNumber;
	
	/* Fecha del pago. Formato dd/mm/yyyy hh:mm:ss */
	private String paymentDate;
	
	/* Importe del pago */
	private String paymentAmount;

	/**
	 * @return the paymentMethodNumber
	 */
	public String getPaymentMethodNumber() {
		return paymentMethodNumber;
	}

	/**
	 * @param paymentMethodNumber the paymentMethodNumber to set
	 */
	public void setPaymentMethodNumber(String paymentMethodNumber) {
		this.paymentMethodNumber = paymentMethodNumber;
	}

	/**
	 * @return the paymentDate
	 */
	public String getPaymentDate() {
		return paymentDate;
	}

	/**
	 * @param paymentDate the paymentDate to set
	 */
	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}

	/**
	 * @return the paymentAmount
	 */
	public String getPaymentAmount() {
		return paymentAmount;
	}

	/**
	 * @param paymentAmount the paymentAmount to set
	 */
	public void setPaymentAmount(String paymentAmount) {
		this.paymentAmount = paymentAmount;
	} 

	
}
