/**
 * ResponseDataHeader.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts;

public class ResponseDataHeader  implements java.io.Serializable {
    private java.lang.String dataType;

    private java.lang.String data;

    private java.lang.String catalogueRequestId;

    private java.lang.String CSP;

    private java.lang.String AP;

    private java.lang.String status;

    public ResponseDataHeader() {
    }

    public ResponseDataHeader(
           java.lang.String dataType,
           java.lang.String data,
           java.lang.String catalogueRequestId,
           java.lang.String CSP,
           java.lang.String AP,
           java.lang.String status) {
           this.dataType = dataType;
           this.data = data;
           this.catalogueRequestId = catalogueRequestId;
           this.CSP = CSP;
           this.AP = AP;
           this.status = status;
    }


    /**
     * Gets the dataType value for this ResponseDataHeader.
     * 
     * @return dataType
     */
    public java.lang.String getDataType() {
        return dataType;
    }


    /**
     * Sets the dataType value for this ResponseDataHeader.
     * 
     * @param dataType
     */
    public void setDataType(java.lang.String dataType) {
        this.dataType = dataType;
    }


    /**
     * Gets the data value for this ResponseDataHeader.
     * 
     * @return data
     */
    public java.lang.String getData() {
        return data;
    }


    /**
     * Sets the data value for this ResponseDataHeader.
     * 
     * @param data
     */
    public void setData(java.lang.String data) {
        this.data = data;
    }


    /**
     * Gets the catalogueRequestId value for this ResponseDataHeader.
     * 
     * @return catalogueRequestId
     */
    public java.lang.String getCatalogueRequestId() {
        return catalogueRequestId;
    }


    /**
     * Sets the catalogueRequestId value for this ResponseDataHeader.
     * 
     * @param catalogueRequestId
     */
    public void setCatalogueRequestId(java.lang.String catalogueRequestId) {
        this.catalogueRequestId = catalogueRequestId;
    }


    /**
     * Gets the CSP value for this ResponseDataHeader.
     * 
     * @return CSP
     */
    public java.lang.String getCSP() {
        return CSP;
    }


    /**
     * Sets the CSP value for this ResponseDataHeader.
     * 
     * @param CSP
     */
    public void setCSP(java.lang.String CSP) {
        this.CSP = CSP;
    }


    /**
     * Gets the AP value for this ResponseDataHeader.
     * 
     * @return AP
     */
    public java.lang.String getAP() {
        return AP;
    }


    /**
     * Sets the AP value for this ResponseDataHeader.
     * 
     * @param AP
     */
    public void setAP(java.lang.String AP) {
        this.AP = AP;
    }


    /**
     * Gets the status value for this ResponseDataHeader.
     * 
     * @return status
     */
    public java.lang.String getStatus() {
        return status;
    }


    /**
     * Sets the status value for this ResponseDataHeader.
     * 
     * @param status
     */
    public void setStatus(java.lang.String status) {
        this.status = status;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ResponseDataHeader)) return false;
        ResponseDataHeader other = (ResponseDataHeader) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.dataType==null && other.getDataType()==null) || 
             (this.dataType!=null &&
              this.dataType.equals(other.getDataType()))) &&
            ((this.data==null && other.getData()==null) || 
             (this.data!=null &&
              this.data.equals(other.getData()))) &&
            ((this.catalogueRequestId==null && other.getCatalogueRequestId()==null) || 
             (this.catalogueRequestId!=null &&
              this.catalogueRequestId.equals(other.getCatalogueRequestId()))) &&
            ((this.CSP==null && other.getCSP()==null) || 
             (this.CSP!=null &&
              this.CSP.equals(other.getCSP()))) &&
            ((this.AP==null && other.getAP()==null) || 
             (this.AP!=null &&
              this.AP.equals(other.getAP()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus())));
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
        if (getDataType() != null) {
            _hashCode += getDataType().hashCode();
        }
        if (getData() != null) {
            _hashCode += getData().hashCode();
        }
        if (getCatalogueRequestId() != null) {
            _hashCode += getCatalogueRequestId().hashCode();
        }
        if (getCSP() != null) {
            _hashCode += getCSP().hashCode();
        }
        if (getAP() != null) {
            _hashCode += getAP().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ResponseDataHeader.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseDataHeader"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dataType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "dataType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("data");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "data"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("catalogueRequestId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "catalogueRequestId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("CSP");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "CSP"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("AP");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "AP"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "status"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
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
