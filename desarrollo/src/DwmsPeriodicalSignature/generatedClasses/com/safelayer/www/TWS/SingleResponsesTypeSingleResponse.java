/**
 * SingleResponsesTypeSingleResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SingleResponsesTypeSingleResponse  implements java.io.Serializable {
    private com.safelayer.www.TWS.Base64Binary certID;

    private com.safelayer.www.TWS.CertStatusType certStatus;

    private java.util.Calendar thisUpdate;

    private java.util.Calendar nextUpdate;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType singleExtensions;

    public SingleResponsesTypeSingleResponse() {
    }

    public SingleResponsesTypeSingleResponse(
           com.safelayer.www.TWS.Base64Binary certID,
           com.safelayer.www.TWS.CertStatusType certStatus,
           java.util.Calendar thisUpdate,
           java.util.Calendar nextUpdate,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType singleExtensions) {
           this.certID = certID;
           this.certStatus = certStatus;
           this.thisUpdate = thisUpdate;
           this.nextUpdate = nextUpdate;
           this.singleExtensions = singleExtensions;
    }


    /**
     * Gets the certID value for this SingleResponsesTypeSingleResponse.
     * 
     * @return certID
     */
    public com.safelayer.www.TWS.Base64Binary getCertID() {
        return certID;
    }


    /**
     * Sets the certID value for this SingleResponsesTypeSingleResponse.
     * 
     * @param certID
     */
    public void setCertID(com.safelayer.www.TWS.Base64Binary certID) {
        this.certID = certID;
    }


    /**
     * Gets the certStatus value for this SingleResponsesTypeSingleResponse.
     * 
     * @return certStatus
     */
    public com.safelayer.www.TWS.CertStatusType getCertStatus() {
        return certStatus;
    }


    /**
     * Sets the certStatus value for this SingleResponsesTypeSingleResponse.
     * 
     * @param certStatus
     */
    public void setCertStatus(com.safelayer.www.TWS.CertStatusType certStatus) {
        this.certStatus = certStatus;
    }


    /**
     * Gets the thisUpdate value for this SingleResponsesTypeSingleResponse.
     * 
     * @return thisUpdate
     */
    public java.util.Calendar getThisUpdate() {
        return thisUpdate;
    }


    /**
     * Sets the thisUpdate value for this SingleResponsesTypeSingleResponse.
     * 
     * @param thisUpdate
     */
    public void setThisUpdate(java.util.Calendar thisUpdate) {
        this.thisUpdate = thisUpdate;
    }


    /**
     * Gets the nextUpdate value for this SingleResponsesTypeSingleResponse.
     * 
     * @return nextUpdate
     */
    public java.util.Calendar getNextUpdate() {
        return nextUpdate;
    }


    /**
     * Sets the nextUpdate value for this SingleResponsesTypeSingleResponse.
     * 
     * @param nextUpdate
     */
    public void setNextUpdate(java.util.Calendar nextUpdate) {
        this.nextUpdate = nextUpdate;
    }


    /**
     * Gets the singleExtensions value for this SingleResponsesTypeSingleResponse.
     * 
     * @return singleExtensions
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType getSingleExtensions() {
        return singleExtensions;
    }


    /**
     * Sets the singleExtensions value for this SingleResponsesTypeSingleResponse.
     * 
     * @param singleExtensions
     */
    public void setSingleExtensions(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType singleExtensions) {
        this.singleExtensions = singleExtensions;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SingleResponsesTypeSingleResponse)) return false;
        SingleResponsesTypeSingleResponse other = (SingleResponsesTypeSingleResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.certID==null && other.getCertID()==null) || 
             (this.certID!=null &&
              this.certID.equals(other.getCertID()))) &&
            ((this.certStatus==null && other.getCertStatus()==null) || 
             (this.certStatus!=null &&
              this.certStatus.equals(other.getCertStatus()))) &&
            ((this.thisUpdate==null && other.getThisUpdate()==null) || 
             (this.thisUpdate!=null &&
              this.thisUpdate.equals(other.getThisUpdate()))) &&
            ((this.nextUpdate==null && other.getNextUpdate()==null) || 
             (this.nextUpdate!=null &&
              this.nextUpdate.equals(other.getNextUpdate()))) &&
            ((this.singleExtensions==null && other.getSingleExtensions()==null) || 
             (this.singleExtensions!=null &&
              this.singleExtensions.equals(other.getSingleExtensions())));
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
        if (getCertID() != null) {
            _hashCode += getCertID().hashCode();
        }
        if (getCertStatus() != null) {
            _hashCode += getCertStatus().hashCode();
        }
        if (getThisUpdate() != null) {
            _hashCode += getThisUpdate().hashCode();
        }
        if (getNextUpdate() != null) {
            _hashCode += getNextUpdate().hashCode();
        }
        if (getSingleExtensions() != null) {
            _hashCode += getSingleExtensions().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SingleResponsesTypeSingleResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SingleResponsesType>SingleResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certStatus");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certStatus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certStatusType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("thisUpdate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "thisUpdate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nextUpdate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "nextUpdate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("singleExtensions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "singleExtensions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "AnyType"));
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
