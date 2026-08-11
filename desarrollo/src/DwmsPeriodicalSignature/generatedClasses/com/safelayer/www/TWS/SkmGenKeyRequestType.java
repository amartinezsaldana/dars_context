/**
 * SkmGenKeyRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SkmGenKeyRequestType  implements java.io.Serializable {
    private java.lang.String resource;

    private org.apache.axis.types.URI servicePolicy;

    private com.safelayer.www.TWS.SymmetricKeyAlgorithmType symmetricKeyAlgorithm;

    private com.safelayer.www.TWS.RecipientType[] recipients;

    private java.lang.String requestID;  // attribute

    public SkmGenKeyRequestType() {
    }

    public SkmGenKeyRequestType(
           java.lang.String resource,
           org.apache.axis.types.URI servicePolicy,
           com.safelayer.www.TWS.SymmetricKeyAlgorithmType symmetricKeyAlgorithm,
           com.safelayer.www.TWS.RecipientType[] recipients,
           java.lang.String requestID) {
           this.resource = resource;
           this.servicePolicy = servicePolicy;
           this.symmetricKeyAlgorithm = symmetricKeyAlgorithm;
           this.recipients = recipients;
           this.requestID = requestID;
    }


    /**
     * Gets the resource value for this SkmGenKeyRequestType.
     * 
     * @return resource
     */
    public java.lang.String getResource() {
        return resource;
    }


    /**
     * Sets the resource value for this SkmGenKeyRequestType.
     * 
     * @param resource
     */
    public void setResource(java.lang.String resource) {
        this.resource = resource;
    }


    /**
     * Gets the servicePolicy value for this SkmGenKeyRequestType.
     * 
     * @return servicePolicy
     */
    public org.apache.axis.types.URI getServicePolicy() {
        return servicePolicy;
    }


    /**
     * Sets the servicePolicy value for this SkmGenKeyRequestType.
     * 
     * @param servicePolicy
     */
    public void setServicePolicy(org.apache.axis.types.URI servicePolicy) {
        this.servicePolicy = servicePolicy;
    }


    /**
     * Gets the symmetricKeyAlgorithm value for this SkmGenKeyRequestType.
     * 
     * @return symmetricKeyAlgorithm
     */
    public com.safelayer.www.TWS.SymmetricKeyAlgorithmType getSymmetricKeyAlgorithm() {
        return symmetricKeyAlgorithm;
    }


    /**
     * Sets the symmetricKeyAlgorithm value for this SkmGenKeyRequestType.
     * 
     * @param symmetricKeyAlgorithm
     */
    public void setSymmetricKeyAlgorithm(com.safelayer.www.TWS.SymmetricKeyAlgorithmType symmetricKeyAlgorithm) {
        this.symmetricKeyAlgorithm = symmetricKeyAlgorithm;
    }


    /**
     * Gets the recipients value for this SkmGenKeyRequestType.
     * 
     * @return recipients
     */
    public com.safelayer.www.TWS.RecipientType[] getRecipients() {
        return recipients;
    }


    /**
     * Sets the recipients value for this SkmGenKeyRequestType.
     * 
     * @param recipients
     */
    public void setRecipients(com.safelayer.www.TWS.RecipientType[] recipients) {
        this.recipients = recipients;
    }


    /**
     * Gets the requestID value for this SkmGenKeyRequestType.
     * 
     * @return requestID
     */
    public java.lang.String getRequestID() {
        return requestID;
    }


    /**
     * Sets the requestID value for this SkmGenKeyRequestType.
     * 
     * @param requestID
     */
    public void setRequestID(java.lang.String requestID) {
        this.requestID = requestID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SkmGenKeyRequestType)) return false;
        SkmGenKeyRequestType other = (SkmGenKeyRequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.resource==null && other.getResource()==null) || 
             (this.resource!=null &&
              this.resource.equals(other.getResource()))) &&
            ((this.servicePolicy==null && other.getServicePolicy()==null) || 
             (this.servicePolicy!=null &&
              this.servicePolicy.equals(other.getServicePolicy()))) &&
            ((this.symmetricKeyAlgorithm==null && other.getSymmetricKeyAlgorithm()==null) || 
             (this.symmetricKeyAlgorithm!=null &&
              this.symmetricKeyAlgorithm.equals(other.getSymmetricKeyAlgorithm()))) &&
            ((this.recipients==null && other.getRecipients()==null) || 
             (this.recipients!=null &&
              java.util.Arrays.equals(this.recipients, other.getRecipients()))) &&
            ((this.requestID==null && other.getRequestID()==null) || 
             (this.requestID!=null &&
              this.requestID.equals(other.getRequestID())));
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
        if (getResource() != null) {
            _hashCode += getResource().hashCode();
        }
        if (getServicePolicy() != null) {
            _hashCode += getServicePolicy().hashCode();
        }
        if (getSymmetricKeyAlgorithm() != null) {
            _hashCode += getSymmetricKeyAlgorithm().hashCode();
        }
        if (getRecipients() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRecipients());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRecipients(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRequestID() != null) {
            _hashCode += getRequestID().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SkmGenKeyRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmGenKeyRequestType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("requestID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RequestID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("resource");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Resource"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servicePolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ServicePolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("symmetricKeyAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricKeyAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricKeyAlgorithmType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("recipients");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Recipients"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Recipients"));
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
