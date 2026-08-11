/**
 * AddTimeStampValues.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class AddTimeStampValues  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private com.safelayer.www.TWS.AddCertificateValuesType addCertificateValues;

    private com.safelayer.www.TWS.TstInfoTemplate tstInfoTemplate;

    private com.safelayer.www.TWS.AddRevocationValuesType addRevocationValues;

    private com.safelayer.www.TWS.AddCertificateValuesType addChainCertificateValues;

    private org.apache.axis.message.MessageElement [] _any;

    private boolean binary;  // attribute

    public AddTimeStampValues() {
    }

    public AddTimeStampValues(
           com.safelayer.www.TWS.AddCertificateValuesType addCertificateValues,
           com.safelayer.www.TWS.TstInfoTemplate tstInfoTemplate,
           com.safelayer.www.TWS.AddRevocationValuesType addRevocationValues,
           com.safelayer.www.TWS.AddCertificateValuesType addChainCertificateValues,
           org.apache.axis.message.MessageElement [] _any,
           boolean binary) {
           this.addCertificateValues = addCertificateValues;
           this.tstInfoTemplate = tstInfoTemplate;
           this.addRevocationValues = addRevocationValues;
           this.addChainCertificateValues = addChainCertificateValues;
           this._any = _any;
           this.binary = binary;
    }


    /**
     * Gets the addCertificateValues value for this AddTimeStampValues.
     * 
     * @return addCertificateValues
     */
    public com.safelayer.www.TWS.AddCertificateValuesType getAddCertificateValues() {
        return addCertificateValues;
    }


    /**
     * Sets the addCertificateValues value for this AddTimeStampValues.
     * 
     * @param addCertificateValues
     */
    public void setAddCertificateValues(com.safelayer.www.TWS.AddCertificateValuesType addCertificateValues) {
        this.addCertificateValues = addCertificateValues;
    }


    /**
     * Gets the tstInfoTemplate value for this AddTimeStampValues.
     * 
     * @return tstInfoTemplate
     */
    public com.safelayer.www.TWS.TstInfoTemplate getTstInfoTemplate() {
        return tstInfoTemplate;
    }


    /**
     * Sets the tstInfoTemplate value for this AddTimeStampValues.
     * 
     * @param tstInfoTemplate
     */
    public void setTstInfoTemplate(com.safelayer.www.TWS.TstInfoTemplate tstInfoTemplate) {
        this.tstInfoTemplate = tstInfoTemplate;
    }


    /**
     * Gets the addRevocationValues value for this AddTimeStampValues.
     * 
     * @return addRevocationValues
     */
    public com.safelayer.www.TWS.AddRevocationValuesType getAddRevocationValues() {
        return addRevocationValues;
    }


    /**
     * Sets the addRevocationValues value for this AddTimeStampValues.
     * 
     * @param addRevocationValues
     */
    public void setAddRevocationValues(com.safelayer.www.TWS.AddRevocationValuesType addRevocationValues) {
        this.addRevocationValues = addRevocationValues;
    }


    /**
     * Gets the addChainCertificateValues value for this AddTimeStampValues.
     * 
     * @return addChainCertificateValues
     */
    public com.safelayer.www.TWS.AddCertificateValuesType getAddChainCertificateValues() {
        return addChainCertificateValues;
    }


    /**
     * Sets the addChainCertificateValues value for this AddTimeStampValues.
     * 
     * @param addChainCertificateValues
     */
    public void setAddChainCertificateValues(com.safelayer.www.TWS.AddCertificateValuesType addChainCertificateValues) {
        this.addChainCertificateValues = addChainCertificateValues;
    }


    /**
     * Gets the _any value for this AddTimeStampValues.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this AddTimeStampValues.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }


    /**
     * Gets the binary value for this AddTimeStampValues.
     * 
     * @return binary
     */
    public boolean isBinary() {
        return binary;
    }


    /**
     * Sets the binary value for this AddTimeStampValues.
     * 
     * @param binary
     */
    public void setBinary(boolean binary) {
        this.binary = binary;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AddTimeStampValues)) return false;
        AddTimeStampValues other = (AddTimeStampValues) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.addCertificateValues==null && other.getAddCertificateValues()==null) || 
             (this.addCertificateValues!=null &&
              this.addCertificateValues.equals(other.getAddCertificateValues()))) &&
            ((this.tstInfoTemplate==null && other.getTstInfoTemplate()==null) || 
             (this.tstInfoTemplate!=null &&
              this.tstInfoTemplate.equals(other.getTstInfoTemplate()))) &&
            ((this.addRevocationValues==null && other.getAddRevocationValues()==null) || 
             (this.addRevocationValues!=null &&
              this.addRevocationValues.equals(other.getAddRevocationValues()))) &&
            ((this.addChainCertificateValues==null && other.getAddChainCertificateValues()==null) || 
             (this.addChainCertificateValues!=null &&
              this.addChainCertificateValues.equals(other.getAddChainCertificateValues()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any()))) &&
            this.binary == other.isBinary();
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
        if (getAddCertificateValues() != null) {
            _hashCode += getAddCertificateValues().hashCode();
        }
        if (getTstInfoTemplate() != null) {
            _hashCode += getTstInfoTemplate().hashCode();
        }
        if (getAddRevocationValues() != null) {
            _hashCode += getAddRevocationValues().hashCode();
        }
        if (getAddChainCertificateValues() != null) {
            _hashCode += getAddChainCertificateValues().hashCode();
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
        _hashCode += (isBinary() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AddTimeStampValues.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddTimeStampValues"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("binary");
        attrField.setXmlName(new javax.xml.namespace.QName("", "binary"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addCertificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tstInfoTemplate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TstInfoTemplate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TstInfoTemplate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addRevocationValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRevocationValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRevocationValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addChainCertificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddChainCertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValuesType"));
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
