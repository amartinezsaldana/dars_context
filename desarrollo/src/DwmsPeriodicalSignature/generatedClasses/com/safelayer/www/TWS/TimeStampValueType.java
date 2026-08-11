/**
 * TimeStampValueType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class TimeStampValueType  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result;

    private com.safelayer.www.TWS.Base64Binary RFC3161TimeStampToken;

    private com.safelayer.www.TWS.TrustInfo trustInfo;

    private com.safelayer.www.TWS.TimeStampValueTypeTSACert TSACert;

    private com.safelayer.www.TWS.TimeStampValueTypeTSACertChain TSACertChain;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.TstInfo tstInfo;

    private org.apache.axis.message.MessageElement [] _any;

    private org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues;

    private org.etsi.uri._01903.v1_2_2.RevocationValuesType archivedRevocationValues;

    public TimeStampValueType() {
    }

    public TimeStampValueType(
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result,
           com.safelayer.www.TWS.Base64Binary RFC3161TimeStampToken,
           com.safelayer.www.TWS.TrustInfo trustInfo,
           com.safelayer.www.TWS.TimeStampValueTypeTSACert TSACert,
           com.safelayer.www.TWS.TimeStampValueTypeTSACertChain TSACertChain,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.TstInfo tstInfo,
           org.apache.axis.message.MessageElement [] _any,
           org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues,
           org.etsi.uri._01903.v1_2_2.RevocationValuesType archivedRevocationValues) {
           this.result = result;
           this.RFC3161TimeStampToken = RFC3161TimeStampToken;
           this.trustInfo = trustInfo;
           this.TSACert = TSACert;
           this.TSACertChain = TSACertChain;
           this.tstInfo = tstInfo;
           this._any = _any;
           this.revocationValues = revocationValues;
           this.archivedRevocationValues = archivedRevocationValues;
    }


    /**
     * Gets the result value for this TimeStampValueType.
     * 
     * @return result
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result getResult() {
        return result;
    }


    /**
     * Sets the result value for this TimeStampValueType.
     * 
     * @param result
     */
    public void setResult(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result result) {
        this.result = result;
    }


    /**
     * Gets the RFC3161TimeStampToken value for this TimeStampValueType.
     * 
     * @return RFC3161TimeStampToken
     */
    public com.safelayer.www.TWS.Base64Binary getRFC3161TimeStampToken() {
        return RFC3161TimeStampToken;
    }


    /**
     * Sets the RFC3161TimeStampToken value for this TimeStampValueType.
     * 
     * @param RFC3161TimeStampToken
     */
    public void setRFC3161TimeStampToken(com.safelayer.www.TWS.Base64Binary RFC3161TimeStampToken) {
        this.RFC3161TimeStampToken = RFC3161TimeStampToken;
    }


    /**
     * Gets the trustInfo value for this TimeStampValueType.
     * 
     * @return trustInfo
     */
    public com.safelayer.www.TWS.TrustInfo getTrustInfo() {
        return trustInfo;
    }


    /**
     * Sets the trustInfo value for this TimeStampValueType.
     * 
     * @param trustInfo
     */
    public void setTrustInfo(com.safelayer.www.TWS.TrustInfo trustInfo) {
        this.trustInfo = trustInfo;
    }


    /**
     * Gets the TSACert value for this TimeStampValueType.
     * 
     * @return TSACert
     */
    public com.safelayer.www.TWS.TimeStampValueTypeTSACert getTSACert() {
        return TSACert;
    }


    /**
     * Sets the TSACert value for this TimeStampValueType.
     * 
     * @param TSACert
     */
    public void setTSACert(com.safelayer.www.TWS.TimeStampValueTypeTSACert TSACert) {
        this.TSACert = TSACert;
    }


    /**
     * Gets the TSACertChain value for this TimeStampValueType.
     * 
     * @return TSACertChain
     */
    public com.safelayer.www.TWS.TimeStampValueTypeTSACertChain getTSACertChain() {
        return TSACertChain;
    }


    /**
     * Sets the TSACertChain value for this TimeStampValueType.
     * 
     * @param TSACertChain
     */
    public void setTSACertChain(com.safelayer.www.TWS.TimeStampValueTypeTSACertChain TSACertChain) {
        this.TSACertChain = TSACertChain;
    }


    /**
     * Gets the tstInfo value for this TimeStampValueType.
     * 
     * @return tstInfo
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.TstInfo getTstInfo() {
        return tstInfo;
    }


    /**
     * Sets the tstInfo value for this TimeStampValueType.
     * 
     * @param tstInfo
     */
    public void setTstInfo(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.TstInfo tstInfo) {
        this.tstInfo = tstInfo;
    }


    /**
     * Gets the _any value for this TimeStampValueType.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this TimeStampValueType.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }


    /**
     * Gets the revocationValues value for this TimeStampValueType.
     * 
     * @return revocationValues
     */
    public org.etsi.uri._01903.v1_2_2.RevocationValuesType getRevocationValues() {
        return revocationValues;
    }


    /**
     * Sets the revocationValues value for this TimeStampValueType.
     * 
     * @param revocationValues
     */
    public void setRevocationValues(org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues) {
        this.revocationValues = revocationValues;
    }


    /**
     * Gets the archivedRevocationValues value for this TimeStampValueType.
     * 
     * @return archivedRevocationValues
     */
    public org.etsi.uri._01903.v1_2_2.RevocationValuesType getArchivedRevocationValues() {
        return archivedRevocationValues;
    }


    /**
     * Sets the archivedRevocationValues value for this TimeStampValueType.
     * 
     * @param archivedRevocationValues
     */
    public void setArchivedRevocationValues(org.etsi.uri._01903.v1_2_2.RevocationValuesType archivedRevocationValues) {
        this.archivedRevocationValues = archivedRevocationValues;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TimeStampValueType)) return false;
        TimeStampValueType other = (TimeStampValueType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.result==null && other.getResult()==null) || 
             (this.result!=null &&
              this.result.equals(other.getResult()))) &&
            ((this.RFC3161TimeStampToken==null && other.getRFC3161TimeStampToken()==null) || 
             (this.RFC3161TimeStampToken!=null &&
              this.RFC3161TimeStampToken.equals(other.getRFC3161TimeStampToken()))) &&
            ((this.trustInfo==null && other.getTrustInfo()==null) || 
             (this.trustInfo!=null &&
              this.trustInfo.equals(other.getTrustInfo()))) &&
            ((this.TSACert==null && other.getTSACert()==null) || 
             (this.TSACert!=null &&
              this.TSACert.equals(other.getTSACert()))) &&
            ((this.TSACertChain==null && other.getTSACertChain()==null) || 
             (this.TSACertChain!=null &&
              this.TSACertChain.equals(other.getTSACertChain()))) &&
            ((this.tstInfo==null && other.getTstInfo()==null) || 
             (this.tstInfo!=null &&
              this.tstInfo.equals(other.getTstInfo()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any()))) &&
            ((this.revocationValues==null && other.getRevocationValues()==null) || 
             (this.revocationValues!=null &&
              this.revocationValues.equals(other.getRevocationValues()))) &&
            ((this.archivedRevocationValues==null && other.getArchivedRevocationValues()==null) || 
             (this.archivedRevocationValues!=null &&
              this.archivedRevocationValues.equals(other.getArchivedRevocationValues())));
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
        if (getResult() != null) {
            _hashCode += getResult().hashCode();
        }
        if (getRFC3161TimeStampToken() != null) {
            _hashCode += getRFC3161TimeStampToken().hashCode();
        }
        if (getTrustInfo() != null) {
            _hashCode += getTrustInfo().hashCode();
        }
        if (getTSACert() != null) {
            _hashCode += getTSACert().hashCode();
        }
        if (getTSACertChain() != null) {
            _hashCode += getTSACertChain().hashCode();
        }
        if (getTstInfo() != null) {
            _hashCode += getTstInfo().hashCode();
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
        if (getRevocationValues() != null) {
            _hashCode += getRevocationValues().hashCode();
        }
        if (getArchivedRevocationValues() != null) {
            _hashCode += getArchivedRevocationValues().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TimeStampValueType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TimeStampValueType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("result");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Result"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Result"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("RFC3161TimeStampToken");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RFC3161TimeStampToken"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("trustInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TrustInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TrustInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TSACert");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TSACert"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampValueType>TSACert"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TSACertChain");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TSACertChain"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampValueType>TSACertChain"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tstInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "TstInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">TstInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("revocationValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RevocationValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RevocationValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("archivedRevocationValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchivedRevocationValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RevocationValuesType"));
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
