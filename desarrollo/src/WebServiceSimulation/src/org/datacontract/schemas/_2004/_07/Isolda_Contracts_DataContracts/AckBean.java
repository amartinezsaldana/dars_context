/**
 * AckBean.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts;

public class AckBean  implements java.io.Serializable {
    private org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean dataHeaderBean;

    private java.lang.String suggestedCompletionTime;

    private java.lang.String ackDeliveryDate;

    private byte[] other;

    public AckBean() {
    }

    public AckBean(
           org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean dataHeaderBean,
           java.lang.String suggestedCompletionTime,
           java.lang.String ackDeliveryDate,
           byte[] other) {
           this.dataHeaderBean = dataHeaderBean;
           this.suggestedCompletionTime = suggestedCompletionTime;
           this.ackDeliveryDate = ackDeliveryDate;
           this.other = other;
    }


    /**
     * Gets the dataHeaderBean value for this AckBean.
     * 
     * @return dataHeaderBean
     */
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean getDataHeaderBean() {
        return dataHeaderBean;
    }


    /**
     * Sets the dataHeaderBean value for this AckBean.
     * 
     * @param dataHeaderBean
     */
    public void setDataHeaderBean(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean dataHeaderBean) {
        this.dataHeaderBean = dataHeaderBean;
    }


    /**
     * Gets the suggestedCompletionTime value for this AckBean.
     * 
     * @return suggestedCompletionTime
     */
    public java.lang.String getSuggestedCompletionTime() {
        return suggestedCompletionTime;
    }


    /**
     * Sets the suggestedCompletionTime value for this AckBean.
     * 
     * @param suggestedCompletionTime
     */
    public void setSuggestedCompletionTime(java.lang.String suggestedCompletionTime) {
        this.suggestedCompletionTime = suggestedCompletionTime;
    }


    /**
     * Gets the ackDeliveryDate value for this AckBean.
     * 
     * @return ackDeliveryDate
     */
    public java.lang.String getAckDeliveryDate() {
        return ackDeliveryDate;
    }


    /**
     * Sets the ackDeliveryDate value for this AckBean.
     * 
     * @param ackDeliveryDate
     */
    public void setAckDeliveryDate(java.lang.String ackDeliveryDate) {
        this.ackDeliveryDate = ackDeliveryDate;
    }


    /**
     * Gets the other value for this AckBean.
     * 
     * @return other
     */
    public byte[] getOther() {
        return other;
    }


    /**
     * Sets the other value for this AckBean.
     * 
     * @param other
     */
    public void setOther(byte[] other) {
        this.other = other;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AckBean)) return false;
        AckBean other = (AckBean) obj;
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
            ((this.suggestedCompletionTime==null && other.getSuggestedCompletionTime()==null) || 
             (this.suggestedCompletionTime!=null &&
              this.suggestedCompletionTime.equals(other.getSuggestedCompletionTime()))) &&
            ((this.ackDeliveryDate==null && other.getAckDeliveryDate()==null) || 
             (this.ackDeliveryDate!=null &&
              this.ackDeliveryDate.equals(other.getAckDeliveryDate()))) &&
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
        if (getSuggestedCompletionTime() != null) {
            _hashCode += getSuggestedCompletionTime().hashCode();
        }
        if (getAckDeliveryDate() != null) {
            _hashCode += getAckDeliveryDate().hashCode();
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
        new org.apache.axis.description.TypeDesc(AckBean.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "AckBean"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dataHeaderBean");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "dataHeaderBean"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "DataHeaderBean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("suggestedCompletionTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "suggestedCompletionTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ackDeliveryDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ackDeliveryDate"));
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
