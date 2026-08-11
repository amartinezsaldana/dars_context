/**
 * SignaturePolicyIdType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class SignaturePolicyIdType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.ObjectIdentifierType sigPolicyId;

    private org.w3.www._2000._09.xmldsig.TransformType[] transforms;

    private org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType sigPolicyHash;

    private org.etsi.uri._01903.v1_2_2.AnyType[] sigPolicyQualifiers;

    public SignaturePolicyIdType() {
    }

    public SignaturePolicyIdType(
           org.etsi.uri._01903.v1_2_2.ObjectIdentifierType sigPolicyId,
           org.w3.www._2000._09.xmldsig.TransformType[] transforms,
           org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType sigPolicyHash,
           org.etsi.uri._01903.v1_2_2.AnyType[] sigPolicyQualifiers) {
           this.sigPolicyId = sigPolicyId;
           this.transforms = transforms;
           this.sigPolicyHash = sigPolicyHash;
           this.sigPolicyQualifiers = sigPolicyQualifiers;
    }


    /**
     * Gets the sigPolicyId value for this SignaturePolicyIdType.
     * 
     * @return sigPolicyId
     */
    public org.etsi.uri._01903.v1_2_2.ObjectIdentifierType getSigPolicyId() {
        return sigPolicyId;
    }


    /**
     * Sets the sigPolicyId value for this SignaturePolicyIdType.
     * 
     * @param sigPolicyId
     */
    public void setSigPolicyId(org.etsi.uri._01903.v1_2_2.ObjectIdentifierType sigPolicyId) {
        this.sigPolicyId = sigPolicyId;
    }


    /**
     * Gets the transforms value for this SignaturePolicyIdType.
     * 
     * @return transforms
     */
    public org.w3.www._2000._09.xmldsig.TransformType[] getTransforms() {
        return transforms;
    }


    /**
     * Sets the transforms value for this SignaturePolicyIdType.
     * 
     * @param transforms
     */
    public void setTransforms(org.w3.www._2000._09.xmldsig.TransformType[] transforms) {
        this.transforms = transforms;
    }


    /**
     * Gets the sigPolicyHash value for this SignaturePolicyIdType.
     * 
     * @return sigPolicyHash
     */
    public org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType getSigPolicyHash() {
        return sigPolicyHash;
    }


    /**
     * Sets the sigPolicyHash value for this SignaturePolicyIdType.
     * 
     * @param sigPolicyHash
     */
    public void setSigPolicyHash(org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType sigPolicyHash) {
        this.sigPolicyHash = sigPolicyHash;
    }


    /**
     * Gets the sigPolicyQualifiers value for this SignaturePolicyIdType.
     * 
     * @return sigPolicyQualifiers
     */
    public org.etsi.uri._01903.v1_2_2.AnyType[] getSigPolicyQualifiers() {
        return sigPolicyQualifiers;
    }


    /**
     * Sets the sigPolicyQualifiers value for this SignaturePolicyIdType.
     * 
     * @param sigPolicyQualifiers
     */
    public void setSigPolicyQualifiers(org.etsi.uri._01903.v1_2_2.AnyType[] sigPolicyQualifiers) {
        this.sigPolicyQualifiers = sigPolicyQualifiers;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignaturePolicyIdType)) return false;
        SignaturePolicyIdType other = (SignaturePolicyIdType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.sigPolicyId==null && other.getSigPolicyId()==null) || 
             (this.sigPolicyId!=null &&
              this.sigPolicyId.equals(other.getSigPolicyId()))) &&
            ((this.transforms==null && other.getTransforms()==null) || 
             (this.transforms!=null &&
              java.util.Arrays.equals(this.transforms, other.getTransforms()))) &&
            ((this.sigPolicyHash==null && other.getSigPolicyHash()==null) || 
             (this.sigPolicyHash!=null &&
              this.sigPolicyHash.equals(other.getSigPolicyHash()))) &&
            ((this.sigPolicyQualifiers==null && other.getSigPolicyQualifiers()==null) || 
             (this.sigPolicyQualifiers!=null &&
              java.util.Arrays.equals(this.sigPolicyQualifiers, other.getSigPolicyQualifiers())));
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
        if (getSigPolicyId() != null) {
            _hashCode += getSigPolicyId().hashCode();
        }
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
        if (getSigPolicyHash() != null) {
            _hashCode += getSigPolicyHash().hashCode();
        }
        if (getSigPolicyQualifiers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSigPolicyQualifiers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSigPolicyQualifiers(), i);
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
        new org.apache.axis.description.TypeDesc(SignaturePolicyIdType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignaturePolicyIdType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sigPolicyId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SigPolicyId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ObjectIdentifierType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transforms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Transforms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "TransformsType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sigPolicyHash");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SigPolicyHash"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DigestAlgAndValueType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sigPolicyQualifiers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SigPolicyQualifiers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SigPolicyQualifier"));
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
