/**
 * ReturnTransformedDocument.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class ReturnTransformedDocument  implements java.io.Serializable {
    private java.math.BigInteger whichReference;  // attribute

    public ReturnTransformedDocument() {
    }

    public ReturnTransformedDocument(
           java.math.BigInteger whichReference) {
           this.whichReference = whichReference;
    }


    /**
     * Gets the whichReference value for this ReturnTransformedDocument.
     * 
     * @return whichReference
     */
    public java.math.BigInteger getWhichReference() {
        return whichReference;
    }


    /**
     * Sets the whichReference value for this ReturnTransformedDocument.
     * 
     * @param whichReference
     */
    public void setWhichReference(java.math.BigInteger whichReference) {
        this.whichReference = whichReference;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ReturnTransformedDocument)) return false;
        ReturnTransformedDocument other = (ReturnTransformedDocument) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.whichReference==null && other.getWhichReference()==null) || 
             (this.whichReference!=null &&
              this.whichReference.equals(other.getWhichReference())));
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
        if (getWhichReference() != null) {
            _hashCode += getWhichReference().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ReturnTransformedDocument.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">ReturnTransformedDocument"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("whichReference");
        attrField.setXmlName(new javax.xml.namespace.QName("", "WhichReference"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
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
