/**
 * DecryptResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class DecryptResponse  implements java.io.Serializable {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalOutputs optionalOutputs;

    private com.safelayer.www.TWS.OutputDocuments outputDocuments;

    private java.lang.String requestID;  // attribute

    private org.apache.axis.types.URI profile;  // attribute

    public DecryptResponse() {
    }

    public DecryptResponse(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalOutputs optionalOutputs,
           com.safelayer.www.TWS.OutputDocuments outputDocuments,
           java.lang.String requestID,
           org.apache.axis.types.URI profile) {
           this.result = result;
           this.optionalOutputs = optionalOutputs;
           this.outputDocuments = outputDocuments;
           this.requestID = requestID;
           this.profile = profile;
    }


    /**
     * Gets the result value for this DecryptResponse.
     * 
     * @return result
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result getResult() {
        return result;
    }


    /**
     * Sets the result value for this DecryptResponse.
     * 
     * @param result
     */
    public void setResult(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result) {
        this.result = result;
    }


    /**
     * Gets the optionalOutputs value for this DecryptResponse.
     * 
     * @return optionalOutputs
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalOutputs getOptionalOutputs() {
        return optionalOutputs;
    }


    /**
     * Sets the optionalOutputs value for this DecryptResponse.
     * 
     * @param optionalOutputs
     */
    public void setOptionalOutputs(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalOutputs optionalOutputs) {
        this.optionalOutputs = optionalOutputs;
    }


    /**
     * Gets the outputDocuments value for this DecryptResponse.
     * 
     * @return outputDocuments
     */
    public com.safelayer.www.TWS.OutputDocuments getOutputDocuments() {
        return outputDocuments;
    }


    /**
     * Sets the outputDocuments value for this DecryptResponse.
     * 
     * @param outputDocuments
     */
    public void setOutputDocuments(com.safelayer.www.TWS.OutputDocuments outputDocuments) {
        this.outputDocuments = outputDocuments;
    }


    /**
     * Gets the requestID value for this DecryptResponse.
     * 
     * @return requestID
     */
    public java.lang.String getRequestID() {
        return requestID;
    }


    /**
     * Sets the requestID value for this DecryptResponse.
     * 
     * @param requestID
     */
    public void setRequestID(java.lang.String requestID) {
        this.requestID = requestID;
    }


    /**
     * Gets the profile value for this DecryptResponse.
     * 
     * @return profile
     */
    public org.apache.axis.types.URI getProfile() {
        return profile;
    }


    /**
     * Sets the profile value for this DecryptResponse.
     * 
     * @param profile
     */
    public void setProfile(org.apache.axis.types.URI profile) {
        this.profile = profile;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DecryptResponse)) return false;
        DecryptResponse other = (DecryptResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.result==null && other.getResult()==null) || 
             (this.result!=null &&
              this.result.equals(other.getResult()))) &&
            ((this.optionalOutputs==null && other.getOptionalOutputs()==null) || 
             (this.optionalOutputs!=null &&
              this.optionalOutputs.equals(other.getOptionalOutputs()))) &&
            ((this.outputDocuments==null && other.getOutputDocuments()==null) || 
             (this.outputDocuments!=null &&
              this.outputDocuments.equals(other.getOutputDocuments()))) &&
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
        if (getResult() != null) {
            _hashCode += getResult().hashCode();
        }
        if (getOptionalOutputs() != null) {
            _hashCode += getOptionalOutputs().hashCode();
        }
        if (getOutputDocuments() != null) {
            _hashCode += getOutputDocuments().hashCode();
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
        new org.apache.axis.description.TypeDesc(DecryptResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DecryptResponse"));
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
        elemField.setFieldName("result");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Result"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Result"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalOutputs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "OptionalOutputs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">OptionalOutputs"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("outputDocuments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "OutputDocuments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">OutputDocuments"));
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
