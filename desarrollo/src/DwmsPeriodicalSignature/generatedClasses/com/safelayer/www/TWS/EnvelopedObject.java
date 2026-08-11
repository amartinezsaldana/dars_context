/**
 * EnvelopedObject.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class EnvelopedObject  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType XMLEnvelope;

    private com.safelayer.www.TWS.Base64Envelope base64Envelope;

    private com.safelayer.www.TWS.MimeEnvelope mimeEnvelope;

    private com.safelayer.www.TWS.Base64Binary base64XMLEnvelope;

    private org.apache.axis.message.MessageElement [] _any;

    public EnvelopedObject() {
    }

    public EnvelopedObject(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType XMLEnvelope,
           com.safelayer.www.TWS.Base64Envelope base64Envelope,
           com.safelayer.www.TWS.MimeEnvelope mimeEnvelope,
           com.safelayer.www.TWS.Base64Binary base64XMLEnvelope,
           org.apache.axis.message.MessageElement [] _any) {
           this.XMLEnvelope = XMLEnvelope;
           this.base64Envelope = base64Envelope;
           this.mimeEnvelope = mimeEnvelope;
           this.base64XMLEnvelope = base64XMLEnvelope;
           this._any = _any;
    }


    /**
     * Gets the XMLEnvelope value for this EnvelopedObject.
     * 
     * @return XMLEnvelope
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType getXMLEnvelope() {
        return XMLEnvelope;
    }


    /**
     * Sets the XMLEnvelope value for this EnvelopedObject.
     * 
     * @param XMLEnvelope
     */
    public void setXMLEnvelope(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType XMLEnvelope) {
        this.XMLEnvelope = XMLEnvelope;
    }


    /**
     * Gets the base64Envelope value for this EnvelopedObject.
     * 
     * @return base64Envelope
     */
    public com.safelayer.www.TWS.Base64Envelope getBase64Envelope() {
        return base64Envelope;
    }


    /**
     * Sets the base64Envelope value for this EnvelopedObject.
     * 
     * @param base64Envelope
     */
    public void setBase64Envelope(com.safelayer.www.TWS.Base64Envelope base64Envelope) {
        this.base64Envelope = base64Envelope;
    }


    /**
     * Gets the mimeEnvelope value for this EnvelopedObject.
     * 
     * @return mimeEnvelope
     */
    public com.safelayer.www.TWS.MimeEnvelope getMimeEnvelope() {
        return mimeEnvelope;
    }


    /**
     * Sets the mimeEnvelope value for this EnvelopedObject.
     * 
     * @param mimeEnvelope
     */
    public void setMimeEnvelope(com.safelayer.www.TWS.MimeEnvelope mimeEnvelope) {
        this.mimeEnvelope = mimeEnvelope;
    }


    /**
     * Gets the base64XMLEnvelope value for this EnvelopedObject.
     * 
     * @return base64XMLEnvelope
     */
    public com.safelayer.www.TWS.Base64Binary getBase64XMLEnvelope() {
        return base64XMLEnvelope;
    }


    /**
     * Sets the base64XMLEnvelope value for this EnvelopedObject.
     * 
     * @param base64XMLEnvelope
     */
    public void setBase64XMLEnvelope(com.safelayer.www.TWS.Base64Binary base64XMLEnvelope) {
        this.base64XMLEnvelope = base64XMLEnvelope;
    }


    /**
     * Gets the _any value for this EnvelopedObject.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this EnvelopedObject.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof EnvelopedObject)) return false;
        EnvelopedObject other = (EnvelopedObject) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.XMLEnvelope==null && other.getXMLEnvelope()==null) || 
             (this.XMLEnvelope!=null &&
              this.XMLEnvelope.equals(other.getXMLEnvelope()))) &&
            ((this.base64Envelope==null && other.getBase64Envelope()==null) || 
             (this.base64Envelope!=null &&
              this.base64Envelope.equals(other.getBase64Envelope()))) &&
            ((this.mimeEnvelope==null && other.getMimeEnvelope()==null) || 
             (this.mimeEnvelope!=null &&
              this.mimeEnvelope.equals(other.getMimeEnvelope()))) &&
            ((this.base64XMLEnvelope==null && other.getBase64XMLEnvelope()==null) || 
             (this.base64XMLEnvelope!=null &&
              this.base64XMLEnvelope.equals(other.getBase64XMLEnvelope()))) &&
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
        if (getXMLEnvelope() != null) {
            _hashCode += getXMLEnvelope().hashCode();
        }
        if (getBase64Envelope() != null) {
            _hashCode += getBase64Envelope().hashCode();
        }
        if (getMimeEnvelope() != null) {
            _hashCode += getMimeEnvelope().hashCode();
        }
        if (getBase64XMLEnvelope() != null) {
            _hashCode += getBase64XMLEnvelope().hashCode();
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
        new org.apache.axis.description.TypeDesc(EnvelopedObject.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EnvelopedObject"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("XMLEnvelope");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "XMLEnvelope"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "AnyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("base64Envelope");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Base64Envelope"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Base64Envelope"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mimeEnvelope");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "MimeEnvelope"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MimeEnvelope"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("base64XMLEnvelope");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Base64XMLEnvelope"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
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
