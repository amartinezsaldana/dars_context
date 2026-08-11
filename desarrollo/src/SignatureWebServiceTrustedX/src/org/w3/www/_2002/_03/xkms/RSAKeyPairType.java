/**
 * RSAKeyPairType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class RSAKeyPairType  implements java.io.Serializable {
    private byte[] modulus;

    private byte[] exponent;

    private byte[] p;

    private byte[] q;

    private byte[] DP;

    private byte[] DQ;

    private byte[] inverseQ;

    private byte[] d;

    public RSAKeyPairType() {
    }

    public RSAKeyPairType(
           byte[] modulus,
           byte[] exponent,
           byte[] p,
           byte[] q,
           byte[] DP,
           byte[] DQ,
           byte[] inverseQ,
           byte[] d) {
           this.modulus = modulus;
           this.exponent = exponent;
           this.p = p;
           this.q = q;
           this.DP = DP;
           this.DQ = DQ;
           this.inverseQ = inverseQ;
           this.d = d;
    }


    /**
     * Gets the modulus value for this RSAKeyPairType.
     * 
     * @return modulus
     */
    public byte[] getModulus() {
        return modulus;
    }


    /**
     * Sets the modulus value for this RSAKeyPairType.
     * 
     * @param modulus
     */
    public void setModulus(byte[] modulus) {
        this.modulus = modulus;
    }


    /**
     * Gets the exponent value for this RSAKeyPairType.
     * 
     * @return exponent
     */
    public byte[] getExponent() {
        return exponent;
    }


    /**
     * Sets the exponent value for this RSAKeyPairType.
     * 
     * @param exponent
     */
    public void setExponent(byte[] exponent) {
        this.exponent = exponent;
    }


    /**
     * Gets the p value for this RSAKeyPairType.
     * 
     * @return p
     */
    public byte[] getP() {
        return p;
    }


    /**
     * Sets the p value for this RSAKeyPairType.
     * 
     * @param p
     */
    public void setP(byte[] p) {
        this.p = p;
    }


    /**
     * Gets the q value for this RSAKeyPairType.
     * 
     * @return q
     */
    public byte[] getQ() {
        return q;
    }


    /**
     * Sets the q value for this RSAKeyPairType.
     * 
     * @param q
     */
    public void setQ(byte[] q) {
        this.q = q;
    }


    /**
     * Gets the DP value for this RSAKeyPairType.
     * 
     * @return DP
     */
    public byte[] getDP() {
        return DP;
    }


    /**
     * Sets the DP value for this RSAKeyPairType.
     * 
     * @param DP
     */
    public void setDP(byte[] DP) {
        this.DP = DP;
    }


    /**
     * Gets the DQ value for this RSAKeyPairType.
     * 
     * @return DQ
     */
    public byte[] getDQ() {
        return DQ;
    }


    /**
     * Sets the DQ value for this RSAKeyPairType.
     * 
     * @param DQ
     */
    public void setDQ(byte[] DQ) {
        this.DQ = DQ;
    }


    /**
     * Gets the inverseQ value for this RSAKeyPairType.
     * 
     * @return inverseQ
     */
    public byte[] getInverseQ() {
        return inverseQ;
    }


    /**
     * Sets the inverseQ value for this RSAKeyPairType.
     * 
     * @param inverseQ
     */
    public void setInverseQ(byte[] inverseQ) {
        this.inverseQ = inverseQ;
    }


    /**
     * Gets the d value for this RSAKeyPairType.
     * 
     * @return d
     */
    public byte[] getD() {
        return d;
    }


    /**
     * Sets the d value for this RSAKeyPairType.
     * 
     * @param d
     */
    public void setD(byte[] d) {
        this.d = d;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RSAKeyPairType)) return false;
        RSAKeyPairType other = (RSAKeyPairType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.modulus==null && other.getModulus()==null) || 
             (this.modulus!=null &&
              java.util.Arrays.equals(this.modulus, other.getModulus()))) &&
            ((this.exponent==null && other.getExponent()==null) || 
             (this.exponent!=null &&
              java.util.Arrays.equals(this.exponent, other.getExponent()))) &&
            ((this.p==null && other.getP()==null) || 
             (this.p!=null &&
              java.util.Arrays.equals(this.p, other.getP()))) &&
            ((this.q==null && other.getQ()==null) || 
             (this.q!=null &&
              java.util.Arrays.equals(this.q, other.getQ()))) &&
            ((this.DP==null && other.getDP()==null) || 
             (this.DP!=null &&
              java.util.Arrays.equals(this.DP, other.getDP()))) &&
            ((this.DQ==null && other.getDQ()==null) || 
             (this.DQ!=null &&
              java.util.Arrays.equals(this.DQ, other.getDQ()))) &&
            ((this.inverseQ==null && other.getInverseQ()==null) || 
             (this.inverseQ!=null &&
              java.util.Arrays.equals(this.inverseQ, other.getInverseQ()))) &&
            ((this.d==null && other.getD()==null) || 
             (this.d!=null &&
              java.util.Arrays.equals(this.d, other.getD())));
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
        if (getModulus() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getModulus());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getModulus(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getExponent() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getExponent());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getExponent(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getP() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getP());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getP(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getQ() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getQ());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getQ(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDP() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDP());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDP(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDQ() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDQ());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDQ(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInverseQ() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInverseQ());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInverseQ(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getD() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getD());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getD(), i);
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
        new org.apache.axis.description.TypeDesc(RSAKeyPairType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RSAKeyPairType"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("modulus");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "Modulus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CryptoBinary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("exponent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "Exponent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CryptoBinary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("p");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "P"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CryptoBinary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("q");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "Q"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CryptoBinary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("DP");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "DP"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CryptoBinary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("DQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "DQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CryptoBinary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("inverseQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "InverseQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CryptoBinary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("d");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "D"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CryptoBinary"));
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
