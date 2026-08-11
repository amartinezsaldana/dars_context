/**
 * OptionalOutputs.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class OptionalOutputs  implements java.io.Serializable {
    private com.safelayer.www.TWS.SignatureResultType[] multiSignatureResult;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.UpdatedSignature updatedSignature;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SigningTime signingTime;

    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType signerIdentity;

    private com.safelayer.www.TWS.TrustInfo trustInfo;

    private com.safelayer.www.TWS.CertificateValuesType certificateValues;

    private com.safelayer.www.TWS.TimeStampValues timeStampValues;

    private com.safelayer.www.TWS.XType1TimeStampValues XType1TimeStampValues;

    private com.safelayer.www.TWS.ArchiveTimeStampValues archiveTimeStampValues;

    private com.safelayer.www.TWS.TimeStampValueType[] newTimeStampValues;

    private com.safelayer.www.TWS.TimeStampValueType[] newXType1TimeStampValues;

    private com.safelayer.www.TWS.TimeStampValueType[] newArchiveTimeStampValues;

    private org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues;

    private com.safelayer.www.TWS.TrustInfoSummary trustInfoSummary;

    private com.safelayer.www.TWS.RulePolicyId verifyingPolicy;

    private com.safelayer.www.TWS.RulePolicyId verifyingRule;

    private com.safelayer.www.TWS.RulePolicyId validationPolicy;

    private com.safelayer.www.TWS.RulePolicyId validationRule;

    private com.safelayer.www.TWS.SignerRole signerRole;

    private com.safelayer.www.TWS.SigningCommitments signingCommitments;

    private com.safelayer.www.TWS.SignatureProductionPlace signatureProductionPlace;

    private com.safelayer.www.TWS.SignaturePolicyIdentifier signaturePolicyIdentifier;

    private com.safelayer.www.TWS.SingleCertInfo[] chainInformationValues;

    private java.lang.String pdfFieldLabel;

    private com.safelayer.www.TWS.PdfSignatureInfoType pdfSignatureInfo;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document document;

    private com.safelayer.www.TWS.Base64Binary mime;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentWithSignature documentWithSignature;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document[] signedDocuments;

    private com.safelayer.www.TWS.SignatureAttributesType signedAttributes;

    private com.safelayer.www.TWS.SignatureAttributesType unsignedAttributes;

    private com.safelayer.www.TWS.SignatureInfo signatureInfo;

    private org.w3.www._2000._09.xmldsig.ReferenceType[][] includedManifests;

    private org.w3.www._2000._09.xmldsig.ReferenceType[] notVerifiedReferences;

    private org.w3.www._2000._09.xmldsig.ReferenceType[] notVerifiedManifestReferences;

    private com.safelayer.www.TWS.SigningAdditionalInfo signingAdditionalInfo;

    private com.safelayer.www.TWS.Metadata[] additionalInfo;

    private com.safelayer.www.TWS.SignatureFormType signatureForm;

    private org.apache.axis.types.URI signatureType;

    private com.safelayer.www.TWS.SignatureFormType newSignatureForm;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse[] otherVerifyResponses;

    private java.math.BigInteger numberPdfSignatures;

    private com.safelayer.www.TWS.RecipientType[] successRecipientInfo;

    private com.safelayer.www.TWS.RecipientType[] failedRecipientInfo;

    private com.safelayer.www.TWS.RecipientInfoType[] thisRecipientInfo;

    private com.safelayer.www.TWS.RecipientInfoType[] otherRecipientInfo;

    private com.safelayer.www.TWS.SymmetricAlgorithmType[] contentEncryptionAlgorithms;

    private com.safelayer.www.TWS.PDFFieldValueType[] signatureFieldsInfo;

    private com.safelayer.www.TWS.DscDigitalObject digitalDocument;

    private com.safelayer.www.TWS.DscDigitalObject[] digitalSignatures;

    private org.etsi.uri._01903.v1_2_2.RevocationValuesType archivedRevocationValues;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash;

    private org.w3.www._2000._09.xmldsig.KeyInfoType[] signersCertificates;

    private com.safelayer.www.TWS.SearchResults searchResults;

    public OptionalOutputs() {
    }

    public OptionalOutputs(
           com.safelayer.www.TWS.SignatureResultType[] multiSignatureResult,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.UpdatedSignature updatedSignature,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SigningTime signingTime,
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType signerIdentity,
           com.safelayer.www.TWS.TrustInfo trustInfo,
           com.safelayer.www.TWS.CertificateValuesType certificateValues,
           com.safelayer.www.TWS.TimeStampValues timeStampValues,
           com.safelayer.www.TWS.XType1TimeStampValues XType1TimeStampValues,
           com.safelayer.www.TWS.ArchiveTimeStampValues archiveTimeStampValues,
           com.safelayer.www.TWS.TimeStampValueType[] newTimeStampValues,
           com.safelayer.www.TWS.TimeStampValueType[] newXType1TimeStampValues,
           com.safelayer.www.TWS.TimeStampValueType[] newArchiveTimeStampValues,
           org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues,
           com.safelayer.www.TWS.TrustInfoSummary trustInfoSummary,
           com.safelayer.www.TWS.RulePolicyId verifyingPolicy,
           com.safelayer.www.TWS.RulePolicyId verifyingRule,
           com.safelayer.www.TWS.RulePolicyId validationPolicy,
           com.safelayer.www.TWS.RulePolicyId validationRule,
           com.safelayer.www.TWS.SignerRole signerRole,
           com.safelayer.www.TWS.SigningCommitments signingCommitments,
           com.safelayer.www.TWS.SignatureProductionPlace signatureProductionPlace,
           com.safelayer.www.TWS.SignaturePolicyIdentifier signaturePolicyIdentifier,
           com.safelayer.www.TWS.SingleCertInfo[] chainInformationValues,
           java.lang.String pdfFieldLabel,
           com.safelayer.www.TWS.PdfSignatureInfoType pdfSignatureInfo,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document document,
           com.safelayer.www.TWS.Base64Binary mime,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentWithSignature documentWithSignature,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document[] signedDocuments,
           com.safelayer.www.TWS.SignatureAttributesType signedAttributes,
           com.safelayer.www.TWS.SignatureAttributesType unsignedAttributes,
           com.safelayer.www.TWS.SignatureInfo signatureInfo,
           org.w3.www._2000._09.xmldsig.ReferenceType[][] includedManifests,
           org.w3.www._2000._09.xmldsig.ReferenceType[] notVerifiedReferences,
           org.w3.www._2000._09.xmldsig.ReferenceType[] notVerifiedManifestReferences,
           com.safelayer.www.TWS.SigningAdditionalInfo signingAdditionalInfo,
           com.safelayer.www.TWS.Metadata[] additionalInfo,
           com.safelayer.www.TWS.SignatureFormType signatureForm,
           org.apache.axis.types.URI signatureType,
           com.safelayer.www.TWS.SignatureFormType newSignatureForm,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse[] otherVerifyResponses,
           java.math.BigInteger numberPdfSignatures,
           com.safelayer.www.TWS.RecipientType[] successRecipientInfo,
           com.safelayer.www.TWS.RecipientType[] failedRecipientInfo,
           com.safelayer.www.TWS.RecipientInfoType[] thisRecipientInfo,
           com.safelayer.www.TWS.RecipientInfoType[] otherRecipientInfo,
           com.safelayer.www.TWS.SymmetricAlgorithmType[] contentEncryptionAlgorithms,
           com.safelayer.www.TWS.PDFFieldValueType[] signatureFieldsInfo,
           com.safelayer.www.TWS.DscDigitalObject digitalDocument,
           com.safelayer.www.TWS.DscDigitalObject[] digitalSignatures,
           org.etsi.uri._01903.v1_2_2.RevocationValuesType archivedRevocationValues,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash,
           org.w3.www._2000._09.xmldsig.KeyInfoType[] signersCertificates,
           com.safelayer.www.TWS.SearchResults searchResults) {
           this.multiSignatureResult = multiSignatureResult;
           this.updatedSignature = updatedSignature;
           this.signingTime = signingTime;
           this.signerIdentity = signerIdentity;
           this.trustInfo = trustInfo;
           this.certificateValues = certificateValues;
           this.timeStampValues = timeStampValues;
           this.XType1TimeStampValues = XType1TimeStampValues;
           this.archiveTimeStampValues = archiveTimeStampValues;
           this.newTimeStampValues = newTimeStampValues;
           this.newXType1TimeStampValues = newXType1TimeStampValues;
           this.newArchiveTimeStampValues = newArchiveTimeStampValues;
           this.revocationValues = revocationValues;
           this.trustInfoSummary = trustInfoSummary;
           this.verifyingPolicy = verifyingPolicy;
           this.verifyingRule = verifyingRule;
           this.validationPolicy = validationPolicy;
           this.validationRule = validationRule;
           this.signerRole = signerRole;
           this.signingCommitments = signingCommitments;
           this.signatureProductionPlace = signatureProductionPlace;
           this.signaturePolicyIdentifier = signaturePolicyIdentifier;
           this.chainInformationValues = chainInformationValues;
           this.pdfFieldLabel = pdfFieldLabel;
           this.pdfSignatureInfo = pdfSignatureInfo;
           this.document = document;
           this.mime = mime;
           this.documentWithSignature = documentWithSignature;
           this.signedDocuments = signedDocuments;
           this.signedAttributes = signedAttributes;
           this.unsignedAttributes = unsignedAttributes;
           this.signatureInfo = signatureInfo;
           this.includedManifests = includedManifests;
           this.notVerifiedReferences = notVerifiedReferences;
           this.notVerifiedManifestReferences = notVerifiedManifestReferences;
           this.signingAdditionalInfo = signingAdditionalInfo;
           this.additionalInfo = additionalInfo;
           this.signatureForm = signatureForm;
           this.signatureType = signatureType;
           this.newSignatureForm = newSignatureForm;
           this.otherVerifyResponses = otherVerifyResponses;
           this.numberPdfSignatures = numberPdfSignatures;
           this.successRecipientInfo = successRecipientInfo;
           this.failedRecipientInfo = failedRecipientInfo;
           this.thisRecipientInfo = thisRecipientInfo;
           this.otherRecipientInfo = otherRecipientInfo;
           this.contentEncryptionAlgorithms = contentEncryptionAlgorithms;
           this.signatureFieldsInfo = signatureFieldsInfo;
           this.digitalDocument = digitalDocument;
           this.digitalSignatures = digitalSignatures;
           this.archivedRevocationValues = archivedRevocationValues;
           this.documentHash = documentHash;
           this.signersCertificates = signersCertificates;
           this.searchResults = searchResults;
    }


    /**
     * Gets the multiSignatureResult value for this OptionalOutputs.
     * 
     * @return multiSignatureResult
     */
    public com.safelayer.www.TWS.SignatureResultType[] getMultiSignatureResult() {
        return multiSignatureResult;
    }


    /**
     * Sets the multiSignatureResult value for this OptionalOutputs.
     * 
     * @param multiSignatureResult
     */
    public void setMultiSignatureResult(com.safelayer.www.TWS.SignatureResultType[] multiSignatureResult) {
        this.multiSignatureResult = multiSignatureResult;
    }


    /**
     * Gets the updatedSignature value for this OptionalOutputs.
     * 
     * @return updatedSignature
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.UpdatedSignature getUpdatedSignature() {
        return updatedSignature;
    }


    /**
     * Sets the updatedSignature value for this OptionalOutputs.
     * 
     * @param updatedSignature
     */
    public void setUpdatedSignature(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.UpdatedSignature updatedSignature) {
        this.updatedSignature = updatedSignature;
    }


    /**
     * Gets the signingTime value for this OptionalOutputs.
     * 
     * @return signingTime
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SigningTime getSigningTime() {
        return signingTime;
    }


    /**
     * Sets the signingTime value for this OptionalOutputs.
     * 
     * @param signingTime
     */
    public void setSigningTime(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SigningTime signingTime) {
        this.signingTime = signingTime;
    }


    /**
     * Gets the signerIdentity value for this OptionalOutputs.
     * 
     * @return signerIdentity
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType getSignerIdentity() {
        return signerIdentity;
    }


    /**
     * Sets the signerIdentity value for this OptionalOutputs.
     * 
     * @param signerIdentity
     */
    public void setSignerIdentity(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType signerIdentity) {
        this.signerIdentity = signerIdentity;
    }


    /**
     * Gets the trustInfo value for this OptionalOutputs.
     * 
     * @return trustInfo
     */
    public com.safelayer.www.TWS.TrustInfo getTrustInfo() {
        return trustInfo;
    }


    /**
     * Sets the trustInfo value for this OptionalOutputs.
     * 
     * @param trustInfo
     */
    public void setTrustInfo(com.safelayer.www.TWS.TrustInfo trustInfo) {
        this.trustInfo = trustInfo;
    }


    /**
     * Gets the certificateValues value for this OptionalOutputs.
     * 
     * @return certificateValues
     */
    public com.safelayer.www.TWS.CertificateValuesType getCertificateValues() {
        return certificateValues;
    }


    /**
     * Sets the certificateValues value for this OptionalOutputs.
     * 
     * @param certificateValues
     */
    public void setCertificateValues(com.safelayer.www.TWS.CertificateValuesType certificateValues) {
        this.certificateValues = certificateValues;
    }


    /**
     * Gets the timeStampValues value for this OptionalOutputs.
     * 
     * @return timeStampValues
     */
    public com.safelayer.www.TWS.TimeStampValues getTimeStampValues() {
        return timeStampValues;
    }


    /**
     * Sets the timeStampValues value for this OptionalOutputs.
     * 
     * @param timeStampValues
     */
    public void setTimeStampValues(com.safelayer.www.TWS.TimeStampValues timeStampValues) {
        this.timeStampValues = timeStampValues;
    }


    /**
     * Gets the XType1TimeStampValues value for this OptionalOutputs.
     * 
     * @return XType1TimeStampValues
     */
    public com.safelayer.www.TWS.XType1TimeStampValues getXType1TimeStampValues() {
        return XType1TimeStampValues;
    }


    /**
     * Sets the XType1TimeStampValues value for this OptionalOutputs.
     * 
     * @param XType1TimeStampValues
     */
    public void setXType1TimeStampValues(com.safelayer.www.TWS.XType1TimeStampValues XType1TimeStampValues) {
        this.XType1TimeStampValues = XType1TimeStampValues;
    }


    /**
     * Gets the archiveTimeStampValues value for this OptionalOutputs.
     * 
     * @return archiveTimeStampValues
     */
    public com.safelayer.www.TWS.ArchiveTimeStampValues getArchiveTimeStampValues() {
        return archiveTimeStampValues;
    }


    /**
     * Sets the archiveTimeStampValues value for this OptionalOutputs.
     * 
     * @param archiveTimeStampValues
     */
    public void setArchiveTimeStampValues(com.safelayer.www.TWS.ArchiveTimeStampValues archiveTimeStampValues) {
        this.archiveTimeStampValues = archiveTimeStampValues;
    }


    /**
     * Gets the newTimeStampValues value for this OptionalOutputs.
     * 
     * @return newTimeStampValues
     */
    public com.safelayer.www.TWS.TimeStampValueType[] getNewTimeStampValues() {
        return newTimeStampValues;
    }


    /**
     * Sets the newTimeStampValues value for this OptionalOutputs.
     * 
     * @param newTimeStampValues
     */
    public void setNewTimeStampValues(com.safelayer.www.TWS.TimeStampValueType[] newTimeStampValues) {
        this.newTimeStampValues = newTimeStampValues;
    }


    /**
     * Gets the newXType1TimeStampValues value for this OptionalOutputs.
     * 
     * @return newXType1TimeStampValues
     */
    public com.safelayer.www.TWS.TimeStampValueType[] getNewXType1TimeStampValues() {
        return newXType1TimeStampValues;
    }


    /**
     * Sets the newXType1TimeStampValues value for this OptionalOutputs.
     * 
     * @param newXType1TimeStampValues
     */
    public void setNewXType1TimeStampValues(com.safelayer.www.TWS.TimeStampValueType[] newXType1TimeStampValues) {
        this.newXType1TimeStampValues = newXType1TimeStampValues;
    }


    /**
     * Gets the newArchiveTimeStampValues value for this OptionalOutputs.
     * 
     * @return newArchiveTimeStampValues
     */
    public com.safelayer.www.TWS.TimeStampValueType[] getNewArchiveTimeStampValues() {
        return newArchiveTimeStampValues;
    }


    /**
     * Sets the newArchiveTimeStampValues value for this OptionalOutputs.
     * 
     * @param newArchiveTimeStampValues
     */
    public void setNewArchiveTimeStampValues(com.safelayer.www.TWS.TimeStampValueType[] newArchiveTimeStampValues) {
        this.newArchiveTimeStampValues = newArchiveTimeStampValues;
    }


    /**
     * Gets the revocationValues value for this OptionalOutputs.
     * 
     * @return revocationValues
     */
    public org.etsi.uri._01903.v1_2_2.RevocationValuesType getRevocationValues() {
        return revocationValues;
    }


    /**
     * Sets the revocationValues value for this OptionalOutputs.
     * 
     * @param revocationValues
     */
    public void setRevocationValues(org.etsi.uri._01903.v1_2_2.RevocationValuesType revocationValues) {
        this.revocationValues = revocationValues;
    }


    /**
     * Gets the trustInfoSummary value for this OptionalOutputs.
     * 
     * @return trustInfoSummary
     */
    public com.safelayer.www.TWS.TrustInfoSummary getTrustInfoSummary() {
        return trustInfoSummary;
    }


    /**
     * Sets the trustInfoSummary value for this OptionalOutputs.
     * 
     * @param trustInfoSummary
     */
    public void setTrustInfoSummary(com.safelayer.www.TWS.TrustInfoSummary trustInfoSummary) {
        this.trustInfoSummary = trustInfoSummary;
    }


    /**
     * Gets the verifyingPolicy value for this OptionalOutputs.
     * 
     * @return verifyingPolicy
     */
    public com.safelayer.www.TWS.RulePolicyId getVerifyingPolicy() {
        return verifyingPolicy;
    }


    /**
     * Sets the verifyingPolicy value for this OptionalOutputs.
     * 
     * @param verifyingPolicy
     */
    public void setVerifyingPolicy(com.safelayer.www.TWS.RulePolicyId verifyingPolicy) {
        this.verifyingPolicy = verifyingPolicy;
    }


    /**
     * Gets the verifyingRule value for this OptionalOutputs.
     * 
     * @return verifyingRule
     */
    public com.safelayer.www.TWS.RulePolicyId getVerifyingRule() {
        return verifyingRule;
    }


    /**
     * Sets the verifyingRule value for this OptionalOutputs.
     * 
     * @param verifyingRule
     */
    public void setVerifyingRule(com.safelayer.www.TWS.RulePolicyId verifyingRule) {
        this.verifyingRule = verifyingRule;
    }


    /**
     * Gets the validationPolicy value for this OptionalOutputs.
     * 
     * @return validationPolicy
     */
    public com.safelayer.www.TWS.RulePolicyId getValidationPolicy() {
        return validationPolicy;
    }


    /**
     * Sets the validationPolicy value for this OptionalOutputs.
     * 
     * @param validationPolicy
     */
    public void setValidationPolicy(com.safelayer.www.TWS.RulePolicyId validationPolicy) {
        this.validationPolicy = validationPolicy;
    }


    /**
     * Gets the validationRule value for this OptionalOutputs.
     * 
     * @return validationRule
     */
    public com.safelayer.www.TWS.RulePolicyId getValidationRule() {
        return validationRule;
    }


    /**
     * Sets the validationRule value for this OptionalOutputs.
     * 
     * @param validationRule
     */
    public void setValidationRule(com.safelayer.www.TWS.RulePolicyId validationRule) {
        this.validationRule = validationRule;
    }


    /**
     * Gets the signerRole value for this OptionalOutputs.
     * 
     * @return signerRole
     */
    public com.safelayer.www.TWS.SignerRole getSignerRole() {
        return signerRole;
    }


    /**
     * Sets the signerRole value for this OptionalOutputs.
     * 
     * @param signerRole
     */
    public void setSignerRole(com.safelayer.www.TWS.SignerRole signerRole) {
        this.signerRole = signerRole;
    }


    /**
     * Gets the signingCommitments value for this OptionalOutputs.
     * 
     * @return signingCommitments
     */
    public com.safelayer.www.TWS.SigningCommitments getSigningCommitments() {
        return signingCommitments;
    }


    /**
     * Sets the signingCommitments value for this OptionalOutputs.
     * 
     * @param signingCommitments
     */
    public void setSigningCommitments(com.safelayer.www.TWS.SigningCommitments signingCommitments) {
        this.signingCommitments = signingCommitments;
    }


    /**
     * Gets the signatureProductionPlace value for this OptionalOutputs.
     * 
     * @return signatureProductionPlace
     */
    public com.safelayer.www.TWS.SignatureProductionPlace getSignatureProductionPlace() {
        return signatureProductionPlace;
    }


    /**
     * Sets the signatureProductionPlace value for this OptionalOutputs.
     * 
     * @param signatureProductionPlace
     */
    public void setSignatureProductionPlace(com.safelayer.www.TWS.SignatureProductionPlace signatureProductionPlace) {
        this.signatureProductionPlace = signatureProductionPlace;
    }


    /**
     * Gets the signaturePolicyIdentifier value for this OptionalOutputs.
     * 
     * @return signaturePolicyIdentifier
     */
    public com.safelayer.www.TWS.SignaturePolicyIdentifier getSignaturePolicyIdentifier() {
        return signaturePolicyIdentifier;
    }


    /**
     * Sets the signaturePolicyIdentifier value for this OptionalOutputs.
     * 
     * @param signaturePolicyIdentifier
     */
    public void setSignaturePolicyIdentifier(com.safelayer.www.TWS.SignaturePolicyIdentifier signaturePolicyIdentifier) {
        this.signaturePolicyIdentifier = signaturePolicyIdentifier;
    }


    /**
     * Gets the chainInformationValues value for this OptionalOutputs.
     * 
     * @return chainInformationValues
     */
    public com.safelayer.www.TWS.SingleCertInfo[] getChainInformationValues() {
        return chainInformationValues;
    }


    /**
     * Sets the chainInformationValues value for this OptionalOutputs.
     * 
     * @param chainInformationValues
     */
    public void setChainInformationValues(com.safelayer.www.TWS.SingleCertInfo[] chainInformationValues) {
        this.chainInformationValues = chainInformationValues;
    }


    /**
     * Gets the pdfFieldLabel value for this OptionalOutputs.
     * 
     * @return pdfFieldLabel
     */
    public java.lang.String getPdfFieldLabel() {
        return pdfFieldLabel;
    }


    /**
     * Sets the pdfFieldLabel value for this OptionalOutputs.
     * 
     * @param pdfFieldLabel
     */
    public void setPdfFieldLabel(java.lang.String pdfFieldLabel) {
        this.pdfFieldLabel = pdfFieldLabel;
    }


    /**
     * Gets the pdfSignatureInfo value for this OptionalOutputs.
     * 
     * @return pdfSignatureInfo
     */
    public com.safelayer.www.TWS.PdfSignatureInfoType getPdfSignatureInfo() {
        return pdfSignatureInfo;
    }


    /**
     * Sets the pdfSignatureInfo value for this OptionalOutputs.
     * 
     * @param pdfSignatureInfo
     */
    public void setPdfSignatureInfo(com.safelayer.www.TWS.PdfSignatureInfoType pdfSignatureInfo) {
        this.pdfSignatureInfo = pdfSignatureInfo;
    }


    /**
     * Gets the document value for this OptionalOutputs.
     * 
     * @return document
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document getDocument() {
        return document;
    }


    /**
     * Sets the document value for this OptionalOutputs.
     * 
     * @param document
     */
    public void setDocument(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document document) {
        this.document = document;
    }


    /**
     * Gets the mime value for this OptionalOutputs.
     * 
     * @return mime
     */
    public com.safelayer.www.TWS.Base64Binary getMime() {
        return mime;
    }


    /**
     * Sets the mime value for this OptionalOutputs.
     * 
     * @param mime
     */
    public void setMime(com.safelayer.www.TWS.Base64Binary mime) {
        this.mime = mime;
    }


    /**
     * Gets the documentWithSignature value for this OptionalOutputs.
     * 
     * @return documentWithSignature
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentWithSignature getDocumentWithSignature() {
        return documentWithSignature;
    }


    /**
     * Sets the documentWithSignature value for this OptionalOutputs.
     * 
     * @param documentWithSignature
     */
    public void setDocumentWithSignature(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentWithSignature documentWithSignature) {
        this.documentWithSignature = documentWithSignature;
    }


    /**
     * Gets the signedDocuments value for this OptionalOutputs.
     * 
     * @return signedDocuments
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document[] getSignedDocuments() {
        return signedDocuments;
    }


    /**
     * Sets the signedDocuments value for this OptionalOutputs.
     * 
     * @param signedDocuments
     */
    public void setSignedDocuments(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document[] signedDocuments) {
        this.signedDocuments = signedDocuments;
    }


    /**
     * Gets the signedAttributes value for this OptionalOutputs.
     * 
     * @return signedAttributes
     */
    public com.safelayer.www.TWS.SignatureAttributesType getSignedAttributes() {
        return signedAttributes;
    }


    /**
     * Sets the signedAttributes value for this OptionalOutputs.
     * 
     * @param signedAttributes
     */
    public void setSignedAttributes(com.safelayer.www.TWS.SignatureAttributesType signedAttributes) {
        this.signedAttributes = signedAttributes;
    }


    /**
     * Gets the unsignedAttributes value for this OptionalOutputs.
     * 
     * @return unsignedAttributes
     */
    public com.safelayer.www.TWS.SignatureAttributesType getUnsignedAttributes() {
        return unsignedAttributes;
    }


    /**
     * Sets the unsignedAttributes value for this OptionalOutputs.
     * 
     * @param unsignedAttributes
     */
    public void setUnsignedAttributes(com.safelayer.www.TWS.SignatureAttributesType unsignedAttributes) {
        this.unsignedAttributes = unsignedAttributes;
    }


    /**
     * Gets the signatureInfo value for this OptionalOutputs.
     * 
     * @return signatureInfo
     */
    public com.safelayer.www.TWS.SignatureInfo getSignatureInfo() {
        return signatureInfo;
    }


    /**
     * Sets the signatureInfo value for this OptionalOutputs.
     * 
     * @param signatureInfo
     */
    public void setSignatureInfo(com.safelayer.www.TWS.SignatureInfo signatureInfo) {
        this.signatureInfo = signatureInfo;
    }


    /**
     * Gets the includedManifests value for this OptionalOutputs.
     * 
     * @return includedManifests
     */
    public org.w3.www._2000._09.xmldsig.ReferenceType[][] getIncludedManifests() {
        return includedManifests;
    }


    /**
     * Sets the includedManifests value for this OptionalOutputs.
     * 
     * @param includedManifests
     */
    public void setIncludedManifests(org.w3.www._2000._09.xmldsig.ReferenceType[][] includedManifests) {
        this.includedManifests = includedManifests;
    }


    /**
     * Gets the notVerifiedReferences value for this OptionalOutputs.
     * 
     * @return notVerifiedReferences
     */
    public org.w3.www._2000._09.xmldsig.ReferenceType[] getNotVerifiedReferences() {
        return notVerifiedReferences;
    }


    /**
     * Sets the notVerifiedReferences value for this OptionalOutputs.
     * 
     * @param notVerifiedReferences
     */
    public void setNotVerifiedReferences(org.w3.www._2000._09.xmldsig.ReferenceType[] notVerifiedReferences) {
        this.notVerifiedReferences = notVerifiedReferences;
    }


    /**
     * Gets the notVerifiedManifestReferences value for this OptionalOutputs.
     * 
     * @return notVerifiedManifestReferences
     */
    public org.w3.www._2000._09.xmldsig.ReferenceType[] getNotVerifiedManifestReferences() {
        return notVerifiedManifestReferences;
    }


    /**
     * Sets the notVerifiedManifestReferences value for this OptionalOutputs.
     * 
     * @param notVerifiedManifestReferences
     */
    public void setNotVerifiedManifestReferences(org.w3.www._2000._09.xmldsig.ReferenceType[] notVerifiedManifestReferences) {
        this.notVerifiedManifestReferences = notVerifiedManifestReferences;
    }


    /**
     * Gets the signingAdditionalInfo value for this OptionalOutputs.
     * 
     * @return signingAdditionalInfo
     */
    public com.safelayer.www.TWS.SigningAdditionalInfo getSigningAdditionalInfo() {
        return signingAdditionalInfo;
    }


    /**
     * Sets the signingAdditionalInfo value for this OptionalOutputs.
     * 
     * @param signingAdditionalInfo
     */
    public void setSigningAdditionalInfo(com.safelayer.www.TWS.SigningAdditionalInfo signingAdditionalInfo) {
        this.signingAdditionalInfo = signingAdditionalInfo;
    }


    /**
     * Gets the additionalInfo value for this OptionalOutputs.
     * 
     * @return additionalInfo
     */
    public com.safelayer.www.TWS.Metadata[] getAdditionalInfo() {
        return additionalInfo;
    }


    /**
     * Sets the additionalInfo value for this OptionalOutputs.
     * 
     * @param additionalInfo
     */
    public void setAdditionalInfo(com.safelayer.www.TWS.Metadata[] additionalInfo) {
        this.additionalInfo = additionalInfo;
    }


    /**
     * Gets the signatureForm value for this OptionalOutputs.
     * 
     * @return signatureForm
     */
    public com.safelayer.www.TWS.SignatureFormType getSignatureForm() {
        return signatureForm;
    }


    /**
     * Sets the signatureForm value for this OptionalOutputs.
     * 
     * @param signatureForm
     */
    public void setSignatureForm(com.safelayer.www.TWS.SignatureFormType signatureForm) {
        this.signatureForm = signatureForm;
    }


    /**
     * Gets the signatureType value for this OptionalOutputs.
     * 
     * @return signatureType
     */
    public org.apache.axis.types.URI getSignatureType() {
        return signatureType;
    }


    /**
     * Sets the signatureType value for this OptionalOutputs.
     * 
     * @param signatureType
     */
    public void setSignatureType(org.apache.axis.types.URI signatureType) {
        this.signatureType = signatureType;
    }


    /**
     * Gets the newSignatureForm value for this OptionalOutputs.
     * 
     * @return newSignatureForm
     */
    public com.safelayer.www.TWS.SignatureFormType getNewSignatureForm() {
        return newSignatureForm;
    }


    /**
     * Sets the newSignatureForm value for this OptionalOutputs.
     * 
     * @param newSignatureForm
     */
    public void setNewSignatureForm(com.safelayer.www.TWS.SignatureFormType newSignatureForm) {
        this.newSignatureForm = newSignatureForm;
    }


    /**
     * Gets the otherVerifyResponses value for this OptionalOutputs.
     * 
     * @return otherVerifyResponses
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse[] getOtherVerifyResponses() {
        return otherVerifyResponses;
    }


    /**
     * Sets the otherVerifyResponses value for this OptionalOutputs.
     * 
     * @param otherVerifyResponses
     */
    public void setOtherVerifyResponses(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse[] otherVerifyResponses) {
        this.otherVerifyResponses = otherVerifyResponses;
    }


    /**
     * Gets the numberPdfSignatures value for this OptionalOutputs.
     * 
     * @return numberPdfSignatures
     */
    public java.math.BigInteger getNumberPdfSignatures() {
        return numberPdfSignatures;
    }


    /**
     * Sets the numberPdfSignatures value for this OptionalOutputs.
     * 
     * @param numberPdfSignatures
     */
    public void setNumberPdfSignatures(java.math.BigInteger numberPdfSignatures) {
        this.numberPdfSignatures = numberPdfSignatures;
    }


    /**
     * Gets the successRecipientInfo value for this OptionalOutputs.
     * 
     * @return successRecipientInfo
     */
    public com.safelayer.www.TWS.RecipientType[] getSuccessRecipientInfo() {
        return successRecipientInfo;
    }


    /**
     * Sets the successRecipientInfo value for this OptionalOutputs.
     * 
     * @param successRecipientInfo
     */
    public void setSuccessRecipientInfo(com.safelayer.www.TWS.RecipientType[] successRecipientInfo) {
        this.successRecipientInfo = successRecipientInfo;
    }


    /**
     * Gets the failedRecipientInfo value for this OptionalOutputs.
     * 
     * @return failedRecipientInfo
     */
    public com.safelayer.www.TWS.RecipientType[] getFailedRecipientInfo() {
        return failedRecipientInfo;
    }


    /**
     * Sets the failedRecipientInfo value for this OptionalOutputs.
     * 
     * @param failedRecipientInfo
     */
    public void setFailedRecipientInfo(com.safelayer.www.TWS.RecipientType[] failedRecipientInfo) {
        this.failedRecipientInfo = failedRecipientInfo;
    }


    /**
     * Gets the thisRecipientInfo value for this OptionalOutputs.
     * 
     * @return thisRecipientInfo
     */
    public com.safelayer.www.TWS.RecipientInfoType[] getThisRecipientInfo() {
        return thisRecipientInfo;
    }


    /**
     * Sets the thisRecipientInfo value for this OptionalOutputs.
     * 
     * @param thisRecipientInfo
     */
    public void setThisRecipientInfo(com.safelayer.www.TWS.RecipientInfoType[] thisRecipientInfo) {
        this.thisRecipientInfo = thisRecipientInfo;
    }


    /**
     * Gets the otherRecipientInfo value for this OptionalOutputs.
     * 
     * @return otherRecipientInfo
     */
    public com.safelayer.www.TWS.RecipientInfoType[] getOtherRecipientInfo() {
        return otherRecipientInfo;
    }


    /**
     * Sets the otherRecipientInfo value for this OptionalOutputs.
     * 
     * @param otherRecipientInfo
     */
    public void setOtherRecipientInfo(com.safelayer.www.TWS.RecipientInfoType[] otherRecipientInfo) {
        this.otherRecipientInfo = otherRecipientInfo;
    }


    /**
     * Gets the contentEncryptionAlgorithms value for this OptionalOutputs.
     * 
     * @return contentEncryptionAlgorithms
     */
    public com.safelayer.www.TWS.SymmetricAlgorithmType[] getContentEncryptionAlgorithms() {
        return contentEncryptionAlgorithms;
    }


    /**
     * Sets the contentEncryptionAlgorithms value for this OptionalOutputs.
     * 
     * @param contentEncryptionAlgorithms
     */
    public void setContentEncryptionAlgorithms(com.safelayer.www.TWS.SymmetricAlgorithmType[] contentEncryptionAlgorithms) {
        this.contentEncryptionAlgorithms = contentEncryptionAlgorithms;
    }


    /**
     * Gets the signatureFieldsInfo value for this OptionalOutputs.
     * 
     * @return signatureFieldsInfo
     */
    public com.safelayer.www.TWS.PDFFieldValueType[] getSignatureFieldsInfo() {
        return signatureFieldsInfo;
    }


    /**
     * Sets the signatureFieldsInfo value for this OptionalOutputs.
     * 
     * @param signatureFieldsInfo
     */
    public void setSignatureFieldsInfo(com.safelayer.www.TWS.PDFFieldValueType[] signatureFieldsInfo) {
        this.signatureFieldsInfo = signatureFieldsInfo;
    }


    /**
     * Gets the digitalDocument value for this OptionalOutputs.
     * 
     * @return digitalDocument
     */
    public com.safelayer.www.TWS.DscDigitalObject getDigitalDocument() {
        return digitalDocument;
    }


    /**
     * Sets the digitalDocument value for this OptionalOutputs.
     * 
     * @param digitalDocument
     */
    public void setDigitalDocument(com.safelayer.www.TWS.DscDigitalObject digitalDocument) {
        this.digitalDocument = digitalDocument;
    }


    /**
     * Gets the digitalSignatures value for this OptionalOutputs.
     * 
     * @return digitalSignatures
     */
    public com.safelayer.www.TWS.DscDigitalObject[] getDigitalSignatures() {
        return digitalSignatures;
    }


    /**
     * Sets the digitalSignatures value for this OptionalOutputs.
     * 
     * @param digitalSignatures
     */
    public void setDigitalSignatures(com.safelayer.www.TWS.DscDigitalObject[] digitalSignatures) {
        this.digitalSignatures = digitalSignatures;
    }


    /**
     * Gets the archivedRevocationValues value for this OptionalOutputs.
     * 
     * @return archivedRevocationValues
     */
    public org.etsi.uri._01903.v1_2_2.RevocationValuesType getArchivedRevocationValues() {
        return archivedRevocationValues;
    }


    /**
     * Sets the archivedRevocationValues value for this OptionalOutputs.
     * 
     * @param archivedRevocationValues
     */
    public void setArchivedRevocationValues(org.etsi.uri._01903.v1_2_2.RevocationValuesType archivedRevocationValues) {
        this.archivedRevocationValues = archivedRevocationValues;
    }


    /**
     * Gets the documentHash value for this OptionalOutputs.
     * 
     * @return documentHash
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash getDocumentHash() {
        return documentHash;
    }


    /**
     * Sets the documentHash value for this OptionalOutputs.
     * 
     * @param documentHash
     */
    public void setDocumentHash(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash documentHash) {
        this.documentHash = documentHash;
    }


    /**
     * Gets the signersCertificates value for this OptionalOutputs.
     * 
     * @return signersCertificates
     */
    public org.w3.www._2000._09.xmldsig.KeyInfoType[] getSignersCertificates() {
        return signersCertificates;
    }


    /**
     * Sets the signersCertificates value for this OptionalOutputs.
     * 
     * @param signersCertificates
     */
    public void setSignersCertificates(org.w3.www._2000._09.xmldsig.KeyInfoType[] signersCertificates) {
        this.signersCertificates = signersCertificates;
    }


    /**
     * Gets the searchResults value for this OptionalOutputs.
     * 
     * @return searchResults
     */
    public com.safelayer.www.TWS.SearchResults getSearchResults() {
        return searchResults;
    }


    /**
     * Sets the searchResults value for this OptionalOutputs.
     * 
     * @param searchResults
     */
    public void setSearchResults(com.safelayer.www.TWS.SearchResults searchResults) {
        this.searchResults = searchResults;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof OptionalOutputs)) return false;
        OptionalOutputs other = (OptionalOutputs) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.multiSignatureResult==null && other.getMultiSignatureResult()==null) || 
             (this.multiSignatureResult!=null &&
              java.util.Arrays.equals(this.multiSignatureResult, other.getMultiSignatureResult()))) &&
            ((this.updatedSignature==null && other.getUpdatedSignature()==null) || 
             (this.updatedSignature!=null &&
              this.updatedSignature.equals(other.getUpdatedSignature()))) &&
            ((this.signingTime==null && other.getSigningTime()==null) || 
             (this.signingTime!=null &&
              this.signingTime.equals(other.getSigningTime()))) &&
            ((this.signerIdentity==null && other.getSignerIdentity()==null) || 
             (this.signerIdentity!=null &&
              this.signerIdentity.equals(other.getSignerIdentity()))) &&
            ((this.trustInfo==null && other.getTrustInfo()==null) || 
             (this.trustInfo!=null &&
              this.trustInfo.equals(other.getTrustInfo()))) &&
            ((this.certificateValues==null && other.getCertificateValues()==null) || 
             (this.certificateValues!=null &&
              this.certificateValues.equals(other.getCertificateValues()))) &&
            ((this.timeStampValues==null && other.getTimeStampValues()==null) || 
             (this.timeStampValues!=null &&
              this.timeStampValues.equals(other.getTimeStampValues()))) &&
            ((this.XType1TimeStampValues==null && other.getXType1TimeStampValues()==null) || 
             (this.XType1TimeStampValues!=null &&
              this.XType1TimeStampValues.equals(other.getXType1TimeStampValues()))) &&
            ((this.archiveTimeStampValues==null && other.getArchiveTimeStampValues()==null) || 
             (this.archiveTimeStampValues!=null &&
              this.archiveTimeStampValues.equals(other.getArchiveTimeStampValues()))) &&
            ((this.newTimeStampValues==null && other.getNewTimeStampValues()==null) || 
             (this.newTimeStampValues!=null &&
              java.util.Arrays.equals(this.newTimeStampValues, other.getNewTimeStampValues()))) &&
            ((this.newXType1TimeStampValues==null && other.getNewXType1TimeStampValues()==null) || 
             (this.newXType1TimeStampValues!=null &&
              java.util.Arrays.equals(this.newXType1TimeStampValues, other.getNewXType1TimeStampValues()))) &&
            ((this.newArchiveTimeStampValues==null && other.getNewArchiveTimeStampValues()==null) || 
             (this.newArchiveTimeStampValues!=null &&
              java.util.Arrays.equals(this.newArchiveTimeStampValues, other.getNewArchiveTimeStampValues()))) &&
            ((this.revocationValues==null && other.getRevocationValues()==null) || 
             (this.revocationValues!=null &&
              this.revocationValues.equals(other.getRevocationValues()))) &&
            ((this.trustInfoSummary==null && other.getTrustInfoSummary()==null) || 
             (this.trustInfoSummary!=null &&
              this.trustInfoSummary.equals(other.getTrustInfoSummary()))) &&
            ((this.verifyingPolicy==null && other.getVerifyingPolicy()==null) || 
             (this.verifyingPolicy!=null &&
              this.verifyingPolicy.equals(other.getVerifyingPolicy()))) &&
            ((this.verifyingRule==null && other.getVerifyingRule()==null) || 
             (this.verifyingRule!=null &&
              this.verifyingRule.equals(other.getVerifyingRule()))) &&
            ((this.validationPolicy==null && other.getValidationPolicy()==null) || 
             (this.validationPolicy!=null &&
              this.validationPolicy.equals(other.getValidationPolicy()))) &&
            ((this.validationRule==null && other.getValidationRule()==null) || 
             (this.validationRule!=null &&
              this.validationRule.equals(other.getValidationRule()))) &&
            ((this.signerRole==null && other.getSignerRole()==null) || 
             (this.signerRole!=null &&
              this.signerRole.equals(other.getSignerRole()))) &&
            ((this.signingCommitments==null && other.getSigningCommitments()==null) || 
             (this.signingCommitments!=null &&
              this.signingCommitments.equals(other.getSigningCommitments()))) &&
            ((this.signatureProductionPlace==null && other.getSignatureProductionPlace()==null) || 
             (this.signatureProductionPlace!=null &&
              this.signatureProductionPlace.equals(other.getSignatureProductionPlace()))) &&
            ((this.signaturePolicyIdentifier==null && other.getSignaturePolicyIdentifier()==null) || 
             (this.signaturePolicyIdentifier!=null &&
              this.signaturePolicyIdentifier.equals(other.getSignaturePolicyIdentifier()))) &&
            ((this.chainInformationValues==null && other.getChainInformationValues()==null) || 
             (this.chainInformationValues!=null &&
              java.util.Arrays.equals(this.chainInformationValues, other.getChainInformationValues()))) &&
            ((this.pdfFieldLabel==null && other.getPdfFieldLabel()==null) || 
             (this.pdfFieldLabel!=null &&
              this.pdfFieldLabel.equals(other.getPdfFieldLabel()))) &&
            ((this.pdfSignatureInfo==null && other.getPdfSignatureInfo()==null) || 
             (this.pdfSignatureInfo!=null &&
              this.pdfSignatureInfo.equals(other.getPdfSignatureInfo()))) &&
            ((this.document==null && other.getDocument()==null) || 
             (this.document!=null &&
              this.document.equals(other.getDocument()))) &&
            ((this.mime==null && other.getMime()==null) || 
             (this.mime!=null &&
              this.mime.equals(other.getMime()))) &&
            ((this.documentWithSignature==null && other.getDocumentWithSignature()==null) || 
             (this.documentWithSignature!=null &&
              this.documentWithSignature.equals(other.getDocumentWithSignature()))) &&
            ((this.signedDocuments==null && other.getSignedDocuments()==null) || 
             (this.signedDocuments!=null &&
              java.util.Arrays.equals(this.signedDocuments, other.getSignedDocuments()))) &&
            ((this.signedAttributes==null && other.getSignedAttributes()==null) || 
             (this.signedAttributes!=null &&
              this.signedAttributes.equals(other.getSignedAttributes()))) &&
            ((this.unsignedAttributes==null && other.getUnsignedAttributes()==null) || 
             (this.unsignedAttributes!=null &&
              this.unsignedAttributes.equals(other.getUnsignedAttributes()))) &&
            ((this.signatureInfo==null && other.getSignatureInfo()==null) || 
             (this.signatureInfo!=null &&
              this.signatureInfo.equals(other.getSignatureInfo()))) &&
            ((this.includedManifests==null && other.getIncludedManifests()==null) || 
             (this.includedManifests!=null &&
              java.util.Arrays.equals(this.includedManifests, other.getIncludedManifests()))) &&
            ((this.notVerifiedReferences==null && other.getNotVerifiedReferences()==null) || 
             (this.notVerifiedReferences!=null &&
              java.util.Arrays.equals(this.notVerifiedReferences, other.getNotVerifiedReferences()))) &&
            ((this.notVerifiedManifestReferences==null && other.getNotVerifiedManifestReferences()==null) || 
             (this.notVerifiedManifestReferences!=null &&
              java.util.Arrays.equals(this.notVerifiedManifestReferences, other.getNotVerifiedManifestReferences()))) &&
            ((this.signingAdditionalInfo==null && other.getSigningAdditionalInfo()==null) || 
             (this.signingAdditionalInfo!=null &&
              this.signingAdditionalInfo.equals(other.getSigningAdditionalInfo()))) &&
            ((this.additionalInfo==null && other.getAdditionalInfo()==null) || 
             (this.additionalInfo!=null &&
              java.util.Arrays.equals(this.additionalInfo, other.getAdditionalInfo()))) &&
            ((this.signatureForm==null && other.getSignatureForm()==null) || 
             (this.signatureForm!=null &&
              this.signatureForm.equals(other.getSignatureForm()))) &&
            ((this.signatureType==null && other.getSignatureType()==null) || 
             (this.signatureType!=null &&
              this.signatureType.equals(other.getSignatureType()))) &&
            ((this.newSignatureForm==null && other.getNewSignatureForm()==null) || 
             (this.newSignatureForm!=null &&
              this.newSignatureForm.equals(other.getNewSignatureForm()))) &&
            ((this.otherVerifyResponses==null && other.getOtherVerifyResponses()==null) || 
             (this.otherVerifyResponses!=null &&
              java.util.Arrays.equals(this.otherVerifyResponses, other.getOtherVerifyResponses()))) &&
            ((this.numberPdfSignatures==null && other.getNumberPdfSignatures()==null) || 
             (this.numberPdfSignatures!=null &&
              this.numberPdfSignatures.equals(other.getNumberPdfSignatures()))) &&
            ((this.successRecipientInfo==null && other.getSuccessRecipientInfo()==null) || 
             (this.successRecipientInfo!=null &&
              java.util.Arrays.equals(this.successRecipientInfo, other.getSuccessRecipientInfo()))) &&
            ((this.failedRecipientInfo==null && other.getFailedRecipientInfo()==null) || 
             (this.failedRecipientInfo!=null &&
              java.util.Arrays.equals(this.failedRecipientInfo, other.getFailedRecipientInfo()))) &&
            ((this.thisRecipientInfo==null && other.getThisRecipientInfo()==null) || 
             (this.thisRecipientInfo!=null &&
              java.util.Arrays.equals(this.thisRecipientInfo, other.getThisRecipientInfo()))) &&
            ((this.otherRecipientInfo==null && other.getOtherRecipientInfo()==null) || 
             (this.otherRecipientInfo!=null &&
              java.util.Arrays.equals(this.otherRecipientInfo, other.getOtherRecipientInfo()))) &&
            ((this.contentEncryptionAlgorithms==null && other.getContentEncryptionAlgorithms()==null) || 
             (this.contentEncryptionAlgorithms!=null &&
              java.util.Arrays.equals(this.contentEncryptionAlgorithms, other.getContentEncryptionAlgorithms()))) &&
            ((this.signatureFieldsInfo==null && other.getSignatureFieldsInfo()==null) || 
             (this.signatureFieldsInfo!=null &&
              java.util.Arrays.equals(this.signatureFieldsInfo, other.getSignatureFieldsInfo()))) &&
            ((this.digitalDocument==null && other.getDigitalDocument()==null) || 
             (this.digitalDocument!=null &&
              this.digitalDocument.equals(other.getDigitalDocument()))) &&
            ((this.digitalSignatures==null && other.getDigitalSignatures()==null) || 
             (this.digitalSignatures!=null &&
              java.util.Arrays.equals(this.digitalSignatures, other.getDigitalSignatures()))) &&
            ((this.archivedRevocationValues==null && other.getArchivedRevocationValues()==null) || 
             (this.archivedRevocationValues!=null &&
              this.archivedRevocationValues.equals(other.getArchivedRevocationValues()))) &&
            ((this.documentHash==null && other.getDocumentHash()==null) || 
             (this.documentHash!=null &&
              this.documentHash.equals(other.getDocumentHash()))) &&
            ((this.signersCertificates==null && other.getSignersCertificates()==null) || 
             (this.signersCertificates!=null &&
              java.util.Arrays.equals(this.signersCertificates, other.getSignersCertificates()))) &&
            ((this.searchResults==null && other.getSearchResults()==null) || 
             (this.searchResults!=null &&
              this.searchResults.equals(other.getSearchResults())));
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
        if (getMultiSignatureResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMultiSignatureResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMultiSignatureResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getUpdatedSignature() != null) {
            _hashCode += getUpdatedSignature().hashCode();
        }
        if (getSigningTime() != null) {
            _hashCode += getSigningTime().hashCode();
        }
        if (getSignerIdentity() != null) {
            _hashCode += getSignerIdentity().hashCode();
        }
        if (getTrustInfo() != null) {
            _hashCode += getTrustInfo().hashCode();
        }
        if (getCertificateValues() != null) {
            _hashCode += getCertificateValues().hashCode();
        }
        if (getTimeStampValues() != null) {
            _hashCode += getTimeStampValues().hashCode();
        }
        if (getXType1TimeStampValues() != null) {
            _hashCode += getXType1TimeStampValues().hashCode();
        }
        if (getArchiveTimeStampValues() != null) {
            _hashCode += getArchiveTimeStampValues().hashCode();
        }
        if (getNewTimeStampValues() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNewTimeStampValues());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNewTimeStampValues(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getNewXType1TimeStampValues() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNewXType1TimeStampValues());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNewXType1TimeStampValues(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getNewArchiveTimeStampValues() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNewArchiveTimeStampValues());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNewArchiveTimeStampValues(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRevocationValues() != null) {
            _hashCode += getRevocationValues().hashCode();
        }
        if (getTrustInfoSummary() != null) {
            _hashCode += getTrustInfoSummary().hashCode();
        }
        if (getVerifyingPolicy() != null) {
            _hashCode += getVerifyingPolicy().hashCode();
        }
        if (getVerifyingRule() != null) {
            _hashCode += getVerifyingRule().hashCode();
        }
        if (getValidationPolicy() != null) {
            _hashCode += getValidationPolicy().hashCode();
        }
        if (getValidationRule() != null) {
            _hashCode += getValidationRule().hashCode();
        }
        if (getSignerRole() != null) {
            _hashCode += getSignerRole().hashCode();
        }
        if (getSigningCommitments() != null) {
            _hashCode += getSigningCommitments().hashCode();
        }
        if (getSignatureProductionPlace() != null) {
            _hashCode += getSignatureProductionPlace().hashCode();
        }
        if (getSignaturePolicyIdentifier() != null) {
            _hashCode += getSignaturePolicyIdentifier().hashCode();
        }
        if (getChainInformationValues() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getChainInformationValues());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getChainInformationValues(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPdfFieldLabel() != null) {
            _hashCode += getPdfFieldLabel().hashCode();
        }
        if (getPdfSignatureInfo() != null) {
            _hashCode += getPdfSignatureInfo().hashCode();
        }
        if (getDocument() != null) {
            _hashCode += getDocument().hashCode();
        }
        if (getMime() != null) {
            _hashCode += getMime().hashCode();
        }
        if (getDocumentWithSignature() != null) {
            _hashCode += getDocumentWithSignature().hashCode();
        }
        if (getSignedDocuments() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSignedDocuments());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSignedDocuments(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSignedAttributes() != null) {
            _hashCode += getSignedAttributes().hashCode();
        }
        if (getUnsignedAttributes() != null) {
            _hashCode += getUnsignedAttributes().hashCode();
        }
        if (getSignatureInfo() != null) {
            _hashCode += getSignatureInfo().hashCode();
        }
        if (getIncludedManifests() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getIncludedManifests());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getIncludedManifests(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getNotVerifiedReferences() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNotVerifiedReferences());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNotVerifiedReferences(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getNotVerifiedManifestReferences() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNotVerifiedManifestReferences());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNotVerifiedManifestReferences(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSigningAdditionalInfo() != null) {
            _hashCode += getSigningAdditionalInfo().hashCode();
        }
        if (getAdditionalInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdditionalInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdditionalInfo(), i);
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
        if (getNewSignatureForm() != null) {
            _hashCode += getNewSignatureForm().hashCode();
        }
        if (getOtherVerifyResponses() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOtherVerifyResponses());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOtherVerifyResponses(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getNumberPdfSignatures() != null) {
            _hashCode += getNumberPdfSignatures().hashCode();
        }
        if (getSuccessRecipientInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSuccessRecipientInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSuccessRecipientInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFailedRecipientInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFailedRecipientInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFailedRecipientInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getThisRecipientInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getThisRecipientInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getThisRecipientInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOtherRecipientInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOtherRecipientInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOtherRecipientInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getContentEncryptionAlgorithms() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getContentEncryptionAlgorithms());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getContentEncryptionAlgorithms(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSignatureFieldsInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSignatureFieldsInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSignatureFieldsInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDigitalDocument() != null) {
            _hashCode += getDigitalDocument().hashCode();
        }
        if (getDigitalSignatures() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDigitalSignatures());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDigitalSignatures(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getArchivedRevocationValues() != null) {
            _hashCode += getArchivedRevocationValues().hashCode();
        }
        if (getDocumentHash() != null) {
            _hashCode += getDocumentHash().hashCode();
        }
        if (getSignersCertificates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSignersCertificates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSignersCertificates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSearchResults() != null) {
            _hashCode += getSearchResults().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(OptionalOutputs.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">OptionalOutputs"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("multiSignatureResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "MultiSignatureResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MultiSignatureResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("updatedSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "UpdatedSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">UpdatedSignature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signingTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "SigningTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SigningTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signerIdentity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "SignerIdentity"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType"));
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
        elemField.setFieldName("certificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("timeStampValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TimeStampValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampValues"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("XType1TimeStampValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "XType1TimeStampValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">XType1TimeStampValues"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("archiveTimeStampValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchiveTimeStampValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ArchiveTimeStampValues"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("newTimeStampValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NewTimeStampValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NewTimeStampValues"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("newXType1TimeStampValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NewXType1TimeStampValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NewXType1TimeStampValues"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("newArchiveTimeStampValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NewArchiveTimeStampValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NewArchiveTimeStampValues"));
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
        elemField.setFieldName("trustInfoSummary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TrustInfoSummary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TrustInfoSummary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("verifyingPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "VerifyingPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RulePolicyId"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("verifyingRule");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "VerifyingRule"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RulePolicyId"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validationPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ValidationPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RulePolicyId"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("validationRule");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ValidationRule"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RulePolicyId"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signerRole");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignerRole"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignerRole"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signingCommitments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SigningCommitments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SigningCommitments"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureProductionPlace");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureProductionPlace"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureProductionPlace"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signaturePolicyIdentifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignaturePolicyIdentifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignaturePolicyIdentifier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("chainInformationValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ChainInformationValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ChainInformationValues"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pdfFieldLabel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfFieldLabel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pdfSignatureInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfSignatureInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfSignatureInfoType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("document");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Document"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Document"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Mime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentWithSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DocumentWithSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">DocumentWithSignature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signedDocuments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignedDocuments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignedDocuments"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signedAttributes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignedAttributes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureAttributesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("unsignedAttributes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "UnsignedAttributes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureAttributesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("includedManifests");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludedManifests"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludedManifests"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("notVerifiedReferences");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NotVerifiedReferences"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReferencesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("notVerifiedManifestReferences");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NotVerifiedManifestReferences"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReferencesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signingAdditionalInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SigningAdditionalInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SigningAdditionalInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AdditionalInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AdditionalInfo"));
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
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "SignatureType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("newSignatureForm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NewSignatureForm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureFormType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("otherVerifyResponses");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "OtherVerifyResponses"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">OtherVerifyResponses"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("numberPdfSignatures");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NumberPdfSignatures"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("successRecipientInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SuccessRecipientInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SuccessRecipientInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("failedRecipientInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "FailedRecipientInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">FailedRecipientInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("thisRecipientInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ThisRecipientInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ThisRecipientInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("otherRecipientInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "OtherRecipientInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">OtherRecipientInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contentEncryptionAlgorithms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ContentEncryptionAlgorithms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ContentEncryptionAlgorithms"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureFieldsInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureFieldsInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureFieldsInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digitalDocument");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DigitalDocument"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscDigitalObject"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("digitalSignatures");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DigitalSignatures"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DigitalSignatures"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("documentHash");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DocumentHash"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">DocumentHash"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signersCertificates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignersCertificates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignersCertificates"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchResults");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SearchResults"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SearchResults"));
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
