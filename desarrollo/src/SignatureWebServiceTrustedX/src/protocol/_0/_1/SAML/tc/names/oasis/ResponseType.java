/**
 * ResponseType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package protocol._0._1.SAML.tc.names.oasis;

public class ResponseType  extends protocol._0._1.SAML.tc.names.oasis.ResponseAbstractType  implements java.io.Serializable {
    private protocol._0._1.SAML.tc.names.oasis.StatusType status;

    private assertion._0._1.SAML.tc.names.oasis.AssertionType[] assertion;

    public ResponseType() {
    }

    public ResponseType(
           org.apache.axis.types.Id responseID,
           org.apache.axis.types.NCName inResponseTo,
           java.math.BigInteger majorVersion,
           java.math.BigInteger minorVersion,
           java.util.Calendar issueInstant,
           org.apache.axis.types.URI recipient,
           org.w3.www._2000._09.xmldsig.SignatureType signature,
           protocol._0._1.SAML.tc.names.oasis.StatusType status,
           assertion._0._1.SAML.tc.names.oasis.AssertionType[] assertion) {
        super(
    		signature,
            responseID,
            inResponseTo,
            majorVersion,
            minorVersion,
            issueInstant,
            recipient
            );
        this.status = status;
        this.assertion = assertion;
    }


    /**
     * Gets the status value for this ResponseType.
     * 
     * @return status
     */
    public protocol._0._1.SAML.tc.names.oasis.StatusType getStatus() {
        return status;
    }


    /**
     * Sets the status value for this ResponseType.
     * 
     * @param status
     */
    public void setStatus(protocol._0._1.SAML.tc.names.oasis.StatusType status) {
        this.status = status;
    }


    /**
     * Gets the assertion value for this ResponseType.
     * 
     * @return assertion
     */
    public assertion._0._1.SAML.tc.names.oasis.AssertionType[] getAssertion() {
        return assertion;
    }


    /**
     * Sets the assertion value for this ResponseType.
     * 
     * @param assertion
     */
    public void setAssertion(assertion._0._1.SAML.tc.names.oasis.AssertionType[] assertion) {
        this.assertion = assertion;
    }

    public assertion._0._1.SAML.tc.names.oasis.AssertionType getAssertion(int i) {
        return this.assertion[i];
    }

    public void setAssertion(int i, assertion._0._1.SAML.tc.names.oasis.AssertionType _value) {
        this.assertion[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ResponseType)) return false;
        ResponseType other = (ResponseType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.assertion==null && other.getAssertion()==null) || 
             (this.assertion!=null &&
              java.util.Arrays.equals(this.assertion, other.getAssertion())));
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
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getAssertion() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAssertion());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAssertion(), i);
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
        new org.apache.axis.description.TypeDesc(ResponseType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "ResponseType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "Status"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:protocol", "StatusType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assertion");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "Assertion"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "Assertion"));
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
