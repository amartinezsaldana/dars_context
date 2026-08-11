/**
 * UnsignedSignaturePropertiesType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class UnsignedSignaturePropertiesType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.CounterSignatureType[] counterSignature;

    private org.etsi.uri._01903.v1_2_2.TimeStampType[] signatureTimeStamp;

    private org.etsi.uri._01903.v1_2_2.CompleteCertificateRefsType completeCertificateRefs;

    private org.etsi.uri._01903.v1_2_2.CompleteRevocationRefsType completeRevocationRefs;

    private org.etsi.uri._01903.v1_2_2.CompleteCertificateRefsType attributeCertificateRefs;

    private org.etsi.uri._01903.v1_2_2.CompleteRevocationRefsType attributeRevocationRefs;

    private org.etsi.uri._01903.v1_2_2.TimeStampType[] sigAndRefsTimeStamp;

    private org.etsi.uri._01903.v1_2_2.TimeStampType[] refsOnlyTimeStamp;

    private org.etsi.uri._01903.v1_2_2.CertificateValuesType certificateValues;

    private org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues;

    private org.etsi.uri._01903.v1_2_2.TimeStampType[] archiveTimeStamp;

    public UnsignedSignaturePropertiesType() {
    }

    public UnsignedSignaturePropertiesType(
           org.etsi.uri._01903.v1_2_2.CounterSignatureType[] counterSignature,
           org.etsi.uri._01903.v1_2_2.TimeStampType[] signatureTimeStamp,
           org.etsi.uri._01903.v1_2_2.CompleteCertificateRefsType completeCertificateRefs,
           org.etsi.uri._01903.v1_2_2.CompleteRevocationRefsType completeRevocationRefs,
           org.etsi.uri._01903.v1_2_2.CompleteCertificateRefsType attributeCertificateRefs,
           org.etsi.uri._01903.v1_2_2.CompleteRevocationRefsType attributeRevocationRefs,
           org.etsi.uri._01903.v1_2_2.TimeStampType[] sigAndRefsTimeStamp,
           org.etsi.uri._01903.v1_2_2.TimeStampType[] refsOnlyTimeStamp,
           org.etsi.uri._01903.v1_2_2.CertificateValuesType certificateValues,
           org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues,
           org.etsi.uri._01903.v1_2_2.TimeStampType[] archiveTimeStamp) {
           this.counterSignature = counterSignature;
           this.signatureTimeStamp = signatureTimeStamp;
           this.completeCertificateRefs = completeCertificateRefs;
           this.completeRevocationRefs = completeRevocationRefs;
           this.attributeCertificateRefs = attributeCertificateRefs;
           this.attributeRevocationRefs = attributeRevocationRefs;
           this.sigAndRefsTimeStamp = sigAndRefsTimeStamp;
           this.refsOnlyTimeStamp = refsOnlyTimeStamp;
           this.certificateValues = certificateValues;
           this.revocationValues = revocationValues;
           this.archiveTimeStamp = archiveTimeStamp;
    }


    /**
     * Gets the counterSignature value for this UnsignedSignaturePropertiesType.
     * 
     * @return counterSignature
     */
    public org.etsi.uri._01903.v1_2_2.CounterSignatureType[] getCounterSignature() {
        return counterSignature;
    }


    /**
     * Sets the counterSignature value for this UnsignedSignaturePropertiesType.
     * 
     * @param counterSignature
     */
    public void setCounterSignature(org.etsi.uri._01903.v1_2_2.CounterSignatureType[] counterSignature) {
        this.counterSignature = counterSignature;
    }

    public org.etsi.uri._01903.v1_2_2.CounterSignatureType getCounterSignature(int i) {
        return this.counterSignature[i];
    }

    public void setCounterSignature(int i, org.etsi.uri._01903.v1_2_2.CounterSignatureType _value) {
        this.counterSignature[i] = _value;
    }


    /**
     * Gets the signatureTimeStamp value for this UnsignedSignaturePropertiesType.
     * 
     * @return signatureTimeStamp
     */
    public org.etsi.uri._01903.v1_2_2.TimeStampType[] getSignatureTimeStamp() {
        return signatureTimeStamp;
    }


    /**
     * Sets the signatureTimeStamp value for this UnsignedSignaturePropertiesType.
     * 
     * @param signatureTimeStamp
     */
    public void setSignatureTimeStamp(org.etsi.uri._01903.v1_2_2.TimeStampType[] signatureTimeStamp) {
        this.signatureTimeStamp = signatureTimeStamp;
    }

    public org.etsi.uri._01903.v1_2_2.TimeStampType getSignatureTimeStamp(int i) {
        return this.signatureTimeStamp[i];
    }

    public void setSignatureTimeStamp(int i, org.etsi.uri._01903.v1_2_2.TimeStampType _value) {
        this.signatureTimeStamp[i] = _value;
    }


    /**
     * Gets the completeCertificateRefs value for this UnsignedSignaturePropertiesType.
     * 
     * @return completeCertificateRefs
     */
    public org.etsi.uri._01903.v1_2_2.CompleteCertificateRefsType getCompleteCertificateRefs() {
        return completeCertificateRefs;
    }


    /**
     * Sets the completeCertificateRefs value for this UnsignedSignaturePropertiesType.
     * 
     * @param completeCertificateRefs
     */
    public void setCompleteCertificateRefs(org.etsi.uri._01903.v1_2_2.CompleteCertificateRefsType completeCertificateRefs) {
        this.completeCertificateRefs = completeCertificateRefs;
    }


    /**
     * Gets the completeRevocationRefs value for this UnsignedSignaturePropertiesType.
     * 
     * @return completeRevocationRefs
     */
    public org.etsi.uri._01903.v1_2_2.CompleteRevocationRefsType getCompleteRevocationRefs() {
        return completeRevocationRefs;
    }


    /**
     * Sets the completeRevocationRefs value for this UnsignedSignaturePropertiesType.
     * 
     * @param completeRevocationRefs
     */
    public void setCompleteRevocationRefs(org.etsi.uri._01903.v1_2_2.CompleteRevocationRefsType completeRevocationRefs) {
        this.completeRevocationRefs = completeRevocationRefs;
    }


    /**
     * Gets the attributeCertificateRefs value for this UnsignedSignaturePropertiesType.
     * 
     * @return attributeCertificateRefs
     */
    public org.etsi.uri._01903.v1_2_2.CompleteCertificateRefsType getAttributeCertificateRefs() {
        return attributeCertificateRefs;
    }


    /**
     * Sets the attributeCertificateRefs value for this UnsignedSignaturePropertiesType.
     * 
     * @param attributeCertificateRefs
     */
    public void setAttributeCertificateRefs(org.etsi.uri._01903.v1_2_2.CompleteCertificateRefsType attributeCertificateRefs) {
        this.attributeCertificateRefs = attributeCertificateRefs;
    }


    /**
     * Gets the attributeRevocationRefs value for this UnsignedSignaturePropertiesType.
     * 
     * @return attributeRevocationRefs
     */
    public org.etsi.uri._01903.v1_2_2.CompleteRevocationRefsType getAttributeRevocationRefs() {
        return attributeRevocationRefs;
    }


    /**
     * Sets the attributeRevocationRefs value for this UnsignedSignaturePropertiesType.
     * 
     * @param attributeRevocationRefs
     */
    public void setAttributeRevocationRefs(org.etsi.uri._01903.v1_2_2.CompleteRevocationRefsType attributeRevocationRefs) {
        this.attributeRevocationRefs = attributeRevocationRefs;
    }


    /**
     * Gets the sigAndRefsTimeStamp value for this UnsignedSignaturePropertiesType.
     * 
     * @return sigAndRefsTimeStamp
     */
    public org.etsi.uri._01903.v1_2_2.TimeStampType[] getSigAndRefsTimeStamp() {
        return sigAndRefsTimeStamp;
    }


    /**
     * Sets the sigAndRefsTimeStamp value for this UnsignedSignaturePropertiesType.
     * 
     * @param sigAndRefsTimeStamp
     */
    public void setSigAndRefsTimeStamp(org.etsi.uri._01903.v1_2_2.TimeStampType[] sigAndRefsTimeStamp) {
        this.sigAndRefsTimeStamp = sigAndRefsTimeStamp;
    }

    public org.etsi.uri._01903.v1_2_2.TimeStampType getSigAndRefsTimeStamp(int i) {
        return this.sigAndRefsTimeStamp[i];
    }

    public void setSigAndRefsTimeStamp(int i, org.etsi.uri._01903.v1_2_2.TimeStampType _value) {
        this.sigAndRefsTimeStamp[i] = _value;
    }


    /**
     * Gets the refsOnlyTimeStamp value for this UnsignedSignaturePropertiesType.
     * 
     * @return refsOnlyTimeStamp
     */
    public org.etsi.uri._01903.v1_2_2.TimeStampType[] getRefsOnlyTimeStamp() {
        return refsOnlyTimeStamp;
    }


    /**
     * Sets the refsOnlyTimeStamp value for this UnsignedSignaturePropertiesType.
     * 
     * @param refsOnlyTimeStamp
     */
    public void setRefsOnlyTimeStamp(org.etsi.uri._01903.v1_2_2.TimeStampType[] refsOnlyTimeStamp) {
        this.refsOnlyTimeStamp = refsOnlyTimeStamp;
    }

    public org.etsi.uri._01903.v1_2_2.TimeStampType getRefsOnlyTimeStamp(int i) {
        return this.refsOnlyTimeStamp[i];
    }

    public void setRefsOnlyTimeStamp(int i, org.etsi.uri._01903.v1_2_2.TimeStampType _value) {
        this.refsOnlyTimeStamp[i] = _value;
    }


    /**
     * Gets the certificateValues value for this UnsignedSignaturePropertiesType.
     * 
     * @return certificateValues
     */
    public org.etsi.uri._01903.v1_2_2.CertificateValuesType getCertificateValues() {
        return certificateValues;
    }


    /**
     * Sets the certificateValues value for this UnsignedSignaturePropertiesType.
     * 
     * @param certificateValues
     */
    public void setCertificateValues(org.etsi.uri._01903.v1_2_2.CertificateValuesType certificateValues) {
        this.certificateValues = certificateValues;
    }


    /**
     * Gets the revocationValues value for this UnsignedSignaturePropertiesType.
     * 
     * @return revocationValues
     */
    public org.etsi.uri._01903.v1_2_2.RevocationValuesType getRevocationValues() {
        return revocationValues;
    }


    /**
     * Sets the revocationValues value for this UnsignedSignaturePropertiesType.
     * 
     * @param revocationValues
     */
    public void setRevocationValues(org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues) {
        this.revocationValues = revocationValues;
    }


    /**
     * Gets the archiveTimeStamp value for this UnsignedSignaturePropertiesType.
     * 
     * @return archiveTimeStamp
     */
    public org.etsi.uri._01903.v1_2_2.TimeStampType[] getArchiveTimeStamp() {
        return archiveTimeStamp;
    }


    /**
     * Sets the archiveTimeStamp value for this UnsignedSignaturePropertiesType.
     * 
     * @param archiveTimeStamp
     */
    public void setArchiveTimeStamp(org.etsi.uri._01903.v1_2_2.TimeStampType[] archiveTimeStamp) {
        this.archiveTimeStamp = archiveTimeStamp;
    }

    public org.etsi.uri._01903.v1_2_2.TimeStampType getArchiveTimeStamp(int i) {
        return this.archiveTimeStamp[i];
    }

    public void setArchiveTimeStamp(int i, org.etsi.uri._01903.v1_2_2.TimeStampType _value) {
        this.archiveTimeStamp[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof UnsignedSignaturePropertiesType)) return false;
        UnsignedSignaturePropertiesType other = (UnsignedSignaturePropertiesType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.counterSignature==null && other.getCounterSignature()==null) || 
             (this.counterSignature!=null &&
              java.util.Arrays.equals(this.counterSignature, other.getCounterSignature()))) &&
            ((this.signatureTimeStamp==null && other.getSignatureTimeStamp()==null) || 
             (this.signatureTimeStamp!=null &&
              java.util.Arrays.equals(this.signatureTimeStamp, other.getSignatureTimeStamp()))) &&
            ((this.completeCertificateRefs==null && other.getCompleteCertificateRefs()==null) || 
             (this.completeCertificateRefs!=null &&
              this.completeCertificateRefs.equals(other.getCompleteCertificateRefs()))) &&
            ((this.completeRevocationRefs==null && other.getCompleteRevocationRefs()==null) || 
             (this.completeRevocationRefs!=null &&
              this.completeRevocationRefs.equals(other.getCompleteRevocationRefs()))) &&
            ((this.attributeCertificateRefs==null && other.getAttributeCertificateRefs()==null) || 
             (this.attributeCertificateRefs!=null &&
              this.attributeCertificateRefs.equals(other.getAttributeCertificateRefs()))) &&
            ((this.attributeRevocationRefs==null && other.getAttributeRevocationRefs()==null) || 
             (this.attributeRevocationRefs!=null &&
              this.attributeRevocationRefs.equals(other.getAttributeRevocationRefs()))) &&
            ((this.sigAndRefsTimeStamp==null && other.getSigAndRefsTimeStamp()==null) || 
             (this.sigAndRefsTimeStamp!=null &&
              java.util.Arrays.equals(this.sigAndRefsTimeStamp, other.getSigAndRefsTimeStamp()))) &&
            ((this.refsOnlyTimeStamp==null && other.getRefsOnlyTimeStamp()==null) || 
             (this.refsOnlyTimeStamp!=null &&
              java.util.Arrays.equals(this.refsOnlyTimeStamp, other.getRefsOnlyTimeStamp()))) &&
            ((this.certificateValues==null && other.getCertificateValues()==null) || 
             (this.certificateValues!=null &&
              this.certificateValues.equals(other.getCertificateValues()))) &&
            ((this.revocationValues==null && other.getRevocationValues()==null) || 
             (this.revocationValues!=null &&
              this.revocationValues.equals(other.getRevocationValues()))) &&
            ((this.archiveTimeStamp==null && other.getArchiveTimeStamp()==null) || 
             (this.archiveTimeStamp!=null &&
              java.util.Arrays.equals(this.archiveTimeStamp, other.getArchiveTimeStamp())));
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
        if (getCounterSignature() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCounterSignature());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCounterSignature(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSignatureTimeStamp() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSignatureTimeStamp());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSignatureTimeStamp(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCompleteCertificateRefs() != null) {
            _hashCode += getCompleteCertificateRefs().hashCode();
        }
        if (getCompleteRevocationRefs() != null) {
            _hashCode += getCompleteRevocationRefs().hashCode();
        }
        if (getAttributeCertificateRefs() != null) {
            _hashCode += getAttributeCertificateRefs().hashCode();
        }
        if (getAttributeRevocationRefs() != null) {
            _hashCode += getAttributeRevocationRefs().hashCode();
        }
        if (getSigAndRefsTimeStamp() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSigAndRefsTimeStamp());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSigAndRefsTimeStamp(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRefsOnlyTimeStamp() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRefsOnlyTimeStamp());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRefsOnlyTimeStamp(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCertificateValues() != null) {
            _hashCode += getCertificateValues().hashCode();
        }
        if (getRevocationValues() != null) {
            _hashCode += getRevocationValues().hashCode();
        }
        if (getArchiveTimeStamp() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getArchiveTimeStamp());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getArchiveTimeStamp(), i);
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
        new org.apache.axis.description.TypeDesc(UnsignedSignaturePropertiesType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedSignaturePropertiesType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("counterSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CounterSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CounterSignatureType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureTimeStamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignatureTimeStamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "TimeStampType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("completeCertificateRefs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CompleteCertificateRefs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CompleteCertificateRefsType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("completeRevocationRefs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CompleteRevocationRefs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CompleteRevocationRefsType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("attributeCertificateRefs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AttributeCertificateRefs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CompleteCertificateRefsType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("attributeRevocationRefs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AttributeRevocationRefs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CompleteRevocationRefsType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sigAndRefsTimeStamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SigAndRefsTimeStamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "TimeStampType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("refsOnlyTimeStamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RefsOnlyTimeStamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "TimeStampType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("certificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertificateValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revocationValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RevocationValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RevocationValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("archiveTimeStamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ArchiveTimeStamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "TimeStampType"));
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
