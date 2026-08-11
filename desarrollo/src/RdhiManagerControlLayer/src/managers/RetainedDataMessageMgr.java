package managers;

import utilities.constants.XmlFileConstants;
import utilities.manager.AbstractMgr;
import exceptions.RdhiCopyFileException;
import exceptions.RdhiManagerException;
import generatedClasses.ObjectFactory;
import generatedClasses.RetainedDataHeader;
import generatedClasses.RetainedDataMessage;
import generatedClasses.RetainedDataPayload;

public class RetainedDataMessageMgr extends AbstractMgr {
	
	
	/**
	 * Metodo que genera retained data message
	 * @param rdHeaderId
	 * @param retainedDataHeader
	 * @param retainedDataPayload
	 * @return
	 * @throws RdhiManagerException
	 * @throws RdhiCopyFileException 
	 */
	public RetainedDataMessage generateRetainedDataMessage(String rdHeaderId, RetainedDataHeader retainedDataHeader, RetainedDataPayload retainedDataPayload){
		
		ObjectFactory factory = new ObjectFactory();
		RetainedDataMessage retainedDataMessage = factory.createRetainedDataMessage();
		
		//BLOQUE 1: RD_HEADER_ID
		retainedDataMessage.setRdHeaderId(rdHeaderId);
		
		
		//BLOQUE 2: RETAINED_DATA_HEADER
		//Añadimos el contenido del bloque retainedDataHeader
		retainedDataMessage.setRetainedDataHeader(retainedDataHeader);
		
		//BLOQUE 3: RETAINED_DATA_PAYLOAD
		//Añadimos el contenido del bloque retainedDataPayload
		retainedDataMessage.setRetainedDataPayload(retainedDataPayload);
		
		//BLOQUE 4: RETAINED_DATA_DIGEST =>  No es necesario
		//Añadimos el contenido del bloque retainedDataDigest, que siempre será un objeto vacío
		//retainedDataMessage.setRetainedDataDigest(new byte[]{});
		
		//BLOQUE 5: SIGNATURE
		//Añadimos el contenido del bloque ds:Signature
//			SignatureType signature = new  SignatureType();
//			
//			SignedInfoType signedInfoType = new SignedInfoType();
//			CanonicalizationMethodType canMethodType = new CanonicalizationMethodType();
//			canMethodType.setAlgorithm("");
//			signedInfoType.setCanonicalizationMethod(canMethodType);
//			SignatureMethodType sigMethodType = new SignatureMethodType();
//			sigMethodType.setAlgorithm("");
//			signedInfoType.setSignatureMethod(sigMethodType);
//			
//			ReferenceType referenceType = new ReferenceType();
//			DigestMethodType digestMethodType = new DigestMethodType();
//			digestMethodType.setAlgorithm("");
//			referenceType.setDigestMethod(digestMethodType);
//			referenceType.setDigestValue(new byte[]{});
//			TransformsType transforms = new TransformsType();
//			TransformType transformType = new TransformType();
//			transformType.setAlgorithm("");
//			transforms.getTransform().add(transformType);
//			referenceType.setTransforms(transforms);
//			
//			signedInfoType.getReference().add(referenceType);
//			signature.setSignatureValue(new SignatureValueType());
//			signature.setSignedInfo(signedInfoType);
		
		//retainedDataMessage.setSignature(signature);
	
			
		return retainedDataMessage;
	}
	
	/**
	 * Funcion para saber si un retained dataMessage es del tipo requestMessage
	 * @param rdm
	 * @return
	 */
	public static boolean isRequestMsg(RetainedDataMessage rdm){
		
		if(rdm.getRetainedDataPayload().getRequestMessage()!=null){
			return true;
		}
		
		return false;
	}
	
	/**
	 * Funcion para saber si un retained dataMessage es del tipo cancelMessage
	 * @param rdm
	 * @return
	 */
	public static boolean isCancelMsg(RetainedDataMessage rdm){
		
		if(rdm.getRetainedDataPayload().getCancelMessage()!=null){
			return true;
		}
		
		return false;
	}

	/**
	 * Funcion para saber si un retained dataMessage es del tipo statusMessage
	 * @param rdm
	 * @return
	 */
	public static boolean isStatusMsg(RetainedDataMessage rdm){
	
		if(rdm.getRetainedDataPayload().getGetStatusMessage()!=null){
			return true;
		}
		
		return false;
	}
	
