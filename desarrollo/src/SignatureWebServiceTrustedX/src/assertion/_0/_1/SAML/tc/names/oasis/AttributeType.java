/**
 * AttributeType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class AttributeType  extends assertion._0._1.SAML.tc.names.oasis.AttributeDesignatorType  implements java.io.Serializable {
    private java.lang.Object[] attributeValue;

    public AttributeType() {
    }

    public AttributeType(
           java.lang.String attributeName,
           org.apache.axis.types.URI attributeNamespace,
           java.lang.Object[] attributeValue) {
        super(
            attributeName,
            attributeNamespace);
        this.attributeValue = attributeValue;
    }


    /**
     * Gets the attributeValue value for this AttributeType.
     * 
     * @return attributeValue
     */
    public java.lang.Object[] getAttributeValue() {
        return attributeValue;
    }


    /**
     * Sets the attributeValue value for this AttributeType.
     * 
     * @param attributeValue
     */
    public void setAttributeValue(java.lang.Object[] attributeValue) {
        this.attributeValue = attributeValue;
    }

    public java.lang.Object getAttributeValue(int i) {
        return this.attributeValue[i];
    }

    public void setAttributeValue(int i, java.lang.Object _value) {
        this.attributeValue[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AttributeType)) return false;
        AttributeType other = (AttributeType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.attributeValue==null && other.getAttributeValue()==null) || 
             (this.attributeValue!=null &&
              java.util.Arrays.equals(this.attributeValue, other.getAttributeValue())));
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
        if (getAttributeValue() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAttributeValue());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAttributeValue(), i);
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
        new org.apache.axis.description.TypeDesc(AttributeType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("attributeValue");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeValue"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeValue"));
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
