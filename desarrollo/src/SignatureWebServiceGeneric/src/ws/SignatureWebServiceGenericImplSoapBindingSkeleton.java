/**
 * SignatureWebServiceGenericImplSoapBindingSkeleton.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package ws;

public class SignatureWebServiceGenericImplSoapBindingSkeleton implements ws.SignatureWebServiceGenericImpl, org.apache.axis.wsdl.Skeleton {
    private ws.SignatureWebServiceGenericImpl impl;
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
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://ws", "inputFile"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"), byte[].class, false, false), 
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://ws", "type"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("verify", _params, new javax.xml.namespace.QName("http://ws", "verifyReturn"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://ws", "VerifyResponse"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://ws", "verify"));
        _oper.setSoapAction("");
        _myOperationsList.add(_oper);
        if (_myOperations.get("verify") == null) {
            _myOperations.put("verify", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("verify")).add(_oper);
        _params = new org.apache.axis.description.ParameterDesc [] {
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://ws", "inputFile"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"), byte[].class, false, false), 
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://ws", "type"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("sign", _params, new javax.xml.namespace.QName("http://ws", "signReturn"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://ws", "SignatureResponse"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://ws", "sign"));
        _oper.setSoapAction("");
        _myOperationsList.add(_oper);
        if (_myOperations.get("sign") == null) {
            _myOperations.put("sign", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("sign")).add(_oper);
    }

    public SignatureWebServiceGenericImplSoapBindingSkeleton() {
        this.impl = new ws.SignatureWebServiceGenericImplSoapBindingImpl();
    }

    public SignatureWebServiceGenericImplSoapBindingSkeleton(ws.SignatureWebServiceGenericImpl impl) {
        this.impl = impl;
    }
    public ws.VerifyResponse verify(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException
    {
        ws.VerifyResponse ret = impl.verify(inputFile, type);
        return ret;
    }

    public ws.SignatureResponse sign(byte[] inputFile, java.lang.String type) throws java.rmi.RemoteException
    {
        ws.SignatureResponse ret = impl.sign(inputFile, type);
        return ret;
    }

}
