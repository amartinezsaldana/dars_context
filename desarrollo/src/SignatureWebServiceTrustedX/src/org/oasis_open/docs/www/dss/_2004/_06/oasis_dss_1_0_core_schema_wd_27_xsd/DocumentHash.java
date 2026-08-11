/**
 * DocumentHash.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class DocumentHash  extends org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentBaseType  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.DigestMethodType digestMethod;

    private org.w3.www._2000._09.xmldsig.DigestValueType digestValue;

    public DocumentHash() {
    }

    public DocumentHash(
           org.apache.axis.types.Id ID,
           java.lang.String refURI,
           org.apache.axis.types.URI refType,
           org.w3.www._2000._09.xmldsig.TransformType[] transforms,
           byte[] DTD,
           org.w3.www._2000._09.xmldsig.DigestMethodType digestMethod,
           org.w3.www._2000._09.xmldsig.DigestValueType digestValue) {
        super(
        		transforms,
            	DTD,
                ID,
                refURI,
                refType);
        this.digestMethod = digestMethod;
        this.digestValue = digestValue;
    }


    /**
     * Gets the digestMethod value for this DocumentHash.
     * 
     * @return digestMethod
     */
    public org.w3.www._2000._09.xmldsig.DigestMethodType getDigestMethod() {
        return digestMethod;
    }


    /**
     * Sets the digestMethod value for this DocumentHash.
     * 
     * @param digestMethod
     */
    public void setDigestMethod(org.w3.www._2000._09.xmldsig.DigestMethodType digestMethod) {
        this.digestMethod = digestMethod;
    }


    /**
     * Gets the digestValue value for this DocumentHash.
     * 
     * @return digestValue
     */
    public org.w3.www._2000._09.xmldsig.DigestValueType getDigestValue() {
        return digestValue;
    }


    /**
     * Sets the digestValue value for this DocumentHash.
     * 
     * @param digestValue
     */
    public void setDigestValue(org.w3.www._2000._09.xmldsig.DigestValueType digestValue) {
        this.digestValue = digestValue;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DocumentHash)) return false;
        DocumentHash other = (DocumentHash) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.digestMethod==null && other.getDigestMethod()==null) || 
             (this.digestMethod!=null &&
              this.digestMethod.equals(other.getDigestMethod()))) &&
            ((this.digestValue==null && other.getDigestValue()==null) || 
             (this.digestValue!=null &&
              this.digestValue.equals(other.getDigestValue())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getDigestMethod() != null) {
            _hashCode += getDigestMethod().hashCode();
        }
        if (getDigestValue() != null) {
            _hashCode += getDigestValue().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DocumentHash.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">DocumentHash"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digestMethod");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "DigestMethod"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "DigestMethodType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digestValue");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "DigestValue"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "DigestValueType"));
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
