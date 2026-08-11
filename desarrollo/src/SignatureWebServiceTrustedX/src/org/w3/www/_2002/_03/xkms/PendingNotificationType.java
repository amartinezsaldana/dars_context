/**
 * PendingNotificationType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class PendingNotificationType  implements java.io.Serializable {
    private org.apache.axis.types.URI mechanism;  // attribute

    private org.apache.axis.types.URI identifier;  // attribute

    public PendingNotificationType() {
    }

    public PendingNotificationType(
           org.apache.axis.types.URI mechanism,
           org.apache.axis.types.URI identifier) {
           this.mechanism = mechanism;
           this.identifier = identifier;
    }


    /**
     * Gets the mechanism value for this PendingNotificationType.
     * 
     * @return mechanism
     */
    public org.apache.axis.types.URI getMechanism() {
        return mechanism;
    }


    /**
     * Sets the mechanism value for this PendingNotificationType.
     * 
     * @param mechanism
     */
    public void setMechanism(org.apache.axis.types.URI mechanism) {
        this.mechanism = mechanism;
    }


    /**
     * Gets the identifier value for this PendingNotificationType.
     * 
     * @return identifier
     */
    public org.apache.axis.types.URI getIdentifier() {
        return identifier;
    }


    /**
     * Sets the identifier value for this PendingNotificationType.
     * 
     * @param identifier
     */
    public void setIdentifier(org.apache.axis.types.URI identifier) {
        this.identifier = identifier;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PendingNotificationType)) return false;
        PendingNotificationType other = (PendingNotificationType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.mechanism==null && other.getMechanism()==null) || 
             (this.mechanism!=null &&
              this.mechanism.equals(other.getMechanism()))) &&
            ((this.identifier==null && other.getIdentifier()==null) || 
             (this.identifier!=null &&
              this.identifier.equals(other.getIdentifier())));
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
        if (getMechanism() != null) {
            _hashCode += getMechanism().hashCode();
        }
        if (getIdentifier() != null) {
            _hashCode += getIdentifier().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PendingNotificationType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PendingNotificationType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("mechanism");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Mechanism"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("identifier");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Identifier"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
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
