package managers.Reception.WithControl.ResponseToBean;

import generatedClasses.IndividualInfo;
import generatedClasses.ResponseRecord;
import generatedClasses.SubscribedTelephonyServices;
import hibernateRspWithControlDaos.Tipo01TitularTelefoniaDAO;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que mapea una lista de ResponseRecord a una lista de Tipo01TitularTelefoniaDAO.
 * @author DARS
 *
 */
public class MapToTipo01DAOWithControl{

	public List<Tipo01TitularTelefoniaDAO> mapDAOFromResponse(List<ResponseRecord> responseRecordList) {
		IndividualInfo individualInfo = null;
		List<Tipo01TitularTelefoniaDAO> listOfCustomTipoDAO = new ArrayList<Tipo01TitularTelefoniaDAO>();
		if(responseRecordList != null) {
		    for (ResponseRecord responseRecord : responseRecordList) {		
		    	//Por si no nos vienen telefonos en un XML.
		    	Tipo01TitularTelefoniaDAO tipo01TitularTelefoniaBean = new Tipo01TitularTelefoniaDAO();
	    		if(responseRecord.getAdditionalInformation() != null) {
		    		tipo01TitularTelefoniaBean.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
		    		tipo01TitularTelefoniaBean.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
	    		}
	    		tipo01TitularTelefoniaBean.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
		    	try {
			    	if(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices() == null || responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size() == 0) {
			    		try {
			    			individualInfo = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getGenericSubscriberInfo().getIndividualInfo();
			    		}catch(Exception e) {
			    			individualInfo = null;
			    		}
			    		try {
							tipo01TitularTelefoniaBean.setAPELLIDO_CLIENTE(individualInfo.getName().getSurname() == null ? "" : individualInfo.getName().getSurname());
							tipo01TitularTelefoniaBean.setNOMBRE_CLIENTE(individualInfo.getName().getFirstname() == null ? "" : individualInfo.getName().getFirstname());
			    		}catch(Exception e) {
			    			//Por si no incluye Name o Individual Info.
			    		}
			    		try {
			    			tipo01TitularTelefoniaBean.setDOMICILIO(individualInfo.getContactAddress().getAddress().getStreetName() == null ? "" : individualInfo.getContactAddress().getAddress().getStreetName());
			    		}catch(Exception e) {
			    			//Por si no incluye IndividualInfo, ContactAddress, Address.
			    		}
			    		try {
							tipo01TitularTelefoniaBean.setDOCUMENTO(individualInfo.getAuthenticationInfo().getAuthenticationNumber() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationNumber());
							tipo01TitularTelefoniaBean.setTIPO_DOCUMENTO(individualInfo.getAuthenticationInfo().getAuthenticationType() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationType());
			    		}catch(Exception e) {
			    			//Por si no incluye IndividualInO, AuthenticationInfo
			    		}
						listOfCustomTipoDAO.add(tipo01TitularTelefoniaBean);
						continue;
			    	}
		    	}catch(Exception e) {
	    			//Ausencia de IndividualInfo o del bloque entero, capturamos una desastre global de la estructura.
		    		individualInfo = null;
					listOfCustomTipoDAO.add(tipo01TitularTelefoniaBean);
					continue;
	    		}
		    	for (int i = 0 ; i < responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().size() ; i++){
		    		SubscribedTelephonyServices subscribedTelephonyServices = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getSubscribedTelephonyServices().getSubscribedTelephonyServices().get(i);
		    		
		    		//Tenemos que crear un nuevo objeto para cada nuevo teléfono, si no lo hacemos se superpondrán los datos de los datos repetidos al último valor.
		    		tipo01TitularTelefoniaBean = new Tipo01TitularTelefoniaDAO();
			    	tipo01TitularTelefoniaBean.setRECORD_NUMBER(responseRecord.getRecordNumber() == null ? 0 : responseRecord.getRecordNumber().intValue());
			    	if(responseRecord.getAdditionalInformation() != null) {
			    		tipo01TitularTelefoniaBean.setADDITIONAL_CONTACT_INFO(responseRecord.getAdditionalInformation().getContactInformation() == null ? "" : responseRecord.getAdditionalInformation().getContactInformation());
			    		tipo01TitularTelefoniaBean.setADDITIONAL_OTHER_INFO(responseRecord.getAdditionalInformation().getOtherInformation() == null ? "" : responseRecord.getAdditionalInformation().getOtherInformation());
		    		}
					tipo01TitularTelefoniaBean.setLINEA(subscribedTelephonyServices.getServiceID() == null ? "" : subscribedTelephonyServices.getServiceID());
		    		try {
				    	individualInfo = responseRecord.getRecordPayload().getTelephonyRecord().getTelephonySubscriber().getGenericSubscriberInfo().getIndividualInfo();
		    		}catch(Exception e) {
		    			individualInfo = null;
		    		}
		    		try {
						tipo01TitularTelefoniaBean.setAPELLIDO_CLIENTE(individualInfo.getName().getSurname() == null ? "" : individualInfo.getName().getSurname());
						tipo01TitularTelefoniaBean.setNOMBRE_CLIENTE(individualInfo.getName().getFirstname() == null ? "" : individualInfo.getName().getFirstname());
		    		}catch(Exception e){
		    			//En el caso de no tener un individualInfo se agregará de todos modos.
		    		}
					try {
						tipo01TitularTelefoniaBean.setDOMICILIO(individualInfo.getContactAddress().getAddress().getStreetName() == null ? "" : individualInfo.getContactAddress().getAddress().getStreetName());
					}catch(Exception e) {
						//Por si nos falta IndividualInfo, ContactAddress, Address...
					}
					try {
						tipo01TitularTelefoniaBean.setDOCUMENTO(individualInfo.getAuthenticationInfo().getAuthenticationNumber() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationNumber());
						tipo01TitularTelefoniaBean.setTIPO_DOCUMENTO(individualInfo.getAuthenticationInfo().getAuthenticationType() == null ? "" : individualInfo.getAuthenticationInfo().getAuthenticationType());
					}catch(Exception e) {
						//Por si nos falta un IndividualInfo, AuthenticationInfo
					}
	    			try {
						tipo01TitularTelefoniaBean.setFECHA_ALTA(subscribedTelephonyServices.getTimeSpan().getStartTime() == null ? "" : subscribedTelephonyServices.getTimeSpan().getStartTime());
						tipo01TitularTelefoniaBean.setFECHA_BAJA(subscribedTelephonyServices.getTimeSpan().getEndTime() == null ? "" : subscribedTelephonyServices.getTimeSpan().getEndTime());
					}catch(Exception e) {
						//Por si no trae fechas el fichero.
					}
					try {
						tipo01TitularTelefoniaBean.setTIPO_CONTRATO(responseRecord.getRecordPayload().getTelephonyRecord().getTelephonyBillingDetails().getBillingRecords().getBillingRecords().get(i).getMethod());
					}catch(Exception e) {
						//Por si no trae Billing.
		    		}finally {
						listOfCustomTipoDAO.add(tipo01TitularTelefoniaBean);
		    		}
				}
		    }
		}
		return listOfCustomTipoDAO;
	}
}