/**
 * ErrorMsgBean.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts;

public class ErrorMsgBean  implements java.io.Serializable {
    private org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean dataHeaderBean;

    private org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.InfoMsgBean errorMsgBean;

    private byte[] other;

    public ErrorMsgBean() {
    }

    public ErrorMsgBean(
           org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean dataHeaderBean,
           org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.InfoMsgBean errorMsgBean,
           byte[] other) {
           this.dataHeaderBean = dataHeaderBean;
           this.errorMsgBean = errorMsgBean;
           this.other = other;
    }


    /**
     * Gets the dataHeaderBean value for this ErrorMsgBean.
     * 
     * @return dataHeaderBean
     */
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean getDataHeaderBean() {
        return dataHeaderBean;
    }


    /**
     * Sets the dataHeaderBean value for this ErrorMsgBean.
     * 
     * @param dataHeaderBean
     */
    public void setDataHeaderBean(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.DataHeaderBean dataHeaderBean) {
        this.dataHeaderBean = dataHeaderBean;
    }


    /**
     * Gets the errorMsgBean value for this ErrorMsgBean.
     * 
     * @return errorMsgBean
     */
    public org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.InfoMsgBean getErrorMsgBean() {
        return errorMsgBean;
    }


    /**
     * Sets the errorMsgBean value for this ErrorMsgBean.
     * 
     * @param errorMsgBean
     */
    public void setErrorMsgBean(org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts.InfoMsgBean errorMsgBean) {
        this.errorMsgBean = errorMsgBean;
    }


    /**
     * Gets the other value for this ErrorMsgBean.
     * 
     * @return other
     */
    public byte[] getOther() {
        return other;
    }


    /**
     * Sets the other value for this ErrorMsgBean.
     * 
     * @param other
     */
    public void setOther(byte[] other) {
        this.other = other;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ErrorMsgBean)) return false;
        ErrorMsgBean other = (ErrorMsgBean) obj;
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
            ((this.errorMsgBean==null && other.getErrorMsgBean()==null) || 
             (this.errorMsgBean!=null &&
              this.errorMsgBean.equals(other.getErrorMsgBean()))) &&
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
        if (getErrorMsgBean() != null) {
            _hashCode += getErrorMsgBean().hashCode();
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
        new org.apache.axis.description.TypeDesc(ErrorMsgBean.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "ErrorMsgBean"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dataHeaderBean");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "dataHeaderBean"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "DataHeaderBean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("errorMsgBean");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "errorMsgBean"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "InfoMsgBean"));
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
