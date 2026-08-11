/**
 * CompoundResultType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class CompoundResultType  extends org.w3.www._2002._03.xkms.ResultType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.LocateResultType[] locateResult;

    private org.w3.www._2002._03.xkms.ValidateResultType[] validateResult;

    private org.w3.www._2002._03.xkms.RegisterResultType[] registerResult;

    private org.w3.www._2002._03.xkms.ReissueResultType[] reissueResult;

    private org.w3.www._2002._03.xkms.RecoverResultType[] recoverResult;

    private org.w3.www._2002._03.xkms.RevokeResultType[] revokeResult;

    public CompoundResultType() {
    }

    public CompoundResultType(
           org.apache.axis.types.Id id,
           org.apache.axis.types.URI service,
           byte[] nonce,
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           org.w3.www._2002._03.xkms.MessageExtensionAbstractType[] messageExtension,
           org.w3.www._2002._03.xkms.OpaqueClientDataType opaqueClientData,
           org.w3.www._2002._03.xkms.ResultMajorOpenEnum resultMajor,
           org.w3.www._2002._03.xkms.ResultMinorOpenEnum resultMinor,
           org.apache.axis.types.NCName requestId,
           org.w3.www._2000._09.xmldsig.SignatureValueType requestSignatureValue,
           org.w3.www._2002._03.xkms.LocateResultType[] locateResult,
           org.w3.www._2002._03.xkms.ValidateResultType[] validateResult,
           org.w3.www._2002._03.xkms.RegisterResultType[] registerResult,
           org.w3.www._2002._03.xkms.ReissueResultType[] reissueResult,
           org.w3.www._2002._03.xkms.RecoverResultType[] recoverResult,
           org.w3.www._2002._03.xkms.RevokeResultType[] revokeResult) {
        super(
            id,
            service,
            nonce,
            signature,
            messageExtension,
            opaqueClientData,
            resultMajor,
            resultMinor,
            requestId,
            requestSignatureValue);
        this.locateResult = locateResult;
        this.validateResult = validateResult;
        this.registerResult = registerResult;
        this.reissueResult = reissueResult;
        this.recoverResult = recoverResult;
        this.revokeResult = revokeResult;
    }


    /**
     * Gets the locateResult value for this CompoundResultType.
     * 
     * @return locateResult
     */
    public org.w3.www._2002._03.xkms.LocateResultType[] getLocateResult() {
        return locateResult;
    }


    /**
     * Sets the locateResult value for this CompoundResultType.
     * 
     * @param locateResult
     */
    public void setLocateResult(org.w3.www._2002._03.xkms.LocateResultType[] locateResult) {
        this.locateResult = locateResult;
    }

    public org.w3.www._2002._03.xkms.LocateResultType getLocateResult(int i) {
        return this.locateResult[i];
    }

    public void setLocateResult(int i, org.w3.www._2002._03.xkms.LocateResultType _value) {
        this.locateResult[i] = _value;
    }


    /**
     * Gets the validateResult value for this CompoundResultType.
     * 
     * @return validateResult
     */
    public org.w3.www._2002._03.xkms.ValidateResultType[] getValidateResult() {
        return validateResult;
    }


    /**
     * Sets the validateResult value for this CompoundResultType.
     * 
     * @param validateResult
     */
    public void setValidateResult(org.w3.www._2002._03.xkms.ValidateResultType[] validateResult) {
        this.validateResult = validateResult;
    }

    public org.w3.www._2002._03.xkms.ValidateResultType getValidateResult(int i) {
        return this.validateResult[i];
    }

    public void setValidateResult(int i, org.w3.www._2002._03.xkms.ValidateResultType _value) {
        this.validateResult[i] = _value;
    }


    /**
     * Gets the registerResult value for this CompoundResultType.
     * 
     * @return registerResult
     */
    public org.w3.www._2002._03.xkms.RegisterResultType[] getRegisterResult() {
        return registerResult;
    }


    /**
     * Sets the registerResult value for this CompoundResultType.
     * 
     * @param registerResult
     */
    public void setRegisterResult(org.w3.www._2002._03.xkms.RegisterResultType[] registerResult) {
        this.registerResult = registerResult;
    }

    public org.w3.www._2002._03.xkms.RegisterResultType getRegisterResult(int i) {
        return this.registerResult[i];
    }

    public void setRegisterResult(int i, org.w3.www._2002._03.xkms.RegisterResultType _value) {
        this.registerResult[i] = _value;
    }


    /**
     * Gets the reissueResult value for this CompoundResultType.
     * 
     * @return reissueResult
     */
    public org.w3.www._2002._03.xkms.ReissueResultType[] getReissueResult() {
        return reissueResult;
    }


    /**
     * Sets the reissueResult value for this CompoundResultType.
     * 
     * @param reissueResult
     */
    public void setReissueResult(org.w3.www._2002._03.xkms.ReissueResultType[] reissueResult) {
        this.reissueResult = reissueResult;
    }

    public org.w3.www._2002._03.xkms.ReissueResultType getReissueResult(int i) {
        return this.reissueResult[i];
    }

    public void setReissueResult(int i, org.w3.www._2002._03.xkms.ReissueResultType _value) {
        this.reissueResult[i] = _value;
    }


    /**
     * Gets the recoverResult value for this CompoundResultType.
     * 
     * @return recoverResult
     */
    public org.w3.www._2002._03.xkms.RecoverResultType[] getRecoverResult() {
        return recoverResult;
    }


    /**
     * Sets the recoverResult value for this CompoundResultType.
     * 
     * @param recoverResult
     */
    public void setRecoverResult(org.w3.www._2002._03.xkms.RecoverResultType[] recoverResult) {
        this.recoverResult = recoverResult;
    }

    public org.w3.www._2002._03.xkms.RecoverResultType getRecoverResult(int i) {
        return this.recoverResult[i];
    }

    public void setRecoverResult(int i, org.w3.www._2002._03.xkms.RecoverResultType _value) {
        this.recoverResult[i] = _value;
    }


    /**
     * Gets the revokeResult value for this CompoundResultType.
     * 
     * @return revokeResult
     */
    public org.w3.www._2002._03.xkms.RevokeResultType[] getRevokeResult() {
        return revokeResult;
    }


    /**
     * Sets the revokeResult value for this CompoundResultType.
     * 
     * @param revokeResult
     */
    public void setRevokeResult(org.w3.www._2002._03.xkms.RevokeResultType[] revokeResult) {
        this.revokeResult = revokeResult;
    }

    public org.w3.www._2002._03.xkms.RevokeResultType getRevokeResult(int i) {
        return this.revokeResult[i];
    }

    public void setRevokeResult(int i, org.w3.www._2002._03.xkms.RevokeResultType _value) {
        this.revokeResult[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CompoundResultType)) return false;
        CompoundResultType other = (CompoundResultType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.locateResult==null && other.getLocateResult()==null) || 
             (this.locateResult!=null &&
              java.util.Arrays.equals(this.locateResult, other.getLocateResult()))) &&
            ((this.validateResult==null && other.getValidateResult()==null) || 
             (this.validateResult!=null &&
              java.util.Arrays.equals(this.validateResult, other.getValidateResult()))) &&
            ((this.registerResult==null && other.getRegisterResult()==null) || 
             (this.registerResult!=null &&
              java.util.Arrays.equals(this.registerResult, other.getRegisterResult()))) &&
            ((this.reissueResult==null && other.getReissueResult()==null) || 
             (this.reissueResult!=null &&
              java.util.Arrays.equals(this.reissueResult, other.getReissueResult()))) &&
            ((this.recoverResult==null && other.getRecoverResult()==null) || 
             (this.recoverResult!=null &&
              java.util.Arrays.equals(this.recoverResult, other.getRecoverResult()))) &&
            ((this.revokeResult==null && other.getRevokeResult()==null) || 
             (this.revokeResult!=null &&
              java.util.Arrays.equals(this.revokeResult, other.getRevokeResult())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getLocateResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getLocateResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getLocateResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getValidateResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getValidateResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getValidateResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRegisterResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRegisterResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRegisterResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReissueResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getReissueResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getReissueResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRecoverResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRecoverResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRecoverResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRevokeResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRevokeResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRevokeResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CompoundResultType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "CompoundResultType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("locateResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "LocateResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "LocateResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validateResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidateResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidateResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("registerResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reissueResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReissueResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReissueResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("recoverResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RecoverResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RecoverResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revokeResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevokeResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevokeResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
