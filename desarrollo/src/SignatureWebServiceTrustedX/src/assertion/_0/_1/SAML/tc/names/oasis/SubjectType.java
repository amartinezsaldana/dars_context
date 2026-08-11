/**
 * SubjectType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class SubjectType  implements java.io.Serializable {
    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType nameIdentifier;

    private assertion._0._1.SAML.tc.names.oasis.SubjectConfirmationType subjectConfirmation;

    private assertion._0._1.SAML.tc.names.oasis.SubjectConfirmationType subjectConfirmation2;

    public SubjectType() {
    }

    public SubjectType(
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType nameIdentifier,
           assertion._0._1.SAML.tc.names.oasis.SubjectConfirmationType subjectConfirmation,
           assertion._0._1.SAML.tc.names.oasis.SubjectConfirmationType subjectConfirmation2) {
           this.nameIdentifier = nameIdentifier;
           this.subjectConfirmation = subjectConfirmation;
           this.subjectConfirmation2 = subjectConfirmation2;
    }


    /**
     * Gets the nameIdentifier value for this SubjectType.
     * 
     * @return nameIdentifier
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType getNameIdentifier() {
        return nameIdentifier;
    }


    /**
     * Sets the nameIdentifier value for this SubjectType.
     * 
     * @param nameIdentifier
     */
    public void setNameIdentifier(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType nameIdentifier) {
        this.nameIdentifier = nameIdentifier;
    }


    /**
     * Gets the subjectConfirmation value for this SubjectType.
     * 
     * @return subjectConfirmation
     */
    public assertion._0._1.SAML.tc.names.oasis.SubjectConfirmationType getSubjectConfirmation() {
        return subjectConfirmation;
    }


    /**
     * Sets the subjectConfirmation value for this SubjectType.
     * 
     * @param subjectConfirmation
     */
    public void setSubjectConfirmation(assertion._0._1.SAML.tc.names.oasis.SubjectConfirmationType subjectConfirmation) {
        this.subjectConfirmation = subjectConfirmation;
    }


    /**
     * Gets the subjectConfirmation2 value for this SubjectType.
     * 
     * @return subjectConfirmation2
     */
    public assertion._0._1.SAML.tc.names.oasis.SubjectConfirmationType getSubjectConfirmation2() {
        return subjectConfirmation2;
    }


    /**
     * Sets the subjectConfirmation2 value for this SubjectType.
     * 
     * @param subjectConfirmation2
     */
    public void setSubjectConfirmation2(assertion._0._1.SAML.tc.names.oasis.SubjectConfirmationType subjectConfirmation2) {
        this.subjectConfirmation2 = subjectConfirmation2;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SubjectType)) return false;
        SubjectType other = (SubjectType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.nameIdentifier==null && other.getNameIdentifier()==null) || 
             (this.nameIdentifier!=null &&
              this.nameIdentifier.equals(other.getNameIdentifier()))) &&
            ((this.subjectConfirmation==null && other.getSubjectConfirmation()==null) || 
             (this.subjectConfirmation!=null &&
              this.subjectConfirmation.equals(other.getSubjectConfirmation()))) &&
            ((this.subjectConfirmation2==null && other.getSubjectConfirmation2()==null) || 
             (this.subjectConfirmation2!=null &&
              this.subjectConfirmation2.equals(other.getSubjectConfirmation2())));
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
        if (getNameIdentifier() != null) {
            _hashCode += getNameIdentifier().hashCode();
        }
        if (getSubjectConfirmation() != null) {
            _hashCode += getSubjectConfirmation().hashCode();
        }
        if (getSubjectConfirmation2() != null) {
            _hashCode += getSubjectConfirmation2().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SubjectType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nameIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectConfirmation");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectConfirmation"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectConfirmationType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectConfirmation");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectConfirmation"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectConfirmationType"));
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
