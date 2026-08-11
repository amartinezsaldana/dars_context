/**
 * EvidenceType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class EvidenceType  implements java.io.Serializable {
    private org.apache.axis.types.NCName assertionIDReference;

    private assertion._0._1.SAML.tc.names.oasis.AssertionType assertion;

    public EvidenceType() {
    }

    public EvidenceType(
           org.apache.axis.types.NCName assertionIDReference,
           assertion._0._1.SAML.tc.names.oasis.AssertionType assertion) {
           this.assertionIDReference = assertionIDReference;
           this.assertion = assertion;
    }


    /**
     * Gets the assertionIDReference value for this EvidenceType.
     * 
     * @return assertionIDReference
     */
    public org.apache.axis.types.NCName getAssertionIDReference() {
        return assertionIDReference;
    }


    /**
     * Sets the assertionIDReference value for this EvidenceType.
     * 
     * @param assertionIDReference
     */
    public void setAssertionIDReference(org.apache.axis.types.NCName assertionIDReference) {
        this.assertionIDReference = assertionIDReference;
    }


    /**
     * Gets the assertion value for this EvidenceType.
     * 
     * @return assertion
     */
    public assertion._0._1.SAML.tc.names.oasis.AssertionType getAssertion() {
        return assertion;
    }


    /**
     * Sets the assertion value for this EvidenceType.
     * 
     * @param assertion
     */
    public void setAssertion(assertion._0._1.SAML.tc.names.oasis.AssertionType assertion) {
        this.assertion = assertion;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof EvidenceType)) return false;
        EvidenceType other = (EvidenceType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.assertionIDReference==null && other.getAssertionIDReference()==null) || 
             (this.assertionIDReference!=null &&
              this.assertionIDReference.equals(other.getAssertionIDReference()))) &&
            ((this.assertion==null && other.getAssertion()==null) || 
             (this.assertion!=null &&
              this.assertion.equals(other.getAssertion())));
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
        if (getAssertionIDReference() != null) {
            _hashCode += getAssertionIDReference().hashCode();
        }
        if (getAssertion() != null) {
            _hashCode += getAssertion().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(EvidenceType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "EvidenceType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assertionIDReference");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AssertionIDReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "NCName"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assertion");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "Assertion"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AssertionType"));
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
