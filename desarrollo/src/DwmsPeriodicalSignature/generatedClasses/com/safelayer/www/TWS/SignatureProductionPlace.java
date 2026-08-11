/**
 * SignatureProductionPlace.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SignatureProductionPlace  implements java.io.Serializable {
    private org.etsi.uri._01903.v1_2_2.SignatureProductionPlaceType signatureProductionPlace;

    private java.lang.String postalAddress;

    public SignatureProductionPlace() {
    }

    public SignatureProductionPlace(
           org.etsi.uri._01903.v1_2_2.SignatureProductionPlaceType signatureProductionPlace,
           java.lang.String postalAddress) {
           this.signatureProductionPlace = signatureProductionPlace;
           this.postalAddress = postalAddress;
    }


    /**
     * Gets the signatureProductionPlace value for this SignatureProductionPlace.
     * 
     * @return signatureProductionPlace
     */
    public org.etsi.uri._01903.v1_2_2.SignatureProductionPlaceType getSignatureProductionPlace() {
        return signatureProductionPlace;
    }


    /**
     * Sets the signatureProductionPlace value for this SignatureProductionPlace.
     * 
     * @param signatureProductionPlace
     */
    public void setSignatureProductionPlace(org.etsi.uri._01903.v1_2_2.SignatureProductionPlaceType signatureProductionPlace) {
        this.signatureProductionPlace = signatureProductionPlace;
    }


    /**
     * Gets the postalAddress value for this SignatureProductionPlace.
     * 
     * @return postalAddress
     */
    public java.lang.String getPostalAddress() {
        return postalAddress;
    }


    /**
     * Sets the postalAddress value for this SignatureProductionPlace.
     * 
     * @param postalAddress
     */
    public void setPostalAddress(java.lang.String postalAddress) {
        this.postalAddress = postalAddress;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SignatureProductionPlace)) return false;
        SignatureProductionPlace other = (SignatureProductionPlace) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.signatureProductionPlace==null && other.getSignatureProductionPlace()==null) || 
             (this.signatureProductionPlace!=null &&
              this.signatureProductionPlace.equals(other.getSignatureProductionPlace()))) &&
            ((this.postalAddress==null && other.getPostalAddress()==null) || 
             (this.postalAddress!=null &&
              this.postalAddress.equals(other.getPostalAddress())));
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
        if (getSignatureProductionPlace() != null) {
            _hashCode += getSignatureProductionPlace().hashCode();
        }
        if (getPostalAddress() != null) {
            _hashCode += getPostalAddress().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SignatureProductionPlace.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureProductionPlace"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureProductionPlace");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignatureProductionPlace"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignatureProductionPlaceType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("postalAddress");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PostalAddress"));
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
