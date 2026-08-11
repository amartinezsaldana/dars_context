/**
 * ValidityIntervalType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class ValidityIntervalType  implements java.io.Serializable {
    private java.util.Calendar notBefore;  // attribute

    private java.util.Calendar notOnOrAfter;  // attribute

    public ValidityIntervalType() {
    }

    public ValidityIntervalType(
           java.util.Calendar notBefore,
           java.util.Calendar notOnOrAfter) {
           this.notBefore = notBefore;
           this.notOnOrAfter = notOnOrAfter;
    }


    /**
     * Gets the notBefore value for this ValidityIntervalType.
     * 
     * @return notBefore
     */
    public java.util.Calendar getNotBefore() {
        return notBefore;
    }


    /**
     * Sets the notBefore value for this ValidityIntervalType.
     * 
     * @param notBefore
     */
    public void setNotBefore(java.util.Calendar notBefore) {
        this.notBefore = notBefore;
    }


    /**
     * Gets the notOnOrAfter value for this ValidityIntervalType.
     * 
     * @return notOnOrAfter
     */
    public java.util.Calendar getNotOnOrAfter() {
        return notOnOrAfter;
    }


    /**
     * Sets the notOnOrAfter value for this ValidityIntervalType.
     * 
     * @param notOnOrAfter
     */
    public void setNotOnOrAfter(java.util.Calendar notOnOrAfter) {
        this.notOnOrAfter = notOnOrAfter;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ValidityIntervalType)) return false;
        ValidityIntervalType other = (ValidityIntervalType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.notBefore==null && other.getNotBefore()==null) || 
             (this.notBefore!=null &&
              this.notBefore.equals(other.getNotBefore()))) &&
            ((this.notOnOrAfter==null && other.getNotOnOrAfter()==null) || 
             (this.notOnOrAfter!=null &&
              this.notOnOrAfter.equals(other.getNotOnOrAfter())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getNotBefore() != null) {
            _hashCode += getNotBefore().hashCode();
        }
        if (getNotOnOrAfter() != null) {
            _hashCode += getNotOnOrAfter().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ValidityIntervalType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidityIntervalType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("notBefore");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NotBefore"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("notOnOrAfter");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NotOnOrAfter"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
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
