/**
 * GeneralNameType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class GeneralNameType  implements java.io.Serializable {
    private com.safelayer.www.TWS.OtherNameType otherName;

    private java.lang.String rfc822Name;

    private java.lang.String dNSName;

    private org.apache.axis.types.URI x400Address;

    private java.lang.String directoryName;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType ediPartyName;

    private org.apache.axis.types.URI uniformResourceIdentifier;

    private java.lang.String iPAddress;

    private java.lang.String registeredID;

    public GeneralNameType() {
    }

    public GeneralNameType(
           com.safelayer.www.TWS.OtherNameType otherName,
           java.lang.String rfc822Name,
           java.lang.String dNSName,
           org.apache.axis.types.URI x400Address,
           java.lang.String directoryName,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType ediPartyName,
           org.apache.axis.types.URI uniformResourceIdentifier,
           java.lang.String iPAddress,
           java.lang.String registeredID) {
           this.otherName = otherName;
           this.rfc822Name = rfc822Name;
           this.dNSName = dNSName;
           this.x400Address = x400Address;
           this.directoryName = directoryName;
           this.ediPartyName = ediPartyName;
           this.uniformResourceIdentifier = uniformResourceIdentifier;
           this.iPAddress = iPAddress;
           this.registeredID = registeredID;
    }


    /**
     * Gets the otherName value for this GeneralNameType.
     * 
     * @return otherName
     */
    public com.safelayer.www.TWS.OtherNameType getOtherName() {
        return otherName;
    }


    /**
     * Sets the otherName value for this GeneralNameType.
     * 
     * @param otherName
     */
    public void setOtherName(com.safelayer.www.TWS.OtherNameType otherName) {
        this.otherName = otherName;
    }


    /**
     * Gets the rfc822Name value for this GeneralNameType.
     * 
     * @return rfc822Name
     */
    public java.lang.String getRfc822Name() {
        return rfc822Name;
    }


    /**
     * Sets the rfc822Name value for this GeneralNameType.
     * 
     * @param rfc822Name
     */
    public void setRfc822Name(java.lang.String rfc822Name) {
        this.rfc822Name = rfc822Name;
    }


    /**
     * Gets the dNSName value for this GeneralNameType.
     * 
     * @return dNSName
     */
    public java.lang.String getDNSName() {
        return dNSName;
    }


    /**
     * Sets the dNSName value for this GeneralNameType.
     * 
     * @param dNSName
     */
    public void setDNSName(java.lang.String dNSName) {
        this.dNSName = dNSName;
    }


    /**
     * Gets the x400Address value for this GeneralNameType.
     * 
     * @return x400Address
     */
    public org.apache.axis.types.URI getX400Address() {
        return x400Address;
    }


    /**
     * Sets the x400Address value for this GeneralNameType.
     * 
     * @param x400Address
     */
    public void setX400Address(org.apache.axis.types.URI x400Address) {
        this.x400Address = x400Address;
    }


    /**
     * Gets the directoryName value for this GeneralNameType.
     * 
     * @return directoryName
     */
    public java.lang.String getDirectoryName() {
        return directoryName;
    }


    /**
     * Sets the directoryName value for this GeneralNameType.
     * 
     * @param directoryName
     */
    public void setDirectoryName(java.lang.String directoryName) {
        this.directoryName = directoryName;
    }


    /**
     * Gets the ediPartyName value for this GeneralNameType.
     * 
     * @return ediPartyName
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType getEdiPartyName() {
        return ediPartyName;
    }


    /**
     * Sets the ediPartyName value for this GeneralNameType.
     * 
     * @param ediPartyName
     */
    public void setEdiPartyName(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType ediPartyName) {
        this.ediPartyName = ediPartyName;
    }


    /**
     * Gets the uniformResourceIdentifier value for this GeneralNameType.
     * 
     * @return uniformResourceIdentifier
     */
    public org.apache.axis.types.URI getUniformResourceIdentifier() {
        return uniformResourceIdentifier;
    }


    /**
     * Sets the uniformResourceIdentifier value for this GeneralNameType.
     * 
     * @param uniformResourceIdentifier
     */
    public void setUniformResourceIdentifier(org.apache.axis.types.URI uniformResourceIdentifier) {
        this.uniformResourceIdentifier = uniformResourceIdentifier;
    }


    /**
     * Gets the iPAddress value for this GeneralNameType.
     * 
     * @return iPAddress
     */
    public java.lang.String getIPAddress() {
        return iPAddress;
    }


    /**
     * Sets the iPAddress value for this GeneralNameType.
     * 
     * @param iPAddress
     */
    public void setIPAddress(java.lang.String iPAddress) {
        this.iPAddress = iPAddress;
    }


    /**
     * Gets the registeredID value for this GeneralNameType.
     * 
     * @return registeredID
     */
    public java.lang.String getRegisteredID() {
        return registeredID;
    }


    /**
     * Sets the registeredID value for this GeneralNameType.
     * 
     * @param registeredID
     */
    public void setRegisteredID(java.lang.String registeredID) {
        this.registeredID = registeredID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GeneralNameType)) return false;
        GeneralNameType other = (GeneralNameType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.otherName==null && other.getOtherName()==null) || 
             (this.otherName!=null &&
              this.otherName.equals(other.getOtherName()))) &&
            ((this.rfc822Name==null && other.getRfc822Name()==null) || 
             (this.rfc822Name!=null &&
              this.rfc822Name.equals(other.getRfc822Name()))) &&
            ((this.dNSName==null && other.getDNSName()==null) || 
             (this.dNSName!=null &&
              this.dNSName.equals(other.getDNSName()))) &&
            ((this.x400Address==null && other.getX400Address()==null) || 
             (this.x400Address!=null &&
              this.x400Address.equals(other.getX400Address()))) &&
            ((this.directoryName==null && other.getDirectoryName()==null) || 
             (this.directoryName!=null &&
              this.directoryName.equals(other.getDirectoryName()))) &&
            ((this.ediPartyName==null && other.getEdiPartyName()==null) || 
             (this.ediPartyName!=null &&
              this.ediPartyName.equals(other.getEdiPartyName()))) &&
            ((this.uniformResourceIdentifier==null && other.getUniformResourceIdentifier()==null) || 
             (this.uniformResourceIdentifier!=null &&
              this.uniformResourceIdentifier.equals(other.getUniformResourceIdentifier()))) &&
            ((this.iPAddress==null && other.getIPAddress()==null) || 
             (this.iPAddress!=null &&
              this.iPAddress.equals(other.getIPAddress()))) &&
            ((this.registeredID==null && other.getRegisteredID()==null) || 
             (this.registeredID!=null &&
              this.registeredID.equals(other.getRegisteredID())));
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
        if (getOtherName() != null) {
            _hashCode += getOtherName().hashCode();
        }
        if (getRfc822Name() != null) {
            _hashCode += getRfc822Name().hashCode();
        }
        if (getDNSName() != null) {
            _hashCode += getDNSName().hashCode();
        }
        if (getX400Address() != null) {
            _hashCode += getX400Address().hashCode();
        }
        if (getDirectoryName() != null) {
            _hashCode += getDirectoryName().hashCode();
        }
        if (getEdiPartyName() != null) {
            _hashCode += getEdiPartyName().hashCode();
        }
        if (getUniformResourceIdentifier() != null) {
            _hashCode += getUniformResourceIdentifier().hashCode();
        }
        if (getIPAddress() != null) {
            _hashCode += getIPAddress().hashCode();
        }
        if (getRegisteredID() != null) {
            _hashCode += getRegisteredID().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GeneralNameType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "generalNameType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("otherName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "otherName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "otherNameType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rfc822Name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "rfc822Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("DNSName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "dNSName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("x400Address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "x400Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("directoryName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "directoryName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ediPartyName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ediPartyName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "AnyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("uniformResourceIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "uniformResourceIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("IPAddress");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "iPAddress"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("registeredID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "registeredID"));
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
