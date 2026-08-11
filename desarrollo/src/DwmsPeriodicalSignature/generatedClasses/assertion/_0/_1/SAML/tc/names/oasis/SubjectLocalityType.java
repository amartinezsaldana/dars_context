/**
 * SubjectLocalityType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class SubjectLocalityType  implements java.io.Serializable {
    private java.lang.String IPAddress;  // attribute

    private java.lang.String DNSAddress;  // attribute

    public SubjectLocalityType() {
    }

    public SubjectLocalityType(
           java.lang.String IPAddress,
           java.lang.String DNSAddress) {
           this.IPAddress = IPAddress;
           this.DNSAddress = DNSAddress;
    }


    /**
     * Gets the IPAddress value for this SubjectLocalityType.
     * 
     * @return IPAddress
     */
    public java.lang.String getIPAddress() {
        return IPAddress;
    }


    /**
     * Sets the IPAddress value for this SubjectLocalityType.
     * 
     * @param IPAddress
     */
    public void setIPAddress(java.lang.String IPAddress) {
        this.IPAddress = IPAddress;
    }


    /**
     * Gets the DNSAddress value for this SubjectLocalityType.
     * 
     * @return DNSAddress
     */
    public java.lang.String getDNSAddress() {
        return DNSAddress;
    }


    /**
     * Sets the DNSAddress value for this SubjectLocalityType.
     * 
     * @param DNSAddress
     */
    public void setDNSAddress(java.lang.String DNSAddress) {
        this.DNSAddress = DNSAddress;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SubjectLocalityType)) return false;
        SubjectLocalityType other = (SubjectLocalityType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.IPAddress==null && other.getIPAddress()==null) || 
             (this.IPAddress!=null &&
              this.IPAddress.equals(other.getIPAddress()))) &&
            ((this.DNSAddress==null && other.getDNSAddress()==null) || 
             (this.DNSAddress!=null &&
              this.DNSAddress.equals(other.getDNSAddress())));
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
        if (getIPAddress() != null) {
            _hashCode += getIPAddress().hashCode();
        }
        if (getDNSAddress() != null) {
            _hashCode += getDNSAddress().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SubjectLocalityType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectLocalityType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("IPAddress");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IPAddress"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("DNSAddress");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DNSAddress"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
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
