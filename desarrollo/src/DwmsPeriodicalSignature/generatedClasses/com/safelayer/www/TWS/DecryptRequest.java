/**
 * DecryptRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class DecryptRequest  implements java.io.Serializable {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs optionalInputs;

    private com.safelayer.www.TWS.EnvelopedObject envelopedObject;

    private java.lang.String requestID;  // attribute

    private org.apache.axis.types.URI profile;  // attribute

    public DecryptRequest() {
    }

    public DecryptRequest(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs optionalInputs,
           com.safelayer.www.TWS.EnvelopedObject envelopedObject,
           java.lang.String requestID,
           org.apache.axis.types.URI profile) {
           this.optionalInputs = optionalInputs;
           this.envelopedObject = envelopedObject;
           this.requestID = requestID;
           this.profile = profile;
    }


    /**
     * Gets the optionalInputs value for this DecryptRequest.
     * 
     * @return optionalInputs
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs getOptionalInputs() {
        return optionalInputs;
    }


    /**
     * Sets the optionalInputs value for this DecryptRequest.
     * 
     * @param optionalInputs
     */
    public void setOptionalInputs(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs optionalInputs) {
        this.optionalInputs = optionalInputs;
    }


    /**
     * Gets the envelopedObject value for this DecryptRequest.
     * 
     * @return envelopedObject
     */
    public com.safelayer.www.TWS.EnvelopedObject getEnvelopedObject() {
        return envelopedObject;
    }


    /**
     * Sets the envelopedObject value for this DecryptRequest.
     * 
     * @param envelopedObject
     */
    public void setEnvelopedObject(com.safelayer.www.TWS.EnvelopedObject envelopedObject) {
        this.envelopedObject = envelopedObject;
    }


    /**
     * Gets the requestID value for this DecryptRequest.
     * 
     * @return requestID
     */
    public java.lang.String getRequestID() {
        return requestID;
    }


    /**
     * Sets the requestID value for this DecryptRequest.
     * 
     * @param requestID
     */
    public void setRequestID(java.lang.String requestID) {
        this.requestID = requestID;
    }


    /**
     * Gets the profile value for this DecryptRequest.
     * 
     * @return profile
     */
    public org.apache.axis.types.URI getProfile() {
        return profile;
    }


    /**
     * Sets the profile value for this DecryptRequest.
     * 
     * @param profile
     */
    public void setProfile(org.apache.axis.types.URI profile) {
        this.profile = profile;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DecryptRequest)) return false;
        DecryptRequest other = (DecryptRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.optionalInputs==null && other.getOptionalInputs()==null) || 
             (this.optionalInputs!=null &&
              this.optionalInputs.equals(other.getOptionalInputs()))) &&
            ((this.envelopedObject==null && other.getEnvelopedObject()==null) || 
             (this.envelopedObject!=null &&
              this.envelopedObject.equals(other.getEnvelopedObject()))) &&
            ((this.requestID==null && other.getRequestID()==null) || 
             (this.requestID!=null &&
              this.requestID.equals(other.getRequestID()))) &&
            ((this.profile==null && other.getProfile()==null) || 
             (this.profile!=null &&
              this.profile.equals(other.getProfile())));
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
        if (getOptionalInputs() != null) {
            _hashCode += getOptionalInputs().hashCode();
        }
        if (getEnvelopedObject() != null) {
            _hashCode += getEnvelopedObject().hashCode();
        }
        if (getRequestID() != null) {
            _hashCode += getRequestID().hashCode();
        }
        if (getProfile() != null) {
            _hashCode += getProfile().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DecryptRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DecryptRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("requestID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RequestID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("profile");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Profile"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalInputs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "OptionalInputs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">OptionalInputs"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("envelopedObject");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EnvelopedObject"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EnvelopedObject"));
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