	/**
	 * Funcion para saber si un retained dataMessage es del tipo responseAckMessage
	 * @param rdm
	 * @return
	 */
	public static boolean isRspAckMsg(RetainedDataMessage rdm){
		
		if(rdm.getRetainedDataPayload().getResponseAcknowledgement()!=null){
			return true;
		}
		
		return false;
	}
	
	/**
	 * Funcion para saber si un retained dataMessage es del tipo errorMessage
	 * @param rdm
	 * @return
	 */
	public static boolean isErrMsg(RetainedDataMessage rdm){
		
		if(rdm.getRetainedDataPayload().getErrorMessage()!=null){
			return true;
		}
		
		return false;
	}
	
	/**
	 * Funcion que nos devolverá el warrantId de un retained data message tipo requestMessage
	 * @param rdm
	 * @return
	 */
	public static String getWarrantIdByRetainedDataMessage(RetainedDataMessage rdm){
		return rdm.getRetainedDataHeader().getNationalHeaderParameters().getRDHWarrant().getRdhWarrantID();
	}
	
	/**
	 * Funcion que nos devolverá el requestNumber de un retained data message
	 * @param rdm
	 * @return
	 */
	public static String getRequestNumberByRetainedDataMessage(RetainedDataMessage rdm){
		return rdm.getRetainedDataHeader().getRequestID().getRequestNumber();
	}
	
	/**
	 * Funcion que nos devolverá el csp de un retained data message
	 * @param rdm
	 * @return
	 */
	public static String getCSPByRetainedDataMessage(RetainedDataMessage rdm){
		return rdm.getRetainedDataHeader().getCSPID();
	}
	
	/**
	 * Funcion que nos devolverá la fecha acortada del retainedDataHeader de un retainedDataMessage
	 * @param rdm
	 * @return
	 */
	public static String getShortTimeByRetainedDataMessage(RetainedDataMessage rdm){
		return rdm.getRetainedDataHeader().getTimeStamp().substring(0,14);
	}
	
	/**
	 * Funcion que nos devolverá la hora del retainedDataHeader de un retainedDataMessage
	 * @param rdm
	 * @return
	 */
	public static String getTimeByRetainedDataMessage(RetainedDataMessage rdm){
		return rdm.getRetainedDataHeader().getTimeStamp();
	}
	
	/**
	 * Funcion que nos devolverá el LEA de un retainedDataMessage
	 * @param rdm
	 * @return
	 */
	public static String getLEAByRetainedDataMessage(RetainedDataMessage rdm){
		return rdm.getRetainedDataHeader().getRequestID().getAuthorisedOrganisationID();
	}
	
	/**
	 * Metodo que obtiene el nombre que deberia corresponder a un retained data message
	 * @param rdm
	 * @return
	 */
	public static String getFileNameByRetainedDataMessage(RetainedDataMessage rdm){
		String fileName = "";
		if (isCancelMsg(rdm))
			fileName = getRequestNumberByRetainedDataMessage(rdm)+"_"+getShortTimeByRetainedDataMessage(rdm)+XmlFileConstants.RDHI_SUFFIX_CANCEL_MESSAGE_FILE;
		else if (isStatusMsg(rdm))
			fileName = getRequestNumberByRetainedDataMessage(rdm)+"_"+getShortTimeByRetainedDataMessage(rdm)+XmlFileConstants.RDHI_SUFFIX_GETSTATUS_MESSAGE_FILE;
		else if (isErrMsg(rdm) && getRequestNumberByRetainedDataMessage(rdm) == null)
			//Este caso es exclusivo del Error Tipo 5.
			fileName = getRequestNumberByRetainedDataMessage(rdm)+"_"+rdm.getRetainedDataHeader().getCSPID()+"_RXXXX_XXXXXX_XX_"+getShortTimeByRetainedDataMessage(rdm)+XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE;
		else if (isErrMsg(rdm))
			fileName = getRequestNumberByRetainedDataMessage(rdm)+"_"+getShortTimeByRetainedDataMessage(rdm)+XmlFileConstants.RDHI_SUFFIX_ERROR_MESSAGE_FILE;
		else if (isRspAckMsg(rdm))
			fileName = getRequestNumberByRetainedDataMessage(rdm)+"_"+getShortTimeByRetainedDataMessage(rdm)+XmlFileConstants.RDHI_SUFFIX_RESPONSE_ACKNOWLEDGEMENT_FILE;
		else
			fileName = getRequestNumberByRetainedDataMessage(rdm)+"_"+getShortTimeByRetainedDataMessage(rdm)+XmlFileConstants.RDHI_SUFFIX_REQUEST_MESSAGE_FILE;
		
		return fileName;
	}
	
}
