/**
 * SkmDeleteKeysRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SkmDeleteKeysRequestType  implements java.io.Serializable {
    private org.apache.axis.types.URI servicePolicy;

    private java.lang.String[] keyIds;

    private java.lang.String requestID;  // attribute

    public SkmDeleteKeysRequestType() {
    }

    public SkmDeleteKeysRequestType(
           org.apache.axis.types.URI servicePolicy,
           java.lang.String[] keyIds,
           java.lang.String requestID) {
           this.servicePolicy = servicePolicy;
           this.keyIds = keyIds;
           this.requestID = requestID;
    }


    /**
     * Gets the servicePolicy value for this SkmDeleteKeysRequestType.
     * 
     * @return servicePolicy
     */
    public org.apache.axis.types.URI getServicePolicy() {
        return servicePolicy;
    }


    /**
     * Sets the servicePolicy value for this SkmDeleteKeysRequestType.
     * 
     * @param servicePolicy
     */
    public void setServicePolicy(org.apache.axis.types.URI servicePolicy) {
        this.servicePolicy = servicePolicy;
    }


    /**
     * Gets the keyIds value for this SkmDeleteKeysRequestType.
     * 
     * @return keyIds
     */
    public java.lang.String[] getKeyIds() {
        return keyIds;
    }


    /**
     * Sets the keyIds value for this SkmDeleteKeysRequestType.
     * 
     * @param keyIds
     */
    public void setKeyIds(java.lang.String[] keyIds) {
        this.keyIds = keyIds;
    }


    /**
     * Gets the requestID value for this SkmDeleteKeysRequestType.
     * 
     * @return requestID
     */
    public java.lang.String getRequestID() {
        return requestID;
    }


    /**
     * Sets the requestID value for this SkmDeleteKeysRequestType.
     * 
     * @param requestID
     */
    public void setRequestID(java.lang.String requestID) {
        this.requestID = requestID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SkmDeleteKeysRequestType)) return false;
        SkmDeleteKeysRequestType other = (SkmDeleteKeysRequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.servicePolicy==null && other.getServicePolicy()==null) || 
             (this.servicePolicy!=null &&
              this.servicePolicy.equals(other.getServicePolicy()))) &&
            ((this.keyIds==null && other.getKeyIds()==null) || 
             (this.keyIds!=null &&
              java.util.Arrays.equals(this.keyIds, other.getKeyIds()))) &&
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
        if (getServicePolicy() != null) {
            _hashCode += getServicePolicy().hashCode();
        }
        if (getKeyIds() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getKeyIds());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getKeyIds(), i);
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
        new org.apache.axis.description.TypeDesc(SkmDeleteKeysRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmDeleteKeysRequestType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("requestID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RequestID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servicePolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ServicePolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyIds");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyIds"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">KeyIds"));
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
