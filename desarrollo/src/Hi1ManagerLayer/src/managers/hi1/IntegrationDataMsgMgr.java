package managers.hi1;

import java.text.SimpleDateFormat;
import java.util.Date;

import exceptions.RdhiManagerException;

import generatedAPIClasses.IntegrationDataMessage;
import utilities.constants.Constants;
import utilities.constants.Hi1Constants;
import utilities.constants.PathConstants;
import utilities.manager.AbstractMgr;

public class IntegrationDataMsgMgr extends AbstractMgr {
	
	public String getFileNameByIntegrationDataMsg(String liid) throws RdhiManagerException{
		
		String fileName = "";
		
		try {
						
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
			String date = sdf.format(new Date());
			
			fileName = PathConstants.HI1+"_"+liid+"_"+date+"."+Constants.XML_EXTENSION;
//			fileName = liid+"_"+date+"."+Constants.XML_EXTENSION;
			
		} 
		catch (Exception e){
			errorLog("Excepcion "+e.getClass().getName()+" en clase "+getManagerName()+": "+e.getMessage(),e);
			throw new RdhiManagerException(e.getMessage());
		}

		return fileName;
		
	}
	
	/**
	 * Funcion para saber si un IntegrationDataMessage es de tipo ALTA
	 * @param intDataMsg
	 * @return
	 */
	public static boolean isRequestMsg(IntegrationDataMessage intDataMsg){
		
		//Conversion BigInteger a Int
		if(intDataMsg.getRequestLIMessage().getRequestMode().intValue() == Hi1Constants.HI1_FILE_TYPE_REQUEST_CODE){
			return true;
		}
		
		return false;
	}
	
	/**
	 * Funcion para saber si un IntegrationDataMessage es de tipo PRORROGA
	 * @param intDataMsg
	 * @return
	 */
	public static boolean isExtensionMsg(IntegrationDataMessage intDataMsg){
		
		//Conversion BigInteger a Int
		if(intDataMsg.getRequestLIMessage().getRequestMode().intValue() == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE){
			return true;
		}
		
		return false;
	}
	
	/**
	 * Funcion para saber si un IntegrationDataMessage es de tipo CESE
	 * @param intDataMsg
	 * @return
	 */
	public static boolean isCessationMsg(IntegrationDataMessage intDataMsg){
		
		//Conversion BigInteger a Int
		if(intDataMsg.getRequestLIMessage().getRequestMode().intValue() == Hi1Constants.HI1_FILE_TYPE_EXTENSION_CODE){
			return true;
		}
		
		return false;
	}
	
	/**
	 * Funcion que nos devolverá el warrantId de un retained data message tipo requestMessage
	 * @param rdm
	 * @return
	 */
	public static String getWarrantIdByIntegrationDataMessage(IntegrationDataMessage intDataMsg){
		return intDataMsg.getWarrantData().getWarrantID();
	}

}
