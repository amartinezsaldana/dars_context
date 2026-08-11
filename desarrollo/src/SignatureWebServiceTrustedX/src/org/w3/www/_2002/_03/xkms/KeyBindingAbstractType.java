/**
 * KeyBindingAbstractType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public abstract class KeyBindingAbstractType  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo;

    private org.w3.www._2002._03.xkms.KeyUsageEnum[] keyUsage;

    private org.w3.www._2002._03.xkms.UseKeyWithType[] useKeyWith;

    private org.apache.axis.types.Id id;  // attribute

    public KeyBindingAbstractType() {
    }

    public KeyBindingAbstractType(
           org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo,
           org.w3.www._2002._03.xkms.KeyUsageEnum[] keyUsage,
           org.w3.www._2002._03.xkms.UseKeyWithType[] useKeyWith,
           org.apache.axis.types.Id id) {
           this.keyInfo = keyInfo;
           this.keyUsage = keyUsage;
           this.useKeyWith = useKeyWith;
           this.id = id;
    }


    /**
     * Gets the keyInfo value for this KeyBindingAbstractType.
     * 
     * @return keyInfo
     */
    public org.w3.www._2000._09.xmldsig.KeyInfoType getKeyInfo() {
        return keyInfo;
    }


    /**
     * Sets the keyInfo value for this KeyBindingAbstractType.
     * 
     * @param keyInfo
     */
    public void setKeyInfo(org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo) {
        this.keyInfo = keyInfo;
    }


    /**
     * Gets the keyUsage value for this KeyBindingAbstractType.
     * 
     * @return keyUsage
     */
    public org.w3.www._2002._03.xkms.KeyUsageEnum[] getKeyUsage() {
        return keyUsage;
    }


    /**
     * Sets the keyUsage value for this KeyBindingAbstractType.
     * 
     * @param keyUsage
     */
    public void setKeyUsage(org.w3.www._2002._03.xkms.KeyUsageEnum[] keyUsage) {
        this.keyUsage = keyUsage;
    }

    public org.w3.www._2002._03.xkms.KeyUsageEnum getKeyUsage(int i) {
        return this.keyUsage[i];
    }

    public void setKeyUsage(int i, org.w3.www._2002._03.xkms.KeyUsageEnum _value) {
        this.keyUsage[i] = _value;
    }


    /**
     * Gets the useKeyWith value for this KeyBindingAbstractType.
     * 
     * @return useKeyWith
     */
    public org.w3.www._2002._03.xkms.UseKeyWithType[] getUseKeyWith() {
        return useKeyWith;
    }


    /**
     * Sets the useKeyWith value for this KeyBindingAbstractType.
     * 
     * @param useKeyWith
     */
    public void setUseKeyWith(org.w3.www._2002._03.xkms.UseKeyWithType[] useKeyWith) {
        this.useKeyWith = useKeyWith;
    }

    public org.w3.www._2002._03.xkms.UseKeyWithType getUseKeyWith(int i) {
        return this.useKeyWith[i];
    }

    public void setUseKeyWith(int i, org.w3.www._2002._03.xkms.UseKeyWithType _value) {
        this.useKeyWith[i] = _value;
    }


    /**
     * Gets the id value for this KeyBindingAbstractType.
     * 
     * @return id
     */
    public org.apache.axis.types.Id getId() {
        return id;
    }


    /**
     * Sets the id value for this KeyBindingAbstractType.
     * 
     * @param id
     */
    public void setId(org.apache.axis.types.Id id) {
        this.id = id;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof KeyBindingAbstractType)) return false;
        KeyBindingAbstractType other = (KeyBindingAbstractType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.keyInfo==null && other.getKeyInfo()==null) || 
             (this.keyInfo!=null &&
              this.keyInfo.equals(other.getKeyInfo()))) &&
            ((this.keyUsage==null && other.getKeyUsage()==null) || 
             (this.keyUsage!=null &&
              java.util.Arrays.equals(this.keyUsage, other.getKeyUsage()))) &&
            ((this.useKeyWith==null && other.getUseKeyWith()==null) || 
             (this.useKeyWith!=null &&
              java.util.Arrays.equals(this.useKeyWith, other.getUseKeyWith()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId())));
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
        if (getKeyInfo() != null) {
            _hashCode += getKeyInfo().hashCode();
        }
        if (getKeyUsage() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getKeyUsage());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getKeyUsage(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getUseKeyWith() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getUseKeyWith());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getUseKeyWith(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(KeyBindingAbstractType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingAbstractType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "ID"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfoType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyUsage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyUsage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyUsage"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("useKeyWith");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "UseKeyWith"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "UseKeyWith"));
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
