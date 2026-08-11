/**
 * StatusType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class StatusType  implements java.io.Serializable {
    private org.w3.www._2002._03.xkms.ReasonOpenEnum[] validReason;

    private org.w3.www._2002._03.xkms.ReasonOpenEnum[] indeterminateReason;

    private org.w3.www._2002._03.xkms.ReasonOpenEnum[] invalidReason;

    private org.w3.www._2002._03.xkms.KeyBindingEnum statusValue;  // attribute

    public StatusType() {
    }

    public StatusType(
           org.w3.www._2002._03.xkms.ReasonOpenEnum[] validReason,
           org.w3.www._2002._03.xkms.ReasonOpenEnum[] indeterminateReason,
           org.w3.www._2002._03.xkms.ReasonOpenEnum[] invalidReason,
           org.w3.www._2002._03.xkms.KeyBindingEnum statusValue) {
           this.validReason = validReason;
           this.indeterminateReason = indeterminateReason;
           this.invalidReason = invalidReason;
           this.statusValue = statusValue;
    }


    /**
     * Gets the validReason value for this StatusType.
     * 
     * @return validReason
     */
    public org.w3.www._2002._03.xkms.ReasonOpenEnum[] getValidReason() {
        return validReason;
    }


    /**
     * Sets the validReason value for this StatusType.
     * 
     * @param validReason
     */
    public void setValidReason(org.w3.www._2002._03.xkms.ReasonOpenEnum[] validReason) {
        this.validReason = validReason;
    }

    public org.w3.www._2002._03.xkms.ReasonOpenEnum getValidReason(int i) {
        return this.validReason[i];
    }

    public void setValidReason(int i, org.w3.www._2002._03.xkms.ReasonOpenEnum _value) {
        this.validReason[i] = _value;
    }


    /**
     * Gets the indeterminateReason value for this StatusType.
     * 
     * @return indeterminateReason
     */
    public org.w3.www._2002._03.xkms.ReasonOpenEnum[] getIndeterminateReason() {
        return indeterminateReason;
    }


    /**
     * Sets the indeterminateReason value for this StatusType.
     * 
     * @param indeterminateReason
     */
    public void setIndeterminateReason(org.w3.www._2002._03.xkms.ReasonOpenEnum[] indeterminateReason) {
        this.indeterminateReason = indeterminateReason;
    }

    public org.w3.www._2002._03.xkms.ReasonOpenEnum getIndeterminateReason(int i) {
        return this.indeterminateReason[i];
    }

    public void setIndeterminateReason(int i, org.w3.www._2002._03.xkms.ReasonOpenEnum _value) {
        this.indeterminateReason[i] = _value;
    }


    /**
     * Gets the invalidReason value for this StatusType.
     * 
     * @return invalidReason
     */
    public org.w3.www._2002._03.xkms.ReasonOpenEnum[] getInvalidReason() {
        return invalidReason;
    }


    /**
     * Sets the invalidReason value for this StatusType.
     * 
     * @param invalidReason
     */
    public void setInvalidReason(org.w3.www._2002._03.xkms.ReasonOpenEnum[] invalidReason) {
        this.invalidReason = invalidReason;
    }

    public org.w3.www._2002._03.xkms.ReasonOpenEnum getInvalidReason(int i) {
        return this.invalidReason[i];
    }

    public void setInvalidReason(int i, org.w3.www._2002._03.xkms.ReasonOpenEnum _value) {
        this.invalidReason[i] = _value;
    }


    /**
     * Gets the statusValue value for this StatusType.
     * 
     * @return statusValue
     */
    public org.w3.www._2002._03.xkms.KeyBindingEnum getStatusValue() {
        return statusValue;
    }


    /**
     * Sets the statusValue value for this StatusType.
     * 
     * @param statusValue
     */
    public void setStatusValue(org.w3.www._2002._03.xkms.KeyBindingEnum statusValue) {
        this.statusValue = statusValue;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof StatusType)) return false;
        StatusType other = (StatusType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.validReason==null && other.getValidReason()==null) || 
             (this.validReason!=null &&
              java.util.Arrays.equals(this.validReason, other.getValidReason()))) &&
            ((this.indeterminateReason==null && other.getIndeterminateReason()==null) || 
             (this.indeterminateReason!=null &&
              java.util.Arrays.equals(this.indeterminateReason, other.getIndeterminateReason()))) &&
            ((this.invalidReason==null && other.getInvalidReason()==null) || 
             (this.invalidReason!=null &&
              java.util.Arrays.equals(this.invalidReason, other.getInvalidReason()))) &&
            ((this.statusValue==null && other.getStatusValue()==null) || 
             (this.statusValue!=null &&
              this.statusValue.equals(other.getStatusValue())));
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
        if (getValidReason() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getValidReason());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getValidReason(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getIndeterminateReason() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getIndeterminateReason());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getIndeterminateReason(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInvalidReason() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInvalidReason());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInvalidReason(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getStatusValue() != null) {
            _hashCode += getStatusValue().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(StatusType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "StatusType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("statusValue");
        attrField.setXmlName(new javax.xml.namespace.QName("", "StatusValue"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingEnum"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validReason");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidReason"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidReason"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("indeterminateReason");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "IndeterminateReason"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "IndeterminateReason"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("invalidReason");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "InvalidReason"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "InvalidReason"));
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
