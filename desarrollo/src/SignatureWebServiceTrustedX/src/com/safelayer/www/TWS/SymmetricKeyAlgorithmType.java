/**
 * SymmetricKeyAlgorithmType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SymmetricKeyAlgorithmType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected SymmetricKeyAlgorithmType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _value1 = "aes-128";
    public static final java.lang.String _value2 = "aes-192";
    public static final java.lang.String _value3 = "aes-256";
    public static final java.lang.String _value4 = "des-ede3";
    public static final java.lang.String _value5 = "des";
    public static final SymmetricKeyAlgorithmType value1 = new SymmetricKeyAlgorithmType(_value1);
    public static final SymmetricKeyAlgorithmType value2 = new SymmetricKeyAlgorithmType(_value2);
    public static final SymmetricKeyAlgorithmType value3 = new SymmetricKeyAlgorithmType(_value3);
    public static final SymmetricKeyAlgorithmType value4 = new SymmetricKeyAlgorithmType(_value4);
    public static final SymmetricKeyAlgorithmType value5 = new SymmetricKeyAlgorithmType(_value5);
    public java.lang.String getValue() { return _value_;}
    public static SymmetricKeyAlgorithmType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        SymmetricKeyAlgorithmType enumeration = (SymmetricKeyAlgorithmType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static SymmetricKeyAlgorithmType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(SymmetricKeyAlgorithmType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricKeyAlgorithmType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
