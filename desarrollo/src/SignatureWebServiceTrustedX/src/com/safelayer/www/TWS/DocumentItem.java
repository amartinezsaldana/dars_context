/**
 * DocumentItem.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class DocumentItem  extends org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentBaseType  implements java.io.Serializable {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType XMLData;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Data base64Data;

    private byte[] base64XML;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash;

    public DocumentItem() {
    }

    public DocumentItem(
           org.apache.axis.types.Id ID,
           java.lang.String refURI,
           org.apache.axis.types.URI refType,
           org.w3.www._2000._09.xmldsig.TransformType[] transforms,
           byte[] DTD,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType XMLData,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Data base64Data,
           byte[] base64XML,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash) {
        super(
        	transforms,
        	DTD,
            ID,
            refURI,
            refType
            );
        this.XMLData = XMLData;
        this.base64Data = base64Data;
        this.base64XML = base64XML;
        this.documentHash = documentHash;
    }


    /**
     * Gets the XMLData value for this DocumentItem.
     * 
     * @return XMLData
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType getXMLData() {
        return XMLData;
    }


    /**
     * Sets the XMLData value for this DocumentItem.
     * 
     * @param XMLData
     */
    public void setXMLData(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType XMLData) {
        this.XMLData = XMLData;
    }


    /**
     * Gets the base64Data value for this DocumentItem.
     * 
     * @return base64Data
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Data getBase64Data() {
        return base64Data;
    }


    /**
     * Sets the base64Data value for this DocumentItem.
     * 
     * @param base64Data
     */
    public void setBase64Data(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Data base64Data) {
        this.base64Data = base64Data;
    }


    /**
     * Gets the base64XML value for this DocumentItem.
     * 
     * @return base64XML
     */
    public byte[] getBase64XML() {
        return base64XML;
    }


    /**
     * Sets the base64XML value for this DocumentItem.
     * 
     * @param base64XML
     */
    public void setBase64XML(byte[] base64XML) {
        this.base64XML = base64XML;
    }


    /**
     * Gets the documentHash value for this DocumentItem.
     * 
     * @return documentHash
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash getDocumentHash() {
        return documentHash;
    }


    /**
     * Sets the documentHash value for this DocumentItem.
     * 
     * @param documentHash
     */
    public void setDocumentHash(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash) {
        this.documentHash = documentHash;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DocumentItem)) return false;
        DocumentItem other = (DocumentItem) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.XMLData==null && other.getXMLData()==null) || 
             (this.XMLData!=null &&
              this.XMLData.equals(other.getXMLData()))) &&
            ((this.base64Data==null && other.getBase64Data()==null) || 
             (this.base64Data!=null &&
              this.base64Data.equals(other.getBase64Data()))) &&
            ((this.base64XML==null && other.getBase64XML()==null) || 
             (this.base64XML!=null &&
              java.util.Arrays.equals(this.base64XML, other.getBase64XML()))) &&
            ((this.documentHash==null && other.getDocumentHash()==null) || 
             (this.documentHash!=null &&
              this.documentHash.equals(other.getDocumentHash())));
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
        if (getXMLData() != null) {
            _hashCode += getXMLData().hashCode();
        }
        if (getBase64Data() != null) {
            _hashCode += getBase64Data().hashCode();
        }
        if (getBase64XML() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBase64XML());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBase64XML(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDocumentHash() != null) {
            _hashCode += getDocumentHash().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DocumentItem.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DocumentItem"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("XMLData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "XMLData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "AnyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("base64Data");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Base64Data"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Base64Data"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("base64XML");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Base64XML"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentHash");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DocumentHash"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">DocumentHash"));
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
