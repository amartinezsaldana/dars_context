/**
 * SymmetricAlgorithmType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SymmetricAlgorithmType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected SymmetricAlgorithmType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _value1 = "id_aes128_CBC";
    public static final java.lang.String _value2 = "id_aes192_CBC";
    public static final java.lang.String _value3 = "id_aes256_CBC";
    public static final java.lang.String _value4 = "rsadsi-encryptionAlgorithm-des-ede3-cbc";
    public static final java.lang.String _value5 = "secsig-algorithm-des-cbc";
    public static final java.lang.String _value6 = "as_sys_sec_alg_ideaCBC";
    public static final java.lang.String _value7 = "urn:id:aes128-cbc";
    public static final java.lang.String _value8 = "urn:id:aes192-cbc";
    public static final java.lang.String _value9 = "urn:id:aes256-cbc";
    public static final java.lang.String _value10 = "urn:id:tripledes-cbc";
    public static final java.lang.String _value11 = "urn:rsasdi-com:rc2-cbc";
    public static final java.lang.String _value12 = "urn:rsasdi-com:rc4";
    public static final SymmetricAlgorithmType value1 = new SymmetricAlgorithmType(_value1);
    public static final SymmetricAlgorithmType value2 = new SymmetricAlgorithmType(_value2);
    public static final SymmetricAlgorithmType value3 = new SymmetricAlgorithmType(_value3);
    public static final SymmetricAlgorithmType value4 = new SymmetricAlgorithmType(_value4);
    public static final SymmetricAlgorithmType value5 = new SymmetricAlgorithmType(_value5);
    public static final SymmetricAlgorithmType value6 = new SymmetricAlgorithmType(_value6);
    public static final SymmetricAlgorithmType value7 = new SymmetricAlgorithmType(_value7);
    public static final SymmetricAlgorithmType value8 = new SymmetricAlgorithmType(_value8);
    public static final SymmetricAlgorithmType value9 = new SymmetricAlgorithmType(_value9);
    public static final SymmetricAlgorithmType value10 = new SymmetricAlgorithmType(_value10);
    public static final SymmetricAlgorithmType value11 = new SymmetricAlgorithmType(_value11);
    public static final SymmetricAlgorithmType value12 = new SymmetricAlgorithmType(_value12);
    public java.lang.String getValue() { return _value_;}
    public static SymmetricAlgorithmType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        SymmetricAlgorithmType enumeration = (SymmetricAlgorithmType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static SymmetricAlgorithmType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(SymmetricAlgorithmType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricAlgorithmType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
