/**
 * SPUserNoticeType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.etsi.uri._01903.v1_2_2;

public class SPUserNoticeType  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.NoticeReferenceType noticeRef;

    private java.lang.String explicitText;

    public SPUserNoticeType() {
    }

    public SPUserNoticeType(
           org.etsi.uri._01903.v1_2_2.NoticeReferenceType noticeRef,
           java.lang.String explicitText) {
           this.noticeRef = noticeRef;
           this.explicitText = explicitText;
    }


    /**
     * Gets the noticeRef value for this SPUserNoticeType.
     * 
     * @return noticeRef
     */
    public org.etsi.uri._01903.v1_2_2.NoticeReferenceType getNoticeRef() {
        return noticeRef;
    }


    /**
     * Sets the noticeRef value for this SPUserNoticeType.
     * 
     * @param noticeRef
     */
    public void setNoticeRef(org.etsi.uri._01903.v1_2_2.NoticeReferenceType noticeRef) {
        this.noticeRef = noticeRef;
    }


    /**
     * Gets the explicitText value for this SPUserNoticeType.
     * 
     * @return explicitText
     */
    public java.lang.String getExplicitText() {
        return explicitText;
    }


    /**
     * Sets the explicitText value for this SPUserNoticeType.
     * 
     * @param explicitText
     */
    public void setExplicitText(java.lang.String explicitText) {
        this.explicitText = explicitText;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SPUserNoticeType)) return false;
        SPUserNoticeType other = (SPUserNoticeType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.noticeRef==null && other.getNoticeRef()==null) || 
             (this.noticeRef!=null &&
              this.noticeRef.equals(other.getNoticeRef()))) &&
            ((this.explicitText==null && other.getExplicitText()==null) || 
             (this.explicitText!=null &&
              this.explicitText.equals(other.getExplicitText())));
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
        if (getNoticeRef() != null) {
            _hashCode += getNoticeRef().hashCode();
        }
        if (getExplicitText() != null) {
            _hashCode += getExplicitText().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SPUserNoticeType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SPUserNoticeType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("noticeRef");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "NoticeRef"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "NoticeReferenceType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("explicitText");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ExplicitText"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
