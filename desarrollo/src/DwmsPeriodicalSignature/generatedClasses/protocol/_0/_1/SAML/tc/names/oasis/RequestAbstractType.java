/**
 * RequestAbstractType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package protocol._0._1.SAML.tc.names.oasis;

public abstract class RequestAbstractType  implements java.io.Serializable {
    private javax.xml.namespace.QName[] respondWith;

    private org.w3.www._2000._09.xmldsig.SignatureType signature;

    private org.apache.axis.types.Id requestID;  // attribute

    private java.math.BigInteger majorVersion;  // attribute

    private java.math.BigInteger minorVersion;  // attribute

    private java.util.Calendar issueInstant;  // attribute

    public RequestAbstractType() {
    }

    public RequestAbstractType(
           javax.xml.namespace.QName[] respondWith,
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           org.apache.axis.types.Id requestID,
           java.math.BigInteger majorVersion,
           java.math.BigInteger minorVersion,
           java.util.Calendar issueInstant) {
           this.respondWith = respondWith;
           this.signature = signature;
           this.requestID = requestID;
           this.majorVersion = majorVersion;
           this.minorVersion = minorVersion;
           this.issueInstant = issueInstant;
    }


    /**
     * Gets the respondWith value for this RequestAbstractType.
     * 
     * @return respondWith
     */
    public javax.xml.namespace.QName[] getRespondWith() {
        return respondWith;
    }


    /**
     * Sets the respondWith value for this RequestAbstractType.
     * 
     * @param respondWith
     */
    public void setRespondWith(javax.xml.namespace.QName[] respondWith) {
        this.respondWith = respondWith;
    }

    public javax.xml.namespace.QName getRespondWith(int i) {
        return this.respondWith[i];
    }

    public void setRespondWith(int i, javax.xml.namespace.QName _value) {
        this.respondWith[i] = _value;
    }


    /**
     * Gets the signature value for this RequestAbstractType.
     * 
     * @return signature
     */
    public org.w3.www._2000._09.xmldsig.SignatureType getSignature() {
        return signature;
    }


    /**
     * Sets the signature value for this RequestAbstractType.
     * 
     * @param signature
     */
    public void setSignature(org.w3.www._2000._09.xmldsig.SignatureType signature) {
        this.signature = signature;
    }


    /**
     * Gets the requestID value for this RequestAbstractType.
     * 
     * @return requestID
     */
    public org.apache.axis.types.Id getRequestID() {
        return requestID;
    }


    /**
     * Sets the requestID value for this RequestAbstractType.
     * 
     * @param requestID
     */
    public void setRequestID(org.apache.axis.types.Id requestID) {
        this.requestID = requestID;
    }


    /**
     * Gets the majorVersion value for this RequestAbstractType.
     * 
     * @return majorVersion
     */
    public java.math.BigInteger getMajorVersion() {
        return majorVersion;
    }


    /**
     * Sets the majorVersion value for this RequestAbstractType.
     * 
     * @param majorVersion
     */
    public void setMajorVersion(java.math.BigInteger majorVersion) {
        this.majorVersion = majorVersion;
    }


    /**
     * Gets the minorVersion value for this RequestAbstractType.
     * 
     * @return minorVersion
     */
    public java.math.BigInteger getMinorVersion() {
        return minorVersion;
    }


    /**
     * Sets the minorVersion value for this RequestAbstractType.
     * 
     * @param minorVersion
     */
    public void setMinorVersion(java.math.BigInteger minorVersion) {
        this.minorVersion = minorVersion;
    }


    /**
     * Gets the issueInstant value for this RequestAbstractType.
     * 
     * @return issueInstant
     */
    public java.util.Calendar getIssueInstant() {
        return issueInstant;
    }


    /**
     * Sets the issueInstant value for this RequestAbstractType.
     * 
     * @param issueInstant
     */
    public void setIssueInstant(java.util.Calendar issueInstant) {
        this.issueInstant = issueInstant;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RequestAbstractType)) return false;
        RequestAbstractType other = (RequestAbstractType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.respondWith==null && other.getRespondWith()==null) || 
             (this.respondWith!=null &&
              java.util.Arrays.equals(this.respondWith, other.getRespondWith()))) &&
            ((this.signature==null && other.getSignature()==null) || 
             (this.signature!=null &&
              this.signature.equals(other.getSignature()))) &&
            ((this.requestID==null && other.getRequestID()==null) || 
             (this.requestID!=null &&
              this.requestID.equals(other.getRequestID()))) &&
            ((this.majorVersion==null && other.getMajorVersion()==null) || 
             (this.majorVersion!=null &&
              this.majorVersion.equals(other.getMajorVersion()))) &&
            ((this.minorVersion==null && other.getMinorVersion()==null) || 
             (this.minorVersion!=null &&
              this.minorVersion.equals(other.getMinorVersion()))) &&
            ((this.issueInstant==null && other.getIssueInstant()==null) || 
             (this.issueInstant!=null &&
              this.issueInstant.equals(other.getIssueInstant())));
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
        if (getRespondWith() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRespondWith());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRespondWith(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSignature() != null) {
            _hashCode += getSignature().hashCode();
        }
        if (getRequestID() != null) {
            _hashCode += getRequestID().hashCode();
        }
        if (getMajorVersion() != null) {
            _hashCode += getMajorVersion().hashCode();
        }
        if (getMinorVersion() != null) {
            _hashCode += getMinorVersion().hashCode();
        }
        if (getIssueInstant() != null) {
            _hashCode += getIssueInstant().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RequestAbstractType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "RequestAbstractType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("requestID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RequestID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("majorVersion");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MajorVersion"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minorVersion");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinorVersion"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("issueInstant");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IssueInstant"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("respondWith");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "RespondWith"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "RespondWith"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Signature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignatureType"));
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
