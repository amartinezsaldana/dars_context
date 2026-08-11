/**
 * DecryptOptionalInputs.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class DecryptOptionalInputs  implements java.io.Serializable {
    private java.lang.Object addSymmetricAlgorithm;

    private java.lang.Object addThisRecipientInfo;

    private java.lang.Object addOtherRecipientInfo;

    private java.lang.String securityLabel;

    private java.lang.Object removeEncryptedKeys;

    public DecryptOptionalInputs() {
    }

    public DecryptOptionalInputs(
           java.lang.Object addSymmetricAlgorithm,
           java.lang.Object addThisRecipientInfo,
           java.lang.Object addOtherRecipientInfo,
           java.lang.String securityLabel,
           java.lang.Object removeEncryptedKeys) {
           this.addSymmetricAlgorithm = addSymmetricAlgorithm;
           this.addThisRecipientInfo = addThisRecipientInfo;
           this.addOtherRecipientInfo = addOtherRecipientInfo;
           this.securityLabel = securityLabel;
           this.removeEncryptedKeys = removeEncryptedKeys;
    }


    /**
     * Gets the addSymmetricAlgorithm value for this DecryptOptionalInputs.
     * 
     * @return addSymmetricAlgorithm
     */
    public java.lang.Object getAddSymmetricAlgorithm() {
        return addSymmetricAlgorithm;
    }


    /**
     * Sets the addSymmetricAlgorithm value for this DecryptOptionalInputs.
     * 
     * @param addSymmetricAlgorithm
     */
    public void setAddSymmetricAlgorithm(java.lang.Object addSymmetricAlgorithm) {
        this.addSymmetricAlgorithm = addSymmetricAlgorithm;
    }


    /**
     * Gets the addThisRecipientInfo value for this DecryptOptionalInputs.
     * 
     * @return addThisRecipientInfo
     */
    public java.lang.Object getAddThisRecipientInfo() {
        return addThisRecipientInfo;
    }


    /**
     * Sets the addThisRecipientInfo value for this DecryptOptionalInputs.
     * 
     * @param addThisRecipientInfo
     */
    public void setAddThisRecipientInfo(java.lang.Object addThisRecipientInfo) {
        this.addThisRecipientInfo = addThisRecipientInfo;
    }


    /**
     * Gets the addOtherRecipientInfo value for this DecryptOptionalInputs.
     * 
     * @return addOtherRecipientInfo
     */
    public java.lang.Object getAddOtherRecipientInfo() {
        return addOtherRecipientInfo;
    }


    /**
     * Sets the addOtherRecipientInfo value for this DecryptOptionalInputs.
     * 
     * @param addOtherRecipientInfo
     */
    public void setAddOtherRecipientInfo(java.lang.Object addOtherRecipientInfo) {
        this.addOtherRecipientInfo = addOtherRecipientInfo;
    }


    /**
     * Gets the securityLabel value for this DecryptOptionalInputs.
     * 
     * @return securityLabel
     */
    public java.lang.String getSecurityLabel() {
        return securityLabel;
    }


    /**
     * Sets the securityLabel value for this DecryptOptionalInputs.
     * 
     * @param securityLabel
     */
    public void setSecurityLabel(java.lang.String securityLabel) {
        this.securityLabel = securityLabel;
    }


    /**
     * Gets the removeEncryptedKeys value for this DecryptOptionalInputs.
     * 
     * @return removeEncryptedKeys
     */
    public java.lang.Object getRemoveEncryptedKeys() {
        return removeEncryptedKeys;
    }


    /**
     * Sets the removeEncryptedKeys value for this DecryptOptionalInputs.
     * 
     * @param removeEncryptedKeys
     */
    public void setRemoveEncryptedKeys(java.lang.Object removeEncryptedKeys) {
        this.removeEncryptedKeys = removeEncryptedKeys;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DecryptOptionalInputs)) return false;
        DecryptOptionalInputs other = (DecryptOptionalInputs) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.addSymmetricAlgorithm==null && other.getAddSymmetricAlgorithm()==null) || 
             (this.addSymmetricAlgorithm!=null &&
              this.addSymmetricAlgorithm.equals(other.getAddSymmetricAlgorithm()))) &&
            ((this.addThisRecipientInfo==null && other.getAddThisRecipientInfo()==null) || 
             (this.addThisRecipientInfo!=null &&
              this.addThisRecipientInfo.equals(other.getAddThisRecipientInfo()))) &&
            ((this.addOtherRecipientInfo==null && other.getAddOtherRecipientInfo()==null) || 
             (this.addOtherRecipientInfo!=null &&
              this.addOtherRecipientInfo.equals(other.getAddOtherRecipientInfo()))) &&
            ((this.securityLabel==null && other.getSecurityLabel()==null) || 
             (this.securityLabel!=null &&
              this.securityLabel.equals(other.getSecurityLabel()))) &&
            ((this.removeEncryptedKeys==null && other.getRemoveEncryptedKeys()==null) || 
             (this.removeEncryptedKeys!=null &&
              this.removeEncryptedKeys.equals(other.getRemoveEncryptedKeys())));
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
        if (getAddSymmetricAlgorithm() != null) {
            _hashCode += getAddSymmetricAlgorithm().hashCode();
        }
        if (getAddThisRecipientInfo() != null) {
            _hashCode += getAddThisRecipientInfo().hashCode();
        }
        if (getAddOtherRecipientInfo() != null) {
            _hashCode += getAddOtherRecipientInfo().hashCode();
        }
        if (getSecurityLabel() != null) {
            _hashCode += getSecurityLabel().hashCode();
        }
        if (getRemoveEncryptedKeys() != null) {
            _hashCode += getRemoveEncryptedKeys().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DecryptOptionalInputs.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DecryptOptionalInputs"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addSymmetricAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddSymmetricAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addThisRecipientInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddThisRecipientInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addOtherRecipientInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddOtherRecipientInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("securityLabel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SecurityLabel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("removeEncryptedKeys");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RemoveEncryptedKeys"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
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
