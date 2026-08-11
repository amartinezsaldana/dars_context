/**
 * DscExportRequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class DscExportRequestType  implements java.io.Serializable {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs optionalInputs;

    private java.lang.String archiveReferenceID;

    private org.apache.axis.types.URI archiveReference;

    private java.lang.String requestID;  // attribute

    public DscExportRequestType() {
    }

    public DscExportRequestType(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs optionalInputs,
           java.lang.String archiveReferenceID,
           org.apache.axis.types.URI archiveReference,
           java.lang.String requestID) {
           this.optionalInputs = optionalInputs;
           this.archiveReferenceID = archiveReferenceID;
           this.archiveReference = archiveReference;
           this.requestID = requestID;
    }


    /**
     * Gets the optionalInputs value for this DscExportRequestType.
     * 
     * @return optionalInputs
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs getOptionalInputs() {
        return optionalInputs;
    }


    /**
     * Sets the optionalInputs value for this DscExportRequestType.
     * 
     * @param optionalInputs
     */
    public void setOptionalInputs(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs optionalInputs) {
        this.optionalInputs = optionalInputs;
    }


    /**
     * Gets the archiveReferenceID value for this DscExportRequestType.
     * 
     * @return archiveReferenceID
     */
    public java.lang.String getArchiveReferenceID() {
        return archiveReferenceID;
    }


    /**
     * Sets the archiveReferenceID value for this DscExportRequestType.
     * 
     * @param archiveReferenceID
     */
    public void setArchiveReferenceID(java.lang.String archiveReferenceID) {
        this.archiveReferenceID = archiveReferenceID;
    }


    /**
     * Gets the archiveReference value for this DscExportRequestType.
     * 
     * @return archiveReference
     */
    public org.apache.axis.types.URI getArchiveReference() {
        return archiveReference;
    }


    /**
     * Sets the archiveReference value for this DscExportRequestType.
     * 
     * @param archiveReference
     */
    public void setArchiveReference(org.apache.axis.types.URI archiveReference) {
        this.archiveReference = archiveReference;
    }


    /**
     * Gets the requestID value for this DscExportRequestType.
     * 
     * @return requestID
     */
    public java.lang.String getRequestID() {
        return requestID;
    }


    /**
     * Sets the requestID value for this DscExportRequestType.
     * 
     * @param requestID
     */
    public void setRequestID(java.lang.String requestID) {
        this.requestID = requestID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DscExportRequestType)) return false;
        DscExportRequestType other = (DscExportRequestType) obj;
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
            ((this.archiveReferenceID==null && other.getArchiveReferenceID()==null) || 
             (this.archiveReferenceID!=null &&
              this.archiveReferenceID.equals(other.getArchiveReferenceID()))) &&
            ((this.archiveReference==null && other.getArchiveReference()==null) || 
             (this.archiveReference!=null &&
              this.archiveReference.equals(other.getArchiveReference()))) &&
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
        if (getOptionalInputs() != null) {
            _hashCode += getOptionalInputs().hashCode();
        }
        if (getArchiveReferenceID() != null) {
            _hashCode += getArchiveReferenceID().hashCode();
        }
        if (getArchiveReference() != null) {
            _hashCode += getArchiveReference().hashCode();
        }
        if (getRequestID() != null) {
            _hashCode += getRequestID().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DscExportRequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscExportRequestType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("requestID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RequestID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalInputs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "OptionalInputs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">OptionalInputs"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("archiveReferenceID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchiveReferenceID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("archiveReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchiveReference"));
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
