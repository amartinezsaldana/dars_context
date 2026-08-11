/**
 * ReasonCodeType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class ReasonCodeType implements java.io.Serializable {
    private java.lang.String _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected ReasonCodeType(java.lang.String value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final java.lang.String _unspecified = "unspecified";
    public static final java.lang.String _keyCompromise = "keyCompromise";
    public static final java.lang.String _cACompromise = "cACompromise";
    public static final java.lang.String _affiliationChanged = "affiliationChanged";
    public static final java.lang.String _superseded = "superseded";
    public static final java.lang.String _cessationOfOperation = "cessationOfOperation";
    public static final java.lang.String _certificateHold = "certificateHold";
    public static final java.lang.String _removeFromCRL = "removeFromCRL";
    public static final java.lang.String _privilegeWithdrawn = "privilegeWithdrawn";
    public static final java.lang.String _aACompromise = "aACompromise";
    public static final ReasonCodeType unspecified = new ReasonCodeType(_unspecified);
    public static final ReasonCodeType keyCompromise = new ReasonCodeType(_keyCompromise);
    public static final ReasonCodeType cACompromise = new ReasonCodeType(_cACompromise);
    public static final ReasonCodeType affiliationChanged = new ReasonCodeType(_affiliationChanged);
    public static final ReasonCodeType superseded = new ReasonCodeType(_superseded);
    public static final ReasonCodeType cessationOfOperation = new ReasonCodeType(_cessationOfOperation);
    public static final ReasonCodeType certificateHold = new ReasonCodeType(_certificateHold);
    public static final ReasonCodeType removeFromCRL = new ReasonCodeType(_removeFromCRL);
    public static final ReasonCodeType privilegeWithdrawn = new ReasonCodeType(_privilegeWithdrawn);
    public static final ReasonCodeType aACompromise = new ReasonCodeType(_aACompromise);
    public java.lang.String getValue() { return _value_;}
    public static ReasonCodeType fromValue(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        ReasonCodeType enumeration = (ReasonCodeType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static ReasonCodeType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(ReasonCodeType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "reasonCodeType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
