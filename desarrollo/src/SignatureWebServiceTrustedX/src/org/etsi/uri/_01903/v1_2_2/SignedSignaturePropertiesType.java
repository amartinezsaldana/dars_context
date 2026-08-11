/**
 * SignedSignaturePropertiesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class SignedSignaturePropertiesType  implements java.io.Serializable {
    private java.util.Calendar signingTime;

    private org.etsi.uri._01903.v1_2_2.CertIDType[] signingCertificate;

    private org.etsi.uri._01903.v1_2_2.SignaturePolicyIdentifierType signaturePolicyIdentifier;

    private org.etsi.uri._01903.v1_2_2.SignatureProductionPlaceType signatureProductionPlace;

    private org.etsi.uri._01903.v1_2_2.SignerRoleType signerRole;

    public SignedSignaturePropertiesType() {
    }

    public SignedSignaturePropertiesType(
           java.util.Calendar signingTime,
           org.etsi.uri._01903.v1_2_2.CertIDType[] signingCertificate,
           org.etsi.uri._01903.v1_2_2.SignaturePolicyIdentifierType signaturePolicyIdentifier,
           org.etsi.uri._01903.v1_2_2.SignatureProductionPlaceType signatureProductionPlace,
           org.etsi.uri._01903.v1_2_2.SignerRoleType signerRole) {
           this.signingTime = signingTime;
           this.signingCertificate = signingCertificate;
           this.signaturePolicyIdentifier = signaturePolicyIdentifier;
           this.signatureProductionPlace = signatureProductionPlace;
           this.signerRole = signerRole;
    }


    /**
     * Gets the signingTime value for this SignedSignaturePropertiesType.
     * 
     * @return signingTime
     */
    public java.util.Calendar getSigningTime() {
        return signingTime;
    }


    /**
     * Sets the signingTime value for this SignedSignaturePropertiesType.
     * 
     * @param signingTime
     */
    public void setSigningTime(java.util.Calendar signingTime) {
        this.signingTime = signingTime;
    }


    /**
     * Gets the signingCertificate value for this SignedSignaturePropertiesType.
     * 
     * @return signingCertificate
     */
    public org.etsi.uri._01903.v1_2_2.CertIDType[] getSigningCertificate() {
        return signingCertificate;
    }


    /**
     * Sets the signingCertificate value for this SignedSignaturePropertiesType.
     * 
     * @param signingCertificate
     */
    public void setSigningCertificate(org.etsi.uri._01903.v1_2_2.CertIDType[] signingCertificate) {
        this.signingCertificate = signingCertificate;
    }


    /**
     * Gets the signaturePolicyIdentifier value for this SignedSignaturePropertiesType.
     * 
     * @return signaturePolicyIdentifier
     */
    public org.etsi.uri._01903.v1_2_2.SignaturePolicyIdentifierType getSignaturePolicyIdentifier() {
        return signaturePolicyIdentifier;
    }


    /**
     * Sets the signaturePolicyIdentifier value for this SignedSignaturePropertiesType.
     * 
     * @param signaturePolicyIdentifier
     */
    public void setSignaturePolicyIdentifier(org.etsi.uri._01903.v1_2_2.SignaturePolicyIdentifierType signaturePolicyIdentifier) {
        this.signaturePolicyIdentifier = signaturePolicyIdentifier;
    }


    /**
     * Gets the signatureProductionPlace value for this SignedSignaturePropertiesType.
     * 
     * @return signatureProductionPlace
     */
    public org.etsi.uri._01903.v1_2_2.SignatureProductionPlaceType getSignatureProductionPlace() {
        return signatureProductionPlace;
    }


    /**
     * Sets the signatureProductionPlace value for this SignedSignaturePropertiesType.
     * 
     * @param signatureProductionPlace
     */
    public void setSignatureProductionPlace(org.etsi.uri._01903.v1_2_2.SignatureProductionPlaceType signatureProductionPlace) {
        this.signatureProductionPlace = signatureProductionPlace;
    }


    /**
     * Gets the signerRole value for this SignedSignaturePropertiesType.
     * 
     * @return signerRole
     */
    public org.etsi.uri._01903.v1_2_2.SignerRoleType getSignerRole() {
        return signerRole;
    }


    /**
     * Sets the signerRole value for this SignedSignaturePropertiesType.
     * 
     * @param signerRole
     */
    public void setSignerRole(org.etsi.uri._01903.v1_2_2.SignerRoleType signerRole) {
        this.signerRole = signerRole;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignedSignaturePropertiesType)) return false;
        SignedSignaturePropertiesType other = (SignedSignaturePropertiesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.signingTime==null && other.getSigningTime()==null) || 
             (this.signingTime!=null &&
              this.signingTime.equals(other.getSigningTime()))) &&
            ((this.signingCertificate==null && other.getSigningCertificate()==null) || 
             (this.signingCertificate!=null &&
              java.util.Arrays.equals(this.signingCertificate, other.getSigningCertificate()))) &&
            ((this.signaturePolicyIdentifier==null && other.getSignaturePolicyIdentifier()==null) || 
             (this.signaturePolicyIdentifier!=null &&
              this.signaturePolicyIdentifier.equals(other.getSignaturePolicyIdentifier()))) &&
            ((this.signatureProductionPlace==null && other.getSignatureProductionPlace()==null) || 
             (this.signatureProductionPlace!=null &&
              this.signatureProductionPlace.equals(other.getSignatureProductionPlace()))) &&
            ((this.signerRole==null && other.getSignerRole()==null) || 
             (this.signerRole!=null &&
              this.signerRole.equals(other.getSignerRole())));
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
        if (getSigningTime() != null) {
            _hashCode += getSigningTime().hashCode();
        }
        if (getSigningCertificate() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSigningCertificate());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSigningCertificate(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSignaturePolicyIdentifier() != null) {
            _hashCode += getSignaturePolicyIdentifier().hashCode();
        }
        if (getSignatureProductionPlace() != null) {
            _hashCode += getSignatureProductionPlace().hashCode();
        }
        if (getSignerRole() != null) {
            _hashCode += getSignerRole().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SignedSignaturePropertiesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedSignaturePropertiesType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signingTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SigningTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signingCertificate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SigningCertificate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertIDType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "Cert"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signaturePolicyIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignaturePolicyIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignaturePolicyIdentifierType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureProductionPlace");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignatureProductionPlace"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignatureProductionPlaceType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signerRole");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignerRole"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignerRoleType"));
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
