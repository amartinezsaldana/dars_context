package managers;

import java.text.SimpleDateFormat;
import java.util.Date;

import hibernateBeans.InputFieldPaymentsBean;
import hibernateDaos.InputFieldPaymentsDAO;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import utilities.Utiles;
import utilities.manager.AbstractMgr;
import exceptions.RdhiDAOException;
import exceptions.RdhiManagerException;

public class InputFieldPaymentInfMgr extends AbstractMgr {
	

	/**
	 * A partir de una peticion y del inputFieldTypeId obtenemos el InputFieldBean de tipo Address
	 * @param req
	 * @param inputFieldTypeId
	 * @return InputFieldAddrInfBean
	 * @throws RdhiManagerException
	 */
		public InputFieldPaymentsBean obtainInputFieldPaymentsBean(HttpServletRequest req, int inputFieldTypeId) throws RdhiManagerException
	{
		
		InputFieldPaymentsBean inputFieldPaymentsBean = new InputFieldPaymentsBean();
		try {
			
		inputFieldPaymentsBean.setINPUT_FIELD_PAYMENT_AMOUNT(Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_Importe"));
		inputFieldPaymentsBean.setINPUT_FIELD_PAYMENT_DATE(Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId+"_Fecha"));
		inputFieldPaymentsBean.setINPUT_FIELD_PAYMENT_METHOD_NUM(Utiles.getParameter(req, "inputFieldType_"+inputFieldTypeId));
		
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	
		return inputFieldPaymentsBean;
	}
	
	/**
	 * A partir de los datos del Grid formamos el bean de tipo Payment con codigo 21(tarjeta credito)
	 * @param rowDataFromGrid
	 * @return InputFieldAddrInfBean
	 * @throws inputFieldPaymentsBean
	 */
	public InputFieldPaymentsBean obtainInputFieldCardPaymentsBean(JSONObject rowDataFromGrid) throws RdhiManagerException
	{
		
		InputFieldPaymentsBean inputFieldPaymentsBean = new InputFieldPaymentsBean();
		SimpleDateFormat sdformat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		SimpleDateFormat sdfFecha = new SimpleDateFormat("dd/MM/yyyy");
    	SimpleDateFormat sdfHora = new SimpleDateFormat("HH:mm:ss");
		try {
			
		String hora =  rowDataFromGrid.getString("paymentHour") ;
		
		//Formamos las cadenas de la fecha y la hora y le aplicamos el formato con el que insertaremos en BBDD
		Date dHora = sdformat.parse(hora);
    	Date fecha = sdformat.parse(rowDataFromGrid.getString("paymentDate")); 	
    	String fechaStr = sdfFecha.format(fecha);
    	String horaStr = sdfHora.format(dHora);
    	String fechaFinal = Utiles.formatStringtoGeneralizedTimeRDHI(fechaStr, horaStr);
		
    	inputFieldPaymentsBean.setINPUT_FIELD_PAYMENT_DATE(fechaFinal);
		inputFieldPaymentsBean.setINPUT_FIELD_PAYMENT_AMOUNT(rowDataFromGrid.getString("cardAmount"));
		inputFieldPaymentsBean.setINPUT_FIELD_PAYMENT_METHOD_NUM(rowDataFromGrid.getString("creditNumber"));
		
    	
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	
		return inputFieldPaymentsBean;
	}		
	
	/**
	 * A partir de los datos del Grid formamos el bean de tipo Payment con codigo 22(cuenta bancaria)
	 * @param rowDataFromGrid
	 * @return InputFieldAddrInfBean
	 * @throws inputFieldPaymentsBean
	 */
	public InputFieldPaymentsBean obtainInputFieldAccountPaymentsBean(JSONObject rowDataFromGrid) throws RdhiManagerException
	{
		
		InputFieldPaymentsBean inputFieldPaymentsBean = new InputFieldPaymentsBean();
		SimpleDateFormat sdformat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		SimpleDateFormat sdfFecha = new SimpleDateFormat("dd/MM/yyyy");
    	SimpleDateFormat sdfHora = new SimpleDateFormat("HH:mm:ss");
    	
		try {
			
		String hora =  rowDataFromGrid.getString("accountPayHour") ;
		
		//Formamos las cadenas de la fecha y la hora y le aplicamos el formato con el que insertaremos en BBDD
		Date dHora = sdformat.parse(hora);
    	Date fecha = sdformat.parse(rowDataFromGrid.getString("accountPayDate")); 	
    	String fechaStr = sdfFecha.format(fecha);
    	String horaStr = sdfHora.format(dHora);
    	String fechaFinal = Utiles.formatStringtoGeneralizedTimeRDHI(fechaStr, horaStr);
		
    	inputFieldPaymentsBean.setINPUT_FIELD_PAYMENT_DATE(fechaFinal);
		inputFieldPaymentsBean.setINPUT_FIELD_PAYMENT_AMOUNT(rowDataFromGrid.getString("accountAmount"));
		inputFieldPaymentsBean.setINPUT_FIELD_PAYMENT_METHOD_NUM(rowDataFromGrid.getString("accountNumber"));
		
		} catch (Exception e) {
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}
	
		return inputFieldPaymentsBean;
	}			
	/**
	 * Metodo que inserta un inputField de tipo Payment en la tabla INPUT_FIELD_PAYMENTS
	 * @param inputFieldTypeId
	 * @param inputFieldValue
	 * @param fieldTypeDesc
	 * @return
	 * @throws RdhiManagerException
	 */
	public int insertInputFieldPaymentInf(InputFieldPaymentsBean inputFieldValue) throws RdhiManagerException {
		int inputFieldId = 0;
		
		try 
		{  	
			//Insertamos el InputField en BD
			InputFieldPaymentsDAO infDAO = new InputFieldPaymentsDAO();
			/*Se elimina el seteo del input field value 21, ya que dicho valor ya viene incluido en el bean
			inputFieldValue.setINPUT_FIELD_TYPE_ID(21);*/
			infDAO.beanToODB(inputFieldValue);
			inputFieldId = infDAO.insert(null, 0);	
		} 
		catch (RdhiDAOException e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}
		catch (Exception e) 
		{
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputFieldId;
	}
	/**
	 * Metodo que nos devuelve un objeto InputField a partir de su INPUT_FIELD_ID
	 * @param inputFieldId
	 * @return
	 * @throws RdhiManagerException
	 */
	public InputFieldPaymentsBean obtainInputField(int inputFieldId) throws RdhiManagerException {
		
		InputFieldPaymentsBean inputPaymentsBean = null;
		
		try 
		{
		    InputFieldPaymentsDAO inputFieldAddrInfDAO = new InputFieldPaymentsDAO();
		    inputFieldAddrInfDAO.setINPUT_FIELD_PAYMENT_ID(inputFieldId);
		    
		    String queryInputField = inputFieldAddrInfDAO.getSelect();
		    
		    inputPaymentsBean = (InputFieldPaymentsBean) inputFieldAddrInfDAO.getBeanObject(queryInputField, 0);
		    
		} 
		catch (RdhiDAOException e) 
		{
			Utiles.logError.errorLog(this.getClass(), e.getMessage(), e);
			throw new RdhiManagerException(e.getMessage());
		}

		return inputPaymentsBean;
	}
}
