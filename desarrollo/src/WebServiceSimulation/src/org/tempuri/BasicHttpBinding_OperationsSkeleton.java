/**
 * BasicHttpBinding_OperationsSkeleton.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class BasicHttpBinding_OperationsSkeleton implements org.tempuri.Operations, org.apache.axis.wsdl.Skeleton {
    private org.tempuri.Operations impl;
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
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "AckBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("sendRequestAck", _params, new javax.xml.namespace.QName("http://tempuri.org/", "SendRequestAckResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "Response"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "SendRequestAck"));
        _oper.setSoapAction("http://tempuri.org/Operations/SendRequestAck");
        _myOperationsList.add(_oper);
        if (_myOperations.get("sendRequestAck") == null) {
            _myOperations.put("sendRequestAck", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("sendRequestAck")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "AckBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("sendCancelAck", _params, new javax.xml.namespace.QName("http://tempuri.org/", "SendCancelAckResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "Response"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "SendCancelAck"));
        _oper.setSoapAction("http://tempuri.org/Operations/SendCancelAck");
        _myOperationsList.add(_oper);
        if (_myOperations.get("sendCancelAck") == null) {
            _myOperations.put("sendCancelAck", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("sendCancelAck")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("sendResponse", _params, new javax.xml.namespace.QName("http://tempuri.org/", "SendResponseResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "Response"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "SendResponse"));
        _oper.setSoapAction("http://tempuri.org/Operations/SendResponse");
        _myOperationsList.add(_oper);
        if (_myOperations.get("sendResponse") == null) {
            _myOperations.put("sendResponse", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("sendResponse")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ErrorMsgBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("sendErrorMsg", _params, new javax.xml.namespace.QName("http://tempuri.org/", "SendErrorMsgResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "Response"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "SendErrorMsg"));
        _oper.setSoapAction("http://tempuri.org/Operations/SendErrorMsg");
        _myOperationsList.add(_oper);
        if (_myOperations.get("sendErrorMsg") == null) {
            _myOperations.put("sendErrorMsg", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("sendErrorMsg")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseStatusBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseStatusBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("sendStatus", _params, new javax.xml.namespace.QName("http://tempuri.org/", "SendStatusResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "Response"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "SendStatus"));
        _oper.setSoapAction("http://tempuri.org/Operations/SendStatus");
        _myOperationsList.add(_oper);
        if (_myOperations.get("sendStatus") == null) {
            _myOperations.put("sendStatus", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("sendStatus")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://tempuri.org/", "request"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ErrorMsgBean"), org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("receptionErrorMsg", _params, new javax.xml.namespace.QName("http://tempuri.org/", "ReceptionErrorMsgResult"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "Response"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://tempuri.org/", "ReceptionErrorMsg"));
        _oper.setSoapAction("http://tempuri.org/Operations/ReceptionErrorMsg");
        _myOperationsList.add(_oper);
        if (_myOperations.get("receptionErrorMsg") == null) {
            _myOperations.put("receptionErrorMsg", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("receptionErrorMsg")).add(_oper);
    }

    public BasicHttpBinding_OperationsSkeleton() {
        this.impl = new org.tempuri.BasicHttpBinding_OperationsImpl();
    }

    public BasicHttpBinding_OperationsSkeleton(org.tempuri.Operations impl) {
        this.impl = impl;
    }
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendRequestAck(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response ret = impl.sendRequestAck(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendCancelAck(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AckBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response ret = impl.sendCancelAck(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendResponse(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response ret = impl.sendResponse(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendErrorMsg(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response ret = impl.sendErrorMsg(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response sendStatus(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseStatusBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response ret = impl.sendStatus(request);
        return ret;
    }

    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response receptionErrorMsg(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ErrorMsgBean request) throws java.rmi.RemoteException
    {
        org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.Response ret = impl.receptionErrorMsg(request);
        return ret;
    }

}
