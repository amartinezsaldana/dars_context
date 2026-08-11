/**
 * DocumentBaseType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public abstract class DocumentBaseType  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.TransformType[] transforms;

    private byte[] DTD;

    private org.apache.axis.types.Id ID;  // attribute

    private java.lang.String refURI;  // attribute

    private org.apache.axis.types.URI refType;  // attribute

    public DocumentBaseType() {
    }

    public DocumentBaseType(
           org.w3.www._2000._09.xmldsig.TransformType[] transforms,
           byte[] DTD,
           org.apache.axis.types.Id ID,
           java.lang.String refURI,
           org.apache.axis.types.URI refType) {
           this.transforms = transforms;
           this.DTD = DTD;
           this.ID = ID;
           this.refURI = refURI;
           this.refType = refType;
    }


    /**
     * Gets the transforms value for this DocumentBaseType.
     * 
     * @return transforms
     */
    public org.w3.www._2000._09.xmldsig.TransformType[] getTransforms() {
        return transforms;
    }


    /**
     * Sets the transforms value for this DocumentBaseType.
     * 
     * @param transforms
     */
    public void setTransforms(org.w3.www._2000._09.xmldsig.TransformType[] transforms) {
        this.transforms = transforms;
    }


    /**
     * Gets the DTD value for this DocumentBaseType.
     * 
     * @return DTD
     */
    public byte[] getDTD() {
        return DTD;
    }


    /**
     * Sets the DTD value for this DocumentBaseType.
     * 
     * @param DTD
     */
    public void setDTD(byte[] DTD) {
        this.DTD = DTD;
    }


    /**
     * Gets the ID value for this DocumentBaseType.
     * 
     * @return ID
     */
    public org.apache.axis.types.Id getID() {
        return ID;
    }


    /**
     * Sets the ID value for this DocumentBaseType.
     * 
     * @param ID
     */
    public void setID(org.apache.axis.types.Id ID) {
        this.ID = ID;
    }


    /**
     * Gets the refURI value for this DocumentBaseType.
     * 
     * @return refURI
     */
    public java.lang.String getRefURI() {
        return refURI;
    }


    /**
     * Sets the refURI value for this DocumentBaseType.
     * 
     * @param refURI
     */
    public void setRefURI(java.lang.String refURI) {
        this.refURI = refURI;
    }


    /**
     * Gets the refType value for this DocumentBaseType.
     * 
     * @return refType
     */
    public org.apache.axis.types.URI getRefType() {
        return refType;
    }


    /**
     * Sets the refType value for this DocumentBaseType.
     * 
     * @param refType
     */
    public void setRefType(org.apache.axis.types.URI refType) {
        this.refType = refType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DocumentBaseType)) return false;
        DocumentBaseType other = (DocumentBaseType) obj;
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
            ((this.DTD==null && other.getDTD()==null) || 
             (this.DTD!=null &&
              java.util.Arrays.equals(this.DTD, other.getDTD()))) &&
            ((this.ID==null && other.getID()==null) || 
             (this.ID!=null &&
              this.ID.equals(other.getID()))) &&
            ((this.refURI==null && other.getRefURI()==null) || 
             (this.refURI!=null &&
              this.refURI.equals(other.getRefURI()))) &&
            ((this.refType==null && other.getRefType()==null) || 
             (this.refType!=null &&
              this.refType.equals(other.getRefType())));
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
        if (getDTD() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDTD());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDTD(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getID() != null) {
            _hashCode += getID().hashCode();
        }
        if (getRefURI() != null) {
            _hashCode += getRefURI().hashCode();
        }
        if (getRefType() != null) {
            _hashCode += getRefType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DocumentBaseType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DocumentBaseType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("refURI");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RefURI"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("refType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RefType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transforms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Transforms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "TransformsType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("DTD");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DTD"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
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
