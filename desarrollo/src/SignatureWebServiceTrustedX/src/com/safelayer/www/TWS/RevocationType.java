/**
 * RevocationType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class RevocationType  implements java.io.Serializable {
    private java.util.Calendar revocationTime;

    private com.safelayer.www.TWS.ReasonCodeType revocationReason;

    public RevocationType() {
    }

    public RevocationType(
           java.util.Calendar revocationTime,
           com.safelayer.www.TWS.ReasonCodeType revocationReason) {
           this.revocationTime = revocationTime;
           this.revocationReason = revocationReason;
    }


    /**
     * Gets the revocationTime value for this RevocationType.
     * 
     * @return revocationTime
     */
    public java.util.Calendar getRevocationTime() {
        return revocationTime;
    }


    /**
     * Sets the revocationTime value for this RevocationType.
     * 
     * @param revocationTime
     */
    public void setRevocationTime(java.util.Calendar revocationTime) {
        this.revocationTime = revocationTime;
    }


    /**
     * Gets the revocationReason value for this RevocationType.
     * 
     * @return revocationReason
     */
    public com.safelayer.www.TWS.ReasonCodeType getRevocationReason() {
        return revocationReason;
    }


    /**
     * Sets the revocationReason value for this RevocationType.
     * 
     * @param revocationReason
     */
    public void setRevocationReason(com.safelayer.www.TWS.ReasonCodeType revocationReason) {
        this.revocationReason = revocationReason;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RevocationType)) return false;
        RevocationType other = (RevocationType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.revocationTime==null && other.getRevocationTime()==null) || 
             (this.revocationTime!=null &&
              this.revocationTime.equals(other.getRevocationTime()))) &&
            ((this.revocationReason==null && other.getRevocationReason()==null) || 
             (this.revocationReason!=null &&
              this.revocationReason.equals(other.getRevocationReason())));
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
        if (getRevocationTime() != null) {
            _hashCode += getRevocationTime().hashCode();
        }
        if (getRevocationReason() != null) {
            _hashCode += getRevocationReason().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RevocationType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RevocationType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revocationTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revocationTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revocationReason");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revocationReason"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "reasonCodeType"));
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
