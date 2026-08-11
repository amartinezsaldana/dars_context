/**
 * BasicHttpBinding_OperationsImpl.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;
import java.io.File;
import java.io.FileOutputStream;
import org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AdditionalAttachmentBean;
import org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response;
public class BasicHttpBinding_OperationsImpl implements org.tempuri.Operations{
	public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendRequestAck(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean request) throws java.rmi.RemoteException {
    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response resp = new Response();
    	resp.setStatus("ok");
    	
    	System.out.println("Ack recibido");
    	
        return resp;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendCancelAck(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean request) throws java.rmi.RemoteException {
    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response resp = new Response();
    	resp.setStatus("ok");
    	
    	System.out.println("CancelAck recibido");
    	
        return resp;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendResponse(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseBean request) throws java.rmi.RemoteException {
    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response resp = new Response();
    	
    	AdditionalAttachmentBean[] addicionalAttachmentList = request.getResponseContent().getAdditionalAttachmentList();
    	if(addicionalAttachmentList.length > 0) {
	    	try {
	    		String filePath = "C:\\xlsGenerated\\";
	    		if(!new File(filePath).exists()){
					new File(filePath).mkdirs();
				}
	    		filePath += request.getDataHeaderBean().getLeaId()+"_"+
				request.getDataHeaderBean().getCSP()+"_R"+
				request.getDataHeaderBean().getCatalogueRequestId()+"_"+
				request.getDataHeaderBean().getIdNum().substring(0,6)+"_15\\";
				
	    		if(!new File(filePath).exists()){
					new File(filePath).mkdirs();
				}
	    		
		    	for(int i = 0; i < addicionalAttachmentList.length;i++ ){
		    		//Si no insertamos todos los argumentos ( Excel), evitamos un NullPointer al indicar que si nos viene nulo continuemos el bucle for
		    		if(addicionalAttachmentList[i] == null) {
		    			continue;
		    		}
		    		FileOutputStream fileOuputStream;
					
					fileOuputStream = new FileOutputStream(filePath+addicionalAttachmentList[i].getAttachedFileName()+"."+addicionalAttachmentList[i].getExtension());
					
				    fileOuputStream.write(addicionalAttachmentList[i].getAttachedFile());
				    fileOuputStream.close();
		    	}
	    	} catch (Exception e) {
				e.printStackTrace();
			} 
    	}else {
        	System.out.println("Respuesta recibida sin Excel ni documentos adjuntos");
        }
    	resp.setStatus("ok");
    	
    	System.out.println("Respuesta recibida");
    	
        return resp;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendErrorMsg(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean request) throws java.rmi.RemoteException {
    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response resp = new Response();
    	resp.setStatus("ok");
    	
    	System.out.println("ErrorMsg recibido");
    	
        return resp;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendStatus(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseStatusBean request) throws java.rmi.RemoteException {
    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response resp = new Response();
    	resp.setStatus("ok");
    	
    	System.out.println("StatusMsg recibido");
    	
        return resp;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response receptionErrorMsg(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean request) throws java.rmi.RemoteException {
    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response resp = new Response();
    	resp.setStatus("ok");
    	
    	System.out.println("ReceptionErrorMessage recibido");
    	
        return resp;
    }

}
