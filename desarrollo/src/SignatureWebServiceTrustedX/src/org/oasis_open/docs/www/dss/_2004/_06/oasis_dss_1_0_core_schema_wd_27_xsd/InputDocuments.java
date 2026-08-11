/**
 * InputDocuments.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class InputDocuments  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document document;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature base64Signature;

    private com.safelayer.www.TWS.Base64Binary mime;

    private com.safelayer.www.TWS.MimeSignature mimeSignature;

    private org.apache.axis.types.URI documentReference;

    private java.lang.String documentReferenceID;

    private com.safelayer.www.TWS.DocumentItem[] documentItem;

    private org.apache.axis.message.MessageElement [] _any;

    public InputDocuments() {
    }

    public InputDocuments(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document document,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature base64Signature,
           com.safelayer.www.TWS.Base64Binary mime,
           com.safelayer.www.TWS.MimeSignature mimeSignature,
           org.apache.axis.types.URI documentReference,
           java.lang.String documentReferenceID,
           com.safelayer.www.TWS.DocumentItem[] documentItem,
           org.apache.axis.message.MessageElement [] _any) {
           this.document = document;
           this.documentHash = documentHash;
           this.base64Signature = base64Signature;
           this.mime = mime;
           this.mimeSignature = mimeSignature;
           this.documentReference = documentReference;
           this.documentReferenceID = documentReferenceID;
           this.documentItem = documentItem;
           this._any = _any;
    }


    /**
     * Gets the document value for this InputDocuments.
     * 
     * @return document
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document getDocument() {
        return document;
    }


    /**
     * Sets the document value for this InputDocuments.
     * 
     * @param document
     */
    public void setDocument(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document document) {
        this.document = document;
    }


    /**
     * Gets the documentHash value for this InputDocuments.
     * 
     * @return documentHash
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash getDocumentHash() {
        return documentHash;
    }


    /**
     * Sets the documentHash value for this InputDocuments.
     * 
     * @param documentHash
     */
    public void setDocumentHash(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash) {
        this.documentHash = documentHash;
    }


    /**
     * Gets the base64Signature value for this InputDocuments.
     * 
     * @return base64Signature
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature getBase64Signature() {
        return base64Signature;
    }


    /**
     * Sets the base64Signature value for this InputDocuments.
     * 
     * @param base64Signature
     */
    public void setBase64Signature(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature base64Signature) {
        this.base64Signature = base64Signature;
    }


    /**
     * Gets the mime value for this InputDocuments.
     * 
     * @return mime
     */
    public com.safelayer.www.TWS.Base64Binary getMime() {
        return mime;
    }


    /**
     * Sets the mime value for this InputDocuments.
     * 
     * @param mime
     */
    public void setMime(com.safelayer.www.TWS.Base64Binary mime) {
        this.mime = mime;
    }


    /**
     * Gets the mimeSignature value for this InputDocuments.
     * 
     * @return mimeSignature
     */
    public com.safelayer.www.TWS.MimeSignature getMimeSignature() {
        return mimeSignature;
    }


    /**
     * Sets the mimeSignature value for this InputDocuments.
     * 
     * @param mimeSignature
     */
    public void setMimeSignature(com.safelayer.www.TWS.MimeSignature mimeSignature) {
        this.mimeSignature = mimeSignature;
    }


    /**
     * Gets the documentReference value for this InputDocuments.
     * 
     * @return documentReference
     */
    public org.apache.axis.types.URI getDocumentReference() {
        return documentReference;
    }


    /**
     * Sets the documentReference value for this InputDocuments.
     * 
     * @param documentReference
     */
    public void setDocumentReference(org.apache.axis.types.URI documentReference) {
        this.documentReference = documentReference;
    }


    /**
     * Gets the documentReferenceID value for this InputDocuments.
     * 
     * @return documentReferenceID
     */
    public java.lang.String getDocumentReferenceID() {
        return documentReferenceID;
    }


    /**
     * Sets the documentReferenceID value for this InputDocuments.
     * 
     * @param documentReferenceID
     */
    public void setDocumentReferenceID(java.lang.String documentReferenceID) {
        this.documentReferenceID = documentReferenceID;
    }


    /**
     * Gets the documentItem value for this InputDocuments.
     * 
     * @return documentItem
     */
    public com.safelayer.www.TWS.DocumentItem[] getDocumentItem() {
        return documentItem;
    }


    /**
     * Sets the documentItem value for this InputDocuments.
     * 
     * @param documentItem
     */
    public void setDocumentItem(com.safelayer.www.TWS.DocumentItem[] documentItem) {
        this.documentItem = documentItem;
    }

    public com.safelayer.www.TWS.DocumentItem getDocumentItem(int i) {
        return this.documentItem[i];
    }

    public void setDocumentItem(int i, com.safelayer.www.TWS.DocumentItem _value) {
        this.documentItem[i] = _value;
    }


    /**
     * Gets the _any value for this InputDocuments.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this InputDocuments.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof InputDocuments)) return false;
        InputDocuments other = (InputDocuments) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.document==null && other.getDocument()==null) || 
             (this.document!=null &&
              this.document.equals(other.getDocument()))) &&
            ((this.documentHash==null && other.getDocumentHash()==null) || 
             (this.documentHash!=null &&
              this.documentHash.equals(other.getDocumentHash()))) &&
            ((this.base64Signature==null && other.getBase64Signature()==null) || 
             (this.base64Signature!=null &&
              this.base64Signature.equals(other.getBase64Signature()))) &&
            ((this.mime==null && other.getMime()==null) || 
             (this.mime!=null &&
              this.mime.equals(other.getMime()))) &&
            ((this.mimeSignature==null && other.getMimeSignature()==null) || 
             (this.mimeSignature!=null &&
              this.mimeSignature.equals(other.getMimeSignature()))) &&
            ((this.documentReference==null && other.getDocumentReference()==null) || 
             (this.documentReference!=null &&
              this.documentReference.equals(other.getDocumentReference()))) &&
            ((this.documentReferenceID==null && other.getDocumentReferenceID()==null) || 
             (this.documentReferenceID!=null &&
              this.documentReferenceID.equals(other.getDocumentReferenceID()))) &&
            ((this.documentItem==null && other.getDocumentItem()==null) || 
             (this.documentItem!=null &&
              java.util.Arrays.equals(this.documentItem, other.getDocumentItem()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any())));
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
        if (getDocument() != null) {
            _hashCode += getDocument().hashCode();
        }
        if (getDocumentHash() != null) {
            _hashCode += getDocumentHash().hashCode();
        }
        if (getBase64Signature() != null) {
            _hashCode += getBase64Signature().hashCode();
        }
        if (getMime() != null) {
            _hashCode += getMime().hashCode();
        }
        if (getMimeSignature() != null) {
            _hashCode += getMimeSignature().hashCode();
        }
        if (getDocumentReference() != null) {
            _hashCode += getDocumentReference().hashCode();
        }
        if (getDocumentReferenceID() != null) {
            _hashCode += getDocumentReferenceID().hashCode();
        }
        if (getDocumentItem() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDocumentItem());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDocumentItem(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (get_any() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(get_any());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(get_any(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(InputDocuments.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">InputDocuments"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("document");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Document"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Document"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("base64Signature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Base64Signature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Base64Signature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Mime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mimeSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "MimeSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MimeSignature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DocumentReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReferenceType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentReferenceID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DocumentReferenceID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReferenceIDType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentItem");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DocumentItem"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DocumentItem"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
