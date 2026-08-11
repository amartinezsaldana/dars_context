/**
 * AddCertificateValuesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class AddCertificateValuesType  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private com.safelayer.www.TWS.CertificateType certificateTemplate;

    private org.apache.axis.message.MessageElement [] _any;

    private boolean binary;  // attribute

    public AddCertificateValuesType() {
    }

    public AddCertificateValuesType(
           com.safelayer.www.TWS.CertificateType certificateTemplate,
           org.apache.axis.message.MessageElement [] _any,
           boolean binary) {
           this.certificateTemplate = certificateTemplate;
           this._any = _any;
           this.binary = binary;
    }


    /**
     * Gets the certificateTemplate value for this AddCertificateValuesType.
     * 
     * @return certificateTemplate
     */
    public com.safelayer.www.TWS.CertificateType getCertificateTemplate() {
        return certificateTemplate;
    }


    /**
     * Sets the certificateTemplate value for this AddCertificateValuesType.
     * 
     * @param certificateTemplate
     */
    public void setCertificateTemplate(com.safelayer.www.TWS.CertificateType certificateTemplate) {
        this.certificateTemplate = certificateTemplate;
    }


    /**
     * Gets the _any value for this AddCertificateValuesType.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this AddCertificateValuesType.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }


    /**
     * Gets the binary value for this AddCertificateValuesType.
     * 
     * @return binary
     */
    public boolean isBinary() {
        return binary;
    }


    /**
     * Sets the binary value for this AddCertificateValuesType.
     * 
     * @param binary
     */
    public void setBinary(boolean binary) {
        this.binary = binary;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AddCertificateValuesType)) return false;
        AddCertificateValuesType other = (AddCertificateValuesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.certificateTemplate==null && other.getCertificateTemplate()==null) || 
             (this.certificateTemplate!=null &&
              this.certificateTemplate.equals(other.getCertificateTemplate()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any()))) &&
            this.binary == other.isBinary();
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
        if (getCertificateTemplate() != null) {
            _hashCode += getCertificateTemplate().hashCode();
        }
        if (get_any() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(get_any());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(get_any(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += (isBinary() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AddCertificateValuesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValuesType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("binary");
        attrField.setXmlName(new javax.xml.namespace.QName("", "binary"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certificateTemplate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificateTemplate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificateType"));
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
