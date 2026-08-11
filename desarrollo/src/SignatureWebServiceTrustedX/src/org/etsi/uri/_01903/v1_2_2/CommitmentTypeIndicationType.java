/**
 * CommitmentTypeIndicationType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class CommitmentTypeIndicationType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.ObjectIdentifierType commitmentTypeId;

    private org.apache.axis.types.URI[] objectReference;

    private java.lang.Object allSignedDataObjects;

    private org.etsi.uri._01903.v1_2_2.AnyType[] commitmentTypeQualifiers;

    public CommitmentTypeIndicationType() {
    }

    public CommitmentTypeIndicationType(
           org.etsi.uri._01903.v1_2_2.ObjectIdentifierType commitmentTypeId,
           org.apache.axis.types.URI[] objectReference,
           java.lang.Object allSignedDataObjects,
           org.etsi.uri._01903.v1_2_2.AnyType[] commitmentTypeQualifiers) {
           this.commitmentTypeId = commitmentTypeId;
           this.objectReference = objectReference;
           this.allSignedDataObjects = allSignedDataObjects;
           this.commitmentTypeQualifiers = commitmentTypeQualifiers;
    }


    /**
     * Gets the commitmentTypeId value for this CommitmentTypeIndicationType.
     * 
     * @return commitmentTypeId
     */
    public org.etsi.uri._01903.v1_2_2.ObjectIdentifierType getCommitmentTypeId() {
        return commitmentTypeId;
    }


    /**
     * Sets the commitmentTypeId value for this CommitmentTypeIndicationType.
     * 
     * @param commitmentTypeId
     */
    public void setCommitmentTypeId(org.etsi.uri._01903.v1_2_2.ObjectIdentifierType commitmentTypeId) {
        this.commitmentTypeId = commitmentTypeId;
    }


    /**
     * Gets the objectReference value for this CommitmentTypeIndicationType.
     * 
     * @return objectReference
     */
    public org.apache.axis.types.URI[] getObjectReference() {
        return objectReference;
    }


    /**
     * Sets the objectReference value for this CommitmentTypeIndicationType.
     * 
     * @param objectReference
     */
    public void setObjectReference(org.apache.axis.types.URI[] objectReference) {
        this.objectReference = objectReference;
    }

    public org.apache.axis.types.URI getObjectReference(int i) {
        return this.objectReference[i];
    }

    public void setObjectReference(int i, org.apache.axis.types.URI _value) {
        this.objectReference[i] = _value;
    }


    /**
     * Gets the allSignedDataObjects value for this CommitmentTypeIndicationType.
     * 
     * @return allSignedDataObjects
     */
    public java.lang.Object getAllSignedDataObjects() {
        return allSignedDataObjects;
    }


    /**
     * Sets the allSignedDataObjects value for this CommitmentTypeIndicationType.
     * 
     * @param allSignedDataObjects
     */
    public void setAllSignedDataObjects(java.lang.Object allSignedDataObjects) {
        this.allSignedDataObjects = allSignedDataObjects;
    }


    /**
     * Gets the commitmentTypeQualifiers value for this CommitmentTypeIndicationType.
     * 
     * @return commitmentTypeQualifiers
     */
    public org.etsi.uri._01903.v1_2_2.AnyType[] getCommitmentTypeQualifiers() {
        return commitmentTypeQualifiers;
    }


    /**
     * Sets the commitmentTypeQualifiers value for this CommitmentTypeIndicationType.
     * 
     * @param commitmentTypeQualifiers
     */
    public void setCommitmentTypeQualifiers(org.etsi.uri._01903.v1_2_2.AnyType[] commitmentTypeQualifiers) {
        this.commitmentTypeQualifiers = commitmentTypeQualifiers;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CommitmentTypeIndicationType)) return false;
        CommitmentTypeIndicationType other = (CommitmentTypeIndicationType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.commitmentTypeId==null && other.getCommitmentTypeId()==null) || 
             (this.commitmentTypeId!=null &&
              this.commitmentTypeId.equals(other.getCommitmentTypeId()))) &&
            ((this.objectReference==null && other.getObjectReference()==null) || 
             (this.objectReference!=null &&
              java.util.Arrays.equals(this.objectReference, other.getObjectReference()))) &&
            ((this.allSignedDataObjects==null && other.getAllSignedDataObjects()==null) || 
             (this.allSignedDataObjects!=null &&
              this.allSignedDataObjects.equals(other.getAllSignedDataObjects()))) &&
            ((this.commitmentTypeQualifiers==null && other.getCommitmentTypeQualifiers()==null) || 
             (this.commitmentTypeQualifiers!=null &&
              java.util.Arrays.equals(this.commitmentTypeQualifiers, other.getCommitmentTypeQualifiers())));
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
        if (getCommitmentTypeId() != null) {
            _hashCode += getCommitmentTypeId().hashCode();
        }
        if (getObjectReference() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getObjectReference());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getObjectReference(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAllSignedDataObjects() != null) {
            _hashCode += getAllSignedDataObjects().hashCode();
        }
        if (getCommitmentTypeQualifiers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCommitmentTypeQualifiers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCommitmentTypeQualifiers(), i);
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
        new org.apache.axis.description.TypeDesc(CommitmentTypeIndicationType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CommitmentTypeIndicationType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commitmentTypeId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CommitmentTypeId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ObjectIdentifierType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("objectReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ObjectReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("allSignedDataObjects");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AllSignedDataObjects"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commitmentTypeQualifiers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CommitmentTypeQualifiers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CommitmentTypeQualifier"));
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
