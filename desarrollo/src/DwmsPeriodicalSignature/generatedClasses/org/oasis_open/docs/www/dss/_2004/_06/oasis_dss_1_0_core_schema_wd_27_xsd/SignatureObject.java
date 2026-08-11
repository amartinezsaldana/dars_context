/**
 * SignatureObject.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class SignatureObject  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private org.w3.www._2000._09.xmldsig.SignatureType signature;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Timestamp timestamp;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature base64Signature;

    private com.safelayer.www.TWS.MimeSignature mimeSignature;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePtr signaturePtr;

    private com.safelayer.www.TWS.Base64Binary base64XMLSignature;

    private org.apache.axis.message.MessageElement [] _any;

    private byte[] DTD;

    public SignatureObject() {
    }

    public SignatureObject(
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Timestamp timestamp,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature base64Signature,
           com.safelayer.www.TWS.MimeSignature mimeSignature,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePtr signaturePtr,
           com.safelayer.www.TWS.Base64Binary base64XMLSignature,
           org.apache.axis.message.MessageElement [] _any,
           byte[] DTD) {
           this.signature = signature;
           this.timestamp = timestamp;
           this.base64Signature = base64Signature;
           this.mimeSignature = mimeSignature;
           this.signaturePtr = signaturePtr;
           this.base64XMLSignature = base64XMLSignature;
           this._any = _any;
           this.DTD = DTD;
    }


    /**
     * Gets the signature value for this SignatureObject.
     * 
     * @return signature
     */
    public org.w3.www._2000._09.xmldsig.SignatureType getSignature() {
        return signature;
    }


    /**
     * Sets the signature value for this SignatureObject.
     * 
     * @param signature
     */
    public void setSignature(org.w3.www._2000._09.xmldsig.SignatureType signature) {
        this.signature = signature;
    }


    /**
     * Gets the timestamp value for this SignatureObject.
     * 
     * @return timestamp
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Timestamp getTimestamp() {
        return timestamp;
    }


    /**
     * Sets the timestamp value for this SignatureObject.
     * 
     * @param timestamp
     */
    public void setTimestamp(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Timestamp timestamp) {
        this.timestamp = timestamp;
    }


    /**
     * Gets the base64Signature value for this SignatureObject.
     * 
     * @return base64Signature
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature getBase64Signature() {
        return base64Signature;
    }


    /**
     * Sets the base64Signature value for this SignatureObject.
     * 
     * @param base64Signature
     */
    public void setBase64Signature(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature base64Signature) {
        this.base64Signature = base64Signature;
    }


    /**
     * Gets the mimeSignature value for this SignatureObject.
     * 
     * @return mimeSignature
     */
    public com.safelayer.www.TWS.MimeSignature getMimeSignature() {
        return mimeSignature;
    }


    /**
     * Sets the mimeSignature value for this SignatureObject.
     * 
     * @param mimeSignature
     */
    public void setMimeSignature(com.safelayer.www.TWS.MimeSignature mimeSignature) {
        this.mimeSignature = mimeSignature;
    }


    /**
     * Gets the signaturePtr value for this SignatureObject.
     * 
     * @return signaturePtr
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePtr getSignaturePtr() {
        return signaturePtr;
    }


    /**
     * Sets the signaturePtr value for this SignatureObject.
     * 
     * @param signaturePtr
     */
    public void setSignaturePtr(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePtr signaturePtr) {
        this.signaturePtr = signaturePtr;
    }


    /**
     * Gets the base64XMLSignature value for this SignatureObject.
     * 
     * @return base64XMLSignature
     */
    public com.safelayer.www.TWS.Base64Binary getBase64XMLSignature() {
        return base64XMLSignature;
    }


    /**
     * Sets the base64XMLSignature value for this SignatureObject.
     * 
     * @param base64XMLSignature
     */
    public void setBase64XMLSignature(com.safelayer.www.TWS.Base64Binary base64XMLSignature) {
        this.base64XMLSignature = base64XMLSignature;
    }


    /**
     * Gets the _any value for this SignatureObject.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this SignatureObject.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }


    /**
     * Gets the DTD value for this SignatureObject.
     * 
     * @return DTD
     */
    public byte[] getDTD() {
        return DTD;
    }


    /**
     * Sets the DTD value for this SignatureObject.
     * 
     * @param DTD
     */
    public void setDTD(byte[] DTD) {
        this.DTD = DTD;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignatureObject)) return false;
        SignatureObject other = (SignatureObject) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.signature==null && other.getSignature()==null) || 
             (this.signature!=null &&
              this.signature.equals(other.getSignature()))) &&
            ((this.timestamp==null && other.getTimestamp()==null) || 
             (this.timestamp!=null &&
              this.timestamp.equals(other.getTimestamp()))) &&
            ((this.base64Signature==null && other.getBase64Signature()==null) || 
             (this.base64Signature!=null &&
              this.base64Signature.equals(other.getBase64Signature()))) &&
            ((this.mimeSignature==null && other.getMimeSignature()==null) || 
             (this.mimeSignature!=null &&
              this.mimeSignature.equals(other.getMimeSignature()))) &&
            ((this.signaturePtr==null && other.getSignaturePtr()==null) || 
             (this.signaturePtr!=null &&
              this.signaturePtr.equals(other.getSignaturePtr()))) &&
            ((this.base64XMLSignature==null && other.getBase64XMLSignature()==null) || 
             (this.base64XMLSignature!=null &&
              this.base64XMLSignature.equals(other.getBase64XMLSignature()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any()))) &&
            ((this.DTD==null && other.getDTD()==null) || 
             (this.DTD!=null &&
              java.util.Arrays.equals(this.DTD, other.getDTD())));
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
        if (getSignature() != null) {
            _hashCode += getSignature().hashCode();
        }
        if (getTimestamp() != null) {
            _hashCode += getTimestamp().hashCode();
        }
        if (getBase64Signature() != null) {
            _hashCode += getBase64Signature().hashCode();
        }
        if (getMimeSignature() != null) {
            _hashCode += getMimeSignature().hashCode();
        }
        if (getSignaturePtr() != null) {
            _hashCode += getSignaturePtr().hashCode();
        }
        if (getBase64XMLSignature() != null) {
            _hashCode += getBase64XMLSignature().hashCode();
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
        if (getDTD() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDTD());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDTD(), i);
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
        new org.apache.axis.description.TypeDesc(SignatureObject.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignatureObject"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Signature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignatureType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("timestamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Timestamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Timestamp"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("base64Signature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Base64Signature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Base64Signature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mimeSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "MimeSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MimeSignature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signaturePtr");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "SignaturePtr"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignaturePtr"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("base64XMLSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Base64XMLSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("DTD");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DTD"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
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
