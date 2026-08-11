/**
 * IncludeObject.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class IncludeObject  implements java.io.Serializable {
    private org.apache.axis.types.IDRef whichDocument;  // attribute

    private boolean hasObjectTagsAndAttributesSet;  // attribute

    private java.lang.String objId;  // attribute

    private java.lang.Boolean createReference;  // attribute

    public IncludeObject() {
    }

    public IncludeObject(
           org.apache.axis.types.IDRef whichDocument,
           boolean hasObjectTagsAndAttributesSet,
           java.lang.String objId,
           java.lang.Boolean createReference) {
           this.whichDocument = whichDocument;
           this.hasObjectTagsAndAttributesSet = hasObjectTagsAndAttributesSet;
           this.objId = objId;
           this.createReference = createReference;
    }


    /**
     * Gets the whichDocument value for this IncludeObject.
     * 
     * @return whichDocument
     */
    public org.apache.axis.types.IDRef getWhichDocument() {
        return whichDocument;
    }


    /**
     * Sets the whichDocument value for this IncludeObject.
     * 
     * @param whichDocument
     */
    public void setWhichDocument(org.apache.axis.types.IDRef whichDocument) {
        this.whichDocument = whichDocument;
    }


    /**
     * Gets the hasObjectTagsAndAttributesSet value for this IncludeObject.
     * 
     * @return hasObjectTagsAndAttributesSet
     */
    public boolean isHasObjectTagsAndAttributesSet() {
        return hasObjectTagsAndAttributesSet;
    }


    /**
     * Sets the hasObjectTagsAndAttributesSet value for this IncludeObject.
     * 
     * @param hasObjectTagsAndAttributesSet
     */
    public void setHasObjectTagsAndAttributesSet(boolean hasObjectTagsAndAttributesSet) {
        this.hasObjectTagsAndAttributesSet = hasObjectTagsAndAttributesSet;
    }


    /**
     * Gets the objId value for this IncludeObject.
     * 
     * @return objId
     */
    public java.lang.String getObjId() {
        return objId;
    }


    /**
     * Sets the objId value for this IncludeObject.
     * 
     * @param objId
     */
    public void setObjId(java.lang.String objId) {
        this.objId = objId;
    }


    /**
     * Gets the createReference value for this IncludeObject.
     * 
     * @return createReference
     */
    public java.lang.Boolean getCreateReference() {
        return createReference;
    }


    /**
     * Sets the createReference value for this IncludeObject.
     * 
     * @param createReference
     */
    public void setCreateReference(java.lang.Boolean createReference) {
        this.createReference = createReference;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof IncludeObject)) return false;
        IncludeObject other = (IncludeObject) obj;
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
            this.hasObjectTagsAndAttributesSet == other.isHasObjectTagsAndAttributesSet() &&
            ((this.objId==null && other.getObjId()==null) || 
             (this.objId!=null &&
              this.objId.equals(other.getObjId()))) &&
            ((this.createReference==null && other.getCreateReference()==null) || 
             (this.createReference!=null &&
              this.createReference.equals(other.getCreateReference())));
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
        _hashCode += (isHasObjectTagsAndAttributesSet() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getObjId() != null) {
            _hashCode += getObjId().hashCode();
        }
        if (getCreateReference() != null) {
            _hashCode += getCreateReference().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(IncludeObject.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeObject"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("whichDocument");
        attrField.setXmlName(new javax.xml.namespace.QName("", "WhichDocument"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "IDREF"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hasObjectTagsAndAttributesSet");
        attrField.setXmlName(new javax.xml.namespace.QName("", "hasObjectTagsAndAttributesSet"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("objId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ObjId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("createReference");
        attrField.setXmlName(new javax.xml.namespace.QName("", "createReference"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
