/**
 * RespondWithEnum.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class RespondWithEnum implements java.io.Serializable {
    private org.apache.axis.types.URI _value_;
    private static java.util.HashMap _table_ = new java.util.HashMap();

    // Constructor
    protected RespondWithEnum(org.apache.axis.types.URI value) {
        _value_ = value;
        _table_.put(_value_,this);
    }

    public static final org.apache.axis.types.URI _value1;
    static {
    	try {
            _value1 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#KeyName");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value2;
    static {
    	try {
            _value2 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#KeyValue");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value3;
    static {
    	try {
            _value3 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#X509Cert");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value4;
    static {
    	try {
            _value4 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#X509Chain");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value5;
    static {
    	try {
            _value5 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#X509CRL");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value6;
    static {
    	try {
            _value6 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#RetrievalMethod");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value7;
    static {
    	try {
            _value7 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#PGP");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value8;
    static {
    	try {
            _value8 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#PGPWeb");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value9;
    static {
    	try {
            _value9 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#SPKI");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value10;
    static {
    	try {
            _value10 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#PrivateKey");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final org.apache.axis.types.URI _value11;
    static {
    	try {
            _value11 = new org.apache.axis.types.URI("http://www.w3.org/2002/03/xkms#PKCS10");
        }
        catch (org.apache.axis.types.URI.MalformedURIException mue) {
            throw new java.lang.RuntimeException(mue.toString());
        }
    }

    public static final RespondWithEnum value1 = new RespondWithEnum(_value1);
    public static final RespondWithEnum value2 = new RespondWithEnum(_value2);
    public static final RespondWithEnum value3 = new RespondWithEnum(_value3);
    public static final RespondWithEnum value4 = new RespondWithEnum(_value4);
    public static final RespondWithEnum value5 = new RespondWithEnum(_value5);
    public static final RespondWithEnum value6 = new RespondWithEnum(_value6);
    public static final RespondWithEnum value7 = new RespondWithEnum(_value7);
    public static final RespondWithEnum value8 = new RespondWithEnum(_value8);
    public static final RespondWithEnum value9 = new RespondWithEnum(_value9);
    public static final RespondWithEnum value10 = new RespondWithEnum(_value10);
    public static final RespondWithEnum value11 = new RespondWithEnum(_value11);
    public org.apache.axis.types.URI getValue() { return _value_;}
    public static RespondWithEnum fromValue(org.apache.axis.types.URI value)
          throws java.lang.IllegalArgumentException {
        RespondWithEnum enumeration = (RespondWithEnum)
            _table_.get(value);
        if (enumeration==null) throw new java.lang.IllegalArgumentException();
        return enumeration;
    }
    public static RespondWithEnum fromString(java.lang.String value)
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
        new org.apache.axis.description.TypeDesc(RespondWithEnum.class);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RespondWithEnum"));
    }
    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

}
