/**
 * KeyUsageType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class KeyUsageType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected KeyUsageType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _digitalSignature = "digitalSignature";
    public static final java.lang.String _nonRepudiation = "nonRepudiation";
    public static final java.lang.String _keyEncipherment = "keyEncipherment";
    public static final java.lang.String _dataEncipherment = "dataEncipherment";
    public static final java.lang.String _keyAgreement = "keyAgreement";
    public static final java.lang.String _keyCertSign = "keyCertSign";
    public static final java.lang.String _cRLSign = "cRLSign";
    public static final java.lang.String _encipherOnly = "encipherOnly";
    public static final java.lang.String _decipherOnly = "decipherOnly";
    public static final KeyUsageType digitalSignature = new KeyUsageType(_digitalSignature);
    public static final KeyUsageType nonRepudiation = new KeyUsageType(_nonRepudiation);
    public static final KeyUsageType keyEncipherment = new KeyUsageType(_keyEncipherment);
    public static final KeyUsageType dataEncipherment = new KeyUsageType(_dataEncipherment);
    public static final KeyUsageType keyAgreement = new KeyUsageType(_keyAgreement);
    public static final KeyUsageType keyCertSign = new KeyUsageType(_keyCertSign);
    public static final KeyUsageType cRLSign = new KeyUsageType(_cRLSign);
    public static final KeyUsageType encipherOnly = new KeyUsageType(_encipherOnly);
    public static final KeyUsageType decipherOnly = new KeyUsageType(_decipherOnly);
    public java.lang.String getValue() { return _value_;}
    public static KeyUsageType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        KeyUsageType enumeration = (KeyUsageType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static KeyUsageType fromString(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        return fromValue(value);
    }
    public boolean equals(java.lang.Object obj) {return (obj == this);}
    public int hashCode() { return toString().hashCode();}
    public java.lang.String toString() { return _value_;}
    public java.lang.Object readResolve() throws java.io.ObjectStreamException { return fromValue(_value_);}
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new org.apache.axis.encoding.ser.EnumSerializer(
            _javaType, _xmlType);
    }
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new org.apache.axis.encoding.ser.EnumDeserializer(
            _javaType, _xmlType);
    }
    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(KeyUsageType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "keyUsageType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
