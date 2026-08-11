/**
 * MultiSignatureSelectionSignatureSelection.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class MultiSignatureSelectionSignatureSelection  implements java.io.Serializable {
    private com.safelayer.www.TWS.SignatureSelectionFilter[] includeFilters;

    private com.safelayer.www.TWS.SignatureSelectionFilter[] excludeFilters;

    private com.safelayer.www.TWS.SignatureFormType updateSignatureForm;  // attribute

    public MultiSignatureSelectionSignatureSelection() {
    }

    public MultiSignatureSelectionSignatureSelection(
           com.safelayer.www.TWS.SignatureSelectionFilter[] includeFilters,
           com.safelayer.www.TWS.SignatureSelectionFilter[] excludeFilters,
           com.safelayer.www.TWS.SignatureFormType updateSignatureForm) {
           this.includeFilters = includeFilters;
           this.excludeFilters = excludeFilters;
           this.updateSignatureForm = updateSignatureForm;
    }


    /**
     * Gets the includeFilters value for this MultiSignatureSelectionSignatureSelection.
     * 
     * @return includeFilters
     */
    public com.safelayer.www.TWS.SignatureSelectionFilter[] getIncludeFilters() {
        return includeFilters;
    }


    /**
     * Sets the includeFilters value for this MultiSignatureSelectionSignatureSelection.
     * 
     * @param includeFilters
     */
    public void setIncludeFilters(com.safelayer.www.TWS.SignatureSelectionFilter[] includeFilters) {
        this.includeFilters = includeFilters;
    }


    /**
     * Gets the excludeFilters value for this MultiSignatureSelectionSignatureSelection.
     * 
     * @return excludeFilters
     */
    public com.safelayer.www.TWS.SignatureSelectionFilter[] getExcludeFilters() {
        return excludeFilters;
    }


    /**
     * Sets the excludeFilters value for this MultiSignatureSelectionSignatureSelection.
     * 
     * @param excludeFilters
     */
    public void setExcludeFilters(com.safelayer.www.TWS.SignatureSelectionFilter[] excludeFilters) {
        this.excludeFilters = excludeFilters;
    }


    /**
     * Gets the updateSignatureForm value for this MultiSignatureSelectionSignatureSelection.
     * 
     * @return updateSignatureForm
     */
    public com.safelayer.www.TWS.SignatureFormType getUpdateSignatureForm() {
        return updateSignatureForm;
    }


    /**
     * Sets the updateSignatureForm value for this MultiSignatureSelectionSignatureSelection.
     * 
     * @param updateSignatureForm
     */
    public void setUpdateSignatureForm(com.safelayer.www.TWS.SignatureFormType updateSignatureForm) {
        this.updateSignatureForm = updateSignatureForm;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof MultiSignatureSelectionSignatureSelection)) return false;
        MultiSignatureSelectionSignatureSelection other = (MultiSignatureSelectionSignatureSelection) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.includeFilters==null && other.getIncludeFilters()==null) || 
             (this.includeFilters!=null &&
              java.util.Arrays.equals(this.includeFilters, other.getIncludeFilters()))) &&
            ((this.excludeFilters==null && other.getExcludeFilters()==null) || 
             (this.excludeFilters!=null &&
              java.util.Arrays.equals(this.excludeFilters, other.getExcludeFilters()))) &&
            ((this.updateSignatureForm==null && other.getUpdateSignatureForm()==null) || 
             (this.updateSignatureForm!=null &&
              this.updateSignatureForm.equals(other.getUpdateSignatureForm())));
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
        if (getIncludeFilters() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getIncludeFilters());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getIncludeFilters(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getExcludeFilters() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getExcludeFilters());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getExcludeFilters(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getUpdateSignatureForm() != null) {
            _hashCode += getUpdateSignatureForm().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(MultiSignatureSelectionSignatureSelection.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>MultiSignatureSelection>SignatureSelection"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("updateSignatureForm");
        attrField.setXmlName(new javax.xml.namespace.QName("", "updateSignatureForm"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureFormType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("includeFilters");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludeFilters"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureSelectionFilter"));
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludeFilter"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("excludeFilters");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExcludeFilters"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureSelectionFilter"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExcludeFilter"));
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
