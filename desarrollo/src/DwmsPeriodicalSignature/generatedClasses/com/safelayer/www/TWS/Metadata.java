/**
 * Metadata.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.safelayer.www.TWS;

public class Metadata  implements java.io.Serializable {
    private java.util.Calendar creationDate;

    private java.math.BigInteger contentLength;

    private java.lang.String contentLanguage;

    private java.lang.String contentType;

    private java.lang.String displayName;

    private java.util.Calendar lastModifiedDate;

    private org.apache.axis.types.URI reference;

    private java.lang.String TXVersion;

    private java.lang.String TXModule;

    private java.lang.String DSCVersion;

    private java.lang.String TXContentType;

    private java.lang.String documentTitle;

    private org.apache.axis.types.URI digitalDocumentReference;

    private java.lang.String digitalDocumentTitle;

    private java.util.Date digitalDocumentCreationDate;

    private org.apache.axis.types.Time digitalDocumentCreationTime;

    private java.lang.String archivingPolicy;

    private java.lang.String[] documentKeywords;

    private java.lang.String archiveRequestor;

    private java.lang.String signatureAlgorithm;

    private com.safelayer.www.TWS.SignatureFormType signatureForm;

    private com.safelayer.www.TWS.SignatureType signatureType;

    private java.lang.String signer;

    private java.lang.String signerCA;

    private java.lang.String signerSerialNumber;

    private java.lang.String[] signerTSAs;

    private java.lang.String[] archiveTSAs;

    private java.util.Date lastSignatureUpdate;

    private org.apache.axis.types.Time lastSignatureUpdateTime;

    private com.safelayer.www.TWS.SignatureUpdate signatureUpdate;

    private java.util.Date retentionDate;

    private org.apache.axis.types.Time retentionTime;

    private java.util.Date expirationDate;

    private org.apache.axis.types.Time expirationTime;

    private java.util.Date graceDate;

    private org.apache.axis.types.Time graceTime;

    private com.safelayer.www.TWS.MetadataRepositoryInfo repositoryInfo;

    private com.safelayer.www.TWS.MetadataCustom custom;

    public Metadata() {
    }

    public Metadata(
           java.util.Calendar creationDate,
           java.math.BigInteger contentLength,
           java.lang.String contentLanguage,
           java.lang.String contentType,
           java.lang.String displayName,
           java.util.Calendar lastModifiedDate,
           org.apache.axis.types.URI reference,
           java.lang.String TXVersion,
           java.lang.String TXModule,
           java.lang.String DSCVersion,
           java.lang.String TXContentType,
           java.lang.String documentTitle,
           org.apache.axis.types.URI digitalDocumentReference,
           java.lang.String digitalDocumentTitle,
           java.util.Date digitalDocumentCreationDate,
           org.apache.axis.types.Time digitalDocumentCreationTime,
           java.lang.String archivingPolicy,
           java.lang.String[] documentKeywords,
           java.lang.String archiveRequestor,
           java.lang.String signatureAlgorithm,
           com.safelayer.www.TWS.SignatureFormType signatureForm,
           com.safelayer.www.TWS.SignatureType signatureType,
           java.lang.String signer,
           java.lang.String signerCA,
           java.lang.String signerSerialNumber,
           java.lang.String[] signerTSAs,
           java.lang.String[] archiveTSAs,
           java.util.Date lastSignatureUpdate,
           org.apache.axis.types.Time lastSignatureUpdateTime,
           com.safelayer.www.TWS.SignatureUpdate signatureUpdate,
           java.util.Date retentionDate,
           org.apache.axis.types.Time retentionTime,
           java.util.Date expirationDate,
           org.apache.axis.types.Time expirationTime,
           java.util.Date graceDate,
           org.apache.axis.types.Time graceTime,
           com.safelayer.www.TWS.MetadataRepositoryInfo repositoryInfo,
           com.safelayer.www.TWS.MetadataCustom custom) {
           this.creationDate = creationDate;
           this.contentLength = contentLength;
           this.contentLanguage = contentLanguage;
           this.contentType = contentType;
           this.displayName = displayName;
           this.lastModifiedDate = lastModifiedDate;
           this.reference = reference;
           this.TXVersion = TXVersion;
           this.TXModule = TXModule;
           this.DSCVersion = DSCVersion;
           this.TXContentType = TXContentType;
           this.documentTitle = documentTitle;
           this.digitalDocumentReference = digitalDocumentReference;
           this.digitalDocumentTitle = digitalDocumentTitle;
           this.digitalDocumentCreationDate = digitalDocumentCreationDate;
           this.digitalDocumentCreationTime = digitalDocumentCreationTime;
           this.archivingPolicy = archivingPolicy;
           this.documentKeywords = documentKeywords;
           this.archiveRequestor = archiveRequestor;
           this.signatureAlgorithm = signatureAlgorithm;
           this.signatureForm = signatureForm;
           this.signatureType = signatureType;
           this.signer = signer;
           this.signerCA = signerCA;
           this.signerSerialNumber = signerSerialNumber;
           this.signerTSAs = signerTSAs;
           this.archiveTSAs = archiveTSAs;
           this.lastSignatureUpdate = lastSignatureUpdate;
           this.lastSignatureUpdateTime = lastSignatureUpdateTime;
           this.signatureUpdate = signatureUpdate;
           this.retentionDate = retentionDate;
           this.retentionTime = retentionTime;
           this.expirationDate = expirationDate;
           this.expirationTime = expirationTime;
           this.graceDate = graceDate;
           this.graceTime = graceTime;
           this.repositoryInfo = repositoryInfo;
           this.custom = custom;
    }


    /**
     * Gets the creationDate value for this Metadata.
     * 
     * @return creationDate
     */
    public java.util.Calendar getCreationDate() {
        return creationDate;
    }


    /**
     * Sets the creationDate value for this Metadata.
     * 
     * @param creationDate
     */
    public void setCreationDate(java.util.Calendar creationDate) {
        this.creationDate = creationDate;
    }


    /**
     * Gets the contentLength value for this Metadata.
     * 
     * @return contentLength
     */
    public java.math.BigInteger getContentLength() {
        return contentLength;
    }


    /**
     * Sets the contentLength value for this Metadata.
     * 
     * @param contentLength
     */
    public void setContentLength(java.math.BigInteger contentLength) {
        this.contentLength = contentLength;
    }


    /**
     * Gets the contentLanguage value for this Metadata.
     * 
     * @return contentLanguage
     */
    public java.lang.String getContentLanguage() {
        return contentLanguage;
    }


    /**
     * Sets the contentLanguage value for this Metadata.
     * 
     * @param contentLanguage
     */
    public void setContentLanguage(java.lang.String contentLanguage) {
        this.contentLanguage = contentLanguage;
    }


    /**
     * Gets the contentType value for this Metadata.
     * 
     * @return contentType
     */
    public java.lang.String getContentType() {
        return contentType;
    }


    /**
     * Sets the contentType value for this Metadata.
     * 
     * @param contentType
     */
    public void setContentType(java.lang.String contentType) {
        this.contentType = contentType;
    }


    /**
     * Gets the displayName value for this Metadata.
     * 
     * @return displayName
     */
    public java.lang.String getDisplayName() {
        return displayName;
    }


    /**
     * Sets the displayName value for this Metadata.
     * 
     * @param displayName
     */
    public void setDisplayName(java.lang.String displayName) {
        this.displayName = displayName;
    }


    /**
     * Gets the lastModifiedDate value for this Metadata.
     * 
     * @return lastModifiedDate
     */
    public java.util.Calendar getLastModifiedDate() {
        return lastModifiedDate;
    }


    /**
     * Sets the lastModifiedDate value for this Metadata.
     * 
     * @param lastModifiedDate
     */
    public void setLastModifiedDate(java.util.Calendar lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }


    /**
     * Gets the reference value for this Metadata.
     * 
     * @return reference
     */
    public org.apache.axis.types.URI getReference() {
        return reference;
    }


    /**
     * Sets the reference value for this Metadata.
     * 
     * @param reference
     */
    public void setReference(org.apache.axis.types.URI reference) {
        this.reference = reference;
    }


    /**
     * Gets the TXVersion value for this Metadata.
     * 
     * @return TXVersion
     */
    public java.lang.String getTXVersion() {
        return TXVersion;
    }


    /**
     * Sets the TXVersion value for this Metadata.
     * 
     * @param TXVersion
     */
    public void setTXVersion(java.lang.String TXVersion) {
        this.TXVersion = TXVersion;
    }


    /**
     * Gets the TXModule value for this Metadata.
     * 
     * @return TXModule
     */
    public java.lang.String getTXModule() {
        return TXModule;
    }


    /**
     * Sets the TXModule value for this Metadata.
     * 
     * @param TXModule
     */
    public void setTXModule(java.lang.String TXModule) {
        this.TXModule = TXModule;
    }


    /**
     * Gets the DSCVersion value for this Metadata.
     * 
     * @return DSCVersion
     */
    public java.lang.String getDSCVersion() {
        return DSCVersion;
    }


    /**
     * Sets the DSCVersion value for this Metadata.
     * 
     * @param DSCVersion
     */
    public void setDSCVersion(java.lang.String DSCVersion) {
        this.DSCVersion = DSCVersion;
    }


    /**
     * Gets the TXContentType value for this Metadata.
     * 
     * @return TXContentType
     */
    public java.lang.String getTXContentType() {
        return TXContentType;
    }


    /**
     * Sets the TXContentType value for this Metadata.
     * 
     * @param TXContentType
     */
    public void setTXContentType(java.lang.String TXContentType) {
        this.TXContentType = TXContentType;
    }


    /**
     * Gets the documentTitle value for this Metadata.
     * 
     * @return documentTitle
     */
    public java.lang.String getDocumentTitle() {
        return documentTitle;
    }


    /**
     * Sets the documentTitle value for this Metadata.
     * 
     * @param documentTitle
     */
    public void setDocumentTitle(java.lang.String documentTitle) {
        this.documentTitle = documentTitle;
    }


    /**
     * Gets the digitalDocumentReference value for this Metadata.
     * 
     * @return digitalDocumentReference
     */
    public org.apache.axis.types.URI getDigitalDocumentReference() {
        return digitalDocumentReference;
    }


    /**
     * Sets the digitalDocumentReference value for this Metadata.
     * 
     * @param digitalDocumentReference
     */
    public void setDigitalDocumentReference(org.apache.axis.types.URI digitalDocumentReference) {
        this.digitalDocumentReference = digitalDocumentReference;
    }


    /**
     * Gets the digitalDocumentTitle value for this Metadata.
     * 
     * @return digitalDocumentTitle
     */
    public java.lang.String getDigitalDocumentTitle() {
        return digitalDocumentTitle;
    }


    /**
     * Sets the digitalDocumentTitle value for this Metadata.
     * 
     * @param digitalDocumentTitle
     */
    public void setDigitalDocumentTitle(java.lang.String digitalDocumentTitle) {
        this.digitalDocumentTitle = digitalDocumentTitle;
    }


    /**
     * Gets the digitalDocumentCreationDate value for this Metadata.
     * 
     * @return digitalDocumentCreationDate
     */
    public java.util.Date getDigitalDocumentCreationDate() {
        return digitalDocumentCreationDate;
    }


    /**
     * Sets the digitalDocumentCreationDate value for this Metadata.
     * 
     * @param digitalDocumentCreationDate
     */
    public void setDigitalDocumentCreationDate(java.util.Date digitalDocumentCreationDate) {
        this.digitalDocumentCreationDate = digitalDocumentCreationDate;
    }


    /**
     * Gets the digitalDocumentCreationTime value for this Metadata.
     * 
     * @return digitalDocumentCreationTime
     */
    public org.apache.axis.types.Time getDigitalDocumentCreationTime() {
        return digitalDocumentCreationTime;
    }


    /**
     * Sets the digitalDocumentCreationTime value for this Metadata.
     * 
     * @param digitalDocumentCreationTime
     */
    public void setDigitalDocumentCreationTime(org.apache.axis.types.Time digitalDocumentCreationTime) {
        this.digitalDocumentCreationTime = digitalDocumentCreationTime;
    }


    /**
     * Gets the archivingPolicy value for this Metadata.
     * 
     * @return archivingPolicy
     */
    public java.lang.String getArchivingPolicy() {
        return archivingPolicy;
    }


    /**
     * Sets the archivingPolicy value for this Metadata.
     * 
     * @param archivingPolicy
     */
    public void setArchivingPolicy(java.lang.String archivingPolicy) {
        this.archivingPolicy = archivingPolicy;
    }


    /**
     * Gets the documentKeywords value for this Metadata.
     * 
     * @return documentKeywords
     */
    public java.lang.String[] getDocumentKeywords() {
        return documentKeywords;
    }


    /**
     * Sets the documentKeywords value for this Metadata.
     * 
     * @param documentKeywords
     */
    public void setDocumentKeywords(java.lang.String[] documentKeywords) {
        this.documentKeywords = documentKeywords;
    }


    /**
     * Gets the archiveRequestor value for this Metadata.
     * 
     * @return archiveRequestor
     */
    public java.lang.String getArchiveRequestor() {
        return archiveRequestor;
    }


    /**
     * Sets the archiveRequestor value for this Metadata.
     * 
     * @param archiveRequestor
     */
    public void setArchiveRequestor(java.lang.String archiveRequestor) {
        this.archiveRequestor = archiveRequestor;
    }


    /**
     * Gets the signatureAlgorithm value for this Metadata.
     * 
     * @return signatureAlgorithm
     */
    public java.lang.String getSignatureAlgorithm() {
        return signatureAlgorithm;
    }


    /**
     * Sets the signatureAlgorithm value for this Metadata.
     * 
     * @param signatureAlgorithm
     */
    public void setSignatureAlgorithm(java.lang.String signatureAlgorithm) {
        this.signatureAlgorithm = signatureAlgorithm;
    }


    /**
     * Gets the signatureForm value for this Metadata.
     * 
     * @return signatureForm
     */
    public com.safelayer.www.TWS.SignatureFormType getSignatureForm() {
        return signatureForm;
    }


    /**
     * Sets the signatureForm value for this Metadata.
     * 
     * @param signatureForm
     */
    public void setSignatureForm(com.safelayer.www.TWS.SignatureFormType signatureForm) {
        this.signatureForm = signatureForm;
    }


    /**
     * Gets the signatureType value for this Metadata.
     * 
     * @return signatureType
     */
    public com.safelayer.www.TWS.SignatureType getSignatureType() {
        return signatureType;
    }


    /**
     * Sets the signatureType value for this Metadata.
     * 
     * @param signatureType
     */
    public void setSignatureType(com.safelayer.www.TWS.SignatureType signatureType) {
        this.signatureType = signatureType;
    }


    /**
     * Gets the signer value for this Metadata.
     * 
     * @return signer
     */
    public java.lang.String getSigner() {
        return signer;
    }


    /**
     * Sets the signer value for this Metadata.
     * 
     * @param signer
     */
    public void setSigner(java.lang.String signer) {
        this.signer = signer;
    }


    /**
     * Gets the signerCA value for this Metadata.
     * 
     * @return signerCA
     */
    public java.lang.String getSignerCA() {
        return signerCA;
    }


    /**
     * Sets the signerCA value for this Metadata.
     * 
     * @param signerCA
     */
    public void setSignerCA(java.lang.String signerCA) {
        this.signerCA = signerCA;
    }


    /**
     * Gets the signerSerialNumber value for this Metadata.
     * 
     * @return signerSerialNumber
     */
    public java.lang.String getSignerSerialNumber() {
        return signerSerialNumber;
    }


    /**
     * Sets the signerSerialNumber value for this Metadata.
     * 
     * @param signerSerialNumber
     */
    public void setSignerSerialNumber(java.lang.String signerSerialNumber) {
        this.signerSerialNumber = signerSerialNumber;
    }


    /**
     * Gets the signerTSAs value for this Metadata.
     * 
     * @return signerTSAs
     */
    public java.lang.String[] getSignerTSAs() {
        return signerTSAs;
    }


    /**
     * Sets the signerTSAs value for this Metadata.
     * 
     * @param signerTSAs
     */
    public void setSignerTSAs(java.lang.String[] signerTSAs) {
        this.signerTSAs = signerTSAs;
    }


    /**
     * Gets the archiveTSAs value for this Metadata.
     * 
     * @return archiveTSAs
     */
    public java.lang.String[] getArchiveTSAs() {
        return archiveTSAs;
    }


    /**
     * Sets the archiveTSAs value for this Metadata.
     * 
     * @param archiveTSAs
     */
    public void setArchiveTSAs(java.lang.String[] archiveTSAs) {
        this.archiveTSAs = archiveTSAs;
    }


    /**
     * Gets the lastSignatureUpdate value for this Metadata.
     * 
     * @return lastSignatureUpdate
     */
    public java.util.Date getLastSignatureUpdate() {
        return lastSignatureUpdate;
    }


    /**
     * Sets the lastSignatureUpdate value for this Metadata.
     * 
     * @param lastSignatureUpdate
     */
    public void setLastSignatureUpdate(java.util.Date lastSignatureUpdate) {
        this.lastSignatureUpdate = lastSignatureUpdate;
    }


    /**
     * Gets the lastSignatureUpdateTime value for this Metadata.
     * 
     * @return lastSignatureUpdateTime
     */
    public org.apache.axis.types.Time getLastSignatureUpdateTime() {
        return lastSignatureUpdateTime;
    }


    /**
     * Sets the lastSignatureUpdateTime value for this Metadata.
     * 
     * @param lastSignatureUpdateTime
     */
    public void setLastSignatureUpdateTime(org.apache.axis.types.Time lastSignatureUpdateTime) {
        this.lastSignatureUpdateTime = lastSignatureUpdateTime;
    }


    /**
     * Gets the signatureUpdate value for this Metadata.
     * 
     * @return signatureUpdate
     */
    public com.safelayer.www.TWS.SignatureUpdate getSignatureUpdate() {
        return signatureUpdate;
    }


    /**
     * Sets the signatureUpdate value for this Metadata.
     * 
     * @param signatureUpdate
     */
    public void setSignatureUpdate(com.safelayer.www.TWS.SignatureUpdate signatureUpdate) {
        this.signatureUpdate = signatureUpdate;
    }


    /**
     * Gets the retentionDate value for this Metadata.
     * 
     * @return retentionDate
     */
    public java.util.Date getRetentionDate() {
        return retentionDate;
    }


    /**
     * Sets the retentionDate value for this Metadata.
     * 
     * @param retentionDate
     */
    public void setRetentionDate(java.util.Date retentionDate) {
        this.retentionDate = retentionDate;
    }


    /**
     * Gets the retentionTime value for this Metadata.
     * 
     * @return retentionTime
     */
    public org.apache.axis.types.Time getRetentionTime() {
        return retentionTime;
    }


    /**
     * Sets the retentionTime value for this Metadata.
     * 
     * @param retentionTime
     */
    public void setRetentionTime(org.apache.axis.types.Time retentionTime) {
        this.retentionTime = retentionTime;
    }


    /**
     * Gets the expirationDate value for this Metadata.
     * 
     * @return expirationDate
     */
    public java.util.Date getExpirationDate() {
        return expirationDate;
    }


    /**
     * Sets the expirationDate value for this Metadata.
     * 
     * @param expirationDate
     */
    public void setExpirationDate(java.util.Date expirationDate) {
        this.expirationDate = expirationDate;
    }


    /**
     * Gets the expirationTime value for this Metadata.
     * 
     * @return expirationTime
     */
    public org.apache.axis.types.Time getExpirationTime() {
        return expirationTime;
    }


    /**
     * Sets the expirationTime value for this Metadata.
     * 
     * @param expirationTime
     */
    public void setExpirationTime(org.apache.axis.types.Time expirationTime) {
        this.expirationTime = expirationTime;
    }


    /**
     * Gets the graceDate value for this Metadata.
     * 
     * @return graceDate
     */
    public java.util.Date getGraceDate() {
        return graceDate;
    }


    /**
     * Sets the graceDate value for this Metadata.
     * 
     * @param graceDate
     */
    public void setGraceDate(java.util.Date graceDate) {
        this.graceDate = graceDate;
    }


    /**
     * Gets the graceTime value for this Metadata.
     * 
     * @return graceTime
     */
    public org.apache.axis.types.Time getGraceTime() {
        return graceTime;
    }


    /**
     * Sets the graceTime value for this Metadata.
     * 
     * @param graceTime
     */
    public void setGraceTime(org.apache.axis.types.Time graceTime) {
        this.graceTime = graceTime;
    }


    /**
     * Gets the repositoryInfo value for this Metadata.
     * 
     * @return repositoryInfo
     */
    public com.safelayer.www.TWS.MetadataRepositoryInfo getRepositoryInfo() {
        return repositoryInfo;
    }


    /**
     * Sets the repositoryInfo value for this Metadata.
     * 
     * @param repositoryInfo
     */
    public void setRepositoryInfo(com.safelayer.www.TWS.MetadataRepositoryInfo repositoryInfo) {
        this.repositoryInfo = repositoryInfo;
    }


    /**
     * Gets the custom value for this Metadata.
     * 
     * @return custom
     */
    public com.safelayer.www.TWS.MetadataCustom getCustom() {
        return custom;
    }


    /**
     * Sets the custom value for this Metadata.
     * 
     * @param custom
     */
    public void setCustom(com.safelayer.www.TWS.MetadataCustom custom) {
        this.custom = custom;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Metadata)) return false;
        Metadata other = (Metadata) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.creationDate==null && other.getCreationDate()==null) || 
             (this.creationDate!=null &&
              this.creationDate.equals(other.getCreationDate()))) &&
            ((this.contentLength==null && other.getContentLength()==null) || 
             (this.contentLength!=null &&
              this.contentLength.equals(other.getContentLength()))) &&
            ((this.contentLanguage==null && other.getContentLanguage()==null) || 
             (this.contentLanguage!=null &&
              this.contentLanguage.equals(other.getContentLanguage()))) &&
            ((this.contentType==null && other.getContentType()==null) || 
             (this.contentType!=null &&
              this.contentType.equals(other.getContentType()))) &&
            ((this.displayName==null && other.getDisplayName()==null) || 
             (this.displayName!=null &&
              this.displayName.equals(other.getDisplayName()))) &&
            ((this.lastModifiedDate==null && other.getLastModifiedDate()==null) || 
             (this.lastModifiedDate!=null &&
              this.lastModifiedDate.equals(other.getLastModifiedDate()))) &&
            ((this.reference==null && other.getReference()==null) || 
             (this.reference!=null &&
              this.reference.equals(other.getReference()))) &&
            ((this.TXVersion==null && other.getTXVersion()==null) || 
             (this.TXVersion!=null &&
              this.TXVersion.equals(other.getTXVersion()))) &&
            ((this.TXModule==null && other.getTXModule()==null) || 
             (this.TXModule!=null &&
              this.TXModule.equals(other.getTXModule()))) &&
            ((this.DSCVersion==null && other.getDSCVersion()==null) || 
             (this.DSCVersion!=null &&
              this.DSCVersion.equals(other.getDSCVersion()))) &&
            ((this.TXContentType==null && other.getTXContentType()==null) || 
             (this.TXContentType!=null &&
              this.TXContentType.equals(other.getTXContentType()))) &&
            ((this.documentTitle==null && other.getDocumentTitle()==null) || 
             (this.documentTitle!=null &&
              this.documentTitle.equals(other.getDocumentTitle()))) &&
            ((this.digitalDocumentReference==null && other.getDigitalDocumentReference()==null) || 
             (this.digitalDocumentReference!=null &&
              this.digitalDocumentReference.equals(other.getDigitalDocumentReference()))) &&
            ((this.digitalDocumentTitle==null && other.getDigitalDocumentTitle()==null) || 
             (this.digitalDocumentTitle!=null &&
              this.digitalDocumentTitle.equals(other.getDigitalDocumentTitle()))) &&
            ((this.digitalDocumentCreationDate==null && other.getDigitalDocumentCreationDate()==null) || 
             (this.digitalDocumentCreationDate!=null &&
              this.digitalDocumentCreationDate.equals(other.getDigitalDocumentCreationDate()))) &&
            ((this.digitalDocumentCreationTime==null && other.getDigitalDocumentCreationTime()==null) || 
             (this.digitalDocumentCreationTime!=null &&
              this.digitalDocumentCreationTime.equals(other.getDigitalDocumentCreationTime()))) &&
            ((this.archivingPolicy==null && other.getArchivingPolicy()==null) || 
             (this.archivingPolicy!=null &&
              this.archivingPolicy.equals(other.getArchivingPolicy()))) &&
            ((this.documentKeywords==null && other.getDocumentKeywords()==null) || 
             (this.documentKeywords!=null &&
              java.util.Arrays.equals(this.documentKeywords, other.getDocumentKeywords()))) &&
            ((this.archiveRequestor==null && other.getArchiveRequestor()==null) || 
             (this.archiveRequestor!=null &&
              this.archiveRequestor.equals(other.getArchiveRequestor()))) &&
            ((this.signatureAlgorithm==null && other.getSignatureAlgorithm()==null) || 
             (this.signatureAlgorithm!=null &&
              this.signatureAlgorithm.equals(other.getSignatureAlgorithm()))) &&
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
            ((this.signerTSAs==null && other.getSignerTSAs()==null) || 
             (this.signerTSAs!=null &&
              java.util.Arrays.equals(this.signerTSAs, other.getSignerTSAs()))) &&
            ((this.archiveTSAs==null && other.getArchiveTSAs()==null) || 
             (this.archiveTSAs!=null &&
              java.util.Arrays.equals(this.archiveTSAs, other.getArchiveTSAs()))) &&
            ((this.lastSignatureUpdate==null && other.getLastSignatureUpdate()==null) || 
             (this.lastSignatureUpdate!=null &&
              this.lastSignatureUpdate.equals(other.getLastSignatureUpdate()))) &&
            ((this.lastSignatureUpdateTime==null && other.getLastSignatureUpdateTime()==null) || 
             (this.lastSignatureUpdateTime!=null &&
              this.lastSignatureUpdateTime.equals(other.getLastSignatureUpdateTime()))) &&
            ((this.signatureUpdate==null && other.getSignatureUpdate()==null) || 
             (this.signatureUpdate!=null &&
              this.signatureUpdate.equals(other.getSignatureUpdate()))) &&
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
            ((this.graceDate==null && other.getGraceDate()==null) || 
             (this.graceDate!=null &&
              this.graceDate.equals(other.getGraceDate()))) &&
            ((this.graceTime==null && other.getGraceTime()==null) || 
             (this.graceTime!=null &&
              this.graceTime.equals(other.getGraceTime()))) &&
            ((this.repositoryInfo==null && other.getRepositoryInfo()==null) || 
             (this.repositoryInfo!=null &&
              this.repositoryInfo.equals(other.getRepositoryInfo()))) &&
            ((this.custom==null && other.getCustom()==null) || 
             (this.custom!=null &&
              this.custom.equals(other.getCustom())));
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
        if (getCreationDate() != null) {
            _hashCode += getCreationDate().hashCode();
        }
        if (getContentLength() != null) {
            _hashCode += getContentLength().hashCode();
        }
        if (getContentLanguage() != null) {
            _hashCode += getContentLanguage().hashCode();
        }
        if (getContentType() != null) {
            _hashCode += getContentType().hashCode();
        }
        if (getDisplayName() != null) {
            _hashCode += getDisplayName().hashCode();
        }
        if (getLastModifiedDate() != null) {
            _hashCode += getLastModifiedDate().hashCode();
        }
        if (getReference() != null) {
            _hashCode += getReference().hashCode();
        }
        if (getTXVersion() != null) {
            _hashCode += getTXVersion().hashCode();
        }
        if (getTXModule() != null) {
            _hashCode += getTXModule().hashCode();
        }
        if (getDSCVersion() != null) {
            _hashCode += getDSCVersion().hashCode();
        }
        if (getTXContentType() != null) {
            _hashCode += getTXContentType().hashCode();
        }
        if (getDocumentTitle() != null) {
            _hashCode += getDocumentTitle().hashCode();
        }
        if (getDigitalDocumentReference() != null) {
            _hashCode += getDigitalDocumentReference().hashCode();
        }
        if (getDigitalDocumentTitle() != null) {
            _hashCode += getDigitalDocumentTitle().hashCode();
        }
        if (getDigitalDocumentCreationDate() != null) {
            _hashCode += getDigitalDocumentCreationDate().hashCode();
        }
        if (getDigitalDocumentCreationTime() != null) {
            _hashCode += getDigitalDocumentCreationTime().hashCode();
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
        if (getArchiveRequestor() != null) {
            _hashCode += getArchiveRequestor().hashCode();
        }
        if (getSignatureAlgorithm() != null) {
            _hashCode += getSignatureAlgorithm().hashCode();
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
        if (getSignerTSAs() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSignerTSAs());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSignerTSAs(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getArchiveTSAs() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getArchiveTSAs());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getArchiveTSAs(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getLastSignatureUpdate() != null) {
            _hashCode += getLastSignatureUpdate().hashCode();
        }
        if (getLastSignatureUpdateTime() != null) {
            _hashCode += getLastSignatureUpdateTime().hashCode();
        }
        if (getSignatureUpdate() != null) {
            _hashCode += getSignatureUpdate().hashCode();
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
        if (getGraceDate() != null) {
            _hashCode += getGraceDate().hashCode();
        }
        if (getGraceTime() != null) {
            _hashCode += getGraceTime().hashCode();
        }
        if (getRepositoryInfo() != null) {
            _hashCode += getRepositoryInfo().hashCode();
        }
        if (getCustom() != null) {
            _hashCode += getCustom().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Metadata.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Metadata"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("creationDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CreationDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contentLength");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ContentLength"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contentLanguage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ContentLanguage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contentType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ContentType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("displayName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DisplayName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lastModifiedDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "LastModifiedDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Reference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TXVersion");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TXVersion"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("TXModule");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TXModule"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("DSCVersion");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DSCVersion"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentTitle");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DocumentTitle"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digitalDocumentReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DigitalDocumentReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReferenceType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digitalDocumentTitle");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DigitalDocumentTitle"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digitalDocumentCreationDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DigitalDocumentCreationDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digitalDocumentCreationTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DigitalDocumentCreationTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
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
        elemField.setFieldName("archiveRequestor");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchiveRequestor"));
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
        elemField.setFieldName("signerTSAs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignerTSAs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignerTSA"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("archiveTSAs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchiveTSAs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchiveTSA"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lastSignatureUpdate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "LastSignatureUpdate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("lastSignatureUpdateTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "LastSignatureUpdateTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureUpdate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureUpdate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureUpdate"));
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
        elemField.setFieldName("graceDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "GraceDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("graceTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "GraceTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("repositoryInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RepositoryInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>Metadata>RepositoryInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("custom");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Custom"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>Metadata>Custom"));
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
