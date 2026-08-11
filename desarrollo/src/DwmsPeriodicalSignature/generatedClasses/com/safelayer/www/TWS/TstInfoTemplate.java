/**
 * TstInfoTemplate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TstInfoTemplate  implements java.io.Serializable {
    private java.lang.Object serialNumber;

    private java.lang.Object creationTime;

    private java.lang.Object policy;

    private java.lang.Object errorBound;

    private java.lang.Object ordered;

    private java.lang.Object TSA;

    public TstInfoTemplate() {
    }

    public TstInfoTemplate(
           java.lang.Object serialNumber,
           java.lang.Object creationTime,
           java.lang.Object policy,
           java.lang.Object errorBound,
           java.lang.Object ordered,
           java.lang.Object TSA) {
           this.serialNumber = serialNumber;
           this.creationTime = creationTime;
           this.policy = policy;
           this.errorBound = errorBound;
           this.ordered = ordered;
           this.TSA = TSA;
    }


    /**
     * Gets the serialNumber value for this TstInfoTemplate.
     * 
     * @return serialNumber
     */
    public java.lang.Object getSerialNumber() {
        return serialNumber;
    }


    /**
     * Sets the serialNumber value for this TstInfoTemplate.
     * 
     * @param serialNumber
     */
    public void setSerialNumber(java.lang.Object serialNumber) {
        this.serialNumber = serialNumber;
    }


    /**
     * Gets the creationTime value for this TstInfoTemplate.
     * 
     * @return creationTime
     */
    public java.lang.Object getCreationTime() {
        return creationTime;
    }


    /**
     * Sets the creationTime value for this TstInfoTemplate.
     * 
     * @param creationTime
     */
    public void setCreationTime(java.lang.Object creationTime) {
        this.creationTime = creationTime;
    }


    /**
     * Gets the policy value for this TstInfoTemplate.
     * 
     * @return policy
     */
    public java.lang.Object getPolicy() {
        return policy;
    }


    /**
     * Sets the policy value for this TstInfoTemplate.
     * 
     * @param policy
     */
    public void setPolicy(java.lang.Object policy) {
        this.policy = policy;
    }


    /**
     * Gets the errorBound value for this TstInfoTemplate.
     * 
     * @return errorBound
     */
    public java.lang.Object getErrorBound() {
        return errorBound;
    }


    /**
     * Sets the errorBound value for this TstInfoTemplate.
     * 
     * @param errorBound
     */
    public void setErrorBound(java.lang.Object errorBound) {
        this.errorBound = errorBound;
    }


    /**
     * Gets the ordered value for this TstInfoTemplate.
     * 
     * @return ordered
     */
    public java.lang.Object getOrdered() {
        return ordered;
    }


    /**
     * Sets the ordered value for this TstInfoTemplate.
     * 
     * @param ordered
     */
    public void setOrdered(java.lang.Object ordered) {
        this.ordered = ordered;
    }


    /**
     * Gets the TSA value for this TstInfoTemplate.
     * 
     * @return TSA
     */
    public java.lang.Object getTSA() {
        return TSA;
    }


    /**
     * Sets the TSA value for this TstInfoTemplate.
     * 
     * @param TSA
     */
    public void setTSA(java.lang.Object TSA) {
        this.TSA = TSA;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TstInfoTemplate)) return false;
        TstInfoTemplate other = (TstInfoTemplate) obj;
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
              this.serialNumber.equals(other.getSerialNumber()))) &&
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
            _hashCode += getSerialNumber().hashCode();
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
        new org.apache.axis.description.TypeDesc(TstInfoTemplate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TstInfoTemplate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serialNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SerialNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("creationTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CreationTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("policy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Policy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("errorBound");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ErrorBound"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ordered");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Ordered"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TSA");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TSA"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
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
