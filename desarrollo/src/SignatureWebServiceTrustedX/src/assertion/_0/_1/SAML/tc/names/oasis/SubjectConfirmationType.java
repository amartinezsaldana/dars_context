/**
 * SubjectConfirmationType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class SubjectConfirmationType  implements java.io.Serializable {
    private org.apache.axis.types.URI[] confirmationMethod;

    private java.lang.Object subjectConfirmationData;

    private org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo;

    public SubjectConfirmationType() {
    }

    public SubjectConfirmationType(
           org.apache.axis.types.URI[] confirmationMethod,
           java.lang.Object subjectConfirmationData,
           org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo) {
           this.confirmationMethod = confirmationMethod;
           this.subjectConfirmationData = subjectConfirmationData;
           this.keyInfo = keyInfo;
    }


    /**
     * Gets the confirmationMethod value for this SubjectConfirmationType.
     * 
     * @return confirmationMethod
     */
    public org.apache.axis.types.URI[] getConfirmationMethod() {
        return confirmationMethod;
    }


    /**
     * Sets the confirmationMethod value for this SubjectConfirmationType.
     * 
     * @param confirmationMethod
     */
    public void setConfirmationMethod(org.apache.axis.types.URI[] confirmationMethod) {
        this.confirmationMethod = confirmationMethod;
    }

    public org.apache.axis.types.URI getConfirmationMethod(int i) {
        return this.confirmationMethod[i];
    }

    public void setConfirmationMethod(int i, org.apache.axis.types.URI _value) {
        this.confirmationMethod[i] = _value;
    }


    /**
     * Gets the subjectConfirmationData value for this SubjectConfirmationType.
     * 
     * @return subjectConfirmationData
     */
    public java.lang.Object getSubjectConfirmationData() {
        return subjectConfirmationData;
    }


    /**
     * Sets the subjectConfirmationData value for this SubjectConfirmationType.
     * 
     * @param subjectConfirmationData
     */
    public void setSubjectConfirmationData(java.lang.Object subjectConfirmationData) {
        this.subjectConfirmationData = subjectConfirmationData;
    }


    /**
     * Gets the keyInfo value for this SubjectConfirmationType.
     * 
     * @return keyInfo
     */
    public org.w3.www._2000._09.xmldsig.KeyInfoType getKeyInfo() {
        return keyInfo;
    }


    /**
     * Sets the keyInfo value for this SubjectConfirmationType.
     * 
     * @param keyInfo
     */
    public void setKeyInfo(org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo) {
        this.keyInfo = keyInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SubjectConfirmationType)) return false;
        SubjectConfirmationType other = (SubjectConfirmationType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.confirmationMethod==null && other.getConfirmationMethod()==null) || 
             (this.confirmationMethod!=null &&
              java.util.Arrays.equals(this.confirmationMethod, other.getConfirmationMethod()))) &&
            ((this.subjectConfirmationData==null && other.getSubjectConfirmationData()==null) || 
             (this.subjectConfirmationData!=null &&
              this.subjectConfirmationData.equals(other.getSubjectConfirmationData()))) &&
            ((this.keyInfo==null && other.getKeyInfo()==null) || 
             (this.keyInfo!=null &&
              this.keyInfo.equals(other.getKeyInfo())));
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
        if (getConfirmationMethod() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getConfirmationMethod());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getConfirmationMethod(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSubjectConfirmationData() != null) {
            _hashCode += getSubjectConfirmationData().hashCode();
        }
        if (getKeyInfo() != null) {
            _hashCode += getKeyInfo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SubjectConfirmationType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectConfirmationType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("confirmationMethod");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "ConfirmationMethod"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "ConfirmationMethod"));
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectConfirmationData");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectConfirmationData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfoType"));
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
