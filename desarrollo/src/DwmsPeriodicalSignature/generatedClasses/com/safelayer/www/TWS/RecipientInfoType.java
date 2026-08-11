/**
 * RecipientInfoType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class RecipientInfoType  implements java.io.Serializable {
    private com.safelayer.www.TWS.RecipientType recipient;

    private com.safelayer.www.TWS.AsymmetricAlgorithmType KEAlgorithm;

    private com.safelayer.www.TWS.SymmetricAlgorithmType CEAlgorithm;

    public RecipientInfoType() {
    }

    public RecipientInfoType(
           com.safelayer.www.TWS.RecipientType recipient,
           com.safelayer.www.TWS.AsymmetricAlgorithmType KEAlgorithm,
           com.safelayer.www.TWS.SymmetricAlgorithmType CEAlgorithm) {
           this.recipient = recipient;
           this.KEAlgorithm = KEAlgorithm;
           this.CEAlgorithm = CEAlgorithm;
    }


    /**
     * Gets the recipient value for this RecipientInfoType.
     * 
     * @return recipient
     */
    public com.safelayer.www.TWS.RecipientType getRecipient() {
        return recipient;
    }


    /**
     * Sets the recipient value for this RecipientInfoType.
     * 
     * @param recipient
     */
    public void setRecipient(com.safelayer.www.TWS.RecipientType recipient) {
        this.recipient = recipient;
    }


    /**
     * Gets the KEAlgorithm value for this RecipientInfoType.
     * 
     * @return KEAlgorithm
     */
    public com.safelayer.www.TWS.AsymmetricAlgorithmType getKEAlgorithm() {
        return KEAlgorithm;
    }


    /**
     * Sets the KEAlgorithm value for this RecipientInfoType.
     * 
     * @param KEAlgorithm
     */
    public void setKEAlgorithm(com.safelayer.www.TWS.AsymmetricAlgorithmType KEAlgorithm) {
        this.KEAlgorithm = KEAlgorithm;
    }


    /**
     * Gets the CEAlgorithm value for this RecipientInfoType.
     * 
     * @return CEAlgorithm
     */
    public com.safelayer.www.TWS.SymmetricAlgorithmType getCEAlgorithm() {
        return CEAlgorithm;
    }


    /**
     * Sets the CEAlgorithm value for this RecipientInfoType.
     * 
     * @param CEAlgorithm
     */
    public void setCEAlgorithm(com.safelayer.www.TWS.SymmetricAlgorithmType CEAlgorithm) {
        this.CEAlgorithm = CEAlgorithm;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RecipientInfoType)) return false;
        RecipientInfoType other = (RecipientInfoType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.recipient==null && other.getRecipient()==null) || 
             (this.recipient!=null &&
              this.recipient.equals(other.getRecipient()))) &&
            ((this.KEAlgorithm==null && other.getKEAlgorithm()==null) || 
             (this.KEAlgorithm!=null &&
              this.KEAlgorithm.equals(other.getKEAlgorithm()))) &&
            ((this.CEAlgorithm==null && other.getCEAlgorithm()==null) || 
             (this.CEAlgorithm!=null &&
              this.CEAlgorithm.equals(other.getCEAlgorithm())));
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
        if (getRecipient() != null) {
            _hashCode += getRecipient().hashCode();
        }
        if (getKEAlgorithm() != null) {
            _hashCode += getKEAlgorithm().hashCode();
        }
        if (getCEAlgorithm() != null) {
            _hashCode += getCEAlgorithm().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RecipientInfoType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientInfoType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("recipient");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Recipient"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("KEAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KEAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AsymmetricAlgorithmType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("CEAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CEAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricAlgorithmType"));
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
