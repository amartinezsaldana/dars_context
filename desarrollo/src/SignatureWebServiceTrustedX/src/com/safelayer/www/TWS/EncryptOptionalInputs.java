/**
 * EncryptOptionalInputs.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class EncryptOptionalInputs  implements java.io.Serializable {
    private com.safelayer.www.TWS.KeyInfoType[] addEncryptedKeyInfo;

    private com.safelayer.www.TWS.SymmetricKeyInfo symmetricKeyInfo;

    private java.lang.String securityLabel;

    private com.safelayer.www.TWS.RecipientType[] recipients;

    private com.safelayer.www.TWS.NodeToEncrypt nodeToEncrypt;

    private java.lang.Object addRecipientInfoSuccess;

    private java.lang.Object addRecipientInfoFailed;

    private com.safelayer.www.TWS.EncryptedKeyPlacement encryptedKeyPlacement;

    public EncryptOptionalInputs() {
    }

    public EncryptOptionalInputs(
           com.safelayer.www.TWS.KeyInfoType[] addEncryptedKeyInfo,
           com.safelayer.www.TWS.SymmetricKeyInfo symmetricKeyInfo,
           java.lang.String securityLabel,
           com.safelayer.www.TWS.RecipientType[] recipients,
           com.safelayer.www.TWS.NodeToEncrypt nodeToEncrypt,
           java.lang.Object addRecipientInfoSuccess,
           java.lang.Object addRecipientInfoFailed,
           com.safelayer.www.TWS.EncryptedKeyPlacement encryptedKeyPlacement) {
           this.addEncryptedKeyInfo = addEncryptedKeyInfo;
           this.symmetricKeyInfo = symmetricKeyInfo;
           this.securityLabel = securityLabel;
           this.recipients = recipients;
           this.nodeToEncrypt = nodeToEncrypt;
           this.addRecipientInfoSuccess = addRecipientInfoSuccess;
           this.addRecipientInfoFailed = addRecipientInfoFailed;
           this.encryptedKeyPlacement = encryptedKeyPlacement;
    }


    /**
     * Gets the addEncryptedKeyInfo value for this EncryptOptionalInputs.
     * 
     * @return addEncryptedKeyInfo
     */
    public com.safelayer.www.TWS.KeyInfoType[] getAddEncryptedKeyInfo() {
        return addEncryptedKeyInfo;
    }


    /**
     * Sets the addEncryptedKeyInfo value for this EncryptOptionalInputs.
     * 
     * @param addEncryptedKeyInfo
     */
    public void setAddEncryptedKeyInfo(com.safelayer.www.TWS.KeyInfoType[] addEncryptedKeyInfo) {
        this.addEncryptedKeyInfo = addEncryptedKeyInfo;
    }


    /**
     * Gets the symmetricKeyInfo value for this EncryptOptionalInputs.
     * 
     * @return symmetricKeyInfo
     */
    public com.safelayer.www.TWS.SymmetricKeyInfo getSymmetricKeyInfo() {
        return symmetricKeyInfo;
    }


    /**
     * Sets the symmetricKeyInfo value for this EncryptOptionalInputs.
     * 
     * @param symmetricKeyInfo
     */
    public void setSymmetricKeyInfo(com.safelayer.www.TWS.SymmetricKeyInfo symmetricKeyInfo) {
        this.symmetricKeyInfo = symmetricKeyInfo;
    }


    /**
     * Gets the securityLabel value for this EncryptOptionalInputs.
     * 
     * @return securityLabel
     */
    public java.lang.String getSecurityLabel() {
        return securityLabel;
    }


    /**
     * Sets the securityLabel value for this EncryptOptionalInputs.
     * 
     * @param securityLabel
     */
    public void setSecurityLabel(java.lang.String securityLabel) {
        this.securityLabel = securityLabel;
    }


    /**
     * Gets the recipients value for this EncryptOptionalInputs.
     * 
     * @return recipients
     */
    public com.safelayer.www.TWS.RecipientType[] getRecipients() {
        return recipients;
    }


    /**
     * Sets the recipients value for this EncryptOptionalInputs.
     * 
     * @param recipients
     */
    public void setRecipients(com.safelayer.www.TWS.RecipientType[] recipients) {
        this.recipients = recipients;
    }


    /**
     * Gets the nodeToEncrypt value for this EncryptOptionalInputs.
     * 
     * @return nodeToEncrypt
     */
    public com.safelayer.www.TWS.NodeToEncrypt getNodeToEncrypt() {
        return nodeToEncrypt;
    }


    /**
     * Sets the nodeToEncrypt value for this EncryptOptionalInputs.
     * 
     * @param nodeToEncrypt
     */
    public void setNodeToEncrypt(com.safelayer.www.TWS.NodeToEncrypt nodeToEncrypt) {
        this.nodeToEncrypt = nodeToEncrypt;
    }


    /**
     * Gets the addRecipientInfoSuccess value for this EncryptOptionalInputs.
     * 
     * @return addRecipientInfoSuccess
     */
    public java.lang.Object getAddRecipientInfoSuccess() {
        return addRecipientInfoSuccess;
    }


    /**
     * Sets the addRecipientInfoSuccess value for this EncryptOptionalInputs.
     * 
     * @param addRecipientInfoSuccess
     */
    public void setAddRecipientInfoSuccess(java.lang.Object addRecipientInfoSuccess) {
        this.addRecipientInfoSuccess = addRecipientInfoSuccess;
    }


    /**
     * Gets the addRecipientInfoFailed value for this EncryptOptionalInputs.
     * 
     * @return addRecipientInfoFailed
     */
    public java.lang.Object getAddRecipientInfoFailed() {
        return addRecipientInfoFailed;
    }


    /**
     * Sets the addRecipientInfoFailed value for this EncryptOptionalInputs.
     * 
     * @param addRecipientInfoFailed
     */
    public void setAddRecipientInfoFailed(java.lang.Object addRecipientInfoFailed) {
        this.addRecipientInfoFailed = addRecipientInfoFailed;
    }


    /**
     * Gets the encryptedKeyPlacement value for this EncryptOptionalInputs.
     * 
     * @return encryptedKeyPlacement
     */
    public com.safelayer.www.TWS.EncryptedKeyPlacement getEncryptedKeyPlacement() {
        return encryptedKeyPlacement;
    }


    /**
     * Sets the encryptedKeyPlacement value for this EncryptOptionalInputs.
     * 
     * @param encryptedKeyPlacement
     */
    public void setEncryptedKeyPlacement(com.safelayer.www.TWS.EncryptedKeyPlacement encryptedKeyPlacement) {
        this.encryptedKeyPlacement = encryptedKeyPlacement;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof EncryptOptionalInputs)) return false;
        EncryptOptionalInputs other = (EncryptOptionalInputs) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.addEncryptedKeyInfo==null && other.getAddEncryptedKeyInfo()==null) || 
             (this.addEncryptedKeyInfo!=null &&
              java.util.Arrays.equals(this.addEncryptedKeyInfo, other.getAddEncryptedKeyInfo()))) &&
            ((this.symmetricKeyInfo==null && other.getSymmetricKeyInfo()==null) || 
             (this.symmetricKeyInfo!=null &&
              this.symmetricKeyInfo.equals(other.getSymmetricKeyInfo()))) &&
            ((this.securityLabel==null && other.getSecurityLabel()==null) || 
             (this.securityLabel!=null &&
              this.securityLabel.equals(other.getSecurityLabel()))) &&
            ((this.recipients==null && other.getRecipients()==null) || 
             (this.recipients!=null &&
              java.util.Arrays.equals(this.recipients, other.getRecipients()))) &&
            ((this.nodeToEncrypt==null && other.getNodeToEncrypt()==null) || 
             (this.nodeToEncrypt!=null &&
              this.nodeToEncrypt.equals(other.getNodeToEncrypt()))) &&
            ((this.addRecipientInfoSuccess==null && other.getAddRecipientInfoSuccess()==null) || 
             (this.addRecipientInfoSuccess!=null &&
              this.addRecipientInfoSuccess.equals(other.getAddRecipientInfoSuccess()))) &&
            ((this.addRecipientInfoFailed==null && other.getAddRecipientInfoFailed()==null) || 
             (this.addRecipientInfoFailed!=null &&
              this.addRecipientInfoFailed.equals(other.getAddRecipientInfoFailed()))) &&
            ((this.encryptedKeyPlacement==null && other.getEncryptedKeyPlacement()==null) || 
             (this.encryptedKeyPlacement!=null &&
              this.encryptedKeyPlacement.equals(other.getEncryptedKeyPlacement())));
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
        if (getAddEncryptedKeyInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAddEncryptedKeyInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAddEncryptedKeyInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSymmetricKeyInfo() != null) {
            _hashCode += getSymmetricKeyInfo().hashCode();
        }
        if (getSecurityLabel() != null) {
            _hashCode += getSecurityLabel().hashCode();
        }
        if (getRecipients() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRecipients());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRecipients(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getNodeToEncrypt() != null) {
            _hashCode += getNodeToEncrypt().hashCode();
        }
        if (getAddRecipientInfoSuccess() != null) {
            _hashCode += getAddRecipientInfoSuccess().hashCode();
        }
        if (getAddRecipientInfoFailed() != null) {
            _hashCode += getAddRecipientInfoFailed().hashCode();
        }
        if (getEncryptedKeyPlacement() != null) {
            _hashCode += getEncryptedKeyPlacement().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(EncryptOptionalInputs.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptOptionalInputs"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addEncryptedKeyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddEncryptedKeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddEncryptedKeyInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("symmetricKeyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricKeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SymmetricKeyInfo"));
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
        elemField.setFieldName("recipients");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Recipients"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Recipients"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nodeToEncrypt");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NodeToEncrypt"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NodeToEncrypt"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addRecipientInfoSuccess");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRecipientInfoSuccess"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addRecipientInfoFailed");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRecipientInfoFailed"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encryptedKeyPlacement");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncryptedKeyPlacement"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptedKeyPlacement"));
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
