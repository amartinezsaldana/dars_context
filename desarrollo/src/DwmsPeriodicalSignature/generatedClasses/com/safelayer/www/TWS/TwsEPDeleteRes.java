/**
 * TwsEPDeleteRes.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TwsEPDeleteRes  implements java.io.Serializable {
    private com.safelayer.www.TWS.TwsEPResultType result;

    private com.safelayer.www.TWS.TwsEPrepositoryInfo repositoryInfo;

    public TwsEPDeleteRes() {
    }

    public TwsEPDeleteRes(
           com.safelayer.www.TWS.TwsEPResultType result,
           com.safelayer.www.TWS.TwsEPrepositoryInfo repositoryInfo) {
           this.result = result;
           this.repositoryInfo = repositoryInfo;
    }


    /**
     * Gets the result value for this TwsEPDeleteRes.
     * 
     * @return result
     */
    public com.safelayer.www.TWS.TwsEPResultType getResult() {
        return result;
    }


    /**
     * Sets the result value for this TwsEPDeleteRes.
     * 
     * @param result
     */
    public void setResult(com.safelayer.www.TWS.TwsEPResultType result) {
        this.result = result;
    }


    /**
     * Gets the repositoryInfo value for this TwsEPDeleteRes.
     * 
     * @return repositoryInfo
     */
    public com.safelayer.www.TWS.TwsEPrepositoryInfo getRepositoryInfo() {
        return repositoryInfo;
    }


    /**
     * Sets the repositoryInfo value for this TwsEPDeleteRes.
     * 
     * @param repositoryInfo
     */
    public void setRepositoryInfo(com.safelayer.www.TWS.TwsEPrepositoryInfo repositoryInfo) {
        this.repositoryInfo = repositoryInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TwsEPDeleteRes)) return false;
        TwsEPDeleteRes other = (TwsEPDeleteRes) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.result==null && other.getResult()==null) || 
             (this.result!=null &&
              this.result.equals(other.getResult()))) &&
            ((this.repositoryInfo==null && other.getRepositoryInfo()==null) || 
             (this.repositoryInfo!=null &&
              this.repositoryInfo.equals(other.getRepositoryInfo())));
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
        if (getResult() != null) {
            _hashCode += getResult().hashCode();
        }
        if (getRepositoryInfo() != null) {
            _hashCode += getRepositoryInfo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TwsEPDeleteRes.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TwsEPDeleteRes"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("result");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "result"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TwsEPResultType"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("repositoryInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "repositoryInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TwsEPrepositoryInfo"));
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
