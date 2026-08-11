/**
 * RectTypeRotateContents.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class RectTypeRotateContents implements java.io.Serializable {
    private org.apache.axis.types.NonNegativeInteger _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected RectTypeRotateContents(org.apache.axis.types.NonNegativeInteger value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final org.apache.axis.types.NonNegativeInteger _value1 = new org.apache.axis.types.NonNegativeInteger("0");
    public static final org.apache.axis.types.NonNegativeInteger _value2 = new org.apache.axis.types.NonNegativeInteger("90");
    public static final org.apache.axis.types.NonNegativeInteger _value3 = new org.apache.axis.types.NonNegativeInteger("180");
    public static final org.apache.axis.types.NonNegativeInteger _value4 = new org.apache.axis.types.NonNegativeInteger("270");
    public static final RectTypeRotateContents value1 = new RectTypeRotateContents(_value1);
    public static final RectTypeRotateContents value2 = new RectTypeRotateContents(_value2);
    public static final RectTypeRotateContents value3 = new RectTypeRotateContents(_value3);
    public static final RectTypeRotateContents value4 = new RectTypeRotateContents(_value4);
    public org.apache.axis.types.NonNegativeInteger getValue() { return _value_;}
    public static RectTypeRotateContents fromValue(org.apache.axis.types.NonNegativeInteger value)
          throws java.lang.IllegalArgumentException {
        RectTypeRotateContents enumeration = (RectTypeRotateContents)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static RectTypeRotateContents fromString(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        try {
            return fromValue(new org.apache.axis.types.NonNegativeInteger(value));
        } catch (Exception e) {
            throw new java.lang.IllegalArgumentException();
        }
    }
    public boolean equals(java.lang.Object obj) {return (obj == this);}
    public int hashCode() { return toString().hashCode();}
    public java.lang.String toString() { return _value_.toString();}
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
        new org.apache.axis.description.TypeDesc(RectTypeRotateContents.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">RectType>rotateContents"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
