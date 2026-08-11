/**
 * SignatureFormType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SignatureFormType implements java.io.Serializable {
    private org.apache.axis.types.URI _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected SignatureFormType(org.apache.axis.types.URI value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final org.apache.axis.types.URI _value1;
    static {
    	try {
            _value1 = new org.apache.axis.types.URI("urn:oasis:names:tc:dss:1.0:profiles:XAdES:forms:BES");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value2;
    static {
    	try {
            _value2 = new org.apache.axis.types.URI("urn:oasis:names:tc:dss:1.0:profiles:XAdES:forms:ES-T");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value3;
    static {
    	try {
            _value3 = new org.apache.axis.types.URI("urn:oasis:names:tc:dss:1.0:profiles:XAdES:forms:ES-C");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value4;
    static {
    	try {
            _value4 = new org.apache.axis.types.URI("urn:oasis:names:tc:dss:1.0:profiles:XAdES:forms:ES-A");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value5;
    static {
    	try {
            _value5 = new org.apache.axis.types.URI("urn:safelayer:tws:dss:1.0:profiles:NoAdES");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value6;
    static {
    	try {
            _value6 = new org.apache.axis.types.URI("urn:oasis:names:tc:dss:1.0:profiles:XAdES:forms:EPES");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value7;
    static {
    	try {
            _value7 = new org.apache.axis.types.URI("urn:oasis:names:tc:dss:1.0:profiles:XAdES:forms:ES-XL");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final SignatureFormType value1 = new SignatureFormType(_value1);
    public static final SignatureFormType value2 = new SignatureFormType(_value2);
    public static final SignatureFormType value3 = new SignatureFormType(_value3);
    public static final SignatureFormType value4 = new SignatureFormType(_value4);
    public static final SignatureFormType value5 = new SignatureFormType(_value5);
    public static final SignatureFormType value6 = new SignatureFormType(_value6);
    public static final SignatureFormType value7 = new SignatureFormType(_value7);
    public org.apache.axis.types.URI getValue() { return _value_;}
    public static SignatureFormType fromValue(org.apache.axis.types.URI value)
          throws java.lang.IllegalArgumentException {
        SignatureFormType enumeration = (SignatureFormType)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static SignatureFormType fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(SignatureFormType.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureFormType"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
