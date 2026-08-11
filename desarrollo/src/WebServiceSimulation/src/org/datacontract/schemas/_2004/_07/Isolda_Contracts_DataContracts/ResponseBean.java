/**
 * ResponseBean.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts;

public class ResponseBean  implements java.io.Serializable {
    private org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean dataHeaderBean;

    private org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.StatusBean statusBean;

    private org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseRecordBean responseContent;

    private java.lang.String resDeliveryDate;

    private byte[] other;

    public ResponseBean() {
    }

    public ResponseBean(
           org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean dataHeaderBean,
           org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.StatusBean statusBean,
           org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseRecordBean responseContent,
           java.lang.String resDeliveryDate,
           byte[] other) {
           this.dataHeaderBean = dataHeaderBean;
           this.statusBean = statusBean;
           this.responseContent = responseContent;
           this.resDeliveryDate = resDeliveryDate;
           this.other = other;
    }


    /**
     * Gets the dataHeaderBean value for this ResponseBean.
     * 
     * @return dataHeaderBean
     */
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean getDataHeaderBean() {
        return dataHeaderBean;
    }


    /**
     * Sets the dataHeaderBean value for this ResponseBean.
     * 
     * @param dataHeaderBean
     */
    public void setDataHeaderBean(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean dataHeaderBean) {
        this.dataHeaderBean = dataHeaderBean;
    }


    /**
     * Gets the statusBean value for this ResponseBean.
     * 
     * @return statusBean
     */
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.StatusBean getStatusBean() {
        return statusBean;
    }


    /**
     * Sets the statusBean value for this ResponseBean.
     * 
     * @param statusBean
     */
    public void setStatusBean(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.StatusBean statusBean) {
        this.statusBean = statusBean;
    }


    /**
     * Gets the responseContent value for this ResponseBean.
     * 
     * @return responseContent
     */
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseRecordBean getResponseContent() {
        return responseContent;
    }


    /**
     * Sets the responseContent value for this ResponseBean.
     * 
     * @param responseContent
     */
    public void setResponseContent(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.ResponseRecordBean responseContent) {
        this.responseContent = responseContent;
    }


    /**
     * Gets the resDeliveryDate value for this ResponseBean.
     * 
     * @return resDeliveryDate
     */
    public java.lang.String getResDeliveryDate() {
        return resDeliveryDate;
    }


    /**
     * Sets the resDeliveryDate value for this ResponseBean.
     * 
     * @param resDeliveryDate
     */
    public void setResDeliveryDate(java.lang.String resDeliveryDate) {
        this.resDeliveryDate = resDeliveryDate;
    }


    /**
     * Gets the other value for this ResponseBean.
     * 
     * @return other
     */
    public byte[] getOther() {
        return other;
    }


    /**
     * Sets the other value for this ResponseBean.
     * 
     * @param other
     */
    public void setOther(byte[] other) {
        this.other = other;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ResponseBean)) return false;
        ResponseBean other = (ResponseBean) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.dataHeaderBean==null && other.getDataHeaderBean()==null) || 
             (this.dataHeaderBean!=null &&
              this.dataHeaderBean.equals(other.getDataHeaderBean()))) &&
            ((this.statusBean==null && other.getStatusBean()==null) || 
             (this.statusBean!=null &&
              this.statusBean.equals(other.getStatusBean()))) &&
            ((this.responseContent==null && other.getResponseContent()==null) || 
             (this.responseContent!=null &&
              this.responseContent.equals(other.getResponseContent()))) &&
            ((this.resDeliveryDate==null && other.getResDeliveryDate()==null) || 
             (this.resDeliveryDate!=null &&
              this.resDeliveryDate.equals(other.getResDeliveryDate()))) &&
            ((this.other==null && other.getOther()==null) || 
             (this.other!=null &&
              java.util.Arrays.equals(this.other, other.getOther())));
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
        if (getDataHeaderBean() != null) {
            _hashCode += getDataHeaderBean().hashCode();
        }
        if (getStatusBean() != null) {
            _hashCode += getStatusBean().hashCode();
        }
        if (getResponseContent() != null) {
            _hashCode += getResponseContent().hashCode();
        }
        if (getResDeliveryDate() != null) {
            _hashCode += getResDeliveryDate().hashCode();
        }
        if (getOther() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOther());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOther(), i);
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
        new org.apache.axis.description.TypeDesc(ResponseBean.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseBean"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dataHeaderBean");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "dataHeaderBean"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "DataHeaderBean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("statusBean");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "statusBean"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "StatusBean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("responseContent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "responseContent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ResponseRecordBean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("resDeliveryDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "resDeliveryDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("other");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "other"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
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
