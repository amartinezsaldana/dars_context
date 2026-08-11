/**
 * PrototypeKeyBindingType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class PrototypeKeyBindingType  extends org.w3.www._2002._03.xkms.KeyBindingAbstractType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.ValidityIntervalType validityInterval;

    private byte[] revocationCodeIdentifier;

    public PrototypeKeyBindingType() {
    }

    public PrototypeKeyBindingType(
           org.apache.axis.types.Id id,
           org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo,
           org.w3.www._2002._03.xkms.KeyUsageEnum[] keyUsage,
           org.w3.www._2002._03.xkms.UseKeyWithType[] useKeyWith,
           org.w3.www._2002._03.xkms.ValidityIntervalType validityInterval,
           byte[] revocationCodeIdentifier) {
        super(
        	keyInfo,
            keyUsage,
            useKeyWith,
            id
           );
        this.validityInterval = validityInterval;
        this.revocationCodeIdentifier = revocationCodeIdentifier;
    }


    /**
     * Gets the validityInterval value for this PrototypeKeyBindingType.
     * 
     * @return validityInterval
     */
    public org.w3.www._2002._03.xkms.ValidityIntervalType getValidityInterval() {
        return validityInterval;
    }


    /**
     * Sets the validityInterval value for this PrototypeKeyBindingType.
     * 
     * @param validityInterval
     */
    public void setValidityInterval(org.w3.www._2002._03.xkms.ValidityIntervalType validityInterval) {
        this.validityInterval = validityInterval;
    }


    /**
     * Gets the revocationCodeIdentifier value for this PrototypeKeyBindingType.
     * 
     * @return revocationCodeIdentifier
     */
    public byte[] getRevocationCodeIdentifier() {
        return revocationCodeIdentifier;
    }


    /**
     * Sets the revocationCodeIdentifier value for this PrototypeKeyBindingType.
     * 
     * @param revocationCodeIdentifier
     */
    public void setRevocationCodeIdentifier(byte[] revocationCodeIdentifier) {
        this.revocationCodeIdentifier = revocationCodeIdentifier;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PrototypeKeyBindingType)) return false;
        PrototypeKeyBindingType other = (PrototypeKeyBindingType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.validityInterval==null && other.getValidityInterval()==null) || 
             (this.validityInterval!=null &&
              this.validityInterval.equals(other.getValidityInterval()))) &&
            ((this.revocationCodeIdentifier==null && other.getRevocationCodeIdentifier()==null) || 
             (this.revocationCodeIdentifier!=null &&
              java.util.Arrays.equals(this.revocationCodeIdentifier, other.getRevocationCodeIdentifier())));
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
        if (getValidityInterval() != null) {
            _hashCode += getValidityInterval().hashCode();
        }
        if (getRevocationCodeIdentifier() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRevocationCodeIdentifier());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRevocationCodeIdentifier(), i);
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
        new org.apache.axis.description.TypeDesc(PrototypeKeyBindingType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PrototypeKeyBindingType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validityInterval");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidityInterval"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidityIntervalType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revocationCodeIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevocationCodeIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevocationCodeIdentifierType"));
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
