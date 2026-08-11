/**
 * ExtKeyUsageType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class ExtKeyUsageType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected ExtKeyUsageType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _value1 = "id-kp-serverAuth";
    public static final java.lang.String _value2 = "id-kp-clientAuth";
    public static final java.lang.String _value3 = "id-kp-codeSigning";
    public static final java.lang.String _value4 = "id-kp-emailProtection";
    public static final java.lang.String _value5 = "id-kp-profileKeyEncryption";
    public static final java.lang.String _value6 = "id-kp-timeStamping";
    public static final java.lang.String _value7 = "id-kp-OCSPSigning";
    public static final ExtKeyUsageType value1 = new ExtKeyUsageType(_value1);
    public static final ExtKeyUsageType value2 = new ExtKeyUsageType(_value2);
    public static final ExtKeyUsageType value3 = new ExtKeyUsageType(_value3);
    public static final ExtKeyUsageType value4 = new ExtKeyUsageType(_value4);
    public static final ExtKeyUsageType value5 = new ExtKeyUsageType(_value5);
    public static final ExtKeyUsageType value6 = new ExtKeyUsageType(_value6);
    public static final ExtKeyUsageType value7 = new ExtKeyUsageType(_value7);
    public java.lang.String getValue() { return _value_;}
    public static ExtKeyUsageType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        ExtKeyUsageType enumeration = (ExtKeyUsageType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static ExtKeyUsageType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(ExtKeyUsageType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extKeyUsageType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
