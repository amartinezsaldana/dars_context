/**
 * SubjectAltNameType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SubjectAltNameType  implements java.io.Serializable {
    private com.safelayer.www.TWS.GeneralNameType[] generalNames;

    public SubjectAltNameType() {
    }

    public SubjectAltNameType(
           com.safelayer.www.TWS.GeneralNameType[] generalNames) {
           this.generalNames = generalNames;
    }


    /**
     * Gets the generalNames value for this SubjectAltNameType.
     * 
     * @return generalNames
     */
    public com.safelayer.www.TWS.GeneralNameType[] getGeneralNames() {
        return generalNames;
    }


    /**
     * Sets the generalNames value for this SubjectAltNameType.
     * 
     * @param generalNames
     */
    public void setGeneralNames(com.safelayer.www.TWS.GeneralNameType[] generalNames) {
        this.generalNames = generalNames;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SubjectAltNameType)) return false;
        SubjectAltNameType other = (SubjectAltNameType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.generalNames==null && other.getGeneralNames()==null) || 
             (this.generalNames!=null &&
              java.util.Arrays.equals(this.generalNames, other.getGeneralNames())));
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
        if (getGeneralNames() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getGeneralNames());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getGeneralNames(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SubjectAltNameType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "subjectAltNameType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("generalNames");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "generalNames"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "generalNameType"));
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "generalName"));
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
