/**
 * AgentAuthNData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class AgentAuthNData  implements java.io.Serializable {
    private java.lang.String agentId;

    private byte[] rand;

    private java.lang.String created;

    private java.lang.String ipAddr;

    private byte[] auth;

    private org.apache.axis.types.URI authMethod;

    private org.apache.axis.types.URI authPolicy;

    private java.lang.Boolean authoritative;

    private com.safelayer.www.TWS.Credentials credentials;

    private javax.xml.namespace.QName respondWith;

    public AgentAuthNData() {
    }

    public AgentAuthNData(
           java.lang.String agentId,
           byte[] rand,
           java.lang.String created,
           java.lang.String ipAddr,
           byte[] auth,
           org.apache.axis.types.URI authMethod,
           org.apache.axis.types.URI authPolicy,
           java.lang.Boolean authoritative,
           com.safelayer.www.TWS.Credentials credentials,
           javax.xml.namespace.QName respondWith) {
           this.agentId = agentId;
           this.rand = rand;
           this.created = created;
           this.ipAddr = ipAddr;
           this.auth = auth;
           this.authMethod = authMethod;
           this.authPolicy = authPolicy;
           this.authoritative = authoritative;
           this.credentials = credentials;
           this.respondWith = respondWith;
    }


    /**
     * Gets the agentId value for this AgentAuthNData.
     * 
     * @return agentId
     */
    public java.lang.String getAgentId() {
        return agentId;
    }


    /**
     * Sets the agentId value for this AgentAuthNData.
     * 
     * @param agentId
     */
    public void setAgentId(java.lang.String agentId) {
        this.agentId = agentId;
    }


    /**
     * Gets the rand value for this AgentAuthNData.
     * 
     * @return rand
     */
    public byte[] getRand() {
        return rand;
    }


    /**
     * Sets the rand value for this AgentAuthNData.
     * 
     * @param rand
     */
    public void setRand(byte[] rand) {
        this.rand = rand;
    }


    /**
     * Gets the created value for this AgentAuthNData.
     * 
     * @return created
     */
    public java.lang.String getCreated() {
        return created;
    }


    /**
     * Sets the created value for this AgentAuthNData.
     * 
     * @param created
     */
    public void setCreated(java.lang.String created) {
        this.created = created;
    }


    /**
     * Gets the ipAddr value for this AgentAuthNData.
     * 
     * @return ipAddr
     */
    public java.lang.String getIpAddr() {
        return ipAddr;
    }


    /**
     * Sets the ipAddr value for this AgentAuthNData.
     * 
     * @param ipAddr
     */
    public void setIpAddr(java.lang.String ipAddr) {
        this.ipAddr = ipAddr;
    }


    /**
     * Gets the auth value for this AgentAuthNData.
     * 
     * @return auth
     */
    public byte[] getAuth() {
        return auth;
    }


    /**
     * Sets the auth value for this AgentAuthNData.
     * 
     * @param auth
     */
    public void setAuth(byte[] auth) {
        this.auth = auth;
    }


    /**
     * Gets the authMethod value for this AgentAuthNData.
     * 
     * @return authMethod
     */
    public org.apache.axis.types.URI getAuthMethod() {
        return authMethod;
    }


    /**
     * Sets the authMethod value for this AgentAuthNData.
     * 
     * @param authMethod
     */
    public void setAuthMethod(org.apache.axis.types.URI authMethod) {
        this.authMethod = authMethod;
    }


    /**
     * Gets the authPolicy value for this AgentAuthNData.
     * 
     * @return authPolicy
     */
    public org.apache.axis.types.URI getAuthPolicy() {
        return authPolicy;
    }


    /**
     * Sets the authPolicy value for this AgentAuthNData.
     * 
     * @param authPolicy
     */
    public void setAuthPolicy(org.apache.axis.types.URI authPolicy) {
        this.authPolicy = authPolicy;
    }


    /**
     * Gets the authoritative value for this AgentAuthNData.
     * 
     * @return authoritative
     */
    public java.lang.Boolean getAuthoritative() {
        return authoritative;
    }


    /**
     * Sets the authoritative value for this AgentAuthNData.
     * 
     * @param authoritative
     */
    public void setAuthoritative(java.lang.Boolean authoritative) {
        this.authoritative = authoritative;
    }


    /**
     * Gets the credentials value for this AgentAuthNData.
     * 
     * @return credentials
     */
    public com.safelayer.www.TWS.Credentials getCredentials() {
        return credentials;
    }


    /**
     * Sets the credentials value for this AgentAuthNData.
     * 
     * @param credentials
     */
    public void setCredentials(com.safelayer.www.TWS.Credentials credentials) {
        this.credentials = credentials;
    }


    /**
     * Gets the respondWith value for this AgentAuthNData.
     * 
     * @return respondWith
     */
    public javax.xml.namespace.QName getRespondWith() {
        return respondWith;
    }


    /**
     * Sets the respondWith value for this AgentAuthNData.
     * 
     * @param respondWith
     */
    public void setRespondWith(javax.xml.namespace.QName respondWith) {
        this.respondWith = respondWith;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AgentAuthNData)) return false;
        AgentAuthNData other = (AgentAuthNData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.agentId==null && other.getAgentId()==null) || 
             (this.agentId!=null &&
              this.agentId.equals(other.getAgentId()))) &&
            ((this.rand==null && other.getRand()==null) || 
             (this.rand!=null &&
              java.util.Arrays.equals(this.rand, other.getRand()))) &&
            ((this.created==null && other.getCreated()==null) || 
             (this.created!=null &&
              this.created.equals(other.getCreated()))) &&
            ((this.ipAddr==null && other.getIpAddr()==null) || 
             (this.ipAddr!=null &&
              this.ipAddr.equals(other.getIpAddr()))) &&
            ((this.auth==null && other.getAuth()==null) || 
             (this.auth!=null &&
              java.util.Arrays.equals(this.auth, other.getAuth()))) &&
            ((this.authMethod==null && other.getAuthMethod()==null) || 
             (this.authMethod!=null &&
              this.authMethod.equals(other.getAuthMethod()))) &&
            ((this.authPolicy==null && other.getAuthPolicy()==null) || 
             (this.authPolicy!=null &&
              this.authPolicy.equals(other.getAuthPolicy()))) &&
            ((this.authoritative==null && other.getAuthoritative()==null) || 
             (this.authoritative!=null &&
              this.authoritative.equals(other.getAuthoritative()))) &&
            ((this.credentials==null && other.getCredentials()==null) || 
             (this.credentials!=null &&
              this.credentials.equals(other.getCredentials()))) &&
            ((this.respondWith==null && other.getRespondWith()==null) || 
             (this.respondWith!=null &&
              this.respondWith.equals(other.getRespondWith())));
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
        if (getAgentId() != null) {
            _hashCode += getAgentId().hashCode();
        }
        if (getRand() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRand());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRand(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCreated() != null) {
            _hashCode += getCreated().hashCode();
        }
        if (getIpAddr() != null) {
            _hashCode += getIpAddr().hashCode();
        }
        if (getAuth() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAuth());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAuth(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAuthMethod() != null) {
            _hashCode += getAuthMethod().hashCode();
        }
        if (getAuthPolicy() != null) {
            _hashCode += getAuthPolicy().hashCode();
        }
        if (getAuthoritative() != null) {
            _hashCode += getAuthoritative().hashCode();
        }
        if (getCredentials() != null) {
            _hashCode += getCredentials().hashCode();
        }
        if (getRespondWith() != null) {
            _hashCode += getRespondWith().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AgentAuthNData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AgentAuthNData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agentId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "agentId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rand");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "rand"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("created");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "created"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ipAddr");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ipAddr"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("auth");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "auth"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authMethod");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "authMethod"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "authPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("authoritative");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "authoritative"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("credentials");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "credentials"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Credentials"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("respondWith");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "respondWith"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "QName"));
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
