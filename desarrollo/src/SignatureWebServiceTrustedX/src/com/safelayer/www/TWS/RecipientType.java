/**
 * RecipientType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class RecipientType  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo;

    private com.safelayer.www.TWS.KeySelector keySelector;

    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType keyGroup;

    public RecipientType() {
    }

    public RecipientType(
           org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo,
           com.safelayer.www.TWS.KeySelector keySelector,
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType keyGroup) {
           this.keyInfo = keyInfo;
           this.keySelector = keySelector;
           this.keyGroup = keyGroup;
    }


    /**
     * Gets the keyInfo value for this RecipientType.
     * 
     * @return keyInfo
     */
    public org.w3.www._2000._09.xmldsig.KeyInfoType getKeyInfo() {
        return keyInfo;
    }


    /**
     * Sets the keyInfo value for this RecipientType.
     * 
     * @param keyInfo
     */
    public void setKeyInfo(org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo) {
        this.keyInfo = keyInfo;
    }


    /**
     * Gets the keySelector value for this RecipientType.
     * 
     * @return keySelector
     */
    public com.safelayer.www.TWS.KeySelector getKeySelector() {
        return keySelector;
    }


    /**
     * Sets the keySelector value for this RecipientType.
     * 
     * @param keySelector
     */
    public void setKeySelector(com.safelayer.www.TWS.KeySelector keySelector) {
        this.keySelector = keySelector;
    }


    /**
     * Gets the keyGroup value for this RecipientType.
     * 
     * @return keyGroup
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType getKeyGroup() {
        return keyGroup;
    }


    /**
     * Sets the keyGroup value for this RecipientType.
     * 
     * @param keyGroup
     */
    public void setKeyGroup(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType keyGroup) {
        this.keyGroup = keyGroup;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RecipientType)) return false;
        RecipientType other = (RecipientType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.keyInfo==null && other.getKeyInfo()==null) || 
             (this.keyInfo!=null &&
              this.keyInfo.equals(other.getKeyInfo()))) &&
            ((this.keySelector==null && other.getKeySelector()==null) || 
             (this.keySelector!=null &&
              this.keySelector.equals(other.getKeySelector()))) &&
            ((this.keyGroup==null && other.getKeyGroup()==null) || 
             (this.keyGroup!=null &&
              this.keyGroup.equals(other.getKeyGroup())));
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
        if (getKeyInfo() != null) {
            _hashCode += getKeyInfo().hashCode();
        }
        if (getKeySelector() != null) {
            _hashCode += getKeySelector().hashCode();
        }
        if (getKeyGroup() != null) {
            _hashCode += getKeyGroup().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RecipientType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfoType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keySelector");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeySelector"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">KeySelector"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyGroup");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyGroup"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType"));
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
