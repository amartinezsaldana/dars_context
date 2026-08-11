package managers.RequestConstraints;

import request.beans.InputFieldPaymentsBean;
import utilities.manager.AbstractMgr;
import exceptions.RdhiManagerException;
import generatedClasses.DirectDebitBank;
import generatedClasses.NationalTelephonyBillingRecords;
import generatedClasses.PaymentMethod;
import generatedClasses.RequestConstraints;
import generatedClasses.RetainedDataRecord;
import generatedClasses.TelephonyBillingDetails;
import generatedClasses.TelephonyBillingDetails.BillingRecords;
import generatedClasses.TelephonyRecord;
import hibernateDaos.InputFieldPaymentsDAO;

public class RequestConstraints1A08Mgr extends AbstractMgr{
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion de la BBDD
	 * @param startDate
	 * @param endDate
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1A08(String startDate, String endDate, int inputFieldId) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();

		try 
		{
			//Recogemos la informacion del Input Field TARJETA DE CREDITO de la base de Datos y la transformamos en un inputFieldBean
			InputFieldPaymentsDAO inputFieldsPaymentDAO = new InputFieldPaymentsDAO();
			inputFieldsPaymentDAO.setINPUT_FIELD_PAYMENT_ID(inputFieldId);
			inputFieldsPaymentDAO.select(null, 0);
			
			InputFieldPaymentsBean inputFieldPaymentsBean = new InputFieldPaymentsBean();
			inputFieldPaymentsBean.setPaymentAmount(inputFieldsPaymentDAO.getINPUT_FIELD_PAYMENT_AMOUNT());
			inputFieldPaymentsBean.setPaymentDate(inputFieldsPaymentDAO.getINPUT_FIELD_PAYMENT_DATE());
			inputFieldPaymentsBean.setPaymentMethodNumber(inputFieldsPaymentDAO.getINPUT_FIELD_PAYMENT_METHOD_NUM());
			
			requestConstraints = generateRequestConstraints1A08(startDate, endDate, inputFieldPaymentsBean);
		
		}
		catch (Exception e)
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return requestConstraints;

	}
	
	/**
	 * Metodo que genera el bloque requestParameters del XML a partir de una peticion del webService
	 * @param startDate
	 * @param endDate
	 * @param inputFieldPaymentsBean
	 * @return
	 * @throws RdhiManagerException
	 */
	public RequestConstraints generateRequestConstraints1A08(String startDate, String endDate, InputFieldPaymentsBean inputFieldPaymentsBean) 
			throws RdhiManagerException {
		
		RequestConstraints requestConstraints = new RequestConstraints();
		RetainedDataRecord retainedDataRecord = new RetainedDataRecord();
		TelephonyRecord telephonyRecord = new TelephonyRecord();
		TelephonyBillingDetails telephonyBillingDetails = new TelephonyBillingDetails();
		BillingRecords billingRecords = new BillingRecords();
		generatedClasses.BillingRecords billingRecord = new generatedClasses.BillingRecords();
		NationalTelephonyBillingRecords nationalTelephonyBillingRecords = new NationalTelephonyBillingRecords();

		PaymentMethod paymentMethod = new PaymentMethod();
		DirectDebitBank directDebitBank = new DirectDebitBank();
		
		
		try 
		{
			//Numero de cuenta
			directDebitBank.setAccountNumber(inputFieldPaymentsBean.getPaymentMethodNumber());
			//Importe
			inputFieldPaymentsBean.setPaymentAmount(inputFieldPaymentsBean.getPaymentAmount().replace(',', '.'));
			billingRecord.setAmount(Double.parseDouble(inputFieldPaymentsBean.getPaymentAmount()));
			//Fecha de pago
		
			inputFieldPaymentsBean.setPaymentDate(inputFieldPaymentsBean.getPaymentDate());
			
			billingRecord.setTime(inputFieldPaymentsBean.getPaymentDate());
			
			paymentMethod.setDirectDebitBank(directDebitBank);
			nationalTelephonyBillingRecords.setPaymentMethod(paymentMethod);
			billingRecord.setNationalTelephonyBillingRecords(nationalTelephonyBillingRecords);
			billingRecords.getBillingRecords().add(billingRecord);
			telephonyBillingDetails.setBillingRecords(billingRecords);
			telephonyRecord.setTelephonyBillingDetails(telephonyBillingDetails);
			retainedDataRecord.setTelephonyRecord(telephonyRecord);
			requestConstraints.setEquals(retainedDataRecord);
		}
		catch (Exception e)
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		
		return requestConstraints;
	}
}