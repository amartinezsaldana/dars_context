/**
 * DSSAfirmaSignSoapBindingSkeleton.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package schema.core._0._1.dss.tc.names.oasis;

public class DSSAfirmaSignSoapBindingSkeleton implements schema.core._0._1.dss.tc.names.oasis.DSSSignature, org.apache.axis.wsdl.Skeleton {
    private schema.core._0._1.dss.tc.names.oasis.DSSSignature impl;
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
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("", "dssXML"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("sign", _params, new javax.xml.namespace.QName("", "signReturn"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        _oper.setElementQName(new javax.xml.namespace.QName("urn:oasis:names:tc:dss:1.0:core:schema", "sign"));
        _oper.setSoapAction("");
        _myOperationsList.add(_oper);
        if (_myOperations.get("sign") == null) {
            _myOperations.put("sign", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("sign")).add(_oper);
    }

    public DSSAfirmaSignSoapBindingSkeleton() {
        this.impl = new schema.core._0._1.dss.tc.names.oasis.DSSAfirmaSignSoapBindingImpl();
    }

    public DSSAfirmaSignSoapBindingSkeleton(schema.core._0._1.dss.tc.names.oasis.DSSSignature impl) {
        this.impl = impl;
    }
    public java.lang.String sign(java.lang.String dssXML) throws java.rmi.RemoteException
    {
        java.lang.String ret = impl.sign(dssXML);
        return ret;
    }

}
