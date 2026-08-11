/**
 * ConditionsType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package assertion._0._1.SAML.tc.names.oasis;

public class ConditionsType  implements java.io.Serializable {
    private assertion._0._1.SAML.tc.names.oasis.AudienceRestrictionConditionType audienceRestrictionCondition;

    private assertion._0._1.SAML.tc.names.oasis.DoNotCacheConditionType doNotCacheCondition;

    private assertion._0._1.SAML.tc.names.oasis.ConditionAbstractType condition;

    private java.util.Calendar notBefore;  // attribute

    private java.util.Calendar notOnOrAfter;  // attribute

    public ConditionsType() {
    }

    public ConditionsType(
           assertion._0._1.SAML.tc.names.oasis.AudienceRestrictionConditionType audienceRestrictionCondition,
           assertion._0._1.SAML.tc.names.oasis.DoNotCacheConditionType doNotCacheCondition,
           assertion._0._1.SAML.tc.names.oasis.ConditionAbstractType condition,
           java.util.Calendar notBefore,
           java.util.Calendar notOnOrAfter) {
           this.audienceRestrictionCondition = audienceRestrictionCondition;
           this.doNotCacheCondition = doNotCacheCondition;
           this.condition = condition;
           this.notBefore = notBefore;
           this.notOnOrAfter = notOnOrAfter;
    }


    /**
     * Gets the audienceRestrictionCondition value for this ConditionsType.
     * 
     * @return audienceRestrictionCondition
     */
    public assertion._0._1.SAML.tc.names.oasis.AudienceRestrictionConditionType getAudienceRestrictionCondition() {
        return audienceRestrictionCondition;
    }


    /**
     * Sets the audienceRestrictionCondition value for this ConditionsType.
     * 
     * @param audienceRestrictionCondition
     */
    public void setAudienceRestrictionCondition(assertion._0._1.SAML.tc.names.oasis.AudienceRestrictionConditionType audienceRestrictionCondition) {
        this.audienceRestrictionCondition = audienceRestrictionCondition;
    }


    /**
     * Gets the doNotCacheCondition value for this ConditionsType.
     * 
     * @return doNotCacheCondition
     */
    public assertion._0._1.SAML.tc.names.oasis.DoNotCacheConditionType getDoNotCacheCondition() {
        return doNotCacheCondition;
    }


    /**
     * Sets the doNotCacheCondition value for this ConditionsType.
     * 
     * @param doNotCacheCondition
     */
    public void setDoNotCacheCondition(assertion._0._1.SAML.tc.names.oasis.DoNotCacheConditionType doNotCacheCondition) {
        this.doNotCacheCondition = doNotCacheCondition;
    }


    /**
     * Gets the condition value for this ConditionsType.
     * 
     * @return condition
     */
    public assertion._0._1.SAML.tc.names.oasis.ConditionAbstractType getCondition() {
        return condition;
    }


    /**
     * Sets the condition value for this ConditionsType.
     * 
     * @param condition
     */
    public void setCondition(assertion._0._1.SAML.tc.names.oasis.ConditionAbstractType condition) {
        this.condition = condition;
    }


    /**
     * Gets the notBefore value for this ConditionsType.
     * 
     * @return notBefore
     */
    public java.util.Calendar getNotBefore() {
        return notBefore;
    }


    /**
     * Sets the notBefore value for this ConditionsType.
     * 
     * @param notBefore
     */
    public void setNotBefore(java.util.Calendar notBefore) {
        this.notBefore = notBefore;
    }


    /**
     * Gets the notOnOrAfter value for this ConditionsType.
     * 
     * @return notOnOrAfter
     */
    public java.util.Calendar getNotOnOrAfter() {
        return notOnOrAfter;
    }


    /**
     * Sets the notOnOrAfter value for this ConditionsType.
     * 
     * @param notOnOrAfter
     */
    public void setNotOnOrAfter(java.util.Calendar notOnOrAfter) {
        this.notOnOrAfter = notOnOrAfter;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ConditionsType)) return false;
        ConditionsType other = (ConditionsType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.audienceRestrictionCondition==null && other.getAudienceRestrictionCondition()==null) || 
             (this.audienceRestrictionCondition!=null &&
              this.audienceRestrictionCondition.equals(other.getAudienceRestrictionCondition()))) &&
            ((this.doNotCacheCondition==null && other.getDoNotCacheCondition()==null) || 
             (this.doNotCacheCondition!=null &&
              this.doNotCacheCondition.equals(other.getDoNotCacheCondition()))) &&
            ((this.condition==null && other.getCondition()==null) || 
             (this.condition!=null &&
              this.condition.equals(other.getCondition()))) &&
            ((this.notBefore==null && other.getNotBefore()==null) || 
             (this.notBefore!=null &&
              this.notBefore.equals(other.getNotBefore()))) &&
            ((this.notOnOrAfter==null && other.getNotOnOrAfter()==null) || 
             (this.notOnOrAfter!=null &&
              this.notOnOrAfter.equals(other.getNotOnOrAfter())));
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
        if (getAudienceRestrictionCondition() != null) {
            _hashCode += getAudienceRestrictionCondition().hashCode();
        }
        if (getDoNotCacheCondition() != null) {
            _hashCode += getDoNotCacheCondition().hashCode();
        }
        if (getCondition() != null) {
            _hashCode += getCondition().hashCode();
        }
        if (getNotBefore() != null) {
            _hashCode += getNotBefore().hashCode();
        }
        if (getNotOnOrAfter() != null) {
            _hashCode += getNotOnOrAfter().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ConditionsType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "ConditionsType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("notBefore");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NotBefore"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("notOnOrAfter");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NotOnOrAfter"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("audienceRestrictionCondition");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AudienceRestrictionCondition"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AudienceRestrictionConditionType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("doNotCacheCondition");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "DoNotCacheCondition"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "DoNotCacheConditionType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("condition");
        elemField.setXmlName(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "Condition"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "ConditionAbstractType"));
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
