/**
 * SignatureSelectionFilter.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SignatureSelectionFilter  implements java.io.Serializable {
    private java.lang.String x509IssuerName;

    private org.w3.www._2000._09.xmldsig.X509IssuerSerialType x509IssuerSerial;

    private java.lang.String x509SubjectName;

    private com.safelayer.www.TWS.SignatureFormType signatureForm;

    public SignatureSelectionFilter() {
    }

    public SignatureSelectionFilter(
           java.lang.String x509IssuerName,
           org.w3.www._2000._09.xmldsig.X509IssuerSerialType x509IssuerSerial,
           java.lang.String x509SubjectName,
           com.safelayer.www.TWS.SignatureFormType signatureForm) {
           this.x509IssuerName = x509IssuerName;
           this.x509IssuerSerial = x509IssuerSerial;
           this.x509SubjectName = x509SubjectName;
           this.signatureForm = signatureForm;
    }


    /**
     * Gets the x509IssuerName value for this SignatureSelectionFilter.
     * 
     * @return x509IssuerName
     */
    public java.lang.String getX509IssuerName() {
        return x509IssuerName;
    }


    /**
     * Sets the x509IssuerName value for this SignatureSelectionFilter.
     * 
     * @param x509IssuerName
     */
    public void setX509IssuerName(java.lang.String x509IssuerName) {
        this.x509IssuerName = x509IssuerName;
    }


    /**
     * Gets the x509IssuerSerial value for this SignatureSelectionFilter.
     * 
     * @return x509IssuerSerial
     */
    public org.w3.www._2000._09.xmldsig.X509IssuerSerialType getX509IssuerSerial() {
        return x509IssuerSerial;
    }


    /**
     * Sets the x509IssuerSerial value for this SignatureSelectionFilter.
     * 
     * @param x509IssuerSerial
     */
    public void setX509IssuerSerial(org.w3.www._2000._09.xmldsig.X509IssuerSerialType x509IssuerSerial) {
        this.x509IssuerSerial = x509IssuerSerial;
    }


    /**
     * Gets the x509SubjectName value for this SignatureSelectionFilter.
     * 
     * @return x509SubjectName
     */
    public java.lang.String getX509SubjectName() {
        return x509SubjectName;
    }


    /**
     * Sets the x509SubjectName value for this SignatureSelectionFilter.
     * 
     * @param x509SubjectName
     */
    public void setX509SubjectName(java.lang.String x509SubjectName) {
        this.x509SubjectName = x509SubjectName;
    }


    /**
     * Gets the signatureForm value for this SignatureSelectionFilter.
     * 
     * @return signatureForm
     */
    public com.safelayer.www.TWS.SignatureFormType getSignatureForm() {
        return signatureForm;
    }


    /**
     * Sets the signatureForm value for this SignatureSelectionFilter.
     * 
     * @param signatureForm
     */
    public void setSignatureForm(com.safelayer.www.TWS.SignatureFormType signatureForm) {
        this.signatureForm = signatureForm;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignatureSelectionFilter)) return false;
        SignatureSelectionFilter other = (SignatureSelectionFilter) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.x509IssuerName==null && other.getX509IssuerName()==null) || 
             (this.x509IssuerName!=null &&
              this.x509IssuerName.equals(other.getX509IssuerName()))) &&
            ((this.x509IssuerSerial==null && other.getX509IssuerSerial()==null) || 
             (this.x509IssuerSerial!=null &&
              this.x509IssuerSerial.equals(other.getX509IssuerSerial()))) &&
            ((this.x509SubjectName==null && other.getX509SubjectName()==null) || 
             (this.x509SubjectName!=null &&
              this.x509SubjectName.equals(other.getX509SubjectName()))) &&
            ((this.signatureForm==null && other.getSignatureForm()==null) || 
             (this.signatureForm!=null &&
              this.signatureForm.equals(other.getSignatureForm())));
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
        if (getX509IssuerName() != null) {
            _hashCode += getX509IssuerName().hashCode();
        }
        if (getX509IssuerSerial() != null) {
            _hashCode += getX509IssuerSerial().hashCode();
        }
        if (getX509SubjectName() != null) {
            _hashCode += getX509SubjectName().hashCode();
        }
        if (getSignatureForm() != null) {
            _hashCode += getSignatureForm().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SignatureSelectionFilter.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureSelectionFilter"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("x509IssuerName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "X509IssuerName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("x509IssuerSerial");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "X509IssuerSerial"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "X509IssuerSerialType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("x509SubjectName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "X509SubjectName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureForm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureForm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureFormType"));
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
