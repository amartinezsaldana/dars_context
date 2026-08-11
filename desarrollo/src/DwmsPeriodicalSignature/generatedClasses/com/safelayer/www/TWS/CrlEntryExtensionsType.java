/**
 * CrlEntryExtensionsType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class CrlEntryExtensionsType  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private com.safelayer.www.TWS.ReasonCodeType[] reason;

    private java.util.Calendar[] invalidityDate;

    private java.lang.String[] certificateIssuer;

    private org.apache.axis.message.MessageElement [] _any;

    public CrlEntryExtensionsType() {
    }

    public CrlEntryExtensionsType(
           com.safelayer.www.TWS.ReasonCodeType[] reason,
           java.util.Calendar[] invalidityDate,
           java.lang.String[] certificateIssuer,
           org.apache.axis.message.MessageElement [] _any) {
           this.reason = reason;
           this.invalidityDate = invalidityDate;
           this.certificateIssuer = certificateIssuer;
           this._any = _any;
    }


    /**
     * Gets the reason value for this CrlEntryExtensionsType.
     * 
     * @return reason
     */
    public com.safelayer.www.TWS.ReasonCodeType[] getReason() {
        return reason;
    }


    /**
     * Sets the reason value for this CrlEntryExtensionsType.
     * 
     * @param reason
     */
    public void setReason(com.safelayer.www.TWS.ReasonCodeType[] reason) {
        this.reason = reason;
    }

    public com.safelayer.www.TWS.ReasonCodeType getReason(int i) {
        return this.reason[i];
    }

    public void setReason(int i, com.safelayer.www.TWS.ReasonCodeType _value) {
        this.reason[i] = _value;
    }


    /**
     * Gets the invalidityDate value for this CrlEntryExtensionsType.
     * 
     * @return invalidityDate
     */
    public java.util.Calendar[] getInvalidityDate() {
        return invalidityDate;
    }


    /**
     * Sets the invalidityDate value for this CrlEntryExtensionsType.
     * 
     * @param invalidityDate
     */
    public void setInvalidityDate(java.util.Calendar[] invalidityDate) {
        this.invalidityDate = invalidityDate;
    }

    public java.util.Calendar getInvalidityDate(int i) {
        return this.invalidityDate[i];
    }

    public void setInvalidityDate(int i, java.util.Calendar _value) {
        this.invalidityDate[i] = _value;
    }


    /**
     * Gets the certificateIssuer value for this CrlEntryExtensionsType.
     * 
     * @return certificateIssuer
     */
    public java.lang.String[] getCertificateIssuer() {
        return certificateIssuer;
    }


    /**
     * Sets the certificateIssuer value for this CrlEntryExtensionsType.
     * 
     * @param certificateIssuer
     */
    public void setCertificateIssuer(java.lang.String[] certificateIssuer) {
        this.certificateIssuer = certificateIssuer;
    }

    public java.lang.String getCertificateIssuer(int i) {
        return this.certificateIssuer[i];
    }

    public void setCertificateIssuer(int i, java.lang.String _value) {
        this.certificateIssuer[i] = _value;
    }


    /**
     * Gets the _any value for this CrlEntryExtensionsType.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this CrlEntryExtensionsType.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CrlEntryExtensionsType)) return false;
        CrlEntryExtensionsType other = (CrlEntryExtensionsType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.reason==null && other.getReason()==null) || 
             (this.reason!=null &&
              java.util.Arrays.equals(this.reason, other.getReason()))) &&
            ((this.invalidityDate==null && other.getInvalidityDate()==null) || 
             (this.invalidityDate!=null &&
              java.util.Arrays.equals(this.invalidityDate, other.getInvalidityDate()))) &&
            ((this.certificateIssuer==null && other.getCertificateIssuer()==null) || 
             (this.certificateIssuer!=null &&
              java.util.Arrays.equals(this.certificateIssuer, other.getCertificateIssuer()))) &&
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
        if (getReason() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getReason());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getReason(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInvalidityDate() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInvalidityDate());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInvalidityDate(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCertificateIssuer() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCertificateIssuer());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCertificateIssuer(), i);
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CrlEntryExtensionsType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlEntryExtensionsType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reason");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "reason"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "reasonCodeType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("invalidityDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "invalidityDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certificateIssuer");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificateIssuer"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
