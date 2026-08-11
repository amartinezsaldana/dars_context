/**
 * KeySelector.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class KeySelector  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo;

    private com.safelayer.www.TWS.KeySelector keySelector;

    private org.apache.axis.message.MessageElement [] _any;

    public KeySelector() {
    }

    public KeySelector(
           org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo,
           com.safelayer.www.TWS.KeySelector keySelector,
           org.apache.axis.message.MessageElement [] _any) {
           this.keyInfo = keyInfo;
           this.keySelector = keySelector;
           this._any = _any;
    }


    /**
     * Gets the keyInfo value for this KeySelector.
     * 
     * @return keyInfo
     */
    public org.w3.www._2000._09.xmldsig.KeyInfoType getKeyInfo() {
        return keyInfo;
    }


    /**
     * Sets the keyInfo value for this KeySelector.
     * 
     * @param keyInfo
     */
    public void setKeyInfo(org.w3.www._2000._09.xmldsig.KeyInfoType keyInfo) {
        this.keyInfo = keyInfo;
    }


    /**
     * Gets the keySelector value for this KeySelector.
     * 
     * @return keySelector
     */
    public com.safelayer.www.TWS.KeySelector getKeySelector() {
        return keySelector;
    }


    /**
     * Sets the keySelector value for this KeySelector.
     * 
     * @param keySelector
     */
    public void setKeySelector(com.safelayer.www.TWS.KeySelector keySelector) {
        this.keySelector = keySelector;
    }


    /**
     * Gets the _any value for this KeySelector.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this KeySelector.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof KeySelector)) return false;
        KeySelector other = (KeySelector) obj;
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
            ((this.keySelector==null && other.getKeySelector()==null) || 
             (this.keySelector!=null &&
              this.keySelector.equals(other.getKeySelector()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any())));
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
        if (getKeySelector() != null) {
            _hashCode += getKeySelector().hashCode();
        }
        if (get_any() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(get_any());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(get_any(), i);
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
        new org.apache.axis.description.TypeDesc(KeySelector.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">KeySelector"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfoType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("keySelector");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeySelector"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">KeySelector"));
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
