/**
 * TwsEPReadArg.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TwsEPReadArg  implements java.io.Serializable {
    private java.math.BigInteger startAt;

    private java.math.BigInteger nextElements;

    private java.lang.String xpath;  // attribute

    public TwsEPReadArg() {
    }

    public TwsEPReadArg(
           java.math.BigInteger startAt,
           java.math.BigInteger nextElements,
           java.lang.String xpath) {
           this.startAt = startAt;
           this.nextElements = nextElements;
           this.xpath = xpath;
    }


    /**
     * Gets the startAt value for this TwsEPReadArg.
     * 
     * @return startAt
     */
    public java.math.BigInteger getStartAt() {
        return startAt;
    }


    /**
     * Sets the startAt value for this TwsEPReadArg.
     * 
     * @param startAt
     */
    public void setStartAt(java.math.BigInteger startAt) {
        this.startAt = startAt;
    }


    /**
     * Gets the nextElements value for this TwsEPReadArg.
     * 
     * @return nextElements
     */
    public java.math.BigInteger getNextElements() {
        return nextElements;
    }


    /**
     * Sets the nextElements value for this TwsEPReadArg.
     * 
     * @param nextElements
     */
    public void setNextElements(java.math.BigInteger nextElements) {
        this.nextElements = nextElements;
    }


    /**
     * Gets the xpath value for this TwsEPReadArg.
     * 
     * @return xpath
     */
    public java.lang.String getXpath() {
        return xpath;
    }


    /**
     * Sets the xpath value for this TwsEPReadArg.
     * 
     * @param xpath
     */
    public void setXpath(java.lang.String xpath) {
        this.xpath = xpath;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TwsEPReadArg)) return false;
        TwsEPReadArg other = (TwsEPReadArg) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.startAt==null && other.getStartAt()==null) || 
             (this.startAt!=null &&
              this.startAt.equals(other.getStartAt()))) &&
            ((this.nextElements==null && other.getNextElements()==null) || 
             (this.nextElements!=null &&
              this.nextElements.equals(other.getNextElements()))) &&
            ((this.xpath==null && other.getXpath()==null) || 
             (this.xpath!=null &&
              this.xpath.equals(other.getXpath())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getStartAt() != null) {
            _hashCode += getStartAt().hashCode();
        }
        if (getNextElements() != null) {
            _hashCode += getNextElements().hashCode();
        }
        if (getXpath() != null) {
            _hashCode += getXpath().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TwsEPReadArg.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TwsEPReadArg"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("xpath");
        attrField.setXmlName(new javax.xml.namespace.QName("", "xpath"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("startAt");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "startAt"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nextElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "nextElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
