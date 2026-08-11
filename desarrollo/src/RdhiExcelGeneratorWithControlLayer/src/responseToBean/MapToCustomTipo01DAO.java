package responseToBean;

import java.util.ArrayList;
import java.util.List;

import generatedClasses.IndividualInfo;
import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import hibernateRspWithControlDaos.Tipo01TitularTelefoniaDAO;
/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo01TitularTelefoniaDAO.
 * @author DARS
 *
 */
public class MapToCustomTipo01DAO{

	public List<Tipo01TitularTelefoniaDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		List<Tipo01TitularTelefoniaDAO> listOfCustomTipoDAO = new ArrayList<Tipo01TitularTelefoniaDAO>();
		IndividualInfo individualInfo = null;
		if(responseRecordList != null) {
		    for (ResponseRecord responseRecord : responseRecordList) {		
		    	//Por si no nos vienen telefonos en un XML.
	    		Tipo01TitularTelefoniaDAO customTipo01TitularTelefoniaBean = new Tipo01TitularTelefoniaDAO();
	    		if(responseRecord.getAdditionalInformation() != null) {
		    		customTipo01TitularTelefoniaBean.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
		    		customTipo01TitularTelefoniaBean.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
	    		
	    		customTipo01TitularTelefoniaBean.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ) );
		    	try {
			    	if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices() == null || responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size() == 0) {
			    		try {
			    			individualInfo = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getGenericSubscriberInfo().getIndividualInfo();
			    			customTipo01TitularTelefoniaBean.setDOCUMENTO(individualInfo.getAuthenticationInfo() == null || individualInfo.getAuthenticationInfo().getAuthenticationNumber() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationNumber());
							customTipo01TitularTelefoniaBean.setTIPO_DOCUMENTO(individualInfo.getAuthenticationInfo() == null || individualInfo.getAuthenticationInfo().getAuthenticationType() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationType());
							customTipo01TitularTelefoniaBean.setAPELLIDO_CLIENTE(individualInfo.getName() == null || individualInfo.getName().getSurname() == null ? "" : individualInfo.getName().getSurname());
							customTipo01TitularTelefoniaBean.setNOMBRE_CLIENTE(individualInfo.getName() == null || individualInfo.getName().getFirstname() == null ? "" : individualInfo.getName().getFirstname());
			    			customTipo01TitularTelefoniaBean.setDOMICILIO(individualInfo.getContactAddress() == null || individualInfo.getContactAddress().getAddress() == null || individualInfo.getContactAddress().getAddress().getStreetName() == null ? "" : individualInfo.getContactAddress().getAddress().getStreetName());
			    		}catch(Exception e) {
			    				//No contamos con un IndividualInfo
		    			}
						listOfCustomTipoDAO.add(customTipo01TitularTelefoniaBean);
						continue;
			    	}
		    	}catch(Exception e) {
	    			//Ausencia de IndividualInfo o del bloque entero, capturamos una desastre global de la estructura.
		    		individualInfo = null;
					listOfCustomTipoDAO.add(customTipo01TitularTelefoniaBean);
					continue;
	    		}
		    	for (int i = 0 ; i < responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size() ; i++){
		    		SubscribedTelephonyServices subscribedTelephonyServices = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().get(i);
		    		
		    		//Tenemos que crear un nuevo objeto para cada nuevo teléfono, si no lo hacemos se superpondrán los datos de los datos repetidos al último valor.
		    		customTipo01TitularTelefoniaBean = new Tipo01TitularTelefoniaDAO();
			    	
		    		customTipo01TitularTelefoniaBean.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : Integer.valueOf( (String.valueOf(responseRecord.getRecordNumber()) ) ) );
			    	if(responseRecord.getAdditionalInformation() != null) {
			    		customTipo01TitularTelefoniaBean.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
			    		customTipo01TitularTelefoniaBean.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
		    		}
					customTipo01TitularTelefoniaBean.setLINEA(subscribedTelephonyServices.getServiceID() == null ? "" : subscribedTelephonyServices.getServiceID());
		    		try {
				    	individualInfo = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getGenericSubscriberInfo().getIndividualInfo();
				    	customTipo01TitularTelefoniaBean.setAPELLIDO_CLIENTE(individualInfo.getName() == null || individualInfo.getName().getSurname() == null ? "" : individualInfo.getName().getSurname());
						customTipo01TitularTelefoniaBean.setNOMBRE_CLIENTE(individualInfo.getName() == null || individualInfo.getName().getFirstname() == null ? "" : individualInfo.getName().getFirstname());
						customTipo01TitularTelefoniaBean.setDOMICILIO(individualInfo.getContactAddress() == null || individualInfo.getContactAddress().getAddress() == null || individualInfo.getContactAddress().getAddress().getStreetName() == null ? "" : individualInfo.getContactAddress().getAddress().getStreetName());
						customTipo01TitularTelefoniaBean.setDOCUMENTO(individualInfo.getAuthenticationInfo() == null || individualInfo.getAuthenticationInfo().getAuthenticationNumber() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationNumber());
						customTipo01TitularTelefoniaBean.setTIPO_DOCUMENTO(individualInfo.getAuthenticationInfo() == null || individualInfo.getAuthenticationInfo().getAuthenticationType() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationType());
		    		}catch(Exception e) {
		    			//El fichero no incluye un IndividualInfo.
		    		}
	    			try {
						customTipo01TitularTelefoniaBean.setFECHA_ALTA(subscribedTelephonyServices.getTimeSpan().getStartTime() == null ? "" : subscribedTelephonyServices.getTimeSpan().getStartTime());
						customTipo01TitularTelefoniaBean.setFECHA_BAJA(subscribedTelephonyServices.getTimeSpan().getEndTime() == null ? "" : subscribedTelephonyServices.getTimeSpan().getEndTime());
					}catch(Exception e) {
						//Por si no trae fechas el fichero.
					}
					try {
						customTipo01TitularTelefoniaBean.setTIPO_CONTRATO(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyBillingDetails().getBillingRecords().getBillingRecords().get(i).getMethod());
					}catch(Exception e) {
						//Por si no trae Billing.
		    		}finally {
						listOfCustomTipoDAO.add(customTipo01TitularTelefoniaBean);
		    		}
				}
		    }
		}
		return listOfCustomTipoDAO;
	}
}