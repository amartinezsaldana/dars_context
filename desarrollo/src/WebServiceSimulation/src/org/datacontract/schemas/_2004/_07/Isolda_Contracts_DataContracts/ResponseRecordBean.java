/**
 * ResponseRecordBean.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts;

public class ResponseRecordBean  implements java.io.Serializable {
    private java.lang.Integer recordNumber;

    private org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.InfoMsgBean aditionalInfo;

    private org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AdditionalAttachmentBean[] additionalAttachmentList;

    public ResponseRecordBean() {
    }

    public ResponseRecordBean(
           java.lang.Integer recordNumber,
           org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.InfoMsgBean aditionalInfo,
           org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AdditionalAttachmentBean[] additionalAttachmentList) {
           this.recordNumber = recordNumber;
           this.aditionalInfo = aditionalInfo;
           this.additionalAttachmentList = additionalAttachmentList;
    }


    /**
     * Gets the recordNumber value for this ResponseRecordBean.
     * 
     * @return recordNumber
     */
    public java.lang.Integer getRecordNumber() {
        return recordNumber;
    }


    /**
     * Sets the recordNumber value for this ResponseRecordBean.
     * 
     * @param recordNumber
     */
    public void setRecordNumber(java.lang.Integer recordNumber) {
        this.recordNumber = recordNumber;
    }


    /**
     * Gets the aditionalInfo value for this ResponseRecordBean.
     * 
     * @return aditionalInfo
     */
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.InfoMsgBean getAditionalInfo() {
        return aditionalInfo;
    }


    /**
     * Sets the aditionalInfo value for this ResponseRecordBean.
     * 
     * @param aditionalInfo
     */
    public void setAditionalInfo(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.InfoMsgBean aditionalInfo) {
        this.aditionalInfo = aditionalInfo;
    }


    /**
     * Gets the additionalAttachmentList value for this ResponseRecordBean.
     * 
     * @return additionalAttachmentList
     */
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AdditionalAttachmentBean[] getAdditionalAttachmentList() {
        return additionalAttachmentList;
    }


    /**
     * Sets the additionalAttachmentList value for this ResponseRecordBean.
     * 
     * @param additionalAttachmentList
     */
    public void setAdditionalAttachmentList(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.AdditionalAttachmentBean[] additionalAttachmentList) {
        this.additionalAttachmentList = additionalAttachmentList;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ResponseRecordBean)) return false;
        ResponseRecordBean other = (ResponseRecordBean) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.recordNumber==null && other.getRecordNumber()==null) || 
             (this.recordNumber!=null &&
              this.recordNumber.equals(other.getRecordNumber()))) &&
            ((this.aditionalInfo==null && other.getAditionalInfo()==null) || 
             (this.aditionalInfo!=null &&
              this.aditionalInfo.equals(other.getAditionalInfo()))) &&
            ((this.additionalAttachmentList==null && other.getAdditionalAttachmentList()==null) || 
             (this.additionalAttachmentList!=null &&
              java.util.Arrays.equals(this.additionalAttachmentList, other.getAdditionalAttachmentList())));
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
        if (getRecordNumber() != null) {
            _hashCode += getRecordNumber().hashCode();
        }
        if (getAditionalInfo() != null) {
            _hashCode += getAditionalInfo().hashCode();
        }
        if (getAdditionalAttachmentList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdditionalAttachmentList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdditionalAttachmentList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ResponseRecordBean.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseRecordBean"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("recordNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "recordNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("aditionalInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "aditionalInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "InfoMsgBean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalAttachmentList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "additionalAttachmentList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "AdditionalAttachmentBean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        elemField.setItemQName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "AdditionalAttachmentBean"));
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
