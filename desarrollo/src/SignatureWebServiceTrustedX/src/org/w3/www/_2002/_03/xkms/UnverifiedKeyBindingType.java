/**
 * UnverifiedKeyBindingType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class UnverifiedKeyBindingType  extends org.w3.www._2002._03.xkms.KeyBindingAbstractType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.ValidityIntervalType validityInterval;

    public UnverifiedKeyBindingType() {
    }

    public UnverifiedKeyBindingType(
           org.apache.axis.types.Id id,
           org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo,
           org.w3.www._2002._03.xkms.KeyUsageEnum[] keyUsage,
           org.w3.www._2002._03.xkms.UseKeyWithType[] useKeyWith,
           org.w3.www._2002._03.xkms.ValidityIntervalType validityInterval) {
        super(
    		keyInfo,
            keyUsage,
            useKeyWith,
            id
            );
        this.validityInterval = validityInterval;
    }


    /**
     * Gets the validityInterval value for this UnverifiedKeyBindingType.
     * 
     * @return validityInterval
     */
    public org.w3.www._2002._03.xkms.ValidityIntervalType getValidityInterval() {
        return validityInterval;
    }


    /**
     * Sets the validityInterval value for this UnverifiedKeyBindingType.
     * 
     * @param validityInterval
     */
    public void setValidityInterval(org.w3.www._2002._03.xkms.ValidityIntervalType validityInterval) {
        this.validityInterval = validityInterval;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof UnverifiedKeyBindingType)) return false;
        UnverifiedKeyBindingType other = (UnverifiedKeyBindingType) obj;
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
              this.validityInterval.equals(other.getValidityInterval())));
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(UnverifiedKeyBindingType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "UnverifiedKeyBindingType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validityInterval");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidityInterval"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidityIntervalType"));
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
