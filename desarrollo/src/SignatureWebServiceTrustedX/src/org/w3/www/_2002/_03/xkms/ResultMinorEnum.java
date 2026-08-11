/**
 * ResultMinorEnum.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class ResultMinorEnum implements java.io.Serializable {
    private org.apache.axis.types.URI _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected ResultMinorEnum(org.apache.axis.types.URI value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final org.apache.axis.types.URI _value1;
    static {
    	try {
            _value1 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#NoMatch");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value2;
    static {
    	try {
            _value2 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#TooManyResponses");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value3;
    static {
    	try {
            _value3 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#Incomplete");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value4;
    static {
    	try {
            _value4 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#Failure");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value5;
    static {
    	try {
            _value5 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#Refused");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value6;
    static {
    	try {
            _value6 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#NoAuthentication");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value7;
    static {
    	try {
            _value7 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#MessageNotSupported");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value8;
    static {
    	try {
            _value8 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#UnknownResponseId");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value9;
    static {
    	try {
            _value9 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#RepresentRequired");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value10;
    static {
    	try {
            _value10 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#NotSynchronous");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value11;
    static {
    	try {
            _value11 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#OptionalElementNotSupported");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value12;
    static {
    	try {
            _value12 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#ProofOfPossessionRequired");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value13;
    static {
    	try {
            _value13 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#TimeInstantNotSupported");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value14;
    static {
    	try {
            _value14 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#TimeInstantOutOfRange");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final ResultMinorEnum value1 = new ResultMinorEnum(_value1);
    public static final ResultMinorEnum value2 = new ResultMinorEnum(_value2);
    public static final ResultMinorEnum value3 = new ResultMinorEnum(_value3);
    public static final ResultMinorEnum value4 = new ResultMinorEnum(_value4);
    public static final ResultMinorEnum value5 = new ResultMinorEnum(_value5);
    public static final ResultMinorEnum value6 = new ResultMinorEnum(_value6);
    public static final ResultMinorEnum value7 = new ResultMinorEnum(_value7);
    public static final ResultMinorEnum value8 = new ResultMinorEnum(_value8);
    public static final ResultMinorEnum value9 = new ResultMinorEnum(_value9);
    public static final ResultMinorEnum value10 = new ResultMinorEnum(_value10);
    public static final ResultMinorEnum value11 = new ResultMinorEnum(_value11);
    public static final ResultMinorEnum value12 = new ResultMinorEnum(_value12);
    public static final ResultMinorEnum value13 = new ResultMinorEnum(_value13);
    public static final ResultMinorEnum value14 = new ResultMinorEnum(_value14);
    public org.apache.axis.types.URI getValue() { return _value_;}
    public static ResultMinorEnum fromValue(org.apache.axis.types.URI value)
          throws java.lang.IllegalArgumentException {
        ResultMinorEnum enumeration = (ResultMinorEnum)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static ResultMinorEnum fromString(java.lang.String value)
          throws java.lang.IllegalArgumentException {
        try {
            return fromValue(new org.apache.axis.types.URI(value));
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
        new org.apache.axis.description.TypeDesc(ResultMinorEnum.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResultMinorEnum"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
