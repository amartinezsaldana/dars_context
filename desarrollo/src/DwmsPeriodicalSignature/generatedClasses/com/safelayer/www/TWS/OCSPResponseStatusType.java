/**
 * OCSPResponseStatusType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class OCSPResponseStatusType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected OCSPResponseStatusType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _successful = "successful";
    public static final java.lang.String _malformedRequest = "malformedRequest";
    public static final java.lang.String _internalError = "internalError";
    public static final java.lang.String _tryLater = "tryLater";
    public static final java.lang.String _sigRequired = "sigRequired";
    public static final java.lang.String _unauthorized = "unauthorized";
    public static final OCSPResponseStatusType successful = new OCSPResponseStatusType(_successful);
    public static final OCSPResponseStatusType malformedRequest = new OCSPResponseStatusType(_malformedRequest);
    public static final OCSPResponseStatusType internalError = new OCSPResponseStatusType(_internalError);
    public static final OCSPResponseStatusType tryLater = new OCSPResponseStatusType(_tryLater);
    public static final OCSPResponseStatusType sigRequired = new OCSPResponseStatusType(_sigRequired);
    public static final OCSPResponseStatusType unauthorized = new OCSPResponseStatusType(_unauthorized);
    public java.lang.String getValue() { return _value_;}
    public static OCSPResponseStatusType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        OCSPResponseStatusType enumeration = (OCSPResponseStatusType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static OCSPResponseStatusType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(OCSPResponseStatusType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "OCSPResponseStatusType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
