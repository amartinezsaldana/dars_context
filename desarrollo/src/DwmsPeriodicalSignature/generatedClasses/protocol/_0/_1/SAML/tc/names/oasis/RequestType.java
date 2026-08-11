/**
 * RequestType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package protocol._0._1.SAML.tc.names.oasis;

public class RequestType  extends protocol._0._1.SAML.tc.names.oasis.RequestAbstractType  implements java.io.Serializable {
    private protocol._0._1.SAML.tc.names.oasis.QueryAbstractType query;

    private protocol._0._1.SAML.tc.names.oasis.SubjectQueryAbstractType subjectQuery;

    private protocol._0._1.SAML.tc.names.oasis.AuthenticationQueryType authenticationQuery;

    private protocol._0._1.SAML.tc.names.oasis.AttributeQueryType attributeQuery;

    private protocol._0._1.SAML.tc.names.oasis.AuthorizationDecisionQueryType authorizationDecisionQuery;

    private org.apache.axis.types.NCName[] assertionIDReference;

    private java.lang.String[] assertionArtifact;

    public RequestType() {
    }

    public RequestType(
           org.apache.axis.types.Id requestID,
           java.math.BigInteger majorVersion,
           java.math.BigInteger minorVersion,
           java.util.Calendar issueInstant,
           javax.xml.namespace.QName[] respondWith,
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           protocol._0._1.SAML.tc.names.oasis.QueryAbstractType query,
           protocol._0._1.SAML.tc.names.oasis.SubjectQueryAbstractType subjectQuery,
           protocol._0._1.SAML.tc.names.oasis.AuthenticationQueryType authenticationQuery,
           protocol._0._1.SAML.tc.names.oasis.AttributeQueryType attributeQuery,
           protocol._0._1.SAML.tc.names.oasis.AuthorizationDecisionQueryType authorizationDecisionQuery,
           org.apache.axis.types.NCName[] assertionIDReference,
           java.lang.String[] assertionArtifact) {
        super(
    		respondWith,
            signature,
            requestID,
            majorVersion,
            minorVersion,
            issueInstant
            );
        this.query = query;
        this.subjectQuery = subjectQuery;
        this.authenticationQuery = authenticationQuery;
        this.attributeQuery = attributeQuery;
        this.authorizationDecisionQuery = authorizationDecisionQuery;
        this.assertionIDReference = assertionIDReference;
        this.assertionArtifact = assertionArtifact;
    }


    /**
     * Gets the query value for this RequestType.
     * 
     * @return query
     */
    public protocol._0._1.SAML.tc.names.oasis.QueryAbstractType getQuery() {
        return query;
    }


    /**
     * Sets the query value for this RequestType.
     * 
     * @param query
     */
    public void setQuery(protocol._0._1.SAML.tc.names.oasis.QueryAbstractType query) {
        this.query = query;
    }


    /**
     * Gets the subjectQuery value for this RequestType.
     * 
     * @return subjectQuery
     */
    public protocol._0._1.SAML.tc.names.oasis.SubjectQueryAbstractType getSubjectQuery() {
        return subjectQuery;
    }


    /**
     * Sets the subjectQuery value for this RequestType.
     * 
     * @param subjectQuery
     */
    public void setSubjectQuery(protocol._0._1.SAML.tc.names.oasis.SubjectQueryAbstractType subjectQuery) {
        this.subjectQuery = subjectQuery;
    }


    /**
     * Gets the authenticationQuery value for this RequestType.
     * 
     * @return authenticationQuery
     */
    public protocol._0._1.SAML.tc.names.oasis.AuthenticationQueryType getAuthenticationQuery() {
        return authenticationQuery;
    }


    /**
     * Sets the authenticationQuery value for this RequestType.
     * 
     * @param authenticationQuery
     */
    public void setAuthenticationQuery(protocol._0._1.SAML.tc.names.oasis.AuthenticationQueryType authenticationQuery) {
        this.authenticationQuery = authenticationQuery;
    }


    /**
     * Gets the attributeQuery value for this RequestType.
     * 
     * @return attributeQuery
     */
    public protocol._0._1.SAML.tc.names.oasis.AttributeQueryType getAttributeQuery() {
        return attributeQuery;
    }


    /**
     * Sets the attributeQuery value for this RequestType.
     * 
     * @param attributeQuery
     */
    public void setAttributeQuery(protocol._0._1.SAML.tc.names.oasis.AttributeQueryType attributeQuery) {
        this.attributeQuery = attributeQuery;
    }


    /**
     * Gets the authorizationDecisionQuery value for this RequestType.
     * 
     * @return authorizationDecisionQuery
     */
    public protocol._0._1.SAML.tc.names.oasis.AuthorizationDecisionQueryType getAuthorizationDecisionQuery() {
        return authorizationDecisionQuery;
    }


    /**
     * Sets the authorizationDecisionQuery value for this RequestType.
     * 
     * @param authorizationDecisionQuery
     */
    public void setAuthorizationDecisionQuery(protocol._0._1.SAML.tc.names.oasis.AuthorizationDecisionQueryType authorizationDecisionQuery) {
        this.authorizationDecisionQuery = authorizationDecisionQuery;
    }


    /**
     * Gets the assertionIDReference value for this RequestType.
     * 
     * @return assertionIDReference
     */
    public org.apache.axis.types.NCName[] getAssertionIDReference() {
        return assertionIDReference;
    }


    /**
     * Sets the assertionIDReference value for this RequestType.
     * 
     * @param assertionIDReference
     */
    public void setAssertionIDReference(org.apache.axis.types.NCName[] assertionIDReference) {
        this.assertionIDReference = assertionIDReference;
    }

    public org.apache.axis.types.NCName getAssertionIDReference(int i) {
        return this.assertionIDReference[i];
    }

    public void setAssertionIDReference(int i, org.apache.axis.types.NCName _value) {
        this.assertionIDReference[i] = _value;
    }


    /**
     * Gets the assertionArtifact value for this RequestType.
     * 
     * @return assertionArtifact
     */
    public java.lang.String[] getAssertionArtifact() {
        return assertionArtifact;
    }


    /**
     * Sets the assertionArtifact value for this RequestType.
     * 
     * @param assertionArtifact
     */
    public void setAssertionArtifact(java.lang.String[] assertionArtifact) {
        this.assertionArtifact = assertionArtifact;
    }

    public java.lang.String getAssertionArtifact(int i) {
        return this.assertionArtifact[i];
    }

    public void setAssertionArtifact(int i, java.lang.String _value) {
        this.assertionArtifact[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RequestType)) return false;
        RequestType other = (RequestType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.query==null && other.getQuery()==null) || 
             (this.query!=null &&
              this.query.equals(other.getQuery()))) &&
            ((this.subjectQuery==null && other.getSubjectQuery()==null) || 
             (this.subjectQuery!=null &&
              this.subjectQuery.equals(other.getSubjectQuery()))) &&
            ((this.authenticationQuery==null && other.getAuthenticationQuery()==null) || 
             (this.authenticationQuery!=null &&
              this.authenticationQuery.equals(other.getAuthenticationQuery()))) &&
            ((this.attributeQuery==null && other.getAttributeQuery()==null) || 
             (this.attributeQuery!=null &&
              this.attributeQuery.equals(other.getAttributeQuery()))) &&
            ((this.authorizationDecisionQuery==null && other.getAuthorizationDecisionQuery()==null) || 
             (this.authorizationDecisionQuery!=null &&
              this.authorizationDecisionQuery.equals(other.getAuthorizationDecisionQuery()))) &&
            ((this.assertionIDReference==null && other.getAssertionIDReference()==null) || 
             (this.assertionIDReference!=null &&
              java.util.Arrays.equals(this.assertionIDReference, other.getAssertionIDReference()))) &&
            ((this.assertionArtifact==null && other.getAssertionArtifact()==null) || 
             (this.assertionArtifact!=null &&
              java.util.Arrays.equals(this.assertionArtifact, other.getAssertionArtifact())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getQuery() != null) {
            _hashCode += getQuery().hashCode();
        }
        if (getSubjectQuery() != null) {
            _hashCode += getSubjectQuery().hashCode();
        }
        if (getAuthenticationQuery() != null) {
            _hashCode += getAuthenticationQuery().hashCode();
        }
        if (getAttributeQuery() != null) {
            _hashCode += getAttributeQuery().hashCode();
        }
        if (getAuthorizationDecisionQuery() != null) {
            _hashCode += getAuthorizationDecisionQuery().hashCode();
        }
        if (getAssertionIDReference() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAssertionIDReference());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAssertionIDReference(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAssertionArtifact() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAssertionArtifact());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAssertionArtifact(), i);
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
        new org.apache.axis.description.TypeDesc(RequestType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "RequestType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("query");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "Query"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "QueryAbstractType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subjectQuery");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "SubjectQuery"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "SubjectQueryAbstractType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authenticationQuery");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AuthenticationQuery"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AuthenticationQueryType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("attributeQuery");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AttributeQuery"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AttributeQueryType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authorizationDecisionQuery");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AuthorizationDecisionQuery"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AuthorizationDecisionQueryType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assertionIDReference");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AssertionIDReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AssertionIDReference"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assertionArtifact");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AssertionArtifact"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "AssertionArtifact"));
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
