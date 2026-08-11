/**
 * PdfAttributesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class PdfAttributesType  implements java.io.Serializable {
    private com.safelayer.www.TWS.PdfAttributesTypeCertified certified;

    private com.safelayer.www.TWS.PdfAttributesTypeSignatureAlg signatureAlg;

    private com.safelayer.www.TWS.PdfAttributesTypeValidationMethod validationMethod;

    private com.safelayer.www.TWS.PdfAttributesTypeSignaturePosition signaturePosition;

    private com.safelayer.www.TWS.PdfAttributesTypeParams params;

    public PdfAttributesType() {
    }

    public PdfAttributesType(
           com.safelayer.www.TWS.PdfAttributesTypeCertified certified,
           com.safelayer.www.TWS.PdfAttributesTypeSignatureAlg signatureAlg,
           com.safelayer.www.TWS.PdfAttributesTypeValidationMethod validationMethod,
           com.safelayer.www.TWS.PdfAttributesTypeSignaturePosition signaturePosition,
           com.safelayer.www.TWS.PdfAttributesTypeParams params) {
           this.certified = certified;
           this.signatureAlg = signatureAlg;
           this.validationMethod = validationMethod;
           this.signaturePosition = signaturePosition;
           this.params = params;
    }


    /**
     * Gets the certified value for this PdfAttributesType.
     * 
     * @return certified
     */
    public com.safelayer.www.TWS.PdfAttributesTypeCertified getCertified() {
        return certified;
    }


    /**
     * Sets the certified value for this PdfAttributesType.
     * 
     * @param certified
     */
    public void setCertified(com.safelayer.www.TWS.PdfAttributesTypeCertified certified) {
        this.certified = certified;
    }


    /**
     * Gets the signatureAlg value for this PdfAttributesType.
     * 
     * @return signatureAlg
     */
    public com.safelayer.www.TWS.PdfAttributesTypeSignatureAlg getSignatureAlg() {
        return signatureAlg;
    }


    /**
     * Sets the signatureAlg value for this PdfAttributesType.
     * 
     * @param signatureAlg
     */
    public void setSignatureAlg(com.safelayer.www.TWS.PdfAttributesTypeSignatureAlg signatureAlg) {
        this.signatureAlg = signatureAlg;
    }


    /**
     * Gets the validationMethod value for this PdfAttributesType.
     * 
     * @return validationMethod
     */
    public com.safelayer.www.TWS.PdfAttributesTypeValidationMethod getValidationMethod() {
        return validationMethod;
    }


    /**
     * Sets the validationMethod value for this PdfAttributesType.
     * 
     * @param validationMethod
     */
    public void setValidationMethod(com.safelayer.www.TWS.PdfAttributesTypeValidationMethod validationMethod) {
        this.validationMethod = validationMethod;
    }


    /**
     * Gets the signaturePosition value for this PdfAttributesType.
     * 
     * @return signaturePosition
     */
    public com.safelayer.www.TWS.PdfAttributesTypeSignaturePosition getSignaturePosition() {
        return signaturePosition;
    }


    /**
     * Sets the signaturePosition value for this PdfAttributesType.
     * 
     * @param signaturePosition
     */
    public void setSignaturePosition(com.safelayer.www.TWS.PdfAttributesTypeSignaturePosition signaturePosition) {
        this.signaturePosition = signaturePosition;
    }


    /**
     * Gets the params value for this PdfAttributesType.
     * 
     * @return params
     */
    public com.safelayer.www.TWS.PdfAttributesTypeParams getParams() {
        return params;
    }


    /**
     * Sets the params value for this PdfAttributesType.
     * 
     * @param params
     */
    public void setParams(com.safelayer.www.TWS.PdfAttributesTypeParams params) {
        this.params = params;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PdfAttributesType)) return false;
        PdfAttributesType other = (PdfAttributesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.certified==null && other.getCertified()==null) || 
             (this.certified!=null &&
              this.certified.equals(other.getCertified()))) &&
            ((this.signatureAlg==null && other.getSignatureAlg()==null) || 
             (this.signatureAlg!=null &&
              this.signatureAlg.equals(other.getSignatureAlg()))) &&
            ((this.validationMethod==null && other.getValidationMethod()==null) || 
             (this.validationMethod!=null &&
              this.validationMethod.equals(other.getValidationMethod()))) &&
            ((this.signaturePosition==null && other.getSignaturePosition()==null) || 
             (this.signaturePosition!=null &&
              this.signaturePosition.equals(other.getSignaturePosition()))) &&
            ((this.params==null && other.getParams()==null) || 
             (this.params!=null &&
              this.params.equals(other.getParams())));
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
        if (getCertified() != null) {
            _hashCode += getCertified().hashCode();
        }
        if (getSignatureAlg() != null) {
            _hashCode += getSignatureAlg().hashCode();
        }
        if (getValidationMethod() != null) {
            _hashCode += getValidationMethod().hashCode();
        }
        if (getSignaturePosition() != null) {
            _hashCode += getSignaturePosition().hashCode();
        }
        if (getParams() != null) {
            _hashCode += getParams().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PdfAttributesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfAttributesType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certified");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certified"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>certified"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureAlg");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureAlg"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>signatureAlg"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validationMethod");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "validationMethod"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>validationMethod"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signaturePosition");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signaturePosition"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>signaturePosition"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("params");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "params"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>params"));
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
