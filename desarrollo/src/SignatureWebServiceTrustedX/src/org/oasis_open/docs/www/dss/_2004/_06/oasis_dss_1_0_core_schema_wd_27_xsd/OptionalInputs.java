/**
 * OptionalInputs.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd;

public class OptionalInputs  implements java.io.Serializable, org.apache.axis.encoding.AnyContentType {
    private org.apache.axis.types.URI servicePolicy;

    private org.apache.axis.types.URI policy;

    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType claimedIdentity;

    private org.apache.axis.types.Language language;

    private org.apache.axis.types.URI additionalProfile;

    private org.apache.axis.types.URI signatureType;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.KeySelector keySelector;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AddTimestamp addTimestamp;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.EnvelopingSignature envelopingSignature;

    private com.safelayer.www.TWS.SignatureDigestAlgorithmType signatureDigestAlgorithm;

    private java.util.Calendar verificationTime;

    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] addMultiSignatureResult;

    private assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] multiSignatureUpdating;

    private com.safelayer.www.TWS.AddCertificateValuesType addCertificateValues;

    private com.safelayer.www.TWS.AddCertificateValuesType addChainCertificateValues;

    private com.safelayer.www.TWS.AddRevocationValuesType addRevocationValues;

    private com.safelayer.www.TWS.AddRevocationValuesType addChainRevocationValues;

    private java.lang.Object addOtherVerifyResponses;

    private com.safelayer.www.TWS.AddTimeStampValues addTimeStampValues;

    private java.lang.Object addAdditionalInfoValues;

    private java.lang.Object addRulesInformation;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Properties properties;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePlacement signaturePlacement;

    private com.safelayer.www.TWS.ExtendedSignaturePlacement extendedSignaturePlacement;

    private com.safelayer.www.TWS.NodeToSign nodeToSign;

    private com.safelayer.www.TWS.NodeToSign[] multiNodeToSign;

    private com.safelayer.www.TWS.CanonicalizationMethod canonicalizationMethod;

    private java.lang.Object returnSigningTime;

    private java.lang.Object returnSignerIdentity;

    private java.lang.Object returnSigningDocument;

    private org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.ReturnUpdatedSignature returnUpdatedSignature;

    private com.safelayer.www.TWS.SignatureFormType signatureForm;

    private java.lang.Object verifyLastSignature;

    private java.math.BigInteger numberPdfSignature;

    private com.safelayer.www.TWS.KeyInfoType[] addSignatureKeyInfo;

    private com.safelayer.www.TWS.KeyInfoType[] addEncryptedKeyInfo;

    private java.lang.Object simpleXMLDSig;

    private com.safelayer.www.TWS.SignedReferences signedReferences;

    private com.safelayer.www.TWS.EncryptionType encryptionType;

    private com.safelayer.www.TWS.SymmetricKeyInfo symmetricKeyInfo;

    private java.lang.String securityLabel;

    private com.safelayer.www.TWS.RecipientType[] recipients;

    private com.safelayer.www.TWS.NodeToEncrypt nodeToEncrypt;

    private com.safelayer.www.TWS.EncryptedKeyPlacement encryptedKeyPlacement;

    private java.lang.Object addRecipientInfoSuccess;

    private java.lang.Object addRecipientInfoFailed;

    private java.lang.Object addSymmetricAlgorithm;

    private java.lang.Object addThisRecipientInfo;

    private java.lang.Object addOtherRecipientInfo;

    private java.lang.Object removeEncryptedKeys;

    private com.safelayer.www.TWS.EncryptOptionalInputs encryptOptionalInputs;

    private com.safelayer.www.TWS.DecryptOptionalInputs decryptOptionalInputs;

    private java.lang.Object addSignatureForm;

    private java.lang.Object addNewTimeStampValues;

    private java.lang.Object excludeSigningDocument;

    private java.lang.Object addPdfSignatureInfo;

    private java.lang.Object addSignatureFieldsInfo;

    private com.safelayer.www.TWS.StoreSignatureField storeSignatureField;

    private com.safelayer.www.TWS.CounterSignature counterSignature;

    private com.safelayer.www.TWS.IncludeManifest includeManifest;

    private com.safelayer.www.TWS.IncludeManifests includeManifests;

    private java.lang.Object returnBase64XML;

    private java.lang.String retentionPeriod;

    private java.lang.String[] searchKeywords;

    private com.safelayer.www.TWS.SearchConditions searchConditions;

    private com.safelayer.www.TWS.UpdateSignature updateSignature;

    private com.safelayer.www.TWS.DeleteArchiveMaterial deleteArchiveMaterial;

    private com.safelayer.www.TWS.PDFFieldType[] toBeVerifiedFields;

    private com.safelayer.www.TWS.AddSignatureAlgorithm addSignatureAlgorithm;

    private com.safelayer.www.TWS.AddSignedAttributes addSignedAttributes;

    private com.safelayer.www.TWS.AddUnsignedAttributes addUnsignedAttributes;

    private com.safelayer.www.TWS.ReturnDocumentHash returnDocumentHash;

    private com.safelayer.www.TWS.ExcludeChainCertificates excludeChainCertificates;

    private com.safelayer.www.TWS.ExcludeSignerCertificate excludeSignerCertificate;

    private com.safelayer.www.TWS.IncludeChainCertificates includeChainCertificates;

    private org.w3.www._2000._09.xmldsig.KeyInfoType[] signersCertificates;

    private com.safelayer.www.TWS.IncludeDataObjectFormat includeDataObjectFormat;

    private com.safelayer.www.TWS.IncludeObject[] includeObject;

    private com.safelayer.www.TWS.CustomMetadata[] additionalMetadata;

    private com.safelayer.www.TWS.ReturnSignedDocuments returnSignedDocuments;

    private com.safelayer.www.TWS.MultiSignatureSelectionSignatureSelection[] multiSignatureSelection;

    private com.safelayer.www.TWS.AddSignatureType addSignatureType;

    private org.apache.axis.message.MessageElement [] _any;

    public OptionalInputs() {
    }

    public OptionalInputs(
           org.apache.axis.types.URI servicePolicy,
           org.apache.axis.types.URI policy,
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType claimedIdentity,
           org.apache.axis.types.Language language,
           org.apache.axis.types.URI additionalProfile,
           org.apache.axis.types.URI signatureType,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.KeySelector keySelector,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AddTimestamp addTimestamp,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.EnvelopingSignature envelopingSignature,
           com.safelayer.www.TWS.SignatureDigestAlgorithmType signatureDigestAlgorithm,
           java.util.Calendar verificationTime,
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] addMultiSignatureResult,
           assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] multiSignatureUpdating,
           com.safelayer.www.TWS.AddCertificateValuesType addCertificateValues,
           com.safelayer.www.TWS.AddCertificateValuesType addChainCertificateValues,
           com.safelayer.www.TWS.AddRevocationValuesType addRevocationValues,
           com.safelayer.www.TWS.AddRevocationValuesType addChainRevocationValues,
           java.lang.Object addOtherVerifyResponses,
           com.safelayer.www.TWS.AddTimeStampValues addTimeStampValues,
           java.lang.Object addAdditionalInfoValues,
           java.lang.Object addRulesInformation,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Properties properties,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePlacement signaturePlacement,
           com.safelayer.www.TWS.ExtendedSignaturePlacement extendedSignaturePlacement,
           com.safelayer.www.TWS.NodeToSign nodeToSign,
           com.safelayer.www.TWS.NodeToSign[] multiNodeToSign,
           com.safelayer.www.TWS.CanonicalizationMethod canonicalizationMethod,
           java.lang.Object returnSigningTime,
           java.lang.Object returnSignerIdentity,
           java.lang.Object returnSigningDocument,
           org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.ReturnUpdatedSignature returnUpdatedSignature,
           com.safelayer.www.TWS.SignatureFormType signatureForm,
           java.lang.Object verifyLastSignature,
           java.math.BigInteger numberPdfSignature,
           com.safelayer.www.TWS.KeyInfoType[] addSignatureKeyInfo,
           com.safelayer.www.TWS.KeyInfoType[] addEncryptedKeyInfo,
           java.lang.Object simpleXMLDSig,
           com.safelayer.www.TWS.SignedReferences signedReferences,
           com.safelayer.www.TWS.EncryptionType encryptionType,
           com.safelayer.www.TWS.SymmetricKeyInfo symmetricKeyInfo,
           java.lang.String securityLabel,
           com.safelayer.www.TWS.RecipientType[] recipients,
           com.safelayer.www.TWS.NodeToEncrypt nodeToEncrypt,
           com.safelayer.www.TWS.EncryptedKeyPlacement encryptedKeyPlacement,
           java.lang.Object addRecipientInfoSuccess,
           java.lang.Object addRecipientInfoFailed,
           java.lang.Object addSymmetricAlgorithm,
           java.lang.Object addThisRecipientInfo,
           java.lang.Object addOtherRecipientInfo,
           java.lang.Object removeEncryptedKeys,
           com.safelayer.www.TWS.EncryptOptionalInputs encryptOptionalInputs,
           com.safelayer.www.TWS.DecryptOptionalInputs decryptOptionalInputs,
           java.lang.Object addSignatureForm,
           java.lang.Object addNewTimeStampValues,
           java.lang.Object excludeSigningDocument,
           java.lang.Object addPdfSignatureInfo,
           java.lang.Object addSignatureFieldsInfo,
           com.safelayer.www.TWS.StoreSignatureField storeSignatureField,
           com.safelayer.www.TWS.CounterSignature counterSignature,
           com.safelayer.www.TWS.IncludeManifest includeManifest,
           com.safelayer.www.TWS.IncludeManifests includeManifests,
           java.lang.Object returnBase64XML,
           java.lang.String retentionPeriod,
           java.lang.String[] searchKeywords,
           com.safelayer.www.TWS.SearchConditions searchConditions,
           com.safelayer.www.TWS.UpdateSignature updateSignature,
           com.safelayer.www.TWS.DeleteArchiveMaterial deleteArchiveMaterial,
           com.safelayer.www.TWS.PDFFieldType[] toBeVerifiedFields,
           com.safelayer.www.TWS.AddSignatureAlgorithm addSignatureAlgorithm,
           com.safelayer.www.TWS.AddSignedAttributes addSignedAttributes,
           com.safelayer.www.TWS.AddUnsignedAttributes addUnsignedAttributes,
           com.safelayer.www.TWS.ReturnDocumentHash returnDocumentHash,
           com.safelayer.www.TWS.ExcludeChainCertificates excludeChainCertificates,
           com.safelayer.www.TWS.ExcludeSignerCertificate excludeSignerCertificate,
           com.safelayer.www.TWS.IncludeChainCertificates includeChainCertificates,
           org.w3.www._2000._09.xmldsig.KeyInfoType[] signersCertificates,
           com.safelayer.www.TWS.IncludeDataObjectFormat includeDataObjectFormat,
           com.safelayer.www.TWS.IncludeObject[] includeObject,
           com.safelayer.www.TWS.CustomMetadata[] additionalMetadata,
           com.safelayer.www.TWS.ReturnSignedDocuments returnSignedDocuments,
           com.safelayer.www.TWS.MultiSignatureSelectionSignatureSelection[] multiSignatureSelection,
           com.safelayer.www.TWS.AddSignatureType addSignatureType,
           org.apache.axis.message.MessageElement [] _any) {
           this.servicePolicy = servicePolicy;
           this.policy = policy;
           this.claimedIdentity = claimedIdentity;
           this.language = language;
           this.additionalProfile = additionalProfile;
           this.signatureType = signatureType;
           this.keySelector = keySelector;
           this.addTimestamp = addTimestamp;
           this.envelopingSignature = envelopingSignature;
           this.signatureDigestAlgorithm = signatureDigestAlgorithm;
           this.verificationTime = verificationTime;
           this.addMultiSignatureResult = addMultiSignatureResult;
           this.multiSignatureUpdating = multiSignatureUpdating;
           this.addCertificateValues = addCertificateValues;
           this.addChainCertificateValues = addChainCertificateValues;
           this.addRevocationValues = addRevocationValues;
           this.addChainRevocationValues = addChainRevocationValues;
           this.addOtherVerifyResponses = addOtherVerifyResponses;
           this.addTimeStampValues = addTimeStampValues;
           this.addAdditionalInfoValues = addAdditionalInfoValues;
           this.addRulesInformation = addRulesInformation;
           this.properties = properties;
           this.signaturePlacement = signaturePlacement;
           this.extendedSignaturePlacement = extendedSignaturePlacement;
           this.nodeToSign = nodeToSign;
           this.multiNodeToSign = multiNodeToSign;
           this.canonicalizationMethod = canonicalizationMethod;
           this.returnSigningTime = returnSigningTime;
           this.returnSignerIdentity = returnSignerIdentity;
           this.returnSigningDocument = returnSigningDocument;
           this.returnUpdatedSignature = returnUpdatedSignature;
           this.signatureForm = signatureForm;
           this.verifyLastSignature = verifyLastSignature;
           this.numberPdfSignature = numberPdfSignature;
           this.addSignatureKeyInfo = addSignatureKeyInfo;
           this.addEncryptedKeyInfo = addEncryptedKeyInfo;
           this.simpleXMLDSig = simpleXMLDSig;
           this.signedReferences = signedReferences;
           this.encryptionType = encryptionType;
           this.symmetricKeyInfo = symmetricKeyInfo;
           this.securityLabel = securityLabel;
           this.recipients = recipients;
           this.nodeToEncrypt = nodeToEncrypt;
           this.encryptedKeyPlacement = encryptedKeyPlacement;
           this.addRecipientInfoSuccess = addRecipientInfoSuccess;
           this.addRecipientInfoFailed = addRecipientInfoFailed;
           this.addSymmetricAlgorithm = addSymmetricAlgorithm;
           this.addThisRecipientInfo = addThisRecipientInfo;
           this.addOtherRecipientInfo = addOtherRecipientInfo;
           this.removeEncryptedKeys = removeEncryptedKeys;
           this.encryptOptionalInputs = encryptOptionalInputs;
           this.decryptOptionalInputs = decryptOptionalInputs;
           this.addSignatureForm = addSignatureForm;
           this.addNewTimeStampValues = addNewTimeStampValues;
           this.excludeSigningDocument = excludeSigningDocument;
           this.addPdfSignatureInfo = addPdfSignatureInfo;
           this.addSignatureFieldsInfo = addSignatureFieldsInfo;
           this.storeSignatureField = storeSignatureField;
           this.counterSignature = counterSignature;
           this.includeManifest = includeManifest;
           this.includeManifests = includeManifests;
           this.returnBase64XML = returnBase64XML;
           this.retentionPeriod = retentionPeriod;
           this.searchKeywords = searchKeywords;
           this.searchConditions = searchConditions;
           this.updateSignature = updateSignature;
           this.deleteArchiveMaterial = deleteArchiveMaterial;
           this.toBeVerifiedFields = toBeVerifiedFields;
           this.addSignatureAlgorithm = addSignatureAlgorithm;
           this.addSignedAttributes = addSignedAttributes;
           this.addUnsignedAttributes = addUnsignedAttributes;
           this.returnDocumentHash = returnDocumentHash;
           this.excludeChainCertificates = excludeChainCertificates;
           this.excludeSignerCertificate = excludeSignerCertificate;
           this.includeChainCertificates = includeChainCertificates;
           this.signersCertificates = signersCertificates;
           this.includeDataObjectFormat = includeDataObjectFormat;
           this.includeObject = includeObject;
           this.additionalMetadata = additionalMetadata;
           this.returnSignedDocuments = returnSignedDocuments;
           this.multiSignatureSelection = multiSignatureSelection;
           this.addSignatureType = addSignatureType;
           this._any = _any;
    }


    /**
     * Gets the servicePolicy value for this OptionalInputs.
     * 
     * @return servicePolicy
     */
    public org.apache.axis.types.URI getServicePolicy() {
        return servicePolicy;
    }


    /**
     * Sets the servicePolicy value for this OptionalInputs.
     * 
     * @param servicePolicy
     */
    public void setServicePolicy(org.apache.axis.types.URI servicePolicy) {
        this.servicePolicy = servicePolicy;
    }


    /**
     * Gets the policy value for this OptionalInputs.
     * 
     * @return policy
     */
    public org.apache.axis.types.URI getPolicy() {
        return policy;
    }


    /**
     * Sets the policy value for this OptionalInputs.
     * 
     * @param policy
     */
    public void setPolicy(org.apache.axis.types.URI policy) {
        this.policy = policy;
    }


    /**
     * Gets the claimedIdentity value for this OptionalInputs.
     * 
     * @return claimedIdentity
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType getClaimedIdentity() {
        return claimedIdentity;
    }


    /**
     * Sets the claimedIdentity value for this OptionalInputs.
     * 
     * @param claimedIdentity
     */
    public void setClaimedIdentity(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType claimedIdentity) {
        this.claimedIdentity = claimedIdentity;
    }


    /**
     * Gets the language value for this OptionalInputs.
     * 
     * @return language
     */
    public org.apache.axis.types.Language getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this OptionalInputs.
     * 
     * @param language
     */
    public void setLanguage(org.apache.axis.types.Language language) {
        this.language = language;
    }


    /**
     * Gets the additionalProfile value for this OptionalInputs.
     * 
     * @return additionalProfile
     */
    public org.apache.axis.types.URI getAdditionalProfile() {
        return additionalProfile;
    }


    /**
     * Sets the additionalProfile value for this OptionalInputs.
     * 
     * @param additionalProfile
     */
    public void setAdditionalProfile(org.apache.axis.types.URI additionalProfile) {
        this.additionalProfile = additionalProfile;
    }


    /**
     * Gets the signatureType value for this OptionalInputs.
     * 
     * @return signatureType
     */
    public org.apache.axis.types.URI getSignatureType() {
        return signatureType;
    }


    /**
     * Sets the signatureType value for this OptionalInputs.
     * 
     * @param signatureType
     */
    public void setSignatureType(org.apache.axis.types.URI signatureType) {
        this.signatureType = signatureType;
    }


    /**
     * Gets the keySelector value for this OptionalInputs.
     * 
     * @return keySelector
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.KeySelector getKeySelector() {
        return keySelector;
    }


    /**
     * Sets the keySelector value for this OptionalInputs.
     * 
     * @param keySelector
     */
    public void setKeySelector(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.KeySelector keySelector) {
        this.keySelector = keySelector;
    }


    /**
     * Gets the addTimestamp value for this OptionalInputs.
     * 
     * @return addTimestamp
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AddTimestamp getAddTimestamp() {
        return addTimestamp;
    }


    /**
     * Sets the addTimestamp value for this OptionalInputs.
     * 
     * @param addTimestamp
     */
    public void setAddTimestamp(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AddTimestamp addTimestamp) {
        this.addTimestamp = addTimestamp;
    }


    /**
     * Gets the envelopingSignature value for this OptionalInputs.
     * 
     * @return envelopingSignature
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.EnvelopingSignature getEnvelopingSignature() {
        return envelopingSignature;
    }


    /**
     * Sets the envelopingSignature value for this OptionalInputs.
     * 
     * @param envelopingSignature
     */
    public void setEnvelopingSignature(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.EnvelopingSignature envelopingSignature) {
        this.envelopingSignature = envelopingSignature;
    }


    /**
     * Gets the signatureDigestAlgorithm value for this OptionalInputs.
     * 
     * @return signatureDigestAlgorithm
     */
    public com.safelayer.www.TWS.SignatureDigestAlgorithmType getSignatureDigestAlgorithm() {
        return signatureDigestAlgorithm;
    }


    /**
     * Sets the signatureDigestAlgorithm value for this OptionalInputs.
     * 
     * @param signatureDigestAlgorithm
     */
    public void setSignatureDigestAlgorithm(com.safelayer.www.TWS.SignatureDigestAlgorithmType signatureDigestAlgorithm) {
        this.signatureDigestAlgorithm = signatureDigestAlgorithm;
    }


    /**
     * Gets the verificationTime value for this OptionalInputs.
     * 
     * @return verificationTime
     */
    public java.util.Calendar getVerificationTime() {
        return verificationTime;
    }


    /**
     * Sets the verificationTime value for this OptionalInputs.
     * 
     * @param verificationTime
     */
    public void setVerificationTime(java.util.Calendar verificationTime) {
        this.verificationTime = verificationTime;
    }


    /**
     * Gets the addMultiSignatureResult value for this OptionalInputs.
     * 
     * @return addMultiSignatureResult
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] getAddMultiSignatureResult() {
        return addMultiSignatureResult;
    }


    /**
     * Sets the addMultiSignatureResult value for this OptionalInputs.
     * 
     * @param addMultiSignatureResult
     */
    public void setAddMultiSignatureResult(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] addMultiSignatureResult) {
        this.addMultiSignatureResult = addMultiSignatureResult;
    }


    /**
     * Gets the multiSignatureUpdating value for this OptionalInputs.
     * 
     * @return multiSignatureUpdating
     */
    public assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] getMultiSignatureUpdating() {
        return multiSignatureUpdating;
    }


    /**
     * Sets the multiSignatureUpdating value for this OptionalInputs.
     * 
     * @param multiSignatureUpdating
     */
    public void setMultiSignatureUpdating(assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[] multiSignatureUpdating) {
        this.multiSignatureUpdating = multiSignatureUpdating;
    }


    /**
     * Gets the addCertificateValues value for this OptionalInputs.
     * 
     * @return addCertificateValues
     */
    public com.safelayer.www.TWS.AddCertificateValuesType getAddCertificateValues() {
        return addCertificateValues;
    }


    /**
     * Sets the addCertificateValues value for this OptionalInputs.
     * 
     * @param addCertificateValues
     */
    public void setAddCertificateValues(com.safelayer.www.TWS.AddCertificateValuesType addCertificateValues) {
        this.addCertificateValues = addCertificateValues;
    }


    /**
     * Gets the addChainCertificateValues value for this OptionalInputs.
     * 
     * @return addChainCertificateValues
     */
    public com.safelayer.www.TWS.AddCertificateValuesType getAddChainCertificateValues() {
        return addChainCertificateValues;
    }


    /**
     * Sets the addChainCertificateValues value for this OptionalInputs.
     * 
     * @param addChainCertificateValues
     */
    public void setAddChainCertificateValues(com.safelayer.www.TWS.AddCertificateValuesType addChainCertificateValues) {
        this.addChainCertificateValues = addChainCertificateValues;
    }


    /**
     * Gets the addRevocationValues value for this OptionalInputs.
     * 
     * @return addRevocationValues
     */
    public com.safelayer.www.TWS.AddRevocationValuesType getAddRevocationValues() {
        return addRevocationValues;
    }


    /**
     * Sets the addRevocationValues value for this OptionalInputs.
     * 
     * @param addRevocationValues
     */
    public void setAddRevocationValues(com.safelayer.www.TWS.AddRevocationValuesType addRevocationValues) {
        this.addRevocationValues = addRevocationValues;
    }


    /**
     * Gets the addChainRevocationValues value for this OptionalInputs.
     * 
     * @return addChainRevocationValues
     */
    public com.safelayer.www.TWS.AddRevocationValuesType getAddChainRevocationValues() {
        return addChainRevocationValues;
    }


    /**
     * Sets the addChainRevocationValues value for this OptionalInputs.
     * 
     * @param addChainRevocationValues
     */
    public void setAddChainRevocationValues(com.safelayer.www.TWS.AddRevocationValuesType addChainRevocationValues) {
        this.addChainRevocationValues = addChainRevocationValues;
    }


    /**
     * Gets the addOtherVerifyResponses value for this OptionalInputs.
     * 
     * @return addOtherVerifyResponses
     */
    public java.lang.Object getAddOtherVerifyResponses() {
        return addOtherVerifyResponses;
    }


    /**
     * Sets the addOtherVerifyResponses value for this OptionalInputs.
     * 
     * @param addOtherVerifyResponses
     */
    public void setAddOtherVerifyResponses(java.lang.Object addOtherVerifyResponses) {
        this.addOtherVerifyResponses = addOtherVerifyResponses;
    }


    /**
     * Gets the addTimeStampValues value for this OptionalInputs.
     * 
     * @return addTimeStampValues
     */
    public com.safelayer.www.TWS.AddTimeStampValues getAddTimeStampValues() {
        return addTimeStampValues;
    }


    /**
     * Sets the addTimeStampValues value for this OptionalInputs.
     * 
     * @param addTimeStampValues
     */
    public void setAddTimeStampValues(com.safelayer.www.TWS.AddTimeStampValues addTimeStampValues) {
        this.addTimeStampValues = addTimeStampValues;
    }


    /**
     * Gets the addAdditionalInfoValues value for this OptionalInputs.
     * 
     * @return addAdditionalInfoValues
     */
    public java.lang.Object getAddAdditionalInfoValues() {
        return addAdditionalInfoValues;
    }


    /**
     * Sets the addAdditionalInfoValues value for this OptionalInputs.
     * 
     * @param addAdditionalInfoValues
     */
    public void setAddAdditionalInfoValues(java.lang.Object addAdditionalInfoValues) {
        this.addAdditionalInfoValues = addAdditionalInfoValues;
    }


    /**
     * Gets the addRulesInformation value for this OptionalInputs.
     * 
     * @return addRulesInformation
     */
    public java.lang.Object getAddRulesInformation() {
        return addRulesInformation;
    }


    /**
     * Sets the addRulesInformation value for this OptionalInputs.
     * 
     * @param addRulesInformation
     */
    public void setAddRulesInformation(java.lang.Object addRulesInformation) {
        this.addRulesInformation = addRulesInformation;
    }


    /**
     * Gets the properties value for this OptionalInputs.
     * 
     * @return properties
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Properties getProperties() {
        return properties;
    }


    /**
     * Sets the properties value for this OptionalInputs.
     * 
     * @param properties
     */
    public void setProperties(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Properties properties) {
        this.properties = properties;
    }


    /**
     * Gets the signaturePlacement value for this OptionalInputs.
     * 
     * @return signaturePlacement
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePlacement getSignaturePlacement() {
        return signaturePlacement;
    }


    /**
     * Sets the signaturePlacement value for this OptionalInputs.
     * 
     * @param signaturePlacement
     */
    public void setSignaturePlacement(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePlacement signaturePlacement) {
        this.signaturePlacement = signaturePlacement;
    }


    /**
     * Gets the extendedSignaturePlacement value for this OptionalInputs.
     * 
     * @return extendedSignaturePlacement
     */
    public com.safelayer.www.TWS.ExtendedSignaturePlacement getExtendedSignaturePlacement() {
        return extendedSignaturePlacement;
    }


    /**
     * Sets the extendedSignaturePlacement value for this OptionalInputs.
     * 
     * @param extendedSignaturePlacement
     */
    public void setExtendedSignaturePlacement(com.safelayer.www.TWS.ExtendedSignaturePlacement extendedSignaturePlacement) {
        this.extendedSignaturePlacement = extendedSignaturePlacement;
    }


    /**
     * Gets the nodeToSign value for this OptionalInputs.
     * 
     * @return nodeToSign
     */
    public com.safelayer.www.TWS.NodeToSign getNodeToSign() {
        return nodeToSign;
    }


    /**
     * Sets the nodeToSign value for this OptionalInputs.
     * 
     * @param nodeToSign
     */
    public void setNodeToSign(com.safelayer.www.TWS.NodeToSign nodeToSign) {
        this.nodeToSign = nodeToSign;
    }


    /**
     * Gets the multiNodeToSign value for this OptionalInputs.
     * 
     * @return multiNodeToSign
     */
    public com.safelayer.www.TWS.NodeToSign[] getMultiNodeToSign() {
        return multiNodeToSign;
    }


    /**
     * Sets the multiNodeToSign value for this OptionalInputs.
     * 
     * @param multiNodeToSign
     */
    public void setMultiNodeToSign(com.safelayer.www.TWS.NodeToSign[] multiNodeToSign) {
        this.multiNodeToSign = multiNodeToSign;
    }


    /**
     * Gets the canonicalizationMethod value for this OptionalInputs.
     * 
     * @return canonicalizationMethod
     */
    public com.safelayer.www.TWS.CanonicalizationMethod getCanonicalizationMethod() {
        return canonicalizationMethod;
    }


    /**
     * Sets the canonicalizationMethod value for this OptionalInputs.
     * 
     * @param canonicalizationMethod
     */
    public void setCanonicalizationMethod(com.safelayer.www.TWS.CanonicalizationMethod canonicalizationMethod) {
        this.canonicalizationMethod = canonicalizationMethod;
    }


    /**
     * Gets the returnSigningTime value for this OptionalInputs.
     * 
     * @return returnSigningTime
     */
    public java.lang.Object getReturnSigningTime() {
        return returnSigningTime;
    }


    /**
     * Sets the returnSigningTime value for this OptionalInputs.
     * 
     * @param returnSigningTime
     */
    public void setReturnSigningTime(java.lang.Object returnSigningTime) {
        this.returnSigningTime = returnSigningTime;
    }


    /**
     * Gets the returnSignerIdentity value for this OptionalInputs.
     * 
     * @return returnSignerIdentity
     */
    public java.lang.Object getReturnSignerIdentity() {
        return returnSignerIdentity;
    }


    /**
     * Sets the returnSignerIdentity value for this OptionalInputs.
     * 
     * @param returnSignerIdentity
     */
    public void setReturnSignerIdentity(java.lang.Object returnSignerIdentity) {
        this.returnSignerIdentity = returnSignerIdentity;
    }


    /**
     * Gets the returnSigningDocument value for this OptionalInputs.
     * 
     * @return returnSigningDocument
     */
    public java.lang.Object getReturnSigningDocument() {
        return returnSigningDocument;
    }


    /**
     * Sets the returnSigningDocument value for this OptionalInputs.
     * 
     * @param returnSigningDocument
     */
    public void setReturnSigningDocument(java.lang.Object returnSigningDocument) {
        this.returnSigningDocument = returnSigningDocument;
    }


    /**
     * Gets the returnUpdatedSignature value for this OptionalInputs.
     * 
     * @return returnUpdatedSignature
     */
    public org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.ReturnUpdatedSignature getReturnUpdatedSignature() {
        return returnUpdatedSignature;
    }


    /**
     * Sets the returnUpdatedSignature value for this OptionalInputs.
     * 
     * @param returnUpdatedSignature
     */
    public void setReturnUpdatedSignature(org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.ReturnUpdatedSignature returnUpdatedSignature) {
        this.returnUpdatedSignature = returnUpdatedSignature;
    }


    /**
     * Gets the signatureForm value for this OptionalInputs.
     * 
     * @return signatureForm
     */
    public com.safelayer.www.TWS.SignatureFormType getSignatureForm() {
        return signatureForm;
    }


    /**
     * Sets the signatureForm value for this OptionalInputs.
     * 
     * @param signatureForm
     */
    public void setSignatureForm(com.safelayer.www.TWS.SignatureFormType signatureForm) {
        this.signatureForm = signatureForm;
    }


    /**
     * Gets the verifyLastSignature value for this OptionalInputs.
     * 
     * @return verifyLastSignature
     */
    public java.lang.Object getVerifyLastSignature() {
        return verifyLastSignature;
    }


    /**
     * Sets the verifyLastSignature value for this OptionalInputs.
     * 
     * @param verifyLastSignature
     */
    public void setVerifyLastSignature(java.lang.Object verifyLastSignature) {
        this.verifyLastSignature = verifyLastSignature;
    }


    /**
     * Gets the numberPdfSignature value for this OptionalInputs.
     * 
     * @return numberPdfSignature
     */
    public java.math.BigInteger getNumberPdfSignature() {
        return numberPdfSignature;
    }


    /**
     * Sets the numberPdfSignature value for this OptionalInputs.
     * 
     * @param numberPdfSignature
     */
    public void setNumberPdfSignature(java.math.BigInteger numberPdfSignature) {
        this.numberPdfSignature = numberPdfSignature;
    }


    /**
     * Gets the addSignatureKeyInfo value for this OptionalInputs.
     * 
     * @return addSignatureKeyInfo
     */
    public com.safelayer.www.TWS.KeyInfoType[] getAddSignatureKeyInfo() {
        return addSignatureKeyInfo;
    }


    /**
     * Sets the addSignatureKeyInfo value for this OptionalInputs.
     * 
     * @param addSignatureKeyInfo
     */
    public void setAddSignatureKeyInfo(com.safelayer.www.TWS.KeyInfoType[] addSignatureKeyInfo) {
        this.addSignatureKeyInfo = addSignatureKeyInfo;
    }


    /**
     * Gets the addEncryptedKeyInfo value for this OptionalInputs.
     * 
     * @return addEncryptedKeyInfo
     */
    public com.safelayer.www.TWS.KeyInfoType[] getAddEncryptedKeyInfo() {
        return addEncryptedKeyInfo;
    }


    /**
     * Sets the addEncryptedKeyInfo value for this OptionalInputs.
     * 
     * @param addEncryptedKeyInfo
     */
    public void setAddEncryptedKeyInfo(com.safelayer.www.TWS.KeyInfoType[] addEncryptedKeyInfo) {
        this.addEncryptedKeyInfo = addEncryptedKeyInfo;
    }


    /**
     * Gets the simpleXMLDSig value for this OptionalInputs.
     * 
     * @return simpleXMLDSig
     */
    public java.lang.Object getSimpleXMLDSig() {
        return simpleXMLDSig;
    }


    /**
     * Sets the simpleXMLDSig value for this OptionalInputs.
     * 
     * @param simpleXMLDSig
     */
    public void setSimpleXMLDSig(java.lang.Object simpleXMLDSig) {
        this.simpleXMLDSig = simpleXMLDSig;
    }


    /**
     * Gets the signedReferences value for this OptionalInputs.
     * 
     * @return signedReferences
     */
    public com.safelayer.www.TWS.SignedReferences getSignedReferences() {
        return signedReferences;
    }


    /**
     * Sets the signedReferences value for this OptionalInputs.
     * 
     * @param signedReferences
     */
    public void setSignedReferences(com.safelayer.www.TWS.SignedReferences signedReferences) {
        this.signedReferences = signedReferences;
    }


    /**
     * Gets the encryptionType value for this OptionalInputs.
     * 
     * @return encryptionType
     */
    public com.safelayer.www.TWS.EncryptionType getEncryptionType() {
        return encryptionType;
    }


    /**
     * Sets the encryptionType value for this OptionalInputs.
     * 
     * @param encryptionType
     */
    public void setEncryptionType(com.safelayer.www.TWS.EncryptionType encryptionType) {
        this.encryptionType = encryptionType;
    }


    /**
     * Gets the symmetricKeyInfo value for this OptionalInputs.
     * 
     * @return symmetricKeyInfo
     */
    public com.safelayer.www.TWS.SymmetricKeyInfo getSymmetricKeyInfo() {
        return symmetricKeyInfo;
    }


    /**
     * Sets the symmetricKeyInfo value for this OptionalInputs.
     * 
     * @param symmetricKeyInfo
     */
    public void setSymmetricKeyInfo(com.safelayer.www.TWS.SymmetricKeyInfo symmetricKeyInfo) {
        this.symmetricKeyInfo = symmetricKeyInfo;
    }


    /**
     * Gets the securityLabel value for this OptionalInputs.
     * 
     * @return securityLabel
     */
    public java.lang.String getSecurityLabel() {
        return securityLabel;
    }


    /**
     * Sets the securityLabel value for this OptionalInputs.
     * 
     * @param securityLabel
     */
    public void setSecurityLabel(java.lang.String securityLabel) {
        this.securityLabel = securityLabel;
    }


    /**
     * Gets the recipients value for this OptionalInputs.
     * 
     * @return recipients
     */
    public com.safelayer.www.TWS.RecipientType[] getRecipients() {
        return recipients;
    }


    /**
     * Sets the recipients value for this OptionalInputs.
     * 
     * @param recipients
     */
    public void setRecipients(com.safelayer.www.TWS.RecipientType[] recipients) {
        this.recipients = recipients;
    }


    /**
     * Gets the nodeToEncrypt value for this OptionalInputs.
     * 
     * @return nodeToEncrypt
     */
    public com.safelayer.www.TWS.NodeToEncrypt getNodeToEncrypt() {
        return nodeToEncrypt;
    }


    /**
     * Sets the nodeToEncrypt value for this OptionalInputs.
     * 
     * @param nodeToEncrypt
     */
    public void setNodeToEncrypt(com.safelayer.www.TWS.NodeToEncrypt nodeToEncrypt) {
        this.nodeToEncrypt = nodeToEncrypt;
    }


    /**
     * Gets the encryptedKeyPlacement value for this OptionalInputs.
     * 
     * @return encryptedKeyPlacement
     */
    public com.safelayer.www.TWS.EncryptedKeyPlacement getEncryptedKeyPlacement() {
        return encryptedKeyPlacement;
    }


    /**
     * Sets the encryptedKeyPlacement value for this OptionalInputs.
     * 
     * @param encryptedKeyPlacement
     */
    public void setEncryptedKeyPlacement(com.safelayer.www.TWS.EncryptedKeyPlacement encryptedKeyPlacement) {
        this.encryptedKeyPlacement = encryptedKeyPlacement;
    }


    /**
     * Gets the addRecipientInfoSuccess value for this OptionalInputs.
     * 
     * @return addRecipientInfoSuccess
     */
    public java.lang.Object getAddRecipientInfoSuccess() {
        return addRecipientInfoSuccess;
    }


    /**
     * Sets the addRecipientInfoSuccess value for this OptionalInputs.
     * 
     * @param addRecipientInfoSuccess
     */
    public void setAddRecipientInfoSuccess(java.lang.Object addRecipientInfoSuccess) {
        this.addRecipientInfoSuccess = addRecipientInfoSuccess;
    }


    /**
     * Gets the addRecipientInfoFailed value for this OptionalInputs.
     * 
     * @return addRecipientInfoFailed
     */
    public java.lang.Object getAddRecipientInfoFailed() {
        return addRecipientInfoFailed;
    }


    /**
     * Sets the addRecipientInfoFailed value for this OptionalInputs.
     * 
     * @param addRecipientInfoFailed
     */
    public void setAddRecipientInfoFailed(java.lang.Object addRecipientInfoFailed) {
        this.addRecipientInfoFailed = addRecipientInfoFailed;
    }


    /**
     * Gets the addSymmetricAlgorithm value for this OptionalInputs.
     * 
     * @return addSymmetricAlgorithm
     */
    public java.lang.Object getAddSymmetricAlgorithm() {
        return addSymmetricAlgorithm;
    }


    /**
     * Sets the addSymmetricAlgorithm value for this OptionalInputs.
     * 
     * @param addSymmetricAlgorithm
     */
    public void setAddSymmetricAlgorithm(java.lang.Object addSymmetricAlgorithm) {
        this.addSymmetricAlgorithm = addSymmetricAlgorithm;
    }


    /**
     * Gets the addThisRecipientInfo value for this OptionalInputs.
     * 
     * @return addThisRecipientInfo
     */
    public java.lang.Object getAddThisRecipientInfo() {
        return addThisRecipientInfo;
    }


    /**
     * Sets the addThisRecipientInfo value for this OptionalInputs.
     * 
     * @param addThisRecipientInfo
     */
    public void setAddThisRecipientInfo(java.lang.Object addThisRecipientInfo) {
        this.addThisRecipientInfo = addThisRecipientInfo;
    }


    /**
     * Gets the addOtherRecipientInfo value for this OptionalInputs.
     * 
     * @return addOtherRecipientInfo
     */
    public java.lang.Object getAddOtherRecipientInfo() {
        return addOtherRecipientInfo;
    }


    /**
     * Sets the addOtherRecipientInfo value for this OptionalInputs.
     * 
     * @param addOtherRecipientInfo
     */
    public void setAddOtherRecipientInfo(java.lang.Object addOtherRecipientInfo) {
        this.addOtherRecipientInfo = addOtherRecipientInfo;
    }


    /**
     * Gets the removeEncryptedKeys value for this OptionalInputs.
     * 
     * @return removeEncryptedKeys
     */
    public java.lang.Object getRemoveEncryptedKeys() {
        return removeEncryptedKeys;
    }


    /**
     * Sets the removeEncryptedKeys value for this OptionalInputs.
     * 
     * @param removeEncryptedKeys
     */
    public void setRemoveEncryptedKeys(java.lang.Object removeEncryptedKeys) {
        this.removeEncryptedKeys = removeEncryptedKeys;
    }


    /**
     * Gets the encryptOptionalInputs value for this OptionalInputs.
     * 
     * @return encryptOptionalInputs
     */
    public com.safelayer.www.TWS.EncryptOptionalInputs getEncryptOptionalInputs() {
        return encryptOptionalInputs;
    }


    /**
     * Sets the encryptOptionalInputs value for this OptionalInputs.
     * 
     * @param encryptOptionalInputs
     */
    public void setEncryptOptionalInputs(com.safelayer.www.TWS.EncryptOptionalInputs encryptOptionalInputs) {
        this.encryptOptionalInputs = encryptOptionalInputs;
    }


    /**
     * Gets the decryptOptionalInputs value for this OptionalInputs.
     * 
     * @return decryptOptionalInputs
     */
    public com.safelayer.www.TWS.DecryptOptionalInputs getDecryptOptionalInputs() {
        return decryptOptionalInputs;
    }


    /**
     * Sets the decryptOptionalInputs value for this OptionalInputs.
     * 
     * @param decryptOptionalInputs
     */
    public void setDecryptOptionalInputs(com.safelayer.www.TWS.DecryptOptionalInputs decryptOptionalInputs) {
        this.decryptOptionalInputs = decryptOptionalInputs;
    }


    /**
     * Gets the addSignatureForm value for this OptionalInputs.
     * 
     * @return addSignatureForm
     */
    public java.lang.Object getAddSignatureForm() {
        return addSignatureForm;
    }


    /**
     * Sets the addSignatureForm value for this OptionalInputs.
     * 
     * @param addSignatureForm
     */
    public void setAddSignatureForm(java.lang.Object addSignatureForm) {
        this.addSignatureForm = addSignatureForm;
    }


    /**
     * Gets the addNewTimeStampValues value for this OptionalInputs.
     * 
     * @return addNewTimeStampValues
     */
    public java.lang.Object getAddNewTimeStampValues() {
        return addNewTimeStampValues;
    }


    /**
     * Sets the addNewTimeStampValues value for this OptionalInputs.
     * 
     * @param addNewTimeStampValues
     */
    public void setAddNewTimeStampValues(java.lang.Object addNewTimeStampValues) {
        this.addNewTimeStampValues = addNewTimeStampValues;
    }


    /**
     * Gets the excludeSigningDocument value for this OptionalInputs.
     * 
     * @return excludeSigningDocument
     */
    public java.lang.Object getExcludeSigningDocument() {
        return excludeSigningDocument;
    }


    /**
     * Sets the excludeSigningDocument value for this OptionalInputs.
     * 
     * @param excludeSigningDocument
     */
    public void setExcludeSigningDocument(java.lang.Object excludeSigningDocument) {
        this.excludeSigningDocument = excludeSigningDocument;
    }


    /**
     * Gets the addPdfSignatureInfo value for this OptionalInputs.
     * 
     * @return addPdfSignatureInfo
     */
    public java.lang.Object getAddPdfSignatureInfo() {
        return addPdfSignatureInfo;
    }


    /**
     * Sets the addPdfSignatureInfo value for this OptionalInputs.
     * 
     * @param addPdfSignatureInfo
     */
    public void setAddPdfSignatureInfo(java.lang.Object addPdfSignatureInfo) {
        this.addPdfSignatureInfo = addPdfSignatureInfo;
    }


    /**
     * Gets the addSignatureFieldsInfo value for this OptionalInputs.
     * 
     * @return addSignatureFieldsInfo
     */
    public java.lang.Object getAddSignatureFieldsInfo() {
        return addSignatureFieldsInfo;
    }


    /**
     * Sets the addSignatureFieldsInfo value for this OptionalInputs.
     * 
     * @param addSignatureFieldsInfo
     */
    public void setAddSignatureFieldsInfo(java.lang.Object addSignatureFieldsInfo) {
        this.addSignatureFieldsInfo = addSignatureFieldsInfo;
    }


    /**
     * Gets the storeSignatureField value for this OptionalInputs.
     * 
     * @return storeSignatureField
     */
    public com.safelayer.www.TWS.StoreSignatureField getStoreSignatureField() {
        return storeSignatureField;
    }


    /**
     * Sets the storeSignatureField value for this OptionalInputs.
     * 
     * @param storeSignatureField
     */
    public void setStoreSignatureField(com.safelayer.www.TWS.StoreSignatureField storeSignatureField) {
        this.storeSignatureField = storeSignatureField;
    }


    /**
     * Gets the counterSignature value for this OptionalInputs.
     * 
     * @return counterSignature
     */
    public com.safelayer.www.TWS.CounterSignature getCounterSignature() {
        return counterSignature;
    }


    /**
     * Sets the counterSignature value for this OptionalInputs.
     * 
     * @param counterSignature
     */
    public void setCounterSignature(com.safelayer.www.TWS.CounterSignature counterSignature) {
        this.counterSignature = counterSignature;
    }


    /**
     * Gets the includeManifest value for this OptionalInputs.
     * 
     * @return includeManifest
     */
    public com.safelayer.www.TWS.IncludeManifest getIncludeManifest() {
        return includeManifest;
    }


    /**
     * Sets the includeManifest value for this OptionalInputs.
     * 
     * @param includeManifest
     */
    public void setIncludeManifest(com.safelayer.www.TWS.IncludeManifest includeManifest) {
        this.includeManifest = includeManifest;
    }


    /**
     * Gets the includeManifests value for this OptionalInputs.
     * 
     * @return includeManifests
     */
    public com.safelayer.www.TWS.IncludeManifests getIncludeManifests() {
        return includeManifests;
    }


    /**
     * Sets the includeManifests value for this OptionalInputs.
     * 
     * @param includeManifests
     */
    public void setIncludeManifests(com.safelayer.www.TWS.IncludeManifests includeManifests) {
        this.includeManifests = includeManifests;
    }


    /**
     * Gets the returnBase64XML value for this OptionalInputs.
     * 
     * @return returnBase64XML
     */
    public java.lang.Object getReturnBase64XML() {
        return returnBase64XML;
    }


    /**
     * Sets the returnBase64XML value for this OptionalInputs.
     * 
     * @param returnBase64XML
     */
    public void setReturnBase64XML(java.lang.Object returnBase64XML) {
        this.returnBase64XML = returnBase64XML;
    }


    /**
     * Gets the retentionPeriod value for this OptionalInputs.
     * 
     * @return retentionPeriod
     */
    public java.lang.String getRetentionPeriod() {
        return retentionPeriod;
    }


    /**
     * Sets the retentionPeriod value for this OptionalInputs.
     * 
     * @param retentionPeriod
     */
    public void setRetentionPeriod(java.lang.String retentionPeriod) {
        this.retentionPeriod = retentionPeriod;
    }


    /**
     * Gets the searchKeywords value for this OptionalInputs.
     * 
     * @return searchKeywords
     */
    public java.lang.String[] getSearchKeywords() {
        return searchKeywords;
    }


    /**
     * Sets the searchKeywords value for this OptionalInputs.
     * 
     * @param searchKeywords
     */
    public void setSearchKeywords(java.lang.String[] searchKeywords) {
        this.searchKeywords = searchKeywords;
    }


    /**
     * Gets the searchConditions value for this OptionalInputs.
     * 
     * @return searchConditions
     */
    public com.safelayer.www.TWS.SearchConditions getSearchConditions() {
        return searchConditions;
    }


    /**
     * Sets the searchConditions value for this OptionalInputs.
     * 
     * @param searchConditions
     */
    public void setSearchConditions(com.safelayer.www.TWS.SearchConditions searchConditions) {
        this.searchConditions = searchConditions;
    }


    /**
     * Gets the updateSignature value for this OptionalInputs.
     * 
     * @return updateSignature
     */
    public com.safelayer.www.TWS.UpdateSignature getUpdateSignature() {
        return updateSignature;
    }


    /**
     * Sets the updateSignature value for this OptionalInputs.
     * 
     * @param updateSignature
     */
    public void setUpdateSignature(com.safelayer.www.TWS.UpdateSignature updateSignature) {
        this.updateSignature = updateSignature;
    }


    /**
     * Gets the deleteArchiveMaterial value for this OptionalInputs.
     * 
     * @return deleteArchiveMaterial
     */
    public com.safelayer.www.TWS.DeleteArchiveMaterial getDeleteArchiveMaterial() {
        return deleteArchiveMaterial;
    }


    /**
     * Sets the deleteArchiveMaterial value for this OptionalInputs.
     * 
     * @param deleteArchiveMaterial
     */
    public void setDeleteArchiveMaterial(com.safelayer.www.TWS.DeleteArchiveMaterial deleteArchiveMaterial) {
        this.deleteArchiveMaterial = deleteArchiveMaterial;
    }


    /**
     * Gets the toBeVerifiedFields value for this OptionalInputs.
     * 
     * @return toBeVerifiedFields
     */
    public com.safelayer.www.TWS.PDFFieldType[] getToBeVerifiedFields() {
        return toBeVerifiedFields;
    }


    /**
     * Sets the toBeVerifiedFields value for this OptionalInputs.
     * 
     * @param toBeVerifiedFields
     */
    public void setToBeVerifiedFields(com.safelayer.www.TWS.PDFFieldType[] toBeVerifiedFields) {
        this.toBeVerifiedFields = toBeVerifiedFields;
    }


    /**
     * Gets the addSignatureAlgorithm value for this OptionalInputs.
     * 
     * @return addSignatureAlgorithm
     */
    public com.safelayer.www.TWS.AddSignatureAlgorithm getAddSignatureAlgorithm() {
        return addSignatureAlgorithm;
    }


    /**
     * Sets the addSignatureAlgorithm value for this OptionalInputs.
     * 
     * @param addSignatureAlgorithm
     */
    public void setAddSignatureAlgorithm(com.safelayer.www.TWS.AddSignatureAlgorithm addSignatureAlgorithm) {
        this.addSignatureAlgorithm = addSignatureAlgorithm;
    }


    /**
     * Gets the addSignedAttributes value for this OptionalInputs.
     * 
     * @return addSignedAttributes
     */
    public com.safelayer.www.TWS.AddSignedAttributes getAddSignedAttributes() {
        return addSignedAttributes;
    }


    /**
     * Sets the addSignedAttributes value for this OptionalInputs.
     * 
     * @param addSignedAttributes
     */
    public void setAddSignedAttributes(com.safelayer.www.TWS.AddSignedAttributes addSignedAttributes) {
        this.addSignedAttributes = addSignedAttributes;
    }


    /**
     * Gets the addUnsignedAttributes value for this OptionalInputs.
     * 
     * @return addUnsignedAttributes
     */
    public com.safelayer.www.TWS.AddUnsignedAttributes getAddUnsignedAttributes() {
        return addUnsignedAttributes;
    }


    /**
     * Sets the addUnsignedAttributes value for this OptionalInputs.
     * 
     * @param addUnsignedAttributes
     */
    public void setAddUnsignedAttributes(com.safelayer.www.TWS.AddUnsignedAttributes addUnsignedAttributes) {
        this.addUnsignedAttributes = addUnsignedAttributes;
    }


    /**
     * Gets the returnDocumentHash value for this OptionalInputs.
     * 
     * @return returnDocumentHash
     */
    public com.safelayer.www.TWS.ReturnDocumentHash getReturnDocumentHash() {
        return returnDocumentHash;
    }


    /**
     * Sets the returnDocumentHash value for this OptionalInputs.
     * 
     * @param returnDocumentHash
     */
    public void setReturnDocumentHash(com.safelayer.www.TWS.ReturnDocumentHash returnDocumentHash) {
        this.returnDocumentHash = returnDocumentHash;
    }


    /**
     * Gets the excludeChainCertificates value for this OptionalInputs.
     * 
     * @return excludeChainCertificates
     */
    public com.safelayer.www.TWS.ExcludeChainCertificates getExcludeChainCertificates() {
        return excludeChainCertificates;
    }


    /**
     * Sets the excludeChainCertificates value for this OptionalInputs.
     * 
     * @param excludeChainCertificates
     */
    public void setExcludeChainCertificates(com.safelayer.www.TWS.ExcludeChainCertificates excludeChainCertificates) {
        this.excludeChainCertificates = excludeChainCertificates;
    }


    /**
     * Gets the excludeSignerCertificate value for this OptionalInputs.
     * 
     * @return excludeSignerCertificate
     */
    public com.safelayer.www.TWS.ExcludeSignerCertificate getExcludeSignerCertificate() {
        return excludeSignerCertificate;
    }


    /**
     * Sets the excludeSignerCertificate value for this OptionalInputs.
     * 
     * @param excludeSignerCertificate
     */
    public void setExcludeSignerCertificate(com.safelayer.www.TWS.ExcludeSignerCertificate excludeSignerCertificate) {
        this.excludeSignerCertificate = excludeSignerCertificate;
    }


    /**
     * Gets the includeChainCertificates value for this OptionalInputs.
     * 
     * @return includeChainCertificates
     */
    public com.safelayer.www.TWS.IncludeChainCertificates getIncludeChainCertificates() {
        return includeChainCertificates;
    }


    /**
     * Sets the includeChainCertificates value for this OptionalInputs.
     * 
     * @param includeChainCertificates
     */
    public void setIncludeChainCertificates(com.safelayer.www.TWS.IncludeChainCertificates includeChainCertificates) {
        this.includeChainCertificates = includeChainCertificates;
    }


    /**
     * Gets the signersCertificates value for this OptionalInputs.
     * 
     * @return signersCertificates
     */
    public org.w3.www._2000._09.xmldsig.KeyInfoType[] getSignersCertificates() {
        return signersCertificates;
    }


    /**
     * Sets the signersCertificates value for this OptionalInputs.
     * 
     * @param signersCertificates
     */
    public void setSignersCertificates(org.w3.www._2000._09.xmldsig.KeyInfoType[] signersCertificates) {
        this.signersCertificates = signersCertificates;
    }


    /**
     * Gets the includeDataObjectFormat value for this OptionalInputs.
     * 
     * @return includeDataObjectFormat
     */
    public com.safelayer.www.TWS.IncludeDataObjectFormat getIncludeDataObjectFormat() {
        return includeDataObjectFormat;
    }


    /**
     * Sets the includeDataObjectFormat value for this OptionalInputs.
     * 
     * @param includeDataObjectFormat
     */
    public void setIncludeDataObjectFormat(com.safelayer.www.TWS.IncludeDataObjectFormat includeDataObjectFormat) {
        this.includeDataObjectFormat = includeDataObjectFormat;
    }


    /**
     * Gets the includeObject value for this OptionalInputs.
     * 
     * @return includeObject
     */
    public com.safelayer.www.TWS.IncludeObject[] getIncludeObject() {
        return includeObject;
    }


    /**
     * Sets the includeObject value for this OptionalInputs.
     * 
     * @param includeObject
     */
    public void setIncludeObject(com.safelayer.www.TWS.IncludeObject[] includeObject) {
        this.includeObject = includeObject;
    }

    public com.safelayer.www.TWS.IncludeObject getIncludeObject(int i) {
        return this.includeObject[i];
    }

    public void setIncludeObject(int i, com.safelayer.www.TWS.IncludeObject _value) {
        this.includeObject[i] = _value;
    }


    /**
     * Gets the additionalMetadata value for this OptionalInputs.
     * 
     * @return additionalMetadata
     */
    public com.safelayer.www.TWS.CustomMetadata[] getAdditionalMetadata() {
        return additionalMetadata;
    }


    /**
     * Sets the additionalMetadata value for this OptionalInputs.
     * 
     * @param additionalMetadata
     */
    public void setAdditionalMetadata(com.safelayer.www.TWS.CustomMetadata[] additionalMetadata) {
        this.additionalMetadata = additionalMetadata;
    }


    /**
     * Gets the returnSignedDocuments value for this OptionalInputs.
     * 
     * @return returnSignedDocuments
     */
    public com.safelayer.www.TWS.ReturnSignedDocuments getReturnSignedDocuments() {
        return returnSignedDocuments;
    }


    /**
     * Sets the returnSignedDocuments value for this OptionalInputs.
     * 
     * @param returnSignedDocuments
     */
    public void setReturnSignedDocuments(com.safelayer.www.TWS.ReturnSignedDocuments returnSignedDocuments) {
        this.returnSignedDocuments = returnSignedDocuments;
    }


    /**
     * Gets the multiSignatureSelection value for this OptionalInputs.
     * 
     * @return multiSignatureSelection
     */
    public com.safelayer.www.TWS.MultiSignatureSelectionSignatureSelection[] getMultiSignatureSelection() {
        return multiSignatureSelection;
    }


    /**
     * Sets the multiSignatureSelection value for this OptionalInputs.
     * 
     * @param multiSignatureSelection
     */
    public void setMultiSignatureSelection(com.safelayer.www.TWS.MultiSignatureSelectionSignatureSelection[] multiSignatureSelection) {
        this.multiSignatureSelection = multiSignatureSelection;
    }


    /**
     * Gets the addSignatureType value for this OptionalInputs.
     * 
     * @return addSignatureType
     */
    public com.safelayer.www.TWS.AddSignatureType getAddSignatureType() {
        return addSignatureType;
    }


    /**
     * Sets the addSignatureType value for this OptionalInputs.
     * 
     * @param addSignatureType
     */
    public void setAddSignatureType(com.safelayer.www.TWS.AddSignatureType addSignatureType) {
        this.addSignatureType = addSignatureType;
    }


    /**
     * Gets the _any value for this OptionalInputs.
     * 
     * @return _any
     */
    public org.apache.axis.message.MessageElement [] get_any() {
        return _any;
    }


    /**
     * Sets the _any value for this OptionalInputs.
     * 
     * @param _any
     */
    public void set_any(org.apache.axis.message.MessageElement [] _any) {
        this._any = _any;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof OptionalInputs)) return false;
        OptionalInputs other = (OptionalInputs) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.servicePolicy==null && other.getServicePolicy()==null) || 
             (this.servicePolicy!=null &&
              this.servicePolicy.equals(other.getServicePolicy()))) &&
            ((this.policy==null && other.getPolicy()==null) || 
             (this.policy!=null &&
              this.policy.equals(other.getPolicy()))) &&
            ((this.claimedIdentity==null && other.getClaimedIdentity()==null) || 
             (this.claimedIdentity!=null &&
              this.claimedIdentity.equals(other.getClaimedIdentity()))) &&
            ((this.language==null && other.getLanguage()==null) || 
             (this.language!=null &&
              this.language.equals(other.getLanguage()))) &&
            ((this.additionalProfile==null && other.getAdditionalProfile()==null) || 
             (this.additionalProfile!=null &&
              this.additionalProfile.equals(other.getAdditionalProfile()))) &&
            ((this.signatureType==null && other.getSignatureType()==null) || 
             (this.signatureType!=null &&
              this.signatureType.equals(other.getSignatureType()))) &&
            ((this.keySelector==null && other.getKeySelector()==null) || 
             (this.keySelector!=null &&
              this.keySelector.equals(other.getKeySelector()))) &&
            ((this.addTimestamp==null && other.getAddTimestamp()==null) || 
             (this.addTimestamp!=null &&
              this.addTimestamp.equals(other.getAddTimestamp()))) &&
            ((this.envelopingSignature==null && other.getEnvelopingSignature()==null) || 
             (this.envelopingSignature!=null &&
              this.envelopingSignature.equals(other.getEnvelopingSignature()))) &&
            ((this.signatureDigestAlgorithm==null && other.getSignatureDigestAlgorithm()==null) || 
             (this.signatureDigestAlgorithm!=null &&
              this.signatureDigestAlgorithm.equals(other.getSignatureDigestAlgorithm()))) &&
            ((this.verificationTime==null && other.getVerificationTime()==null) || 
             (this.verificationTime!=null &&
              this.verificationTime.equals(other.getVerificationTime()))) &&
            ((this.addMultiSignatureResult==null && other.getAddMultiSignatureResult()==null) || 
             (this.addMultiSignatureResult!=null &&
              java.util.Arrays.equals(this.addMultiSignatureResult, other.getAddMultiSignatureResult()))) &&
            ((this.multiSignatureUpdating==null && other.getMultiSignatureUpdating()==null) || 
             (this.multiSignatureUpdating!=null &&
              java.util.Arrays.equals(this.multiSignatureUpdating, other.getMultiSignatureUpdating()))) &&
            ((this.addCertificateValues==null && other.getAddCertificateValues()==null) || 
             (this.addCertificateValues!=null &&
              this.addCertificateValues.equals(other.getAddCertificateValues()))) &&
            ((this.addChainCertificateValues==null && other.getAddChainCertificateValues()==null) || 
             (this.addChainCertificateValues!=null &&
              this.addChainCertificateValues.equals(other.getAddChainCertificateValues()))) &&
            ((this.addRevocationValues==null && other.getAddRevocationValues()==null) || 
             (this.addRevocationValues!=null &&
              this.addRevocationValues.equals(other.getAddRevocationValues()))) &&
            ((this.addChainRevocationValues==null && other.getAddChainRevocationValues()==null) || 
             (this.addChainRevocationValues!=null &&
              this.addChainRevocationValues.equals(other.getAddChainRevocationValues()))) &&
            ((this.addOtherVerifyResponses==null && other.getAddOtherVerifyResponses()==null) || 
             (this.addOtherVerifyResponses!=null &&
              this.addOtherVerifyResponses.equals(other.getAddOtherVerifyResponses()))) &&
            ((this.addTimeStampValues==null && other.getAddTimeStampValues()==null) || 
             (this.addTimeStampValues!=null &&
              this.addTimeStampValues.equals(other.getAddTimeStampValues()))) &&
            ((this.addAdditionalInfoValues==null && other.getAddAdditionalInfoValues()==null) || 
             (this.addAdditionalInfoValues!=null &&
              this.addAdditionalInfoValues.equals(other.getAddAdditionalInfoValues()))) &&
            ((this.addRulesInformation==null && other.getAddRulesInformation()==null) || 
             (this.addRulesInformation!=null &&
              this.addRulesInformation.equals(other.getAddRulesInformation()))) &&
            ((this.properties==null && other.getProperties()==null) || 
             (this.properties!=null &&
              this.properties.equals(other.getProperties()))) &&
            ((this.signaturePlacement==null && other.getSignaturePlacement()==null) || 
             (this.signaturePlacement!=null &&
              this.signaturePlacement.equals(other.getSignaturePlacement()))) &&
            ((this.extendedSignaturePlacement==null && other.getExtendedSignaturePlacement()==null) || 
             (this.extendedSignaturePlacement!=null &&
              this.extendedSignaturePlacement.equals(other.getExtendedSignaturePlacement()))) &&
            ((this.nodeToSign==null && other.getNodeToSign()==null) || 
             (this.nodeToSign!=null &&
              this.nodeToSign.equals(other.getNodeToSign()))) &&
            ((this.multiNodeToSign==null && other.getMultiNodeToSign()==null) || 
             (this.multiNodeToSign!=null &&
              java.util.Arrays.equals(this.multiNodeToSign, other.getMultiNodeToSign()))) &&
            ((this.canonicalizationMethod==null && other.getCanonicalizationMethod()==null) || 
             (this.canonicalizationMethod!=null &&
              this.canonicalizationMethod.equals(other.getCanonicalizationMethod()))) &&
            ((this.returnSigningTime==null && other.getReturnSigningTime()==null) || 
             (this.returnSigningTime!=null &&
              this.returnSigningTime.equals(other.getReturnSigningTime()))) &&
            ((this.returnSignerIdentity==null && other.getReturnSignerIdentity()==null) || 
             (this.returnSignerIdentity!=null &&
              this.returnSignerIdentity.equals(other.getReturnSignerIdentity()))) &&
            ((this.returnSigningDocument==null && other.getReturnSigningDocument()==null) || 
             (this.returnSigningDocument!=null &&
              this.returnSigningDocument.equals(other.getReturnSigningDocument()))) &&
            ((this.returnUpdatedSignature==null && other.getReturnUpdatedSignature()==null) || 
             (this.returnUpdatedSignature!=null &&
              this.returnUpdatedSignature.equals(other.getReturnUpdatedSignature()))) &&
            ((this.signatureForm==null && other.getSignatureForm()==null) || 
             (this.signatureForm!=null &&
              this.signatureForm.equals(other.getSignatureForm()))) &&
            ((this.verifyLastSignature==null && other.getVerifyLastSignature()==null) || 
             (this.verifyLastSignature!=null &&
              this.verifyLastSignature.equals(other.getVerifyLastSignature()))) &&
            ((this.numberPdfSignature==null && other.getNumberPdfSignature()==null) || 
             (this.numberPdfSignature!=null &&
              this.numberPdfSignature.equals(other.getNumberPdfSignature()))) &&
            ((this.addSignatureKeyInfo==null && other.getAddSignatureKeyInfo()==null) || 
             (this.addSignatureKeyInfo!=null &&
              java.util.Arrays.equals(this.addSignatureKeyInfo, other.getAddSignatureKeyInfo()))) &&
            ((this.addEncryptedKeyInfo==null && other.getAddEncryptedKeyInfo()==null) || 
             (this.addEncryptedKeyInfo!=null &&
              java.util.Arrays.equals(this.addEncryptedKeyInfo, other.getAddEncryptedKeyInfo()))) &&
            ((this.simpleXMLDSig==null && other.getSimpleXMLDSig()==null) || 
             (this.simpleXMLDSig!=null &&
              this.simpleXMLDSig.equals(other.getSimpleXMLDSig()))) &&
            ((this.signedReferences==null && other.getSignedReferences()==null) || 
             (this.signedReferences!=null &&
              this.signedReferences.equals(other.getSignedReferences()))) &&
            ((this.encryptionType==null && other.getEncryptionType()==null) || 
             (this.encryptionType!=null &&
              this.encryptionType.equals(other.getEncryptionType()))) &&
            ((this.symmetricKeyInfo==null && other.getSymmetricKeyInfo()==null) || 
             (this.symmetricKeyInfo!=null &&
              this.symmetricKeyInfo.equals(other.getSymmetricKeyInfo()))) &&
            ((this.securityLabel==null && other.getSecurityLabel()==null) || 
             (this.securityLabel!=null &&
              this.securityLabel.equals(other.getSecurityLabel()))) &&
            ((this.recipients==null && other.getRecipients()==null) || 
             (this.recipients!=null &&
              java.util.Arrays.equals(this.recipients, other.getRecipients()))) &&
            ((this.nodeToEncrypt==null && other.getNodeToEncrypt()==null) || 
             (this.nodeToEncrypt!=null &&
              this.nodeToEncrypt.equals(other.getNodeToEncrypt()))) &&
            ((this.encryptedKeyPlacement==null && other.getEncryptedKeyPlacement()==null) || 
             (this.encryptedKeyPlacement!=null &&
              this.encryptedKeyPlacement.equals(other.getEncryptedKeyPlacement()))) &&
            ((this.addRecipientInfoSuccess==null && other.getAddRecipientInfoSuccess()==null) || 
             (this.addRecipientInfoSuccess!=null &&
              this.addRecipientInfoSuccess.equals(other.getAddRecipientInfoSuccess()))) &&
            ((this.addRecipientInfoFailed==null && other.getAddRecipientInfoFailed()==null) || 
             (this.addRecipientInfoFailed!=null &&
              this.addRecipientInfoFailed.equals(other.getAddRecipientInfoFailed()))) &&
            ((this.addSymmetricAlgorithm==null && other.getAddSymmetricAlgorithm()==null) || 
             (this.addSymmetricAlgorithm!=null &&
              this.addSymmetricAlgorithm.equals(other.getAddSymmetricAlgorithm()))) &&
            ((this.addThisRecipientInfo==null && other.getAddThisRecipientInfo()==null) || 
             (this.addThisRecipientInfo!=null &&
              this.addThisRecipientInfo.equals(other.getAddThisRecipientInfo()))) &&
            ((this.addOtherRecipientInfo==null && other.getAddOtherRecipientInfo()==null) || 
             (this.addOtherRecipientInfo!=null &&
              this.addOtherRecipientInfo.equals(other.getAddOtherRecipientInfo()))) &&
            ((this.removeEncryptedKeys==null && other.getRemoveEncryptedKeys()==null) || 
             (this.removeEncryptedKeys!=null &&
              this.removeEncryptedKeys.equals(other.getRemoveEncryptedKeys()))) &&
            ((this.encryptOptionalInputs==null && other.getEncryptOptionalInputs()==null) || 
             (this.encryptOptionalInputs!=null &&
              this.encryptOptionalInputs.equals(other.getEncryptOptionalInputs()))) &&
            ((this.decryptOptionalInputs==null && other.getDecryptOptionalInputs()==null) || 
             (this.decryptOptionalInputs!=null &&
              this.decryptOptionalInputs.equals(other.getDecryptOptionalInputs()))) &&
            ((this.addSignatureForm==null && other.getAddSignatureForm()==null) || 
             (this.addSignatureForm!=null &&
              this.addSignatureForm.equals(other.getAddSignatureForm()))) &&
            ((this.addNewTimeStampValues==null && other.getAddNewTimeStampValues()==null) || 
             (this.addNewTimeStampValues!=null &&
              this.addNewTimeStampValues.equals(other.getAddNewTimeStampValues()))) &&
            ((this.excludeSigningDocument==null && other.getExcludeSigningDocument()==null) || 
             (this.excludeSigningDocument!=null &&
              this.excludeSigningDocument.equals(other.getExcludeSigningDocument()))) &&
            ((this.addPdfSignatureInfo==null && other.getAddPdfSignatureInfo()==null) || 
             (this.addPdfSignatureInfo!=null &&
              this.addPdfSignatureInfo.equals(other.getAddPdfSignatureInfo()))) &&
            ((this.addSignatureFieldsInfo==null && other.getAddSignatureFieldsInfo()==null) || 
             (this.addSignatureFieldsInfo!=null &&
              this.addSignatureFieldsInfo.equals(other.getAddSignatureFieldsInfo()))) &&
            ((this.storeSignatureField==null && other.getStoreSignatureField()==null) || 
             (this.storeSignatureField!=null &&
              this.storeSignatureField.equals(other.getStoreSignatureField()))) &&
            ((this.counterSignature==null && other.getCounterSignature()==null) || 
             (this.counterSignature!=null &&
              this.counterSignature.equals(other.getCounterSignature()))) &&
            ((this.includeManifest==null && other.getIncludeManifest()==null) || 
             (this.includeManifest!=null &&
              this.includeManifest.equals(other.getIncludeManifest()))) &&
            ((this.includeManifests==null && other.getIncludeManifests()==null) || 
             (this.includeManifests!=null &&
              this.includeManifests.equals(other.getIncludeManifests()))) &&
            ((this.returnBase64XML==null && other.getReturnBase64XML()==null) || 
             (this.returnBase64XML!=null &&
              this.returnBase64XML.equals(other.getReturnBase64XML()))) &&
            ((this.retentionPeriod==null && other.getRetentionPeriod()==null) || 
             (this.retentionPeriod!=null &&
              this.retentionPeriod.equals(other.getRetentionPeriod()))) &&
            ((this.searchKeywords==null && other.getSearchKeywords()==null) || 
             (this.searchKeywords!=null &&
              java.util.Arrays.equals(this.searchKeywords, other.getSearchKeywords()))) &&
            ((this.searchConditions==null && other.getSearchConditions()==null) || 
             (this.searchConditions!=null &&
              this.searchConditions.equals(other.getSearchConditions()))) &&
            ((this.updateSignature==null && other.getUpdateSignature()==null) || 
             (this.updateSignature!=null &&
              this.updateSignature.equals(other.getUpdateSignature()))) &&
            ((this.deleteArchiveMaterial==null && other.getDeleteArchiveMaterial()==null) || 
             (this.deleteArchiveMaterial!=null &&
              this.deleteArchiveMaterial.equals(other.getDeleteArchiveMaterial()))) &&
            ((this.toBeVerifiedFields==null && other.getToBeVerifiedFields()==null) || 
             (this.toBeVerifiedFields!=null &&
              java.util.Arrays.equals(this.toBeVerifiedFields, other.getToBeVerifiedFields()))) &&
            ((this.addSignatureAlgorithm==null && other.getAddSignatureAlgorithm()==null) || 
             (this.addSignatureAlgorithm!=null &&
              this.addSignatureAlgorithm.equals(other.getAddSignatureAlgorithm()))) &&
            ((this.addSignedAttributes==null && other.getAddSignedAttributes()==null) || 
             (this.addSignedAttributes!=null &&
              this.addSignedAttributes.equals(other.getAddSignedAttributes()))) &&
            ((this.addUnsignedAttributes==null && other.getAddUnsignedAttributes()==null) || 
             (this.addUnsignedAttributes!=null &&
              this.addUnsignedAttributes.equals(other.getAddUnsignedAttributes()))) &&
            ((this.returnDocumentHash==null && other.getReturnDocumentHash()==null) || 
             (this.returnDocumentHash!=null &&
              this.returnDocumentHash.equals(other.getReturnDocumentHash()))) &&
            ((this.excludeChainCertificates==null && other.getExcludeChainCertificates()==null) || 
             (this.excludeChainCertificates!=null &&
              this.excludeChainCertificates.equals(other.getExcludeChainCertificates()))) &&
            ((this.excludeSignerCertificate==null && other.getExcludeSignerCertificate()==null) || 
             (this.excludeSignerCertificate!=null &&
              this.excludeSignerCertificate.equals(other.getExcludeSignerCertificate()))) &&
            ((this.includeChainCertificates==null && other.getIncludeChainCertificates()==null) || 
             (this.includeChainCertificates!=null &&
              this.includeChainCertificates.equals(other.getIncludeChainCertificates()))) &&
            ((this.signersCertificates==null && other.getSignersCertificates()==null) || 
             (this.signersCertificates!=null &&
              java.util.Arrays.equals(this.signersCertificates, other.getSignersCertificates()))) &&
            ((this.includeDataObjectFormat==null && other.getIncludeDataObjectFormat()==null) || 
             (this.includeDataObjectFormat!=null &&
              this.includeDataObjectFormat.equals(other.getIncludeDataObjectFormat()))) &&
            ((this.includeObject==null && other.getIncludeObject()==null) || 
             (this.includeObject!=null &&
              java.util.Arrays.equals(this.includeObject, other.getIncludeObject()))) &&
            ((this.additionalMetadata==null && other.getAdditionalMetadata()==null) || 
             (this.additionalMetadata!=null &&
              java.util.Arrays.equals(this.additionalMetadata, other.getAdditionalMetadata()))) &&
            ((this.returnSignedDocuments==null && other.getReturnSignedDocuments()==null) || 
             (this.returnSignedDocuments!=null &&
              this.returnSignedDocuments.equals(other.getReturnSignedDocuments()))) &&
            ((this.multiSignatureSelection==null && other.getMultiSignatureSelection()==null) || 
             (this.multiSignatureSelection!=null &&
              java.util.Arrays.equals(this.multiSignatureSelection, other.getMultiSignatureSelection()))) &&
            ((this.addSignatureType==null && other.getAddSignatureType()==null) || 
             (this.addSignatureType!=null &&
              this.addSignatureType.equals(other.getAddSignatureType()))) &&
            ((this._any==null && other.get_any()==null) || 
             (this._any!=null &&
              java.util.Arrays.equals(this._any, other.get_any())));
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
        if (getServicePolicy() != null) {
            _hashCode += getServicePolicy().hashCode();
        }
        if (getPolicy() != null) {
            _hashCode += getPolicy().hashCode();
        }
        if (getClaimedIdentity() != null) {
            _hashCode += getClaimedIdentity().hashCode();
        }
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
        }
        if (getAdditionalProfile() != null) {
            _hashCode += getAdditionalProfile().hashCode();
        }
        if (getSignatureType() != null) {
            _hashCode += getSignatureType().hashCode();
        }
        if (getKeySelector() != null) {
            _hashCode += getKeySelector().hashCode();
        }
        if (getAddTimestamp() != null) {
            _hashCode += getAddTimestamp().hashCode();
        }
        if (getEnvelopingSignature() != null) {
            _hashCode += getEnvelopingSignature().hashCode();
        }
        if (getSignatureDigestAlgorithm() != null) {
            _hashCode += getSignatureDigestAlgorithm().hashCode();
        }
        if (getVerificationTime() != null) {
            _hashCode += getVerificationTime().hashCode();
        }
        if (getAddMultiSignatureResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAddMultiSignatureResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAddMultiSignatureResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getMultiSignatureUpdating() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMultiSignatureUpdating());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMultiSignatureUpdating(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAddCertificateValues() != null) {
            _hashCode += getAddCertificateValues().hashCode();
        }
        if (getAddChainCertificateValues() != null) {
            _hashCode += getAddChainCertificateValues().hashCode();
        }
        if (getAddRevocationValues() != null) {
            _hashCode += getAddRevocationValues().hashCode();
        }
        if (getAddChainRevocationValues() != null) {
            _hashCode += getAddChainRevocationValues().hashCode();
        }
        if (getAddOtherVerifyResponses() != null) {
            _hashCode += getAddOtherVerifyResponses().hashCode();
        }
        if (getAddTimeStampValues() != null) {
            _hashCode += getAddTimeStampValues().hashCode();
        }
        if (getAddAdditionalInfoValues() != null) {
            _hashCode += getAddAdditionalInfoValues().hashCode();
        }
        if (getAddRulesInformation() != null) {
            _hashCode += getAddRulesInformation().hashCode();
        }
        if (getProperties() != null) {
            _hashCode += getProperties().hashCode();
        }
        if (getSignaturePlacement() != null) {
            _hashCode += getSignaturePlacement().hashCode();
        }
        if (getExtendedSignaturePlacement() != null) {
            _hashCode += getExtendedSignaturePlacement().hashCode();
        }
        if (getNodeToSign() != null) {
            _hashCode += getNodeToSign().hashCode();
        }
        if (getMultiNodeToSign() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMultiNodeToSign());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMultiNodeToSign(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCanonicalizationMethod() != null) {
            _hashCode += getCanonicalizationMethod().hashCode();
        }
        if (getReturnSigningTime() != null) {
            _hashCode += getReturnSigningTime().hashCode();
        }
        if (getReturnSignerIdentity() != null) {
            _hashCode += getReturnSignerIdentity().hashCode();
        }
        if (getReturnSigningDocument() != null) {
            _hashCode += getReturnSigningDocument().hashCode();
        }
        if (getReturnUpdatedSignature() != null) {
            _hashCode += getReturnUpdatedSignature().hashCode();
        }
        if (getSignatureForm() != null) {
            _hashCode += getSignatureForm().hashCode();
        }
        if (getVerifyLastSignature() != null) {
            _hashCode += getVerifyLastSignature().hashCode();
        }
        if (getNumberPdfSignature() != null) {
            _hashCode += getNumberPdfSignature().hashCode();
        }
        if (getAddSignatureKeyInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAddSignatureKeyInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAddSignatureKeyInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAddEncryptedKeyInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAddEncryptedKeyInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAddEncryptedKeyInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSimpleXMLDSig() != null) {
            _hashCode += getSimpleXMLDSig().hashCode();
        }
        if (getSignedReferences() != null) {
            _hashCode += getSignedReferences().hashCode();
        }
        if (getEncryptionType() != null) {
            _hashCode += getEncryptionType().hashCode();
        }
        if (getSymmetricKeyInfo() != null) {
            _hashCode += getSymmetricKeyInfo().hashCode();
        }
        if (getSecurityLabel() != null) {
            _hashCode += getSecurityLabel().hashCode();
        }
        if (getRecipients() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRecipients());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRecipients(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getNodeToEncrypt() != null) {
            _hashCode += getNodeToEncrypt().hashCode();
        }
        if (getEncryptedKeyPlacement() != null) {
            _hashCode += getEncryptedKeyPlacement().hashCode();
        }
        if (getAddRecipientInfoSuccess() != null) {
            _hashCode += getAddRecipientInfoSuccess().hashCode();
        }
        if (getAddRecipientInfoFailed() != null) {
            _hashCode += getAddRecipientInfoFailed().hashCode();
        }
        if (getAddSymmetricAlgorithm() != null) {
            _hashCode += getAddSymmetricAlgorithm().hashCode();
        }
        if (getAddThisRecipientInfo() != null) {
            _hashCode += getAddThisRecipientInfo().hashCode();
        }
        if (getAddOtherRecipientInfo() != null) {
            _hashCode += getAddOtherRecipientInfo().hashCode();
        }
        if (getRemoveEncryptedKeys() != null) {
            _hashCode += getRemoveEncryptedKeys().hashCode();
        }
        if (getEncryptOptionalInputs() != null) {
            _hashCode += getEncryptOptionalInputs().hashCode();
        }
        if (getDecryptOptionalInputs() != null) {
            _hashCode += getDecryptOptionalInputs().hashCode();
        }
        if (getAddSignatureForm() != null) {
            _hashCode += getAddSignatureForm().hashCode();
        }
        if (getAddNewTimeStampValues() != null) {
            _hashCode += getAddNewTimeStampValues().hashCode();
        }
        if (getExcludeSigningDocument() != null) {
            _hashCode += getExcludeSigningDocument().hashCode();
        }
        if (getAddPdfSignatureInfo() != null) {
            _hashCode += getAddPdfSignatureInfo().hashCode();
        }
        if (getAddSignatureFieldsInfo() != null) {
            _hashCode += getAddSignatureFieldsInfo().hashCode();
        }
        if (getStoreSignatureField() != null) {
            _hashCode += getStoreSignatureField().hashCode();
        }
        if (getCounterSignature() != null) {
            _hashCode += getCounterSignature().hashCode();
        }
        if (getIncludeManifest() != null) {
            _hashCode += getIncludeManifest().hashCode();
        }
        if (getIncludeManifests() != null) {
            _hashCode += getIncludeManifests().hashCode();
        }
        if (getReturnBase64XML() != null) {
            _hashCode += getReturnBase64XML().hashCode();
        }
        if (getRetentionPeriod() != null) {
            _hashCode += getRetentionPeriod().hashCode();
        }
        if (getSearchKeywords() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSearchKeywords());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSearchKeywords(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSearchConditions() != null) {
            _hashCode += getSearchConditions().hashCode();
        }
        if (getUpdateSignature() != null) {
            _hashCode += getUpdateSignature().hashCode();
        }
        if (getDeleteArchiveMaterial() != null) {
            _hashCode += getDeleteArchiveMaterial().hashCode();
        }
        if (getToBeVerifiedFields() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getToBeVerifiedFields());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getToBeVerifiedFields(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAddSignatureAlgorithm() != null) {
            _hashCode += getAddSignatureAlgorithm().hashCode();
        }
        if (getAddSignedAttributes() != null) {
            _hashCode += getAddSignedAttributes().hashCode();
        }
        if (getAddUnsignedAttributes() != null) {
            _hashCode += getAddUnsignedAttributes().hashCode();
        }
        if (getReturnDocumentHash() != null) {
            _hashCode += getReturnDocumentHash().hashCode();
        }
        if (getExcludeChainCertificates() != null) {
            _hashCode += getExcludeChainCertificates().hashCode();
        }
        if (getExcludeSignerCertificate() != null) {
            _hashCode += getExcludeSignerCertificate().hashCode();
        }
        if (getIncludeChainCertificates() != null) {
            _hashCode += getIncludeChainCertificates().hashCode();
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
        if (getIncludeDataObjectFormat() != null) {
            _hashCode += getIncludeDataObjectFormat().hashCode();
        }
        if (getIncludeObject() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getIncludeObject());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getIncludeObject(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        if (getReturnSignedDocuments() != null) {
            _hashCode += getReturnSignedDocuments().hashCode();
        }
        if (getMultiSignatureSelection() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMultiSignatureSelection());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMultiSignatureSelection(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAddSignatureType() != null) {
            _hashCode += getAddSignatureType().hashCode();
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(OptionalInputs.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">OptionalInputs"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servicePolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "ServicePolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("policy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Policy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("claimedIdentity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "ClaimedIdentity"));
        elemField.setXmlType(new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("language");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Language"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "language"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalProfile");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "AdditionalProfile"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyURI"));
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
        elemField.setFieldName("keySelector");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "KeySelector"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">KeySelector"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addTimestamp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "AddTimestamp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">AddTimestamp"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("envelopingSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "EnvelopingSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">EnvelopingSignature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signatureDigestAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureDigestAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureDigestAlgorithmType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("verificationTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "VerificationTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addMultiSignatureResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddMultiSignatureResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddMultiSignatureResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("multiSignatureUpdating");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "MultiSignatureUpdating"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MultiSignatureUpdating"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addCertificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addChainCertificateValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddChainCertificateValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addRevocationValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRevocationValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRevocationValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addChainRevocationValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddChainRevocationValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRevocationValuesType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addOtherVerifyResponses");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddOtherVerifyResponses"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addTimeStampValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddTimeStampValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddTimeStampValues"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addAdditionalInfoValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddAdditionalInfoValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addRulesInformation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRulesInformation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("properties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Properties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Properties"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signaturePlacement");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "SignaturePlacement"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignaturePlacement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extendedSignaturePlacement");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExtendedSignaturePlacement"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ExtendedSignaturePlacement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nodeToSign");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NodeToSign"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NodeToSign"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("multiNodeToSign");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "MultiNodeToSign"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MultiNodeToSign"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("canonicalizationMethod");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CanonicalizationMethod"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CanonicalizationMethod"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("returnSigningTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "ReturnSigningTime"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("returnSignerIdentity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "ReturnSignerIdentity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("returnSigningDocument");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReturnSigningDocument"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("returnUpdatedSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "ReturnUpdatedSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">ReturnUpdatedSignature"));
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
        elemField.setFieldName("verifyLastSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "VerifyLastSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("numberPdfSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NumberPdfSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addSignatureKeyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddSignatureKeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddSignatureKeyInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addEncryptedKeyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddEncryptedKeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddEncryptedKeyInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("simpleXMLDSig");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SimpleXMLDSig"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("signedReferences");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignedReferences"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignedReferences"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encryptionType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncryptionType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptionType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("symmetricKeyInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricKeyInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SymmetricKeyInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("securityLabel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SecurityLabel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("recipients");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Recipients"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Recipients"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nodeToEncrypt");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NodeToEncrypt"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NodeToEncrypt"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encryptedKeyPlacement");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncryptedKeyPlacement"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptedKeyPlacement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addRecipientInfoSuccess");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRecipientInfoSuccess"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addRecipientInfoFailed");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRecipientInfoFailed"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addSymmetricAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddSymmetricAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addThisRecipientInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddThisRecipientInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addOtherRecipientInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddOtherRecipientInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("removeEncryptedKeys");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RemoveEncryptedKeys"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("encryptOptionalInputs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncryptOptionalInputs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptOptionalInputs"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("decryptOptionalInputs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DecryptOptionalInputs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DecryptOptionalInputs"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addSignatureForm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddSignatureForm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addNewTimeStampValues");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddNewTimeStampValues"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("excludeSigningDocument");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExcludeSigningDocument"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addPdfSignatureInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddPdfSignatureInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addSignatureFieldsInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddSignatureFieldsInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("storeSignatureField");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "StoreSignatureField"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">StoreSignatureField"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("counterSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CounterSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CounterSignature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("includeManifest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludeManifest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeManifest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("includeManifests");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludeManifests"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeManifests"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("returnBase64XML");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReturnBase64XML"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("retentionPeriod");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RetentionPeriod"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchKeywords");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SearchKeywords"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SearchKeywords"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchConditions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SearchConditions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SearchConditions"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("updateSignature");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "UpdateSignature"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">UpdateSignature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("deleteArchiveMaterial");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DeleteArchiveMaterial"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DeleteArchiveMaterial"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("toBeVerifiedFields");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ToBeVerifiedFields"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ToBeVerifiedFields"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addSignatureAlgorithm");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddSignatureAlgorithm"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddSignatureAlgorithm"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addSignedAttributes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddSignedAttributes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddSignedAttributes"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addUnsignedAttributes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddUnsignedAttributes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddUnsignedAttributes"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("returnDocumentHash");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReturnDocumentHash"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ReturnDocumentHash"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("excludeChainCertificates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExcludeChainCertificates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ExcludeChainCertificates"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("excludeSignerCertificate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExcludeSignerCertificate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ExcludeSignerCertificate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("includeChainCertificates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludeChainCertificates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeChainCertificates"));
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
        elemField.setFieldName("includeDataObjectFormat");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludeDataObjectFormat"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeDataObjectFormat"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("includeObject");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludeObject"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludeObject"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalMetadata");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AdditionalMetadata"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AdditionalMetadata"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("returnSignedDocuments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReturnSignedDocuments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ReturnSignedDocuments"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("multiSignatureSelection");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "MultiSignatureSelection"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MultiSignatureSelection"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addSignatureType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddSignatureType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddSignatureType"));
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
