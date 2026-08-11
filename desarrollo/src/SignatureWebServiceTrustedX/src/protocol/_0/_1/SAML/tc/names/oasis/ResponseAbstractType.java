/**
 * ResponseAbstractType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package protocol._0._1.SAML.tc.names.oasis;

import java.math.BigInteger;
import java.util.Calendar;

import org.apache.axis.types.Id;
import org.apache.axis.types.NCName;
import org.apache.axis.types.URI;
import org.w3.www._2000._09.xmldsig.SignatureType;

public abstract class ResponseAbstractType  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.SignatureType signature;

    private org.apache.axis.types.Id responseID;  // attribute

    private org.apache.axis.types.NCName inResponseTo;  // attribute

    private java.math.BigInteger majorVersion;  // attribute

    private java.math.BigInteger minorVersion;  // attribute

    private java.util.Calendar issueInstant;  // attribute

    private org.apache.axis.types.URI recipient;  // attribute

    public ResponseAbstractType() {
    }

    public ResponseAbstractType(
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           org.apache.axis.types.Id responseID,
           org.apache.axis.types.NCName inResponseTo,
           java.math.BigInteger majorVersion,
           java.math.BigInteger minorVersion,
           java.util.Calendar issueInstant,
           org.apache.axis.types.URI recipient) {
           this.signature = signature;
           this.responseID = responseID;
           this.inResponseTo = inResponseTo;
           this.majorVersion = majorVersion;
           this.minorVersion = minorVersion;
           this.issueInstant = issueInstant;
           this.recipient = recipient;
    }



	/**
     * Gets the signature value for this ResponseAbstractType.
     * 
     * @return signature
     */
    public org.w3.www._2000._09.xmldsig.SignatureType getSignature() {
        return signature;
    }


    /**
     * Sets the signature value for this ResponseAbstractType.
     * 
     * @param signature
     */
    public void setSignature(org.w3.www._2000._09.xmldsig.SignatureType signature) {
        this.signature = signature;
    }


    /**
     * Gets the responseID value for this ResponseAbstractType.
     * 
     * @return responseID
     */
    public org.apache.axis.types.Id getResponseID() {
        return responseID;
    }


    /**
     * Sets the responseID value for this ResponseAbstractType.
     * 
     * @param responseID
     */
    public void setResponseID(org.apache.axis.types.Id responseID) {
        this.responseID = responseID;
    }


    /**
     * Gets the inResponseTo value for this ResponseAbstractType.
     * 
     * @return inResponseTo
     */
    public org.apache.axis.types.NCName getInResponseTo() {
        return inResponseTo;
    }


    /**
     * Sets the inResponseTo value for this ResponseAbstractType.
     * 
     * @param inResponseTo
     */
    public void setInResponseTo(org.apache.axis.types.NCName inResponseTo) {
        this.inResponseTo = inResponseTo;
    }


    /**
     * Gets the majorVersion value for this ResponseAbstractType.
     * 
     * @return majorVersion
     */
    public java.math.BigInteger getMajorVersion() {
        return majorVersion;
    }


    /**
     * Sets the majorVersion value for this ResponseAbstractType.
     * 
     * @param majorVersion
     */
    public void setMajorVersion(java.math.BigInteger majorVersion) {
        this.majorVersion = majorVersion;
    }


    /**
     * Gets the minorVersion value for this ResponseAbstractType.
     * 
     * @return minorVersion
     */
    public java.math.BigInteger getMinorVersion() {
        return minorVersion;
    }


    /**
     * Sets the minorVersion value for this ResponseAbstractType.
     * 
     * @param minorVersion
     */
    public void setMinorVersion(java.math.BigInteger minorVersion) {
        this.minorVersion = minorVersion;
    }


    /**
     * Gets the issueInstant value for this ResponseAbstractType.
     * 
     * @return issueInstant
     */
    public java.util.Calendar getIssueInstant() {
        return issueInstant;
    }


    /**
     * Sets the issueInstant value for this ResponseAbstractType.
     * 
     * @param issueInstant
     */
    public void setIssueInstant(java.util.Calendar issueInstant) {
        this.issueInstant = issueInstant;
    }


    /**
     * Gets the recipient value for this ResponseAbstractType.
     * 
     * @return recipient
     */
    public org.apache.axis.types.URI getRecipient() {
        return recipient;
    }


    /**
     * Sets the recipient value for this ResponseAbstractType.
     * 
     * @param recipient
     */
    public void setRecipient(org.apache.axis.types.URI recipient) {
        this.recipient = recipient;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ResponseAbstractType)) return false;
        ResponseAbstractType other = (ResponseAbstractType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.signature==null && other.getSignature()==null) || 
             (this.signature!=null &&
              this.signature.equals(other.getSignature()))) &&
            ((this.responseID==null && other.getResponseID()==null) || 
             (this.responseID!=null &&
              this.responseID.equals(other.getResponseID()))) &&
            ((this.inResponseTo==null && other.getInResponseTo()==null) || 
             (this.inResponseTo!=null &&
              this.inResponseTo.equals(other.getInResponseTo()))) &&
            ((this.majorVersion==null && other.getMajorVersion()==null) || 
             (this.majorVersion!=null &&
              this.majorVersion.equals(other.getMajorVersion()))) &&
            ((this.minorVersion==null && other.getMinorVersion()==null) || 
             (this.minorVersion!=null &&
              this.minorVersion.equals(other.getMinorVersion()))) &&
            ((this.issueInstant==null && other.getIssueInstant()==null) || 
             (this.issueInstant!=null &&
              this.issueInstant.equals(other.getIssueInstant()))) &&
            ((this.recipient==null && other.getRecipient()==null) || 
             (this.recipient!=null &&
              this.recipient.equals(other.getRecipient())));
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
        if (getSignature() != null) {
            _hashCode += getSignature().hashCode();
        }
        if (getResponseID() != null) {
            _hashCode += getResponseID().hashCode();
        }
        if (getInResponseTo() != null) {
            _hashCode += getInResponseTo().hashCode();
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
        if (getRecipient() != null) {
            _hashCode += getRecipient().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ResponseAbstractType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "ResponseAbstractType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("responseID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ResponseID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("inResponseTo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "InResponseTo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "NCName"));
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
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("recipient");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Recipient"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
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
