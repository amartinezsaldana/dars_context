/**
 * LocateResultType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class LocateResultType  extends org.w3.www._2002._03.xkms.ResultType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.UnverifiedKeyBindingType[] unverifiedKeyBinding;

    public LocateResultType() {
    }

    public LocateResultType(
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
           org.w3.www._2002._03.xkms.UnverifiedKeyBindingType[] unverifiedKeyBinding) {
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
        this.unverifiedKeyBinding = unverifiedKeyBinding;
    }


    /**
     * Gets the unverifiedKeyBinding value for this LocateResultType.
     * 
     * @return unverifiedKeyBinding
     */
    public org.w3.www._2002._03.xkms.UnverifiedKeyBindingType[] getUnverifiedKeyBinding() {
        return unverifiedKeyBinding;
    }


    /**
     * Sets the unverifiedKeyBinding value for this LocateResultType.
     * 
     * @param unverifiedKeyBinding
     */
    public void setUnverifiedKeyBinding(org.w3.www._2002._03.xkms.UnverifiedKeyBindingType[] unverifiedKeyBinding) {
        this.unverifiedKeyBinding = unverifiedKeyBinding;
    }

    public org.w3.www._2002._03.xkms.UnverifiedKeyBindingType getUnverifiedKeyBinding(int i) {
        return this.unverifiedKeyBinding[i];
    }

    public void setUnverifiedKeyBinding(int i, org.w3.www._2002._03.xkms.UnverifiedKeyBindingType _value) {
        this.unverifiedKeyBinding[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof LocateResultType)) return false;
        LocateResultType other = (LocateResultType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.unverifiedKeyBinding==null && other.getUnverifiedKeyBinding()==null) || 
             (this.unverifiedKeyBinding!=null &&
              java.util.Arrays.equals(this.unverifiedKeyBinding, other.getUnverifiedKeyBinding())));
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
        if (getUnverifiedKeyBinding() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getUnverifiedKeyBinding());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getUnverifiedKeyBinding(), i);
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
        new org.apache.axis.description.TypeDesc(LocateResultType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "LocateResultType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("unverifiedKeyBinding");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "UnverifiedKeyBinding"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "UnverifiedKeyBinding"));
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
