/**
 * KeyInfoType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class KeyInfoType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected KeyInfoType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _X509IssuerSerial = "X509IssuerSerial";
    public static final java.lang.String _X509Certificate = "X509Certificate";
    public static final java.lang.String _X509SubjectName = "X509SubjectName";
    public static final java.lang.String _SecurityTokenReference = "SecurityTokenReference";
    public static final KeyInfoType X509IssuerSerial = new KeyInfoType(_X509IssuerSerial);
    public static final KeyInfoType X509Certificate = new KeyInfoType(_X509Certificate);
    public static final KeyInfoType X509SubjectName = new KeyInfoType(_X509SubjectName);
    public static final KeyInfoType SecurityTokenReference = new KeyInfoType(_SecurityTokenReference);
    public java.lang.String getValue() { return _value_;}
    public static KeyInfoType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        KeyInfoType enumeration = (KeyInfoType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static KeyInfoType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(KeyInfoType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">KeyInfoType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
