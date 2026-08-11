	/**
	 * BasicHttpBinding_ResponseProcessingImpl.java
	 *
	 * This file was auto-generated from WSDL
	 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
	 */
	package org.tempuri;
	import org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseDataHeader;
	import org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName;

	public class BasicHttpBinding_ResponseProcessingImpl implements org.tempuri.ResponseProcessing{
		   public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseDataHeader getDataHeader(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.PetitionBean request) throws java.rmi.RemoteException {
		    	ResponseDataHeader responseDataHeader = new ResponseDataHeader();
		    	responseDataHeader.setAP("AP");
		    	responseDataHeader.setCatalogueRequestId("1A01");
		    	responseDataHeader.setCSP("CSP");
		    	responseDataHeader.setData("1234567890123456789  ");
		    	responseDataHeader.setDataType("DATATYPE");
		    	responseDataHeader.setStatus("ok");
		    	return responseDataHeader;
		    }

		    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName addFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException {
		    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName resFileName = new ResponseFileName();
		    	resFileName.setStatus("added");
		    	
		    	System.out.println("Fichero "+request.getFileName()+" aÃ±adido");
		    	
		        return resFileName;
		    }

		    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName removeFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException {
		    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName resFileName = new ResponseFileName();
		    	resFileName.setStatus("removed");
		    	
		    	System.out.println("Fichero "+request.getFileName()+" borrado");
		    	
		        return resFileName;
		    }

		    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName existFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException {
		    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName resFileName = new ResponseFileName();
		    	resFileName.setStatus("no exist");
		    	
		    	System.out.println("Fichero "+request.getFileName()+" no existe");
		    	
		        return resFileName;
		    }

		    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseCatalogueBean existCatalogueId(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.CatalogueIdBean request) throws java.rmi.RemoteException {
		    	org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseCatalogueBean resCatBean = new org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseCatalogueBean();
		    	resCatBean.setStatus(true);
		    	
		    	System.out.println("CRID "+request.getCatalogueId()+" existe");
		    	
		    	return resCatBean;
		    }

		    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response signedDoc(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.StatusSignBean request) throws java.rmi.RemoteException {
		        System.out.println("Se ha recibido por parte del WS el resultado de la comunicacion con el modelo federado");
		    	return null;
		    }
}
