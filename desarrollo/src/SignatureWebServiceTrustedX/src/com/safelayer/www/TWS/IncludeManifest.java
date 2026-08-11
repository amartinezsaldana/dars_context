/**
 * IncludeManifest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class IncludeManifest  implements java.io.Serializable {
    private org.w3.www._2000._09.xmldsig.ReferenceType[] manifest;

    public IncludeManifest() {
    }

    public IncludeManifest(
           org.w3.www._2000._09.xmldsig.ReferenceType[] manifest) {
           this.manifest = manifest;
    }


    /**
     * Gets the manifest value for this IncludeManifest.
     * 
     * @return manifest
     */
    public org.w3.www._2000._09.xmldsig.ReferenceType[] getManifest() {
        return manifest;
    }


    /**
     * Sets the manifest value for this IncludeManifest.
     * 
     * @param manifest
     */
    public void setManifest(org.w3.www._2000._09.xmldsig.ReferenceType[] manifest) {
        this.manifest = manifest;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof IncludeManifest)) return false;
        IncludeManifest other = (IncludeManifest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.manifest==null && other.getManifest()==null) || 
             (this.manifest!=null &&
              java.util.Arrays.equals(this.manifest, other.getManifest())));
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
        if (getManifest() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getManifest());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getManifest(), i);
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
        new org.apache.axis.description.TypeDesc(IncludeManifest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeManifest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("manifest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Manifest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "ManifestType"));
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
