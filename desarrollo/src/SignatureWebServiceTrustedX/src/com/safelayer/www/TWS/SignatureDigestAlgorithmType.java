/**
 * SignatureDigestAlgorithmType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SignatureDigestAlgorithmType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected SignatureDigestAlgorithmType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _md5 = "md5";
    public static final java.lang.String _sha1 = "sha1";
    public static final java.lang.String _id_sha256 = "id_sha256";
    public static final java.lang.String _id_sha384 = "id_sha384";
    public static final java.lang.String _id_sha512 = "id_sha512";
    public static final SignatureDigestAlgorithmType md5 = new SignatureDigestAlgorithmType(_md5);
    public static final SignatureDigestAlgorithmType sha1 = new SignatureDigestAlgorithmType(_sha1);
    public static final SignatureDigestAlgorithmType id_sha256 = new SignatureDigestAlgorithmType(_id_sha256);
    public static final SignatureDigestAlgorithmType id_sha384 = new SignatureDigestAlgorithmType(_id_sha384);
    public static final SignatureDigestAlgorithmType id_sha512 = new SignatureDigestAlgorithmType(_id_sha512);
    public java.lang.String getValue() { return _value_;}
    public static SignatureDigestAlgorithmType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        SignatureDigestAlgorithmType enumeration = (SignatureDigestAlgorithmType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static SignatureDigestAlgorithmType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(SignatureDigestAlgorithmType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureDigestAlgorithmType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
