/**
 * SignatureAlgorithmType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SignatureAlgorithmType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected SignatureAlgorithmType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _value1 = "pkcs1-sha1WithRsaSignature";
    public static final java.lang.String _value2 = "pkcs1-sha256WithRSAEncryption";
    public static final java.lang.String _value3 = "pkcs1-sha384WithRSAEncryption";
    public static final java.lang.String _value4 = "pkcs1-sha512WithRSAEncryption";
    public static final java.lang.String _value5 = "pkcs1-md5WithRSAEncryption";
    public static final java.lang.String _value6 = "pkcs1-md2WithRSAEncryption";
    public static final java.lang.String _value7 = "id-dsa-with-sha1";
    public static final SignatureAlgorithmType value1 = new SignatureAlgorithmType(_value1);
    public static final SignatureAlgorithmType value2 = new SignatureAlgorithmType(_value2);
    public static final SignatureAlgorithmType value3 = new SignatureAlgorithmType(_value3);
    public static final SignatureAlgorithmType value4 = new SignatureAlgorithmType(_value4);
    public static final SignatureAlgorithmType value5 = new SignatureAlgorithmType(_value5);
    public static final SignatureAlgorithmType value6 = new SignatureAlgorithmType(_value6);
    public static final SignatureAlgorithmType value7 = new SignatureAlgorithmType(_value7);
    public java.lang.String getValue() { return _value_;}
    public static SignatureAlgorithmType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        SignatureAlgorithmType enumeration = (SignatureAlgorithmType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static SignatureAlgorithmType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(SignatureAlgorithmType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureAlgorithmType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
