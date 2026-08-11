/**
 * RegisterResultType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class RegisterResultType  extends org.w3.www._2002._03.xkms.ResultType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.KeyBindingType[] keyBinding;

    private org.w3.www._2002._03.xkms.PrivateKeyType privateKey;

    public RegisterResultType() {
    }

    public RegisterResultType(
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
           org.w3.www._2002._03.xkms.KeyBindingType[] keyBinding,
           org.w3.www._2002._03.xkms.PrivateKeyType privateKey) {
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
        this.keyBinding = keyBinding;
        this.privateKey = privateKey;
    }


    /**
     * Gets the keyBinding value for this RegisterResultType.
     * 
     * @return keyBinding
     */
    public org.w3.www._2002._03.xkms.KeyBindingType[] getKeyBinding() {
        return keyBinding;
    }


    /**
     * Sets the keyBinding value for this RegisterResultType.
     * 
     * @param keyBinding
     */
    public void setKeyBinding(org.w3.www._2002._03.xkms.KeyBindingType[] keyBinding) {
        this.keyBinding = keyBinding;
    }

    public org.w3.www._2002._03.xkms.KeyBindingType getKeyBinding(int i) {
        return this.keyBinding[i];
    }

    public void setKeyBinding(int i, org.w3.www._2002._03.xkms.KeyBindingType _value) {
        this.keyBinding[i] = _value;
    }


    /**
     * Gets the privateKey value for this RegisterResultType.
     * 
     * @return privateKey
     */
    public org.w3.www._2002._03.xkms.PrivateKeyType getPrivateKey() {
        return privateKey;
    }


    /**
     * Sets the privateKey value for this RegisterResultType.
     * 
     * @param privateKey
     */
    public void setPrivateKey(org.w3.www._2002._03.xkms.PrivateKeyType privateKey) {
        this.privateKey = privateKey;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RegisterResultType)) return false;
        RegisterResultType other = (RegisterResultType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.keyBinding==null && other.getKeyBinding()==null) || 
             (this.keyBinding!=null &&
              java.util.Arrays.equals(this.keyBinding, other.getKeyBinding()))) &&
            ((this.privateKey==null && other.getPrivateKey()==null) || 
             (this.privateKey!=null &&
              this.privateKey.equals(other.getPrivateKey())));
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
        if (getKeyBinding() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getKeyBinding());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getKeyBinding(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPrivateKey() != null) {
            _hashCode += getPrivateKey().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RegisterResultType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterResultType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyBinding");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBinding"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBinding"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("privateKey");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PrivateKey"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PrivateKeyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
