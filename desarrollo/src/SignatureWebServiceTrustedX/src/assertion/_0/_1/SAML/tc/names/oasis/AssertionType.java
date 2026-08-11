/**
 * AssertionType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class AssertionType  implements java.io.Serializable {
    private assertion._0._1.SAML.tc.names.oasis.ConditionsType conditions;

    private assertion._0._1.SAML.tc.names.oasis.AdviceType advice;

    private assertion._0._1.SAML.tc.names.oasis.StatementAbstractType statement;

    private assertion._0._1.SAML.tc.names.oasis.SubjectStatementAbstractType subjectStatement;

    private assertion._0._1.SAML.tc.names.oasis.AuthenticationStatementType authenticationStatement;

    private assertion._0._1.SAML.tc.names.oasis.AuthorizationDecisionStatementType authorizationDecisionStatement;

    private assertion._0._1.SAML.tc.names.oasis.AttributeStatementType attributeStatement;

    private org.w3.www._2000._09.xmldsig.SignatureType signature;

    private java.math.BigInteger majorVersion;  // attribute

    private java.math.BigInteger minorVersion;  // attribute

    private org.apache.axis.types.Id assertionID;  // attribute

    private java.lang.String issuer;  // attribute

    private java.util.Calendar issueInstant;  // attribute

    public AssertionType() {
    }

    public AssertionType(
           assertion._0._1.SAML.tc.names.oasis.ConditionsType conditions,
           assertion._0._1.SAML.tc.names.oasis.AdviceType advice,
           assertion._0._1.SAML.tc.names.oasis.StatementAbstractType statement,
           assertion._0._1.SAML.tc.names.oasis.SubjectStatementAbstractType subjectStatement,
           assertion._0._1.SAML.tc.names.oasis.AuthenticationStatementType authenticationStatement,
           assertion._0._1.SAML.tc.names.oasis.AuthorizationDecisionStatementType authorizationDecisionStatement,
           assertion._0._1.SAML.tc.names.oasis.AttributeStatementType attributeStatement,
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           java.math.BigInteger majorVersion,
           java.math.BigInteger minorVersion,
           org.apache.axis.types.Id assertionID,
           java.lang.String issuer,
           java.util.Calendar issueInstant) {
           this.conditions = conditions;
           this.advice = advice;
           this.statement = statement;
           this.subjectStatement = subjectStatement;
           this.authenticationStatement = authenticationStatement;
           this.authorizationDecisionStatement = authorizationDecisionStatement;
           this.attributeStatement = attributeStatement;
           this.signature = signature;
           this.majorVersion = majorVersion;
           this.minorVersion = minorVersion;
           this.assertionID = assertionID;
           this.issuer = issuer;
           this.issueInstant = issueInstant;
    }


    /**
     * Gets the conditions value for this AssertionType.
     * 
     * @return conditions
     */
    public assertion._0._1.SAML.tc.names.oasis.ConditionsType getConditions() {
        return conditions;
    }


    /**
     * Sets the conditions value for this AssertionType.
     * 
     * @param conditions
     */
    public void setConditions(assertion._0._1.SAML.tc.names.oasis.ConditionsType conditions) {
        this.conditions = conditions;
    }


    /**
     * Gets the advice value for this AssertionType.
     * 
     * @return advice
     */
    public assertion._0._1.SAML.tc.names.oasis.AdviceType getAdvice() {
        return advice;
    }


    /**
     * Sets the advice value for this AssertionType.
     * 
     * @param advice
     */
    public void setAdvice(assertion._0._1.SAML.tc.names.oasis.AdviceType advice) {
        this.advice = advice;
    }


    /**
     * Gets the statement value for this AssertionType.
     * 
     * @return statement
     */
    public assertion._0._1.SAML.tc.names.oasis.StatementAbstractType getStatement() {
        return statement;
    }


    /**
     * Sets the statement value for this AssertionType.
     * 
     * @param statement
     */
    public void setStatement(assertion._0._1.SAML.tc.names.oasis.StatementAbstractType statement) {
        this.statement = statement;
    }


    /**
     * Gets the subjectStatement value for this AssertionType.
     * 
     * @return subjectStatement
     */
    public assertion._0._1.SAML.tc.names.oasis.SubjectStatementAbstractType getSubjectStatement() {
        return subjectStatement;
    }


    /**
     * Sets the subjectStatement value for this AssertionType.
     * 
     * @param subjectStatement
     */
    public void setSubjectStatement(assertion._0._1.SAML.tc.names.oasis.SubjectStatementAbstractType subjectStatement) {
        this.subjectStatement = subjectStatement;
    }


    /**
     * Gets the authenticationStatement value for this AssertionType.
     * 
     * @return authenticationStatement
     */
    public assertion._0._1.SAML.tc.names.oasis.AuthenticationStatementType getAuthenticationStatement() {
        return authenticationStatement;
    }


    /**
     * Sets the authenticationStatement value for this AssertionType.
     * 
     * @param authenticationStatement
     */
    public void setAuthenticationStatement(assertion._0._1.SAML.tc.names.oasis.AuthenticationStatementType authenticationStatement) {
        this.authenticationStatement = authenticationStatement;
    }


    /**
     * Gets the authorizationDecisionStatement value for this AssertionType.
     * 
     * @return authorizationDecisionStatement
     */
    public assertion._0._1.SAML.tc.names.oasis.AuthorizationDecisionStatementType getAuthorizationDecisionStatement() {
        return authorizationDecisionStatement;
    }


    /**
     * Sets the authorizationDecisionStatement value for this AssertionType.
     * 
     * @param authorizationDecisionStatement
     */
    public void setAuthorizationDecisionStatement(assertion._0._1.SAML.tc.names.oasis.AuthorizationDecisionStatementType authorizationDecisionStatement) {
        this.authorizationDecisionStatement = authorizationDecisionStatement;
    }


    /**
     * Gets the attributeStatement value for this AssertionType.
     * 
     * @return attributeStatement
     */
    public assertion._0._1.SAML.tc.names.oasis.AttributeStatementType getAttributeStatement() {
        return attributeStatement;
    }


    /**
     * Sets the attributeStatement value for this AssertionType.
     * 
     * @param attributeStatement
     */
    public void setAttributeStatement(assertion._0._1.SAML.tc.names.oasis.AttributeStatementType attributeStatement) {
        this.attributeStatement = attributeStatement;
    }


    /**
     * Gets the signature value for this AssertionType.
     * 
     * @return signature
     */
    public org.w3.www._2000._09.xmldsig.SignatureType getSignature() {
        return signature;
    }


    /**
     * Sets the signature value for this AssertionType.
     * 
     * @param signature
     */
    public void setSignature(org.w3.www._2000._09.xmldsig.SignatureType signature) {
        this.signature = signature;
    }


    /**
     * Gets the majorVersion value for this AssertionType.
     * 
     * @return majorVersion
     */
    public java.math.BigInteger getMajorVersion() {
        return majorVersion;
    }


    /**
     * Sets the majorVersion value for this AssertionType.
     * 
     * @param majorVersion
     */
    public void setMajorVersion(java.math.BigInteger majorVersion) {
        this.majorVersion = majorVersion;
    }


    /**
     * Gets the minorVersion value for this AssertionType.
     * 
     * @return minorVersion
     */
    public java.math.BigInteger getMinorVersion() {
        return minorVersion;
    }


    /**
     * Sets the minorVersion value for this AssertionType.
     * 
     * @param minorVersion
     */
    public void setMinorVersion(java.math.BigInteger minorVersion) {
        this.minorVersion = minorVersion;
    }


    /**
     * Gets the assertionID value for this AssertionType.
     * 
     * @return assertionID
     */
    public org.apache.axis.types.Id getAssertionID() {
        return assertionID;
    }


    /**
     * Sets the assertionID value for this AssertionType.
     * 
     * @param assertionID
     */
    public void setAssertionID(org.apache.axis.types.Id assertionID) {
        this.assertionID = assertionID;
    }


    /**
     * Gets the issuer value for this AssertionType.
     * 
     * @return issuer
     */
    public java.lang.String getIssuer() {
        return issuer;
    }


    /**
     * Sets the issuer value for this AssertionType.
     * 
     * @param issuer
     */
    public void setIssuer(java.lang.String issuer) {
        this.issuer = issuer;
    }


    /**
     * Gets the issueInstant value for this AssertionType.
     * 
     * @return issueInstant
     */
    public java.util.Calendar getIssueInstant() {
        return issueInstant;
    }


    /**
     * Sets the issueInstant value for this AssertionType.
     * 
     * @param issueInstant
     */
    public void setIssueInstant(java.util.Calendar issueInstant) {
        this.issueInstant = issueInstant;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AssertionType)) return false;
        AssertionType other = (AssertionType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.conditions==null && other.getConditions()==null) || 
             (this.conditions!=null &&
              this.conditions.equals(other.getConditions()))) &&
            ((this.advice==null && other.getAdvice()==null) || 
             (this.advice!=null &&
              this.advice.equals(other.getAdvice()))) &&
            ((this.statement==null && other.getStatement()==null) || 
             (this.statement!=null &&
              this.statement.equals(other.getStatement()))) &&
            ((this.subjectStatement==null && other.getSubjectStatement()==null) || 
             (this.subjectStatement!=null &&
              this.subjectStatement.equals(other.getSubjectStatement()))) &&
            ((this.authenticationStatement==null && other.getAuthenticationStatement()==null) || 
             (this.authenticationStatement!=null &&
              this.authenticationStatement.equals(other.getAuthenticationStatement()))) &&
            ((this.authorizationDecisionStatement==null && other.getAuthorizationDecisionStatement()==null) || 
             (this.authorizationDecisionStatement!=null &&
              this.authorizationDecisionStatement.equals(other.getAuthorizationDecisionStatement()))) &&
            ((this.attributeStatement==null && other.getAttributeStatement()==null) || 
             (this.attributeStatement!=null &&
              this.attributeStatement.equals(other.getAttributeStatement()))) &&
            ((this.signature==null && other.getSignature()==null) || 
             (this.signature!=null &&
              this.signature.equals(other.getSignature()))) &&
            ((this.majorVersion==null && other.getMajorVersion()==null) || 
             (this.majorVersion!=null &&
              this.majorVersion.equals(other.getMajorVersion()))) &&
            ((this.minorVersion==null && other.getMinorVersion()==null) || 
             (this.minorVersion!=null &&
              this.minorVersion.equals(other.getMinorVersion()))) &&
            ((this.assertionID==null && other.getAssertionID()==null) || 
             (this.assertionID!=null &&
              this.assertionID.equals(other.getAssertionID()))) &&
            ((this.issuer==null && other.getIssuer()==null) || 
             (this.issuer!=null &&
              this.issuer.equals(other.getIssuer()))) &&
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
        if (getConditions() != null) {
            _hashCode += getConditions().hashCode();
        }
        if (getAdvice() != null) {
            _hashCode += getAdvice().hashCode();
        }
        if (getStatement() != null) {
            _hashCode += getStatement().hashCode();
        }
        if (getSubjectStatement() != null) {
            _hashCode += getSubjectStatement().hashCode();
        }
        if (getAuthenticationStatement() != null) {
            _hashCode += getAuthenticationStatement().hashCode();
        }
        if (getAuthorizationDecisionStatement() != null) {
            _hashCode += getAuthorizationDecisionStatement().hashCode();
        }
        if (getAttributeStatement() != null) {
            _hashCode += getAttributeStatement().hashCode();
        }
        if (getSignature() != null) {
            _hashCode += getSignature().hashCode();
        }
        if (getMajorVersion() != null) {
            _hashCode += getMajorVersion().hashCode();
        }
        if (getMinorVersion() != null) {
            _hashCode += getMinorVersion().hashCode();
        }
        if (getAssertionID() != null) {
            _hashCode += getAssertionID().hashCode();
        }
        if (getIssuer() != null) {
            _hashCode += getIssuer().hashCode();
        }
        if (getIssueInstant() != null) {
            _hashCode += getIssueInstant().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AssertionType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AssertionType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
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
        attrField.setFieldName("assertionID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AssertionID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("issuer");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Issuer"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("issueInstant");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IssueInstant"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("conditions");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "Conditions"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "ConditionsType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("advice");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "Advice"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AdviceType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("statement");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "Statement"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "StatementAbstractType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectStatement");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectStatement"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectStatementAbstractType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authenticationStatement");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthenticationStatement"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthenticationStatementType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authorizationDecisionStatement");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthorizationDecisionStatement"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthorizationDecisionStatementType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("attributeStatement");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeStatement"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeStatementType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
