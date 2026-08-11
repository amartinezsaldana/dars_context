/**
 * BasicHttpBinding_ResponseProcessingSkeleton.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BasicHttpBinding_ResponseProcessingSkeleton implements org.tempuri.ResponseProcessing, org.apache.axis.wsdl.Skeleton {
    private org.tempuri.ResponseProcessing impl;
    private static java.util.Map _myOperations = new java.util.Hashtable();
    private static java.util.Collection _myOperationsList = new java.util.ArrayList();

    /**
    * Returns List of OperationDesc objects with this name
    */
    public static java.util.List getOperationDescByName(java.lang.String methodName) {
        return (java.util.List)_myOperations.get(methodName);
    }

    /**
    * Returns Collection of OperationDescs
    */
    public static java.util.Collection getOperationDescs() {
        return _myOperationsList;
    }

    static {
        org.apache.axis.description.OperationDesc _oper;
        org.apache.axis.description.FaultDesc _fault;
        org.apache.axis.description.ParameterDesc [] _params;
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "PetitionBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.PetitionBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("getDataHeader", _params, new javax.xml.namespace.QName("http://tempuri.org/", "GetDataHeaderResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseDataHeader"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "GetDataHeader"));
        _oper.setSoapAction("http://tempuri.org/ResponseProcessing/GetDataHeader");
        _myOperationsList.add(_oper);
        if (_myOperations.get("getDataHeader") == null) {
            _myOperations.put("getDataHeader", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("getDataHeader")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "FileNameBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("addFileName", _params, new javax.xml.namespace.QName("http://tempuri.org/", "AddFileNameResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseFileName"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "AddFileName"));
        _oper.setSoapAction("http://tempuri.org/ResponseProcessing/AddFileName");
        _myOperationsList.add(_oper);
        if (_myOperations.get("addFileName") == null) {
            _myOperations.put("addFileName", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("addFileName")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "FileNameBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("removeFileName", _params, new javax.xml.namespace.QName("http://tempuri.org/", "RemoveFileNameResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseFileName"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "RemoveFileName"));
        _oper.setSoapAction("http://tempuri.org/ResponseProcessing/RemoveFileName");
        _myOperationsList.add(_oper);
        if (_myOperations.get("removeFileName") == null) {
            _myOperations.put("removeFileName", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("removeFileName")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "FileNameBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("existFileName", _params, new javax.xml.namespace.QName("http://tempuri.org/", "ExistFileNameResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseFileName"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "ExistFileName"));
        _oper.setSoapAction("http://tempuri.org/ResponseProcessing/ExistFileName");
        _myOperationsList.add(_oper);
        if (_myOperations.get("existFileName") == null) {
            _myOperations.put("existFileName", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("existFileName")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "CatalogueIdBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.CatalogueIdBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("existCatalogueId", _params, new javax.xml.namespace.QName("http://tempuri.org/", "ExistCatalogueIdResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseCatalogueBean"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "ExistCatalogueId"));
        _oper.setSoapAction("http://tempuri.org/ResponseProcessing/ExistCatalogueId");
        _myOperationsList.add(_oper);
        if (_myOperations.get("existCatalogueId") == null) {
            _myOperations.put("existCatalogueId", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("existCatalogueId")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "StatusSignBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.StatusSignBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("signedDoc", _params, new javax.xml.namespace.QName("http://tempuri.org/", "SignedDocResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "Response"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "SignedDoc"));
        _oper.setSoapAction("http://tempuri.org/ResponseProcessing/SignedDoc");
        _myOperationsList.add(_oper);
        if (_myOperations.get("signedDoc") == null) {
            _myOperations.put("signedDoc", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("signedDoc")).add(_oper);
    }

    public BasicHttpBinding_ResponseProcessingSkeleton() {
        this.impl = new org.tempuri.BasicHttpBinding_ResponseProcessingImpl();
    }

    public BasicHttpBinding_ResponseProcessingSkeleton(org.tempuri.ResponseProcessing impl) {
        this.impl = impl;
    }
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseDataHeader getDataHeader(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.PetitionBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseDataHeader ret = impl.getDataHeader(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName addFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName ret = impl.addFileName(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName removeFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName ret = impl.removeFileName(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName existFileName(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.FileNameBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseFileName ret = impl.existFileName(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseCatalogueBean existCatalogueId(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.CatalogueIdBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseCatalogueBean ret = impl.existCatalogueId(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response signedDoc(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.StatusSignBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response ret = impl.signedDoc(request);
        return ret;
    }

}
