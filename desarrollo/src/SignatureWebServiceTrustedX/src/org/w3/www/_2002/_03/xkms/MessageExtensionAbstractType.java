/**
 * MessageExtensionAbstractType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class MessageExtensionAbstractType  implements java.io.Serializable {
    private java.lang.String claimedIdentity;

    private org.apache.axis.types.URI servicePolicy;

    public MessageExtensionAbstractType() {
    }

    public MessageExtensionAbstractType(
           java.lang.String claimedIdentity,
           org.apache.axis.types.URI servicePolicy) {
           this.claimedIdentity = claimedIdentity;
           this.servicePolicy = servicePolicy;
    }


    /**
     * Gets the claimedIdentity value for this MessageExtensionAbstractType.
     * 
     * @return claimedIdentity
     */
    public java.lang.String getClaimedIdentity() {
        return claimedIdentity;
    }


    /**
     * Sets the claimedIdentity value for this MessageExtensionAbstractType.
     * 
     * @param claimedIdentity
     */
    public void setClaimedIdentity(java.lang.String claimedIdentity) {
        this.claimedIdentity = claimedIdentity;
    }


    /**
     * Gets the servicePolicy value for this MessageExtensionAbstractType.
     * 
     * @return servicePolicy
     */
    public org.apache.axis.types.URI getServicePolicy() {
        return servicePolicy;
    }


    /**
     * Sets the servicePolicy value for this MessageExtensionAbstractType.
     * 
     * @param servicePolicy
     */
    public void setServicePolicy(org.apache.axis.types.URI servicePolicy) {
        this.servicePolicy = servicePolicy;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof MessageExtensionAbstractType)) return false;
        MessageExtensionAbstractType other = (MessageExtensionAbstractType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.claimedIdentity==null && other.getClaimedIdentity()==null) || 
             (this.claimedIdentity!=null &&
              this.claimedIdentity.equals(other.getClaimedIdentity()))) &&
            ((this.servicePolicy==null && other.getServicePolicy()==null) || 
             (this.servicePolicy!=null &&
              this.servicePolicy.equals(other.getServicePolicy())));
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
        if (getClaimedIdentity() != null) {
            _hashCode += getClaimedIdentity().hashCode();
        }
        if (getServicePolicy() != null) {
            _hashCode += getServicePolicy().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(MessageExtensionAbstractType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "MessageExtensionAbstractType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("claimedIdentity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ClaimedIdentity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servicePolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ServicePolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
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
