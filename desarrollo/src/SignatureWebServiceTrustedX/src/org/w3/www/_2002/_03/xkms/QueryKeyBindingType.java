/**
 * QueryKeyBindingType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class QueryKeyBindingType  extends org.w3.www._2002._03.xkms.KeyBindingAbstractType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.TimeInstantType timeInstant;

    public QueryKeyBindingType() {
    }

    public QueryKeyBindingType(
           org.apache.axis.types.Id id,
           org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo,
           org.w3.www._2002._03.xkms.KeyUsageEnum[] keyUsage,
           org.w3.www._2002._03.xkms.UseKeyWithType[] useKeyWith,
           org.w3.www._2002._03.xkms.TimeInstantType timeInstant) {
        super(
        		keyInfo,
                keyUsage,
                useKeyWith,
                id);
        this.timeInstant = timeInstant;
    }


    /**
     * Gets the timeInstant value for this QueryKeyBindingType.
     * 
     * @return timeInstant
     */
    public org.w3.www._2002._03.xkms.TimeInstantType getTimeInstant() {
        return timeInstant;
    }


    /**
     * Sets the timeInstant value for this QueryKeyBindingType.
     * 
     * @param timeInstant
     */
    public void setTimeInstant(org.w3.www._2002._03.xkms.TimeInstantType timeInstant) {
        this.timeInstant = timeInstant;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QueryKeyBindingType)) return false;
        QueryKeyBindingType other = (QueryKeyBindingType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.timeInstant==null && other.getTimeInstant()==null) || 
             (this.timeInstant!=null &&
              this.timeInstant.equals(other.getTimeInstant())));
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
        if (getTimeInstant() != null) {
            _hashCode += getTimeInstant().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(QueryKeyBindingType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "QueryKeyBindingType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("timeInstant");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "TimeInstant"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "TimeInstantType"));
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
