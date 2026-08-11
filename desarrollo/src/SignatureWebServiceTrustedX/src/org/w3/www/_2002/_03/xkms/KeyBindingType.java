/**
 * KeyBindingType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class KeyBindingType  extends org.w3.www._2002._03.xkms.UnverifiedKeyBindingType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.StatusType status;

    public KeyBindingType() {
    }

    public KeyBindingType(
           org.apache.axis.types.Id id,
           org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo,
           org.w3.www._2002._03.xkms.KeyUsageEnum[] keyUsage,
           org.w3.www._2002._03.xkms.UseKeyWithType[] useKeyWith,
           org.w3.www._2002._03.xkms.ValidityIntervalType validityInterval,
           org.w3.www._2002._03.xkms.StatusType status) {
        super(
            id,
            keyInfo,
            keyUsage,
            useKeyWith,
            validityInterval);
        this.status = status;
    }


    /**
     * Gets the status value for this KeyBindingType.
     * 
     * @return status
     */
    public org.w3.www._2002._03.xkms.StatusType getStatus() {
        return status;
    }


    /**
     * Sets the status value for this KeyBindingType.
     * 
     * @param status
     */
    public void setStatus(org.w3.www._2002._03.xkms.StatusType status) {
        this.status = status;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof KeyBindingType)) return false;
        KeyBindingType other = (KeyBindingType) obj;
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
              this.status.equals(other.getStatus())));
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(KeyBindingType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "Status"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "StatusType"));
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
