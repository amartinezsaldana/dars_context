/**
 * InterimOutputDocument.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class InterimOutputDocument  implements java.io.Serializable {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document document;

    private java.lang.String dictionaryId;  // attribute

    private java.math.BigInteger maxSize;  // attribute

    public InterimOutputDocument() {
    }

    public InterimOutputDocument(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document document,
           java.lang.String dictionaryId,
           java.math.BigInteger maxSize) {
           this.documentHash = documentHash;
           this.document = document;
           this.dictionaryId = dictionaryId;
           this.maxSize = maxSize;
    }


    /**
     * Gets the documentHash value for this InterimOutputDocument.
     * 
     * @return documentHash
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash getDocumentHash() {
        return documentHash;
    }


    /**
     * Sets the documentHash value for this InterimOutputDocument.
     * 
     * @param documentHash
     */
    public void setDocumentHash(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash) {
        this.documentHash = documentHash;
    }


    /**
     * Gets the document value for this InterimOutputDocument.
     * 
     * @return document
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document getDocument() {
        return document;
    }


    /**
     * Sets the document value for this InterimOutputDocument.
     * 
     * @param document
     */
    public void setDocument(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document document) {
        this.document = document;
    }


    /**
     * Gets the dictionaryId value for this InterimOutputDocument.
     * 
     * @return dictionaryId
     */
    public java.lang.String getDictionaryId() {
        return dictionaryId;
    }


    /**
     * Sets the dictionaryId value for this InterimOutputDocument.
     * 
     * @param dictionaryId
     */
    public void setDictionaryId(java.lang.String dictionaryId) {
        this.dictionaryId = dictionaryId;
    }


    /**
     * Gets the maxSize value for this InterimOutputDocument.
     * 
     * @return maxSize
     */
    public java.math.BigInteger getMaxSize() {
        return maxSize;
    }


    /**
     * Sets the maxSize value for this InterimOutputDocument.
     * 
     * @param maxSize
     */
    public void setMaxSize(java.math.BigInteger maxSize) {
        this.maxSize = maxSize;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof InterimOutputDocument)) return false;
        InterimOutputDocument other = (InterimOutputDocument) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.documentHash==null && other.getDocumentHash()==null) || 
             (this.documentHash!=null &&
              this.documentHash.equals(other.getDocumentHash()))) &&
            ((this.document==null && other.getDocument()==null) || 
             (this.document!=null &&
              this.document.equals(other.getDocument()))) &&
            ((this.dictionaryId==null && other.getDictionaryId()==null) || 
             (this.dictionaryId!=null &&
              this.dictionaryId.equals(other.getDictionaryId()))) &&
            ((this.maxSize==null && other.getMaxSize()==null) || 
             (this.maxSize!=null &&
              this.maxSize.equals(other.getMaxSize())));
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
        if (getDocumentHash() != null) {
            _hashCode += getDocumentHash().hashCode();
        }
        if (getDocument() != null) {
            _hashCode += getDocument().hashCode();
        }
        if (getDictionaryId() != null) {
            _hashCode += getDictionaryId().hashCode();
        }
        if (getMaxSize() != null) {
            _hashCode += getMaxSize().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(InterimOutputDocument.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">InterimOutputDocument"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dictionaryId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "dictionaryId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxSize");
        attrField.setXmlName(new javax.xml.namespace.QName("", "maxSize"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentHash");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DocumentHash"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">DocumentHash"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("document");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Document"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Document"));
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
