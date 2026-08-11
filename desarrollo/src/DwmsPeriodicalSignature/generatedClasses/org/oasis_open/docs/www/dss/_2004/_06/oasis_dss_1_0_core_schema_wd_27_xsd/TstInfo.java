/**
 * TstInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class TstInfo  implements java.io.Serializable {
    private byte[] serialNumber;

    private java.util.Calendar creationTime;

    private org.apache.axis.types.URI policy;

    private org.apache.axis.types.Duration errorBound;

    private java.lang.Boolean ordered;

    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType TSA;

    public TstInfo() {
    }

    public TstInfo(
           byte[] serialNumber,
           java.util.Calendar creationTime,
           org.apache.axis.types.URI policy,
           org.apache.axis.types.Duration errorBound,
           java.lang.Boolean ordered,
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType TSA) {
           this.serialNumber = serialNumber;
           this.creationTime = creationTime;
           this.policy = policy;
           this.errorBound = errorBound;
           this.ordered = ordered;
           this.TSA = TSA;
    }


    /**
     * Gets the serialNumber value for this TstInfo.
     * 
     * @return serialNumber
     */
    public byte[] getSerialNumber() {
        return serialNumber;
    }


    /**
     * Sets the serialNumber value for this TstInfo.
     * 
     * @param serialNumber
     */
    public void setSerialNumber(byte[] serialNumber) {
        this.serialNumber = serialNumber;
    }


    /**
     * Gets the creationTime value for this TstInfo.
     * 
     * @return creationTime
     */
    public java.util.Calendar getCreationTime() {
        return creationTime;
    }


    /**
     * Sets the creationTime value for this TstInfo.
     * 
     * @param creationTime
     */
    public void setCreationTime(java.util.Calendar creationTime) {
        this.creationTime = creationTime;
    }


    /**
     * Gets the policy value for this TstInfo.
     * 
     * @return policy
     */
    public org.apache.axis.types.URI getPolicy() {
        return policy;
    }


    /**
     * Sets the policy value for this TstInfo.
     * 
     * @param policy
     */
    public void setPolicy(org.apache.axis.types.URI policy) {
        this.policy = policy;
    }


    /**
     * Gets the errorBound value for this TstInfo.
     * 
     * @return errorBound
     */
    public org.apache.axis.types.Duration getErrorBound() {
        return errorBound;
    }


    /**
     * Sets the errorBound value for this TstInfo.
     * 
     * @param errorBound
     */
    public void setErrorBound(org.apache.axis.types.Duration errorBound) {
        this.errorBound = errorBound;
    }


    /**
     * Gets the ordered value for this TstInfo.
     * 
     * @return ordered
     */
    public java.lang.Boolean getOrdered() {
        return ordered;
    }


    /**
     * Sets the ordered value for this TstInfo.
     * 
     * @param ordered
     */
    public void setOrdered(java.lang.Boolean ordered) {
        this.ordered = ordered;
    }


    /**
     * Gets the TSA value for this TstInfo.
     * 
     * @return TSA
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType getTSA() {
        return TSA;
    }


    /**
     * Sets the TSA value for this TstInfo.
     * 
     * @param TSA
     */
    public void setTSA(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType TSA) {
        this.TSA = TSA;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TstInfo)) return false;
        TstInfo other = (TstInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.serialNumber==null && other.getSerialNumber()==null) || 
             (this.serialNumber!=null &&
              java.util.Arrays.equals(this.serialNumber, other.getSerialNumber()))) &&
            ((this.creationTime==null && other.getCreationTime()==null) || 
             (this.creationTime!=null &&
              this.creationTime.equals(other.getCreationTime()))) &&
            ((this.policy==null && other.getPolicy()==null) || 
             (this.policy!=null &&
              this.policy.equals(other.getPolicy()))) &&
            ((this.errorBound==null && other.getErrorBound()==null) || 
             (this.errorBound!=null &&
              this.errorBound.equals(other.getErrorBound()))) &&
            ((this.ordered==null && other.getOrdered()==null) || 
             (this.ordered!=null &&
              this.ordered.equals(other.getOrdered()))) &&
            ((this.TSA==null && other.getTSA()==null) || 
             (this.TSA!=null &&
              this.TSA.equals(other.getTSA())));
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
        if (getSerialNumber() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSerialNumber());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSerialNumber(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCreationTime() != null) {
            _hashCode += getCreationTime().hashCode();
        }
        if (getPolicy() != null) {
            _hashCode += getPolicy().hashCode();
        }
        if (getErrorBound() != null) {
            _hashCode += getErrorBound().hashCode();
        }
        if (getOrdered() != null) {
            _hashCode += getOrdered().hashCode();
        }
        if (getTSA() != null) {
            _hashCode += getTSA().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TstInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">TstInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serialNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "SerialNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("creationTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "CreationTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("policy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Policy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("errorBound");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "ErrorBound"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "duration"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ordered");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Ordered"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TSA");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "TSA"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType"));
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
