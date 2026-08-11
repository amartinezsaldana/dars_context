/**
 * DirectType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class DirectType  implements java.io.Serializable {
    private org.apache.axis.types.URI authPolicy;

    private javax.xml.namespace.QName respondWith;

    public DirectType() {
    }

    public DirectType(
           org.apache.axis.types.URI authPolicy,
           javax.xml.namespace.QName respondWith) {
           this.authPolicy = authPolicy;
           this.respondWith = respondWith;
    }


    /**
     * Gets the authPolicy value for this DirectType.
     * 
     * @return authPolicy
     */
    public org.apache.axis.types.URI getAuthPolicy() {
        return authPolicy;
    }


    /**
     * Sets the authPolicy value for this DirectType.
     * 
     * @param authPolicy
     */
    public void setAuthPolicy(org.apache.axis.types.URI authPolicy) {
        this.authPolicy = authPolicy;
    }


    /**
     * Gets the respondWith value for this DirectType.
     * 
     * @return respondWith
     */
    public javax.xml.namespace.QName getRespondWith() {
        return respondWith;
    }


    /**
     * Sets the respondWith value for this DirectType.
     * 
     * @param respondWith
     */
    public void setRespondWith(javax.xml.namespace.QName respondWith) {
        this.respondWith = respondWith;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DirectType)) return false;
        DirectType other = (DirectType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.authPolicy==null && other.getAuthPolicy()==null) || 
             (this.authPolicy!=null &&
              this.authPolicy.equals(other.getAuthPolicy()))) &&
            ((this.respondWith==null && other.getRespondWith()==null) || 
             (this.respondWith!=null &&
              this.respondWith.equals(other.getRespondWith())));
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
        if (getAuthPolicy() != null) {
            _hashCode += getAuthPolicy().hashCode();
        }
        if (getRespondWith() != null) {
            _hashCode += getRespondWith().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DirectType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DirectType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "authPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("respondWith");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "respondWith"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "QName"));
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
