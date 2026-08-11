/**
 * CrlType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CrlType  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private com.safelayer.www.TWS.CrlTypeTbsCrl tbsCrl;

    private com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm;

    private byte[] signature;

    private org.apache.axis.message.MessageElement [] _any;

    private org.apache.axis.types.Id thumbId;  // attribute

    public CrlType() {
    }

    public CrlType(
           com.safelayer.www.TWS.CrlTypeTbsCrl tbsCrl,
           com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm,
           byte[] signature,
           org.apache.axis.message.MessageElement [] _any,
           org.apache.axis.types.Id thumbId) {
           this.tbsCrl = tbsCrl;
           this.signatureAlgorithm = signatureAlgorithm;
           this.signature = signature;
           this._any = _any;
           this.thumbId = thumbId;
    }


    /**
     * Gets the tbsCrl value for this CrlType.
     * 
     * @return tbsCrl
     */
    public com.safelayer.www.TWS.CrlTypeTbsCrl getTbsCrl() {
        return tbsCrl;
    }


    /**
     * Sets the tbsCrl value for this CrlType.
     * 
     * @param tbsCrl
     */
    public void setTbsCrl(com.safelayer.www.TWS.CrlTypeTbsCrl tbsCrl) {
        this.tbsCrl = tbsCrl;
    }


    /**
     * Gets the signatureAlgorithm value for this CrlType.
     * 
     * @return signatureAlgorithm
     */
    public com.safelayer.www.TWS.SignatureAlgorithmType getSignatureAlgorithm() {
        return signatureAlgorithm;
    }


    /**
     * Sets the signatureAlgorithm value for this CrlType.
     * 
     * @param signatureAlgorithm
     */
    public void setSignatureAlgorithm(com.safelayer.www.TWS.SignatureAlgorithmType signatureAlgorithm) {
        this.signatureAlgorithm = signatureAlgorithm;
    }


    /**
     * Gets the signature value for this CrlType.
     * 
     * @return signature
     */
    public byte[] getSignature() {
        return signature;
    }


    /**
     * Sets the signature value for this CrlType.
     * 
     * @param signature
     */
    public void setSignature(byte[] signature) {
        this.signature = signature;
    }


    /**
     * Gets the _any value for this CrlType.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this CrlType.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }


    /**
     * Gets the thumbId value for this CrlType.
     * 
     * @return thumbId
     */
    public org.apache.axis.types.Id getThumbId() {
        return thumbId;
    }


    /**
     * Sets the thumbId value for this CrlType.
     * 
     * @param thumbId
     */
    public void setThumbId(org.apache.axis.types.Id thumbId) {
        this.thumbId = thumbId;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CrlType)) return false;
        CrlType other = (CrlType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.tbsCrl==null && other.getTbsCrl()==null) || 
             (this.tbsCrl!=null &&
              this.tbsCrl.equals(other.getTbsCrl()))) &&
            ((this.signatureAlgorithm==null && other.getSignatureAlgorithm()==null) || 
             (this.signatureAlgorithm!=null &&
              this.signatureAlgorithm.equals(other.getSignatureAlgorithm()))) &&
            ((this.signature==null && other.getSignature()==null) || 
             (this.signature!=null &&
              java.util.Arrays.equals(this.signature, other.getSignature()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any()))) &&
            ((this.thumbId==null && other.getThumbId()==null) || 
             (this.thumbId!=null &&
              this.thumbId.equals(other.getThumbId())));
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
        if (getTbsCrl() != null) {
            _hashCode += getTbsCrl().hashCode();
        }
        if (getSignatureAlgorithm() != null) {
            _hashCode += getSignatureAlgorithm().hashCode();
        }
        if (getSignature() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSignature());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSignature(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        if (getThumbId() != null) {
            _hashCode += getThumbId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CrlType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("thumbId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ThumbId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tbsCrl");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "tbsCrl"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">crlType>tbsCrl"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureAlgorithmType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "hexBinary"));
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
