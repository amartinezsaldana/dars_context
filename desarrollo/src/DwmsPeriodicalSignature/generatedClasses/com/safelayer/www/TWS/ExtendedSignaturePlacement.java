/**
 * ExtendedSignaturePlacement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class ExtendedSignaturePlacement  implements java.io.Serializable {
    private java.lang.String XPathBefore;

    private java.lang.String XPathAfter;

    private java.lang.String XPathFirstChildOf;

    private org.apache.axis.types.IDRef whichDocument;  // attribute

    public ExtendedSignaturePlacement() {
    }

    public ExtendedSignaturePlacement(
           java.lang.String XPathBefore,
           java.lang.String XPathAfter,
           java.lang.String XPathFirstChildOf,
           org.apache.axis.types.IDRef whichDocument) {
           this.XPathBefore = XPathBefore;
           this.XPathAfter = XPathAfter;
           this.XPathFirstChildOf = XPathFirstChildOf;
           this.whichDocument = whichDocument;
    }


    /**
     * Gets the XPathBefore value for this ExtendedSignaturePlacement.
     * 
     * @return XPathBefore
     */
    public java.lang.String getXPathBefore() {
        return XPathBefore;
    }


    /**
     * Sets the XPathBefore value for this ExtendedSignaturePlacement.
     * 
     * @param XPathBefore
     */
    public void setXPathBefore(java.lang.String XPathBefore) {
        this.XPathBefore = XPathBefore;
    }


    /**
     * Gets the XPathAfter value for this ExtendedSignaturePlacement.
     * 
     * @return XPathAfter
     */
    public java.lang.String getXPathAfter() {
        return XPathAfter;
    }


    /**
     * Sets the XPathAfter value for this ExtendedSignaturePlacement.
     * 
     * @param XPathAfter
     */
    public void setXPathAfter(java.lang.String XPathAfter) {
        this.XPathAfter = XPathAfter;
    }


    /**
     * Gets the XPathFirstChildOf value for this ExtendedSignaturePlacement.
     * 
     * @return XPathFirstChildOf
     */
    public java.lang.String getXPathFirstChildOf() {
        return XPathFirstChildOf;
    }


    /**
     * Sets the XPathFirstChildOf value for this ExtendedSignaturePlacement.
     * 
     * @param XPathFirstChildOf
     */
    public void setXPathFirstChildOf(java.lang.String XPathFirstChildOf) {
        this.XPathFirstChildOf = XPathFirstChildOf;
    }


    /**
     * Gets the whichDocument value for this ExtendedSignaturePlacement.
     * 
     * @return whichDocument
     */
    public org.apache.axis.types.IDRef getWhichDocument() {
        return whichDocument;
    }


    /**
     * Sets the whichDocument value for this ExtendedSignaturePlacement.
     * 
     * @param whichDocument
     */
    public void setWhichDocument(org.apache.axis.types.IDRef whichDocument) {
        this.whichDocument = whichDocument;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ExtendedSignaturePlacement)) return false;
        ExtendedSignaturePlacement other = (ExtendedSignaturePlacement) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.XPathBefore==null && other.getXPathBefore()==null) || 
             (this.XPathBefore!=null &&
              this.XPathBefore.equals(other.getXPathBefore()))) &&
            ((this.XPathAfter==null && other.getXPathAfter()==null) || 
             (this.XPathAfter!=null &&
              this.XPathAfter.equals(other.getXPathAfter()))) &&
            ((this.XPathFirstChildOf==null && other.getXPathFirstChildOf()==null) || 
             (this.XPathFirstChildOf!=null &&
              this.XPathFirstChildOf.equals(other.getXPathFirstChildOf()))) &&
            ((this.whichDocument==null && other.getWhichDocument()==null) || 
             (this.whichDocument!=null &&
              this.whichDocument.equals(other.getWhichDocument())));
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
        if (getXPathBefore() != null) {
            _hashCode += getXPathBefore().hashCode();
        }
        if (getXPathAfter() != null) {
            _hashCode += getXPathAfter().hashCode();
        }
        if (getXPathFirstChildOf() != null) {
            _hashCode += getXPathFirstChildOf().hashCode();
        }
        if (getWhichDocument() != null) {
            _hashCode += getWhichDocument().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ExtendedSignaturePlacement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ExtendedSignaturePlacement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("whichDocument");
        attrField.setXmlName(new javax.xml.namespace.QName("", "WhichDocument"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "IDREF"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("XPathBefore");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "XPathBefore"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("XPathAfter");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "XPathAfter"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("XPathFirstChildOf");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "XPathFirstChildOf"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
