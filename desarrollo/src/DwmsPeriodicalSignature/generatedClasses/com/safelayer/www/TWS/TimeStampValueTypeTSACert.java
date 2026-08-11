/**
 * TimeStampValueTypeTSACert.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TimeStampValueTypeTSACert  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private com.safelayer.www.TWS.Base64Binary encapsulatedX509Certificate;

    private com.safelayer.www.TWS.CertificateType certificate;

    private org.apache.axis.message.MessageElement [] _any;

    public TimeStampValueTypeTSACert() {
    }

    public TimeStampValueTypeTSACert(
           com.safelayer.www.TWS.Base64Binary encapsulatedX509Certificate,
           com.safelayer.www.TWS.CertificateType certificate,
           org.apache.axis.message.MessageElement [] _any) {
           this.encapsulatedX509Certificate = encapsulatedX509Certificate;
           this.certificate = certificate;
           this._any = _any;
    }


    /**
     * Gets the encapsulatedX509Certificate value for this TimeStampValueTypeTSACert.
     * 
     * @return encapsulatedX509Certificate
     */
    public com.safelayer.www.TWS.Base64Binary getEncapsulatedX509Certificate() {
        return encapsulatedX509Certificate;
    }


    /**
     * Sets the encapsulatedX509Certificate value for this TimeStampValueTypeTSACert.
     * 
     * @param encapsulatedX509Certificate
     */
    public void setEncapsulatedX509Certificate(com.safelayer.www.TWS.Base64Binary encapsulatedX509Certificate) {
        this.encapsulatedX509Certificate = encapsulatedX509Certificate;
    }


    /**
     * Gets the certificate value for this TimeStampValueTypeTSACert.
     * 
     * @return certificate
     */
    public com.safelayer.www.TWS.CertificateType getCertificate() {
        return certificate;
    }


    /**
     * Sets the certificate value for this TimeStampValueTypeTSACert.
     * 
     * @param certificate
     */
    public void setCertificate(com.safelayer.www.TWS.CertificateType certificate) {
        this.certificate = certificate;
    }


    /**
     * Gets the _any value for this TimeStampValueTypeTSACert.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this TimeStampValueTypeTSACert.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TimeStampValueTypeTSACert)) return false;
        TimeStampValueTypeTSACert other = (TimeStampValueTypeTSACert) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.encapsulatedX509Certificate==null && other.getEncapsulatedX509Certificate()==null) || 
             (this.encapsulatedX509Certificate!=null &&
              this.encapsulatedX509Certificate.equals(other.getEncapsulatedX509Certificate()))) &&
            ((this.certificate==null && other.getCertificate()==null) || 
             (this.certificate!=null &&
              this.certificate.equals(other.getCertificate()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any())));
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
        if (getEncapsulatedX509Certificate() != null) {
            _hashCode += getEncapsulatedX509Certificate().hashCode();
        }
        if (getCertificate() != null) {
            _hashCode += getCertificate().hashCode();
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TimeStampValueTypeTSACert.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampValueType>TSACert"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encapsulatedX509Certificate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncapsulatedX509Certificate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certificate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificate"));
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
