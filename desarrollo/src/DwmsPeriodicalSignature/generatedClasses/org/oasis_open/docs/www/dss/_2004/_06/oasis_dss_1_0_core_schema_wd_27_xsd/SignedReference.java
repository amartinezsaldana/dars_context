/**
 * SignedReference.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class SignedReference  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.TransformType[] transforms;

    private org.apache.axis.types.IDRef whichDocument;  // attribute

    private java.lang.String refId;  // attribute

    public SignedReference() {
    }

    public SignedReference(
           org.w3.www._2000._09.xmldsig.TransformType[] transforms,
           org.apache.axis.types.IDRef whichDocument,
           java.lang.String refId) {
           this.transforms = transforms;
           this.whichDocument = whichDocument;
           this.refId = refId;
    }


    /**
     * Gets the transforms value for this SignedReference.
     * 
     * @return transforms
     */
    public org.w3.www._2000._09.xmldsig.TransformType[] getTransforms() {
        return transforms;
    }


    /**
     * Sets the transforms value for this SignedReference.
     * 
     * @param transforms
     */
    public void setTransforms(org.w3.www._2000._09.xmldsig.TransformType[] transforms) {
        this.transforms = transforms;
    }


    /**
     * Gets the whichDocument value for this SignedReference.
     * 
     * @return whichDocument
     */
    public org.apache.axis.types.IDRef getWhichDocument() {
        return whichDocument;
    }


    /**
     * Sets the whichDocument value for this SignedReference.
     * 
     * @param whichDocument
     */
    public void setWhichDocument(org.apache.axis.types.IDRef whichDocument) {
        this.whichDocument = whichDocument;
    }


    /**
     * Gets the refId value for this SignedReference.
     * 
     * @return refId
     */
    public java.lang.String getRefId() {
        return refId;
    }


    /**
     * Sets the refId value for this SignedReference.
     * 
     * @param refId
     */
    public void setRefId(java.lang.String refId) {
        this.refId = refId;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignedReference)) return false;
        SignedReference other = (SignedReference) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transforms==null && other.getTransforms()==null) || 
             (this.transforms!=null &&
              java.util.Arrays.equals(this.transforms, other.getTransforms()))) &&
            ((this.whichDocument==null && other.getWhichDocument()==null) || 
             (this.whichDocument!=null &&
              this.whichDocument.equals(other.getWhichDocument()))) &&
            ((this.refId==null && other.getRefId()==null) || 
             (this.refId!=null &&
              this.refId.equals(other.getRefId())));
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
        if (getTransforms() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTransforms());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTransforms(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getWhichDocument() != null) {
            _hashCode += getWhichDocument().hashCode();
        }
        if (getRefId() != null) {
            _hashCode += getRefId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SignedReference.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignedReference"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("whichDocument");
        attrField.setXmlName(new javax.xml.namespace.QName("", "WhichDocument"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "IDREF"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("refId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RefId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transforms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Transforms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "TransformsType"));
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
