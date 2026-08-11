/**
 * ValidarFirmaSoapBindingSkeleton.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package afirmaws.services.ValidarFirma;

public class ValidarFirmaSoapBindingSkeleton implements afirmaws.services.ValidarFirma.FirmaWS, org.apache.axis.wsdl.Skeleton {
    private afirmaws.services.ValidarFirma.FirmaWS impl;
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
            new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("", "paramIn"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"), java.lang.String.class, false, false), 
        };
        _oper = new org.apache.axis.description.OperationDesc("validarFirma", _params, new javax.xml.namespace.QName("", "ValidarFirmaReturn"));
        _oper.setReturnType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        _oper.setElementQName(new javax.xml.namespace.QName("http://afirmaws/services/ValidarFirma", "ValidarFirma"));
        _oper.setSoapAction("");
        _myOperationsList.add(_oper);
        if (_myOperations.get("validarFirma") == null) {
            _myOperations.put("validarFirma", new java.util.ArrayList());
        }
        ((java.util.List)_myOperations.get("validarFirma")).add(_oper);
    }

    public ValidarFirmaSoapBindingSkeleton() {
        this.impl = new afirmaws.services.ValidarFirma.ValidarFirmaSoapBindingImpl();
    }

    public ValidarFirmaSoapBindingSkeleton(afirmaws.services.ValidarFirma.FirmaWS impl) {
        this.impl = impl;
    }
    public java.lang.String validarFirma(java.lang.String paramIn) throws java.rmi.RemoteException
    {
        java.lang.String ret = impl.validarFirma(paramIn);
        return ret;
    }

}
