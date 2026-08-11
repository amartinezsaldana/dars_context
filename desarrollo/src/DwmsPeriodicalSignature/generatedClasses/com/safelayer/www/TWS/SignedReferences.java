/**
 * SignedReferences.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SignedReferences  implements java.io.Serializable {
    private com.safelayer.www.TWS.Reference[] reference;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignedReference[] signedReference;

    public SignedReferences() {
    }

    public SignedReferences(
           com.safelayer.www.TWS.Reference[] reference,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignedReference[] signedReference) {
           this.reference = reference;
           this.signedReference = signedReference;
    }


    /**
     * Gets the reference value for this SignedReferences.
     * 
     * @return reference
     */
    public com.safelayer.www.TWS.Reference[] getReference() {
        return reference;
    }


    /**
     * Sets the reference value for this SignedReferences.
     * 
     * @param reference
     */
    public void setReference(com.safelayer.www.TWS.Reference[] reference) {
        this.reference = reference;
    }

    public com.safelayer.www.TWS.Reference getReference(int i) {
        return this.reference[i];
    }

    public void setReference(int i, com.safelayer.www.TWS.Reference _value) {
        this.reference[i] = _value;
    }


    /**
     * Gets the signedReference value for this SignedReferences.
     * 
     * @return signedReference
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignedReference[] getSignedReference() {
        return signedReference;
    }


    /**
     * Sets the signedReference value for this SignedReferences.
     * 
     * @param signedReference
     */
    public void setSignedReference(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignedReference[] signedReference) {
        this.signedReference = signedReference;
    }

    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignedReference getSignedReference(int i) {
        return this.signedReference[i];
    }

    public void setSignedReference(int i, org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignedReference _value) {
        this.signedReference[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignedReferences)) return false;
        SignedReferences other = (SignedReferences) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.reference==null && other.getReference()==null) || 
             (this.reference!=null &&
              java.util.Arrays.equals(this.reference, other.getReference()))) &&
            ((this.signedReference==null && other.getSignedReference()==null) || 
             (this.signedReference!=null &&
              java.util.Arrays.equals(this.signedReference, other.getSignedReference())));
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
        if (getReference() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getReference());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getReference(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSignedReference() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSignedReference());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSignedReference(), i);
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
        new org.apache.axis.description.TypeDesc(SignedReferences.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignedReferences"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Reference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Reference"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signedReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "SignedReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "SignedReference"));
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
