/**
 * AvaliableServicesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class AvaliableServicesType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected AvaliableServicesType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _DigitalSignature = "DigitalSignature";
    public static final java.lang.String _TimeStamp = "TimeStamp";
    public static final java.lang.String _OCSPToken = "OCSPToken";
    public static final java.lang.String _DigitalEncipherment = "DigitalEncipherment";
    public static final java.lang.String _KeyCustody = "KeyCustody";
    public static final AvaliableServicesType DigitalSignature = new AvaliableServicesType(_DigitalSignature);
    public static final AvaliableServicesType TimeStamp = new AvaliableServicesType(_TimeStamp);
    public static final AvaliableServicesType OCSPToken = new AvaliableServicesType(_OCSPToken);
    public static final AvaliableServicesType DigitalEncipherment = new AvaliableServicesType(_DigitalEncipherment);
    public static final AvaliableServicesType KeyCustody = new AvaliableServicesType(_KeyCustody);
    public java.lang.String getValue() { return _value_;}
    public static AvaliableServicesType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        AvaliableServicesType enumeration = (AvaliableServicesType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static AvaliableServicesType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(AvaliableServicesType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AvaliableServicesType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
