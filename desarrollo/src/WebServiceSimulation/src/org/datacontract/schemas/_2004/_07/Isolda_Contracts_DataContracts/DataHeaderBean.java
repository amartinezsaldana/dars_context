/**
 * DataHeaderBean.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts;

public class DataHeaderBean  implements java.io.Serializable {
    private java.lang.String leaId;

    private java.lang.String idNum;

    private java.lang.String CSP;

    private java.lang.String catalogueRequestId;

    private java.lang.String creationDate;

    public DataHeaderBean() {
    }

    public DataHeaderBean(
           java.lang.String leaId,
           java.lang.String idNum,
           java.lang.String CSP,
           java.lang.String catalogueRequestId,
           java.lang.String creationDate) {
           this.leaId = leaId;
           this.idNum = idNum;
           this.CSP = CSP;
           this.catalogueRequestId = catalogueRequestId;
           this.creationDate = creationDate;
    }


    /**
     * Gets the leaId value for this DataHeaderBean.
     * 
     * @return leaId
     */
    public java.lang.String getLeaId() {
        return leaId;
    }


    /**
     * Sets the leaId value for this DataHeaderBean.
     * 
     * @param leaId
     */
    public void setLeaId(java.lang.String leaId) {
        this.leaId = leaId;
    }


    /**
     * Gets the idNum value for this DataHeaderBean.
     * 
     * @return idNum
     */
    public java.lang.String getIdNum() {
        return idNum;
    }


    /**
     * Sets the idNum value for this DataHeaderBean.
     * 
     * @param idNum
     */
    public void setIdNum(java.lang.String idNum) {
        this.idNum = idNum;
    }


    /**
     * Gets the CSP value for this DataHeaderBean.
     * 
     * @return CSP
     */
    public java.lang.String getCSP() {
        return CSP;
    }


    /**
     * Sets the CSP value for this DataHeaderBean.
     * 
     * @param CSP
     */
    public void setCSP(java.lang.String CSP) {
        this.CSP = CSP;
    }


    /**
     * Gets the catalogueRequestId value for this DataHeaderBean.
     * 
     * @return catalogueRequestId
     */
    public java.lang.String getCatalogueRequestId() {
        return catalogueRequestId;
    }


    /**
     * Sets the catalogueRequestId value for this DataHeaderBean.
     * 
     * @param catalogueRequestId
     */
    public void setCatalogueRequestId(java.lang.String catalogueRequestId) {
        this.catalogueRequestId = catalogueRequestId;
    }


    /**
     * Gets the creationDate value for this DataHeaderBean.
     * 
     * @return creationDate
     */
    public java.lang.String getCreationDate() {
        return creationDate;
    }


    /**
     * Sets the creationDate value for this DataHeaderBean.
     * 
     * @param creationDate
     */
    public void setCreationDate(java.lang.String creationDate) {
        this.creationDate = creationDate;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DataHeaderBean)) return false;
        DataHeaderBean other = (DataHeaderBean) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.leaId==null && other.getLeaId()==null) || 
             (this.leaId!=null &&
              this.leaId.equals(other.getLeaId()))) &&
            ((this.idNum==null && other.getIdNum()==null) || 
             (this.idNum!=null &&
              this.idNum.equals(other.getIdNum()))) &&
            ((this.CSP==null && other.getCSP()==null) || 
             (this.CSP!=null &&
              this.CSP.equals(other.getCSP()))) &&
            ((this.catalogueRequestId==null && other.getCatalogueRequestId()==null) || 
             (this.catalogueRequestId!=null &&
              this.catalogueRequestId.equals(other.getCatalogueRequestId()))) &&
            ((this.creationDate==null && other.getCreationDate()==null) || 
             (this.creationDate!=null &&
              this.creationDate.equals(other.getCreationDate())));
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
        if (getLeaId() != null) {
            _hashCode += getLeaId().hashCode();
        }
        if (getIdNum() != null) {
            _hashCode += getIdNum().hashCode();
        }
        if (getCSP() != null) {
            _hashCode += getCSP().hashCode();
        }
        if (getCatalogueRequestId() != null) {
            _hashCode += getCatalogueRequestId().hashCode();
        }
        if (getCreationDate() != null) {
            _hashCode += getCreationDate().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DataHeaderBean.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "DataHeaderBean"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("leaId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "leaId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("idNum");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "idNum"));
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
        elemField.setFieldName("catalogueRequestId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "catalogueRequestId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("creationDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "creationDate"));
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
