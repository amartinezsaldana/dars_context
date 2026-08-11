/**
 * SearchConditions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class SearchConditions  implements java.io.Serializable {
    private org.apache.axis.types.URI digitalDocumentReference;

    private java.lang.String documentTitle;

    private java.lang.String archivingPolicy;

    private java.lang.String[] documentKeywords;

    private com.safelayer.www.TWS.SignatureFormType signatureForm;

    private com.safelayer.www.TWS.SignatureType signatureType;

    private java.lang.String signer;

    private java.lang.String signerCA;

    private java.lang.String signerSerialNumber;

    private java.lang.String signerTSA;

    private java.lang.String signatureAlgorithm;

    private java.util.Date retentionDate;

    private org.apache.axis.types.Time retentionTime;

    private java.util.Date expirationDate;

    private org.apache.axis.types.Time expirationTime;

    private com.safelayer.www.TWS.CustomMetadata[] additionalMetadata;

    private java.lang.String TXContentType;

    private java.math.BigInteger startAt;  // attribute

    private java.math.BigInteger nextElements;  // attribute

    public SearchConditions() {
    }

    public SearchConditions(
           org.apache.axis.types.URI digitalDocumentReference,
           java.lang.String documentTitle,
           java.lang.String archivingPolicy,
           java.lang.String[] documentKeywords,
           com.safelayer.www.TWS.SignatureFormType signatureForm,
           com.safelayer.www.TWS.SignatureType signatureType,
           java.lang.String signer,
           java.lang.String signerCA,
           java.lang.String signerSerialNumber,
           java.lang.String signerTSA,
           java.lang.String signatureAlgorithm,
           java.util.Date retentionDate,
           org.apache.axis.types.Time retentionTime,
           java.util.Date expirationDate,
           org.apache.axis.types.Time expirationTime,
           com.safelayer.www.TWS.CustomMetadata[] additionalMetadata,
           java.lang.String TXContentType,
           java.math.BigInteger startAt,
           java.math.BigInteger nextElements) {
           this.digitalDocumentReference = digitalDocumentReference;
           this.documentTitle = documentTitle;
           this.archivingPolicy = archivingPolicy;
           this.documentKeywords = documentKeywords;
           this.signatureForm = signatureForm;
           this.signatureType = signatureType;
           this.signer = signer;
           this.signerCA = signerCA;
           this.signerSerialNumber = signerSerialNumber;
           this.signerTSA = signerTSA;
           this.signatureAlgorithm = signatureAlgorithm;
           this.retentionDate = retentionDate;
           this.retentionTime = retentionTime;
           this.expirationDate = expirationDate;
           this.expirationTime = expirationTime;
           this.additionalMetadata = additionalMetadata;
           this.TXContentType = TXContentType;
           this.startAt = startAt;
           this.nextElements = nextElements;
    }


    /**
     * Gets the digitalDocumentReference value for this SearchConditions.
     * 
     * @return digitalDocumentReference
     */
    public org.apache.axis.types.URI getDigitalDocumentReference() {
        return digitalDocumentReference;
    }


    /**
     * Sets the digitalDocumentReference value for this SearchConditions.
     * 
     * @param digitalDocumentReference
     */
    public void setDigitalDocumentReference(org.apache.axis.types.URI digitalDocumentReference) {
        this.digitalDocumentReference = digitalDocumentReference;
    }


    /**
     * Gets the documentTitle value for this SearchConditions.
     * 
     * @return documentTitle
     */
    public java.lang.String getDocumentTitle() {
        return documentTitle;
    }


    /**
     * Sets the documentTitle value for this SearchConditions.
     * 
     * @param documentTitle
     */
    public void setDocumentTitle(java.lang.String documentTitle) {
        this.documentTitle = documentTitle;
    }


    /**
     * Gets the archivingPolicy value for this SearchConditions.
     * 
     * @return archivingPolicy
     */
    public java.lang.String getArchivingPolicy() {
        return archivingPolicy;
    }


    /**
     * Sets the archivingPolicy value for this SearchConditions.
     * 
     * @param archivingPolicy
     */
    public void setArchivingPolicy(java.lang.String archivingPolicy) {
        this.archivingPolicy = archivingPolicy;
    }


    /**
     * Gets the documentKeywords value for this SearchConditions.
     * 
     * @return documentKeywords
     */
    public java.lang.String[] getDocumentKeywords() {
        return documentKeywords;
    }


    /**
     * Sets the documentKeywords value for this SearchConditions.
     * 
     * @param documentKeywords
     */
    public void setDocumentKeywords(java.lang.String[] documentKeywords) {
        this.documentKeywords = documentKeywords;
    }


    /**
     * Gets the signatureForm value for this SearchConditions.
     * 
     * @return signatureForm
     */
    public com.safelayer.www.TWS.SignatureFormType getSignatureForm() {
        return signatureForm;
    }


    /**
     * Sets the signatureForm value for this SearchConditions.
     * 
     * @param signatureForm
     */
    public void setSignatureForm(com.safelayer.www.TWS.SignatureFormType signatureForm) {
        this.signatureForm = signatureForm;
    }


    /**
     * Gets the signatureType value for this SearchConditions.
     * 
     * @return signatureType
     */
    public com.safelayer.www.TWS.SignatureType getSignatureType() {
        return signatureType;
    }


    /**
     * Sets the signatureType value for this SearchConditions.
     * 
     * @param signatureType
     */
    public void setSignatureType(com.safelayer.www.TWS.SignatureType signatureType) {
        this.signatureType = signatureType;
    }


    /**
     * Gets the signer value for this SearchConditions.
     * 
     * @return signer
     */
    public java.lang.String getSigner() {
        return signer;
    }


    /**
     * Sets the signer value for this SearchConditions.
     * 
     * @param signer
     */
    public void setSigner(java.lang.String signer) {
        this.signer = signer;
    }


    /**
     * Gets the signerCA value for this SearchConditions.
     * 
     * @return signerCA
     */
    public java.lang.String getSignerCA() {
        return signerCA;
    }


    /**
     * Sets the signerCA value for this SearchConditions.
     * 
     * @param signerCA
     */
    public void setSignerCA(java.lang.String signerCA) {
        this.signerCA = signerCA;
    }


    /**
     * Gets the signerSerialNumber value for this SearchConditions.
     * 
     * @return signerSerialNumber
     */
    public java.lang.String getSignerSerialNumber() {
        return signerSerialNumber;
    }


    /**
     * Sets the signerSerialNumber value for this SearchConditions.
     * 
     * @param signerSerialNumber
     */
    public void setSignerSerialNumber(java.lang.String signerSerialNumber) {
        this.signerSerialNumber = signerSerialNumber;
    }


    /**
     * Gets the signerTSA value for this SearchConditions.
     * 
     * @return signerTSA
     */
    public java.lang.String getSignerTSA() {
        return signerTSA;
    }


    /**
     * Sets the signerTSA value for this SearchConditions.
     * 
     * @param signerTSA
     */
    public void setSignerTSA(java.lang.String signerTSA) {
        this.signerTSA = signerTSA;
    }


    /**
     * Gets the signatureAlgorithm value for this SearchConditions.
     * 
     * @return signatureAlgorithm
     */
    public java.lang.String getSignatureAlgorithm() {
        return signatureAlgorithm;
    }


    /**
     * Sets the signatureAlgorithm value for this SearchConditions.
     * 
     * @param signatureAlgorithm
     */
    public void setSignatureAlgorithm(java.lang.String signatureAlgorithm) {
        this.signatureAlgorithm = signatureAlgorithm;
    }


    /**
     * Gets the retentionDate value for this SearchConditions.
     * 
     * @return retentionDate
     */
    public java.util.Date getRetentionDate() {
        return retentionDate;
    }


    /**
     * Sets the retentionDate value for this SearchConditions.
     * 
     * @param retentionDate
     */
    public void setRetentionDate(java.util.Date retentionDate) {
        this.retentionDate = retentionDate;
    }


    /**
     * Gets the retentionTime value for this SearchConditions.
     * 
     * @return retentionTime
     */
    public org.apache.axis.types.Time getRetentionTime() {
        return retentionTime;
    }


    /**
     * Sets the retentionTime value for this SearchConditions.
     * 
     * @param retentionTime
     */
    public void setRetentionTime(org.apache.axis.types.Time retentionTime) {
        this.retentionTime = retentionTime;
    }


    /**
     * Gets the expirationDate value for this SearchConditions.
     * 
     * @return expirationDate
     */
    public java.util.Date getExpirationDate() {
        return expirationDate;
    }


    /**
     * Sets the expirationDate value for this SearchConditions.
     * 
     * @param expirationDate
     */
    public void setExpirationDate(java.util.Date expirationDate) {
        this.expirationDate = expirationDate;
    }


    /**
     * Gets the expirationTime value for this SearchConditions.
     * 
     * @return expirationTime
     */
    public org.apache.axis.types.Time getExpirationTime() {
        return expirationTime;
    }


    /**
     * Sets the expirationTime value for this SearchConditions.
     * 
     * @param expirationTime
     */
    public void setExpirationTime(org.apache.axis.types.Time expirationTime) {
        this.expirationTime = expirationTime;
    }


    /**
     * Gets the additionalMetadata value for this SearchConditions.
     * 
     * @return additionalMetadata
     */
    public com.safelayer.www.TWS.CustomMetadata[] getAdditionalMetadata() {
        return additionalMetadata;
    }


    /**
     * Sets the additionalMetadata value for this SearchConditions.
     * 
     * @param additionalMetadata
     */
    public void setAdditionalMetadata(com.safelayer.www.TWS.CustomMetadata[] additionalMetadata) {
        this.additionalMetadata = additionalMetadata;
    }


    /**
     * Gets the TXContentType value for this SearchConditions.
     * 
     * @return TXContentType
     */
    public java.lang.String getTXContentType() {
        return TXContentType;
    }


    /**
     * Sets the TXContentType value for this SearchConditions.
     * 
     * @param TXContentType
     */
    public void setTXContentType(java.lang.String TXContentType) {
        this.TXContentType = TXContentType;
    }


    /**
     * Gets the startAt value for this SearchConditions.
     * 
     * @return startAt
     */
    public java.math.BigInteger getStartAt() {
        return startAt;
    }


    /**
     * Sets the startAt value for this SearchConditions.
     * 
     * @param startAt
     */
    public void setStartAt(java.math.BigInteger startAt) {
        this.startAt = startAt;
    }


    /**
     * Gets the nextElements value for this SearchConditions.
     * 
     * @return nextElements
     */
    public java.math.BigInteger getNextElements() {
        return nextElements;
    }


    /**
     * Sets the nextElements value for this SearchConditions.
     * 
     * @param nextElements
     */
    public void setNextElements(java.math.BigInteger nextElements) {
        this.nextElements = nextElements;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SearchConditions)) return false;
        SearchConditions other = (SearchConditions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.digitalDocumentReference==null && other.getDigitalDocumentReference()==null) || 
             (this.digitalDocumentReference!=null &&
              this.digitalDocumentReference.equals(other.getDigitalDocumentReference()))) &&
            ((this.documentTitle==null && other.getDocumentTitle()==null) || 
             (this.documentTitle!=null &&
              this.documentTitle.equals(other.getDocumentTitle()))) &&
            ((this.archivingPolicy==null && other.getArchivingPolicy()==null) || 
             (this.archivingPolicy!=null &&
              this.archivingPolicy.equals(other.getArchivingPolicy()))) &&
            ((this.documentKeywords==null && other.getDocumentKeywords()==null) || 
             (this.documentKeywords!=null &&
              java.util.Arrays.equals(this.documentKeywords, other.getDocumentKeywords()))) &&
            ((this.signatureForm==null && other.getSignatureForm()==null) || 
             (this.signatureForm!=null &&
              this.signatureForm.equals(other.getSignatureForm()))) &&
            ((this.signatureType==null && other.getSignatureType()==null) || 
             (this.signatureType!=null &&
              this.signatureType.equals(other.getSignatureType()))) &&
            ((this.signer==null && other.getSigner()==null) || 
             (this.signer!=null &&
              this.signer.equals(other.getSigner()))) &&
            ((this.signerCA==null && other.getSignerCA()==null) || 
             (this.signerCA!=null &&
              this.signerCA.equals(other.getSignerCA()))) &&
            ((this.signerSerialNumber==null && other.getSignerSerialNumber()==null) || 
             (this.signerSerialNumber!=null &&
              this.signerSerialNumber.equals(other.getSignerSerialNumber()))) &&
            ((this.signerTSA==null && other.getSignerTSA()==null) || 
             (this.signerTSA!=null &&
              this.signerTSA.equals(other.getSignerTSA()))) &&
            ((this.signatureAlgorithm==null && other.getSignatureAlgorithm()==null) || 
             (this.signatureAlgorithm!=null &&
              this.signatureAlgorithm.equals(other.getSignatureAlgorithm()))) &&
            ((this.retentionDate==null && other.getRetentionDate()==null) || 
             (this.retentionDate!=null &&
              this.retentionDate.equals(other.getRetentionDate()))) &&
            ((this.retentionTime==null && other.getRetentionTime()==null) || 
             (this.retentionTime!=null &&
              this.retentionTime.equals(other.getRetentionTime()))) &&
            ((this.expirationDate==null && other.getExpirationDate()==null) || 
             (this.expirationDate!=null &&
              this.expirationDate.equals(other.getExpirationDate()))) &&
            ((this.expirationTime==null && other.getExpirationTime()==null) || 
             (this.expirationTime!=null &&
              this.expirationTime.equals(other.getExpirationTime()))) &&
            ((this.additionalMetadata==null && other.getAdditionalMetadata()==null) || 
             (this.additionalMetadata!=null &&
              java.util.Arrays.equals(this.additionalMetadata, other.getAdditionalMetadata()))) &&
            ((this.TXContentType==null && other.getTXContentType()==null) || 
             (this.TXContentType!=null &&
              this.TXContentType.equals(other.getTXContentType()))) &&
            ((this.startAt==null && other.getStartAt()==null) || 
             (this.startAt!=null &&
              this.startAt.equals(other.getStartAt()))) &&
            ((this.nextElements==null && other.getNextElements()==null) || 
             (this.nextElements!=null &&
              this.nextElements.equals(other.getNextElements())));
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
        if (getDigitalDocumentReference() != null) {
            _hashCode += getDigitalDocumentReference().hashCode();
        }
        if (getDocumentTitle() != null) {
            _hashCode += getDocumentTitle().hashCode();
        }
        if (getArchivingPolicy() != null) {
            _hashCode += getArchivingPolicy().hashCode();
        }
        if (getDocumentKeywords() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDocumentKeywords());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDocumentKeywords(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSignatureForm() != null) {
            _hashCode += getSignatureForm().hashCode();
        }
        if (getSignatureType() != null) {
            _hashCode += getSignatureType().hashCode();
        }
        if (getSigner() != null) {
            _hashCode += getSigner().hashCode();
        }
        if (getSignerCA() != null) {
            _hashCode += getSignerCA().hashCode();
        }
        if (getSignerSerialNumber() != null) {
            _hashCode += getSignerSerialNumber().hashCode();
        }
        if (getSignerTSA() != null) {
            _hashCode += getSignerTSA().hashCode();
        }
        if (getSignatureAlgorithm() != null) {
            _hashCode += getSignatureAlgorithm().hashCode();
        }
        if (getRetentionDate() != null) {
            _hashCode += getRetentionDate().hashCode();
        }
        if (getRetentionTime() != null) {
            _hashCode += getRetentionTime().hashCode();
        }
        if (getExpirationDate() != null) {
            _hashCode += getExpirationDate().hashCode();
        }
        if (getExpirationTime() != null) {
            _hashCode += getExpirationTime().hashCode();
        }
        if (getAdditionalMetadata() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdditionalMetadata());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdditionalMetadata(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTXContentType() != null) {
            _hashCode += getTXContentType().hashCode();
        }
        if (getStartAt() != null) {
            _hashCode += getStartAt().hashCode();
        }
        if (getNextElements() != null) {
            _hashCode += getNextElements().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SearchConditions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SearchConditions"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("startAt");
        attrField.setXmlName(new javax.xml.namespace.QName("", "startAt"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nextElements");
        attrField.setXmlName(new javax.xml.namespace.QName("", "nextElements"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digitalDocumentReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DigitalDocumentReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReferenceType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentTitle");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DocumentTitle"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("archivingPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchivingPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentKeywords");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DocumentKeywords"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DocumentKeywords"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureForm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureForm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureFormType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signer");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Signer"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signerCA");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignerCA"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signerSerialNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignerSerialNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signerTSA");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignerTSA"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("retentionDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RetentionDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("retentionTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RetentionTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("expirationDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExpirationDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("expirationTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExpirationTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalMetadata");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AdditionalMetadata"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AdditionalMetadata"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TXContentType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TXContentType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
