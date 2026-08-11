/**
 * SignaturePtr.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class SignaturePtr  implements java.io.Serializable {
    private org.apache.axis.types.IDRef whichDocument;  // attribute

    private java.lang.String XPath;  // attribute

    public SignaturePtr() {
    }

    public SignaturePtr(
           org.apache.axis.types.IDRef whichDocument,
           java.lang.String XPath) {
           this.whichDocument = whichDocument;
           this.XPath = XPath;
    }


    /**
     * Gets the whichDocument value for this SignaturePtr.
     * 
     * @return whichDocument
     */
    public org.apache.axis.types.IDRef getWhichDocument() {
        return whichDocument;
    }


    /**
     * Sets the whichDocument value for this SignaturePtr.
     * 
     * @param whichDocument
     */
    public void setWhichDocument(org.apache.axis.types.IDRef whichDocument) {
        this.whichDocument = whichDocument;
    }


    /**
     * Gets the XPath value for this SignaturePtr.
     * 
     * @return XPath
     */
    public java.lang.String getXPath() {
        return XPath;
    }


    /**
     * Sets the XPath value for this SignaturePtr.
     * 
     * @param XPath
     */
    public void setXPath(java.lang.String XPath) {
        this.XPath = XPath;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignaturePtr)) return false;
        SignaturePtr other = (SignaturePtr) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.whichDocument==null && other.getWhichDocument()==null) || 
             (this.whichDocument!=null &&
              this.whichDocument.equals(other.getWhichDocument()))) &&
            ((this.XPath==null && other.getXPath()==null) || 
             (this.XPath!=null &&
              this.XPath.equals(other.getXPath())));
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
        if (getWhichDocument() != null) {
            _hashCode += getWhichDocument().hashCode();
        }
        if (getXPath() != null) {
            _hashCode += getXPath().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SignaturePtr.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignaturePtr"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("whichDocument");
        attrField.setXmlName(new javax.xml.namespace.QName("", "WhichDocument"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "IDREF"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("XPath");
        attrField.setXmlName(new javax.xml.namespace.QName("", "XPath"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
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
