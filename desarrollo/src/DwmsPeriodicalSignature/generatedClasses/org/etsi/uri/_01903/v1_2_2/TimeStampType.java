/**
 * TimeStampType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class TimeStampType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.IncludeType[] include;

    private org.w3.www._2000._09.xmldsig.CanonicalizationMethodType canonicalizationMethod;

    private org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType encapsulatedTimeStamp;

    private org.etsi.uri._01903.v1_2_2.AnyType XMLTimeStamp;

    private org.apache.axis.types.Id id;  // attribute

    public TimeStampType() {
    }

    public TimeStampType(
           org.etsi.uri._01903.v1_2_2.IncludeType[] include,
           org.w3.www._2000._09.xmldsig.CanonicalizationMethodType canonicalizationMethod,
           org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType encapsulatedTimeStamp,
           org.etsi.uri._01903.v1_2_2.AnyType XMLTimeStamp,
           org.apache.axis.types.Id id) {
           this.include = include;
           this.canonicalizationMethod = canonicalizationMethod;
           this.encapsulatedTimeStamp = encapsulatedTimeStamp;
           this.XMLTimeStamp = XMLTimeStamp;
           this.id = id;
    }


    /**
     * Gets the include value for this TimeStampType.
     * 
     * @return include
     */
    public org.etsi.uri._01903.v1_2_2.IncludeType[] getInclude() {
        return include;
    }


    /**
     * Sets the include value for this TimeStampType.
     * 
     * @param include
     */
    public void setInclude(org.etsi.uri._01903.v1_2_2.IncludeType[] include) {
        this.include = include;
    }

    public org.etsi.uri._01903.v1_2_2.IncludeType getInclude(int i) {
        return this.include[i];
    }

    public void setInclude(int i, org.etsi.uri._01903.v1_2_2.IncludeType _value) {
        this.include[i] = _value;
    }


    /**
     * Gets the canonicalizationMethod value for this TimeStampType.
     * 
     * @return canonicalizationMethod
     */
    public org.w3.www._2000._09.xmldsig.CanonicalizationMethodType getCanonicalizationMethod() {
        return canonicalizationMethod;
    }


    /**
     * Sets the canonicalizationMethod value for this TimeStampType.
     * 
     * @param canonicalizationMethod
     */
    public void setCanonicalizationMethod(org.w3.www._2000._09.xmldsig.CanonicalizationMethodType canonicalizationMethod) {
        this.canonicalizationMethod = canonicalizationMethod;
    }


    /**
     * Gets the encapsulatedTimeStamp value for this TimeStampType.
     * 
     * @return encapsulatedTimeStamp
     */
    public org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType getEncapsulatedTimeStamp() {
        return encapsulatedTimeStamp;
    }


    /**
     * Sets the encapsulatedTimeStamp value for this TimeStampType.
     * 
     * @param encapsulatedTimeStamp
     */
    public void setEncapsulatedTimeStamp(org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType encapsulatedTimeStamp) {
        this.encapsulatedTimeStamp = encapsulatedTimeStamp;
    }


    /**
     * Gets the XMLTimeStamp value for this TimeStampType.
     * 
     * @return XMLTimeStamp
     */
    public org.etsi.uri._01903.v1_2_2.AnyType getXMLTimeStamp() {
        return XMLTimeStamp;
    }


    /**
     * Sets the XMLTimeStamp value for this TimeStampType.
     * 
     * @param XMLTimeStamp
     */
    public void setXMLTimeStamp(org.etsi.uri._01903.v1_2_2.AnyType XMLTimeStamp) {
        this.XMLTimeStamp = XMLTimeStamp;
    }


    /**
     * Gets the id value for this TimeStampType.
     * 
     * @return id
     */
    public org.apache.axis.types.Id getId() {
        return id;
    }


    /**
     * Sets the id value for this TimeStampType.
     * 
     * @param id
     */
    public void setId(org.apache.axis.types.Id id) {
        this.id = id;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TimeStampType)) return false;
        TimeStampType other = (TimeStampType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.include==null && other.getInclude()==null) || 
             (this.include!=null &&
              java.util.Arrays.equals(this.include, other.getInclude()))) &&
            ((this.canonicalizationMethod==null && other.getCanonicalizationMethod()==null) || 
             (this.canonicalizationMethod!=null &&
              this.canonicalizationMethod.equals(other.getCanonicalizationMethod()))) &&
            ((this.encapsulatedTimeStamp==null && other.getEncapsulatedTimeStamp()==null) || 
             (this.encapsulatedTimeStamp!=null &&
              this.encapsulatedTimeStamp.equals(other.getEncapsulatedTimeStamp()))) &&
            ((this.XMLTimeStamp==null && other.getXMLTimeStamp()==null) || 
             (this.XMLTimeStamp!=null &&
              this.XMLTimeStamp.equals(other.getXMLTimeStamp()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId())));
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
        if (getInclude() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInclude());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInclude(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCanonicalizationMethod() != null) {
            _hashCode += getCanonicalizationMethod().hashCode();
        }
        if (getEncapsulatedTimeStamp() != null) {
            _hashCode += getEncapsulatedTimeStamp().hashCode();
        }
        if (getXMLTimeStamp() != null) {
            _hashCode += getXMLTimeStamp().hashCode();
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TimeStampType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "TimeStampType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("include");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "Include"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "IncludeType"));
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("canonicalizationMethod");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CanonicalizationMethod"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CanonicalizationMethodType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encapsulatedTimeStamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedTimeStamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedPKIDataType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("XMLTimeStamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "XMLTimeStamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType"));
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
