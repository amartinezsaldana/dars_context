/**
 * AdditionalAttachmentBean.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.datacontract.schemas._2004._07.Isolda_Contracts_DataContracts;

public class AdditionalAttachmentBean  implements java.io.Serializable {
    private byte[] attachedFile;

    private java.lang.String attachedFileName;

    private java.lang.String comments;

    private java.lang.String extension;

    public AdditionalAttachmentBean() {
    }

    public AdditionalAttachmentBean(
           byte[] attachedFile,
           java.lang.String attachedFileName,
           java.lang.String comments,
           java.lang.String extension) {
           this.attachedFile = attachedFile;
           this.attachedFileName = attachedFileName;
           this.comments = comments;
           this.extension = extension;
    }


    /**
     * Gets the attachedFile value for this AdditionalAttachmentBean.
     * 
     * @return attachedFile
     */
    public byte[] getAttachedFile() {
        return attachedFile;
    }


    /**
     * Sets the attachedFile value for this AdditionalAttachmentBean.
     * 
     * @param attachedFile
     */
    public void setAttachedFile(byte[] attachedFile) {
        this.attachedFile = attachedFile;
    }


    /**
     * Gets the attachedFileName value for this AdditionalAttachmentBean.
     * 
     * @return attachedFileName
     */
    public java.lang.String getAttachedFileName() {
        return attachedFileName;
    }


    /**
     * Sets the attachedFileName value for this AdditionalAttachmentBean.
     * 
     * @param attachedFileName
     */
    public void setAttachedFileName(java.lang.String attachedFileName) {
        this.attachedFileName = attachedFileName;
    }


    /**
     * Gets the comments value for this AdditionalAttachmentBean.
     * 
     * @return comments
     */
    public java.lang.String getComments() {
        return comments;
    }


    /**
     * Sets the comments value for this AdditionalAttachmentBean.
     * 
     * @param comments
     */
    public void setComments(java.lang.String comments) {
        this.comments = comments;
    }


    /**
     * Gets the extension value for this AdditionalAttachmentBean.
     * 
     * @return extension
     */
    public java.lang.String getExtension() {
        return extension;
    }


    /**
     * Sets the extension value for this AdditionalAttachmentBean.
     * 
     * @param extension
     */
    public void setExtension(java.lang.String extension) {
        this.extension = extension;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AdditionalAttachmentBean)) return false;
        AdditionalAttachmentBean other = (AdditionalAttachmentBean) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.attachedFile==null && other.getAttachedFile()==null) || 
             (this.attachedFile!=null &&
              java.util.Arrays.equals(this.attachedFile, other.getAttachedFile()))) &&
            ((this.attachedFileName==null && other.getAttachedFileName()==null) || 
             (this.attachedFileName!=null &&
              this.attachedFileName.equals(other.getAttachedFileName()))) &&
            ((this.comments==null && other.getComments()==null) || 
             (this.comments!=null &&
              this.comments.equals(other.getComments()))) &&
            ((this.extension==null && other.getExtension()==null) || 
             (this.extension!=null &&
              this.extension.equals(other.getExtension())));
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
        if (getAttachedFile() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAttachedFile());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAttachedFile(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAttachedFileName() != null) {
            _hashCode += getAttachedFileName().hashCode();
        }
        if (getComments() != null) {
            _hashCode += getComments().hashCode();
        }
        if (getExtension() != null) {
            _hashCode += getExtension().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AdditionalAttachmentBean.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "AdditionalAttachmentBean"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("attachedFile");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "attachedFile"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("attachedFileName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "attachedFileName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("comments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "comments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extension");
        elemField.setXmlName(new javax.xml.namespace.QName("http://schemas.datacontract.org/2004/07/Isolda.Contracts.DataContracts", "extension"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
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
