/**
 * SOAPBindingStub.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.w3.www._2002._03.xkms;

public class SOAPBindingStub extends org.apache.axis.client.Stub implements org.w3.www._2002._03.xkms.XKMSPortType {
    private java.util.Vector cachedSerClasses = new java.util.Vector();
    private java.util.Vector cachedSerQNames = new java.util.Vector();
    private java.util.Vector cachedSerFactories = new java.util.Vector();
    private java.util.Vector cachedDeserFactories = new java.util.Vector();

    static org.apache.axis.description.OperationDesc [] _operations;

    static {
        _operations = new org.apache.axis.description.OperationDesc[2];
        _initOperationDesc1();
    }

    private static void _initOperationDesc1(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("Compound");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "CompoundRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "CompoundRequestType"), org.w3.www._2002._03.xkms.CompoundRequestType.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "CompoundResultType"));
        oper.setReturnClass(org.w3.www._2002._03.xkms.CompoundResultType.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "CompoundResult"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[0] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("Register");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterRequest"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterRequestType"), org.w3.www._2002._03.xkms.RegisterRequestType.class, false, false);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterResultType"));
        oper.setReturnClass(org.w3.www._2002._03.xkms.RegisterResultType.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterResult"));
        oper.setStyle(org.apache.axis.constants.Style.DOCUMENT);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[1] = oper;

    }

    public SOAPBindingStub() throws org.apache.axis.AxisFault {
         this(null);
    }

    public SOAPBindingStub(java.net.URL endpointURL, javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
         this(service);
         super.cachedEndpoint = endpointURL;
    }

    public SOAPBindingStub(javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
        if (service == null) {
            super.service = new org.apache.axis.client.Service();
        } else {
            super.service = service;
        }
        ((org.apache.axis.client.Service)super.service).setTypeMappingVersion("1.2");
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
        addBindings0();
        addBindings1();
        addBindings2();
        addBindings3();
        addBindings4();
    }

    private void addBindings0() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.AnyType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertIDListType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CertIDType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertIDType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "Cert");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertIDType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CertIDType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertificateValuesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CertificateValuesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertifiedRolesListType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedPKIDataType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CertifiedRole");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ClaimedRolesListType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.AnyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ClaimedRole");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CommitmentTypeIndicationType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CommitmentTypeIndicationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CommitmentTypeQualifiersListType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.AnyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CommitmentTypeQualifier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CompleteCertificateRefsType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CompleteCertificateRefsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CompleteRevocationRefsType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CompleteRevocationRefsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CounterSignatureType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CounterSignatureType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLIdentifierType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CRLIdentifierType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLRefsType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CRLRefType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLRefType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLRef");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLRefType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.CRLRefType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "CRLValuesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedPKIDataType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedCRLValue");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DataObjectFormatType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.DataObjectFormatType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DigestAlgAndValueType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.DigestAlgAndValueType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "DocumentationReferencesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.DocumentationReferencesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedPKIDataType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "IdentifierType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.IdentifierType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "IncludeType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.IncludeType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "IntegerListType");
            cachedSerQNames.add(qName);
            cls = java.math.BigInteger[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "integer");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "int");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "NoticeReferenceType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.NoticeReferenceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "ObjectIdentifierType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.ObjectIdentifierType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPIdentifierType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.OCSPIdentifierType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPRefsType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.OCSPRefType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPRefType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPRef");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPRefType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.OCSPRefType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OCSPValuesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.EncapsulatedPKIDataType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedPKIDataType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "EncapsulatedOCSPValue");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OtherCertStatusRefsType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.AnyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OtherRef");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "OtherCertStatusValuesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.OtherCertStatusValuesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "QualifierType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.QualifierType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "QualifyingPropertiesReferenceType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.QualifyingPropertiesReferenceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "QualifyingPropertiesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.QualifyingPropertiesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "RevocationValuesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.RevocationValuesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignaturePolicyIdentifierType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.SignaturePolicyIdentifierType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignaturePolicyIdType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.SignaturePolicyIdType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignatureProductionPlaceType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.SignatureProductionPlaceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedDataObjectPropertiesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.SignedDataObjectPropertiesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedPropertiesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.SignedPropertiesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignedSignaturePropertiesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.SignedSignaturePropertiesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SignerRoleType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.SignerRoleType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SigPolicyQualifiersListType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.AnyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SigPolicyQualifier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "SPUserNoticeType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.SPUserNoticeType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "TimeStampType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.TimeStampType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedDataObjectPropertiesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.AnyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "AnyType");
            qName2 = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedDataObjectProperty");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedPropertiesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.UnsignedPropertiesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://uri.etsi.org/01903/v1.2.2#", "UnsignedSignaturePropertiesType");
            cachedSerQNames.add(qName);
            cls = org.etsi.uri._01903.v1_2_2.UnsignedSignaturePropertiesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">AdditionalKeyInfo");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AdditionalKeyInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">AddTimestamp");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AddTimestamp.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Base64Data");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Data.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Base64Signature");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Base64Signature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Document");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">DocumentHash");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentHash.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">DocumentWithSignature");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentWithSignature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">EnvelopingSignature");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.EnvelopingSignature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">InputDocuments");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.InputDocuments.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">IntendedAudience");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType");
            qName2 = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Recipient");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">KeySelector");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.KeySelector.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">OptionalInputs");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalInputs.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">OptionalOutputs");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.OptionalOutputs.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">ProcessingDetails");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.ProcessingDetails.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Properties");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Properties.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Property");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Property.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">RequesterIdentity");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.RequesterIdentity.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Result");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Result.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">ReturnTransformedDocument");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.ReturnTransformedDocument.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">ReturnUpdatedSignature");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.ReturnUpdatedSignature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignatureObject");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignatureObject.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignaturePlacement");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePlacement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignaturePtr");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignaturePtr.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignedReference");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignedReference.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignedReferences");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignedReference[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "SignedReference");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SigningTime");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SigningTime.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignRequest");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">SignResponse");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.SignResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">Timestamp");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Timestamp.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">TransformedDocument");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.TransformedDocument.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">TstInfo");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.TstInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">UpdatedSignature");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.UpdatedSignature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">VerifyRequest");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", ">VerifyResponse");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "AnyType");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.AnyType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DetailType");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DetailType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "DocumentBaseType");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.DocumentBaseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "InternationalStringType");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.InternationalStringType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "PropertiesType");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Property[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Property");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>>MultiSignatureSelection>SignatureSelection>ExcludeFilters");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureSelectionFilter[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureSelectionFilter");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ExcludeFilter");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>>MultiSignatureSelection>SignatureSelection>IncludeFilters");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureSelectionFilter[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureSelectionFilter");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "IncludeFilter");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>>SignatureAttributesType>attributes>attribute>values");
            cachedSerQNames.add(qName);
            cls = byte[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "any");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>AvailableServicesResponse>services");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AvaliableServicesType[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(simplelistsf);
            cachedDeserFactories.add(simplelistdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>BasicOCSPResponseType>tbsResponseData>responderID");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseDataResponderID.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>certificateType>tbsCertificate>subjectPublicKeyInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertificateTypeTbsCertificateSubjectPublicKeyInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>CertRequest>EncodedValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Base64Binary[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncapsulatedX509Certificate");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>Metadata>ArchiveTSAs");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ArchiveTSA");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>Metadata>Custom");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.MetadataCustom.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>Metadata>RepositoryInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.MetadataRepositoryInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>Metadata>SignerTSAs");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignerTSA");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>MultiSignatureSelection>SignatureSelection");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.MultiSignatureSelectionSignatureSelection.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>NodeToEncrypt>Format");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.NodeToEncryptFormat.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>SignatureAttributesType>attributes>attribute");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureAttributesTypeAttributesAttribute.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings1() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>TextType>properties>embedFont");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TextTypePropertiesEmbedFont.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>TextType>properties>latin1Encoding");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TextTypePropertiesLatin1Encoding.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddEncryptedKeyInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.KeyInfoType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyInfoType");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AdditionalInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Metadata[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Metadata");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AdditionalMetadata");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CustomMetadata[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CustomMetadata");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddMultiSignatureResult");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Name");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddSignatureAlgorithm");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AddSignatureAlgorithm.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddSignatureKeyInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.KeyInfoType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyInfoType");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddSignatureType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AddSignatureType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddSignedAttributes");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AddSignedAttributes.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddTimeStampValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AddTimeStampValues.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AddUnsignedAttributes");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AddUnsignedAttributes.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ApplicationID");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ApplicationID.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ArchiveTimeStampValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ArchiveTimeStampValues.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AvailableServicesRequest");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AvailableServicesRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">AvailableServicesResponse");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AvailableServicesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Base64Envelope");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Base64Envelope.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">BasicOCSPResponseType>tbsResponseData");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.BasicOCSPResponseTypeTbsResponseData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CanonicalizationMethod");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CanonicalizationMethod.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">certificateType>tbsCertificate");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertificateTypeTbsCertificate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CertificateValuesType>EncodedValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Base64Binary[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "EncapsulatedX509Certificate");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CertRequest");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CertResponse");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ChainInformationValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SingleCertInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SingleCertInfo");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Commitments");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PropertyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PropertyType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Commitment");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ContentEncryptionAlgorithms");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SymmetricAlgorithmType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricAlgorithmType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CEAlgorithm");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CounterSignature");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CounterSignature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">crlType>tbsCrl");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CrlTypeTbsCrl.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">CustomMetadata");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CustomMetadata.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Data");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Data.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DecryptCustodyRequest");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DecryptCustodyRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DecryptCustodyResponse");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DecryptCustodyResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DecryptOptionalInputs");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DecryptOptionalInputs.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DecryptRequest");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DecryptRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DecryptResponse");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DecryptResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DeleteArchiveMaterial");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DeleteArchiveMaterial.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DigitalSignatures");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscDigitalObject[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DigitalSignature");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DocumentItem");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DocumentItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">DocumentKeywords");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DocumentKeyword");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptCustodyRequest");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.EncryptCustodyRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptCustodyResponse");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.EncryptCustodyResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptedKeyPlacement");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.EncryptedKeyPlacement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptionType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.EncryptionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptOptionalInputs");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.EncryptOptionalInputs.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptRequest");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.EncryptRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EncryptResponse");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.EncryptResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">EnvelopedObject");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.EnvelopedObject.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ExcludeChainCertificates");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ExcludeChainCertificates.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ExcludeSignerCertificate");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ExcludeSignerCertificate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ExtendedSignaturePlacement");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ExtendedSignaturePlacement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">FailedRecipientInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RecipientType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Recipient");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ImageType>encodeType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ImageTypeEncodeType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ImageType>imageSize");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ImageTypeImageSize.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeChainCertificates");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.IncludeChainCertificates.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeDataObjectFormat");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.IncludeDataObjectFormat.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludedManifests");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.ReferenceType[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Manifest");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeManifest");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.IncludeManifest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeManifests");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.IncludeManifests.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">IncludeObject");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.IncludeObject.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">InterimOutputDocument");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.InterimOutputDocument.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">KeyIds");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "KeyId");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">KeyInfoType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.KeyInfoType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">KeySelector");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.KeySelector.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Metadata");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Metadata.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MimeEnvelope");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.MimeEnvelope.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MimeSignature");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.MimeSignature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MultiNodeToSign");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.NodeToSign[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NodeToSign");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MultiSignatureResult");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureResultType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureResultType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureResult");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MultiSignatureSelection");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.MultiSignatureSelectionSignatureSelection[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>MultiSignatureSelection>SignatureSelection");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureSelection");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">MultiSignatureUpdating");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Name");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NameList");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.NameIdentifierType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Name");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NewArchiveTimeStampValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TimeStampValueType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TimeStampValueType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NewArchiveTimeStampValue");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NewTimeStampValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TimeStampValueType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TimeStampValueType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NewTimeStampValue");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NewXType1TimeStampValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TimeStampValueType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TimeStampValueType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "NewXType1TimeStampValue");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NodeToEncrypt");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.NodeToEncrypt.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">NodeToSign");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.NodeToSign.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">otherNameType>value");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.OtherNameTypeValue.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">OtherRecipientInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RecipientInfoType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientInfoType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientInfo");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">OtherVerifyResponses");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.VerifyResponse[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "VerifyResponse");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">OutputDocuments");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.OutputDocuments.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>certified");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PdfAttributesTypeCertified.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>params");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PdfAttributesTypeParams.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>signatureAlg");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PdfAttributesTypeSignatureAlg.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>signaturePosition");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PdfAttributesTypeSignaturePosition.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfAttributesType>validationMethod");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PdfAttributesTypeValidationMethod.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfTemplateType>PdfDocument");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PdfSignatureInfoType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfSignatureInfoType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureField");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Policies");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PropertyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PropertyType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Policy");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Recipients");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RecipientType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Recipient");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">RectType>rotateContents");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RectTypeRotateContents.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Reference");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Reference.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Result");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Result.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ReturnDocumentHash");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ReturnDocumentHash.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ReturnSignedDocuments");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ReturnSignedDocuments.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">Roles");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PropertyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PropertyType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Role");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SearchConditions");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SearchConditions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SearchKeywords");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SearchKeyword");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SearchResults");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SearchResults.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureAttributesType>attributes");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureAttributesTypeAttributesAttribute[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">>SignatureAttributesType>attributes>attribute");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "attribute");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureFieldsInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PDFFieldValueType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PDFFieldValueType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "FieldValue");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings2() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureInfosType>signatureInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureInfosTypeSignatureInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignaturePolicyIdentifier");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignaturePolicyIdentifier.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureProductionPlace");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureProductionPlace.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureUpdate");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureUpdate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignedDocuments");
            cachedSerQNames.add(qName);
            cls = org.oasis_open.docs.www.dss._2004._06.oasis_dss_1_0_core_schema_wd_27_xsd.Document[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.docs.oasis-open.org/dss/2004/06/oasis-dss-1.0-core-schema-wd-27.xsd", "Document");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignedReferences");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignedReferences.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignerRole");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignerRole.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignersCertificates");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.KeyInfoType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfo");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SigningAdditionalInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SigningAdditionalInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SigningCommitments");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SigningCommitments.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SingleCertInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SingleCertInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SingleResponsesType>SingleResponse");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SingleResponsesTypeSingleResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">StoreSignatureField");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.StoreSignatureField.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SuccessRecipientInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RecipientType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Recipient");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SymmetricKeyInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SymmetricKeyInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TextType>properties");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TextTypeProperties.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ThisRecipientInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RecipientInfoType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientInfoType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientInfo");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampTokenValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TimeStampTokenValues.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TimeStampValues.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampValueType>TSACert");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TimeStampValueTypeTSACert.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TimeStampValueType>TSACertChain");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TimeStampValueTypeTSACertChain.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">ToBeVerifiedFields");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PDFFieldType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PDFFieldType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "Field");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TrustInfo");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TrustInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TrustInfoSummary");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TrustInfoSummary.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TstInfoTemplate");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TstInfoTemplate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TwsURI");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TwsURI.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TwsURIEnvelope");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TwsURIEnvelope.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">TwsURISignature");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TwsURISignature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">UpdateSignature");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.UpdateSignature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">X509DataCollection");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.X509DataType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "X509Data");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">XType1TimeStampValues");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.XType1TimeStampValues.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddCertificateValuesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AddCertificateValuesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AddRevocationValuesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AddRevocationValuesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AppearanceType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AppearanceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AsymmetricAlgorithmType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AsymmetricAlgorithmType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "authorityKeyIdentifierType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AuthorityKeyIdentifierType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "AvaliableServicesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.AvaliableServicesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "BackgroundType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.BackgroundType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Base64Binary.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "basicConstraintsType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.BasicConstraintsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "BasicOCSPResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.BasicOCSPResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certExtensionsType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertExtensionType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certExtensionType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extension");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certExtensionType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertExtensionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificateListType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertificateType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificate");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certificateType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertificateType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "CertificateValuesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertificateValuesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "certStatusType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CertStatusType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "cRLDistributionPointsType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CRLDistributionPointsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlEntryExtensionsType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CrlEntryExtensionsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlExtensionsType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CrlExtensionType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlExtensionType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extension");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlExtensionType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CrlExtensionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "crlType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.CrlType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscArchiveRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscArchiveRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscArchiveResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscArchiveResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscDeleteRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscDeleteRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscDeleteResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscDeleteResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscDigitalObject");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscDigitalObject.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscExportRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscExportRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscExportResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscExportResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscStatusRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscStatusRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscStatusResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscStatusResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscUpdateRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscUpdateRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscUpdateResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscUpdateResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscVerifyRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscVerifyRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "DscVerifyResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.DscVerifyResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "extKeyUsageType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ExtKeyUsageType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ForegroundType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ForegroundType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "generalNamesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.GeneralNameType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "generalNameType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "generalName");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "generalNameType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.GeneralNameType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ImageType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ImageType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "keyUsageType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.KeyUsageType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "OCSPResponseStatusType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.OCSPResponseStatusType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "OCSPResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.OCSPResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "otherNameType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.OtherNameType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfAttributesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PdfAttributesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PDFFieldType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PDFFieldType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PDFFieldValueType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PDFFieldValueType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfSignatureInfoType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PdfSignatureInfoType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfTemplateType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PdfSignatureInfoType[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">PdfTemplateType>PdfDocument");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PdfDocument");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PositionType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PositionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "PropertyType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.PropertyType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "reasonCodeType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ReasonCodeType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientInfoType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RecipientInfoType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RecipientType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RecipientType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RectType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RectType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReferenceIDType");
            cachedSerQNames.add(qName);
            cls = java.lang.String.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReferencesType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.ReferenceType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Reference");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "ReferenceType");
            cachedSerQNames.add(qName);
            cls = org.apache.axis.types.URI.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RevocationType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RevocationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revokedCertificatesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RevokedCertificateType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revokedCertificateType");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revokedCertificate");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "revokedCertificateType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RevokedCertificateType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RFC3161TimeStampTokenValuesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.Base64Binary[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "base64Binary");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RFC3161TimeStampTokenValue");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "RulePolicyId");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.RulePolicyId.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "serialNumberType");
            cachedSerQNames.add(qName);
            cls = byte[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureAlgorithmType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureAlgorithmType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureAlgorithmUrnType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureAlgorithmUrnType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureAttributesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureAttributesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureDigestAlgorithmType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureDigestAlgorithmType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureFormType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureFormType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

    }
    private void addBindings3() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureInfosType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureInfosTypeSignatureInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SignatureInfosType>signatureInfo");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "signatureInfo");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureResultType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SignatureSelectionFilter");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SignatureSelectionFilter.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SingleResponsesType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SingleResponsesTypeSingleResponse[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", ">SingleResponsesType>SingleResponse");
            qName2 = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SingleResponse");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmDeleteKeysRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmDeleteKeysRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmDeleteKeysResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmDeleteKeysResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmGenKeyRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmGenKeyRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmGenKeyResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmGenKeyResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmGetKeyRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmGetKeyRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmGetKeyResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmGetKeyResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmListKeysRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmListKeysRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmListKeysResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmListKeysResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmPutKeyRequestType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmPutKeyRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SkmPutKeyResponseType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SkmPutKeyResponseType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "subjectAltNameType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SubjectAltNameType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricAlgorithmType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SymmetricAlgorithmType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "SymmetricKeyAlgorithmType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.SymmetricKeyAlgorithmType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TextType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TextType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "TimeStampValueType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.TimeStampValueType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "trustLevelType");
            cachedSerQNames.add(qName);
            cls = java.math.BigInteger.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.safelayer.com/TWS", "validityType");
            cachedSerQNames.add(qName);
            cls = com.safelayer.www.TWS.ValidityType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CanonicalizationMethodType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.CanonicalizationMethodType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "CryptoBinary");
            cachedSerQNames.add(qName);
            cls = byte[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "DigestMethodType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.DigestMethodType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "DigestValueType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.DigestValueType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "DSAKeyValueType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.DSAKeyValueType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "HMACOutputLengthType");
            cachedSerQNames.add(qName);
            cls = java.math.BigInteger.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyInfoType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.KeyInfoType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "KeyValueType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.KeyValueType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "ManifestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.ReferenceType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Reference");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "ObjectType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.ObjectType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "PGPDataType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.PGPDataType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "ReferenceType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.ReferenceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "RetrievalMethodType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.RetrievalMethodType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "RSAKeyValueType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.RSAKeyValueType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignatureMethodType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.SignatureMethodType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignaturePropertiesType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.SignaturePropertyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignatureProperty");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignaturePropertyType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.SignaturePropertyType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignatureType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.SignatureType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignatureValueType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.SignatureValueType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SignedInfoType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.SignedInfoType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "SPKIDataType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.SPKIDataType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "TransformsType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.TransformType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Transform");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "TransformType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.TransformType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "X509DataType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.X509DataType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "X509IssuerSerialType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.X509IssuerSerialType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", ">ReferenceList");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.ReferenceList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "AgreementMethodType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.AgreementMethodType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "CipherDataType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.CipherDataType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "CipherReferenceType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.CipherReferenceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "EncryptedDataType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.EncryptedDataType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "EncryptedKeyType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.EncryptedKeyType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "EncryptedType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.EncryptedType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "EncryptionMethodType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.EncryptionMethodType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "EncryptionPropertiesType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.EncryptionPropertyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "EncryptionProperty");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "EncryptionPropertyType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.EncryptionPropertyType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "KeySizeType");
            cachedSerQNames.add(qName);
            cls = java.math.BigInteger.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "ReferenceType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2001._04.xmlenc.ReferenceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/04/xmlenc#", "TransformsType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2000._09.xmldsig.TransformType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2000/09/xmldsig#", "Transform");
            qName2 = null;
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "AuthenticationType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.AuthenticationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "CompoundRequestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.CompoundRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "CompoundResultType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.CompoundResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingAbstractType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.KeyBindingAbstractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingAuthenticationType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.KeyBindingAuthenticationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.KeyBindingEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyBindingType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.KeyBindingType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "KeyUsageEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.KeyUsageEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "LocateRequestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.LocateRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "LocateResultType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.LocateResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "MessageAbstractType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.MessageAbstractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "MessageExtensionAbstractType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.MessageExtensionAbstractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "NotBoundAuthenticationType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.NotBoundAuthenticationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "OpaqueClientDataType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.OpaqueClientDataType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PendingNotificationType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.PendingNotificationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PendingRequestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.PendingRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PrivateKeyType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.PrivateKeyType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ProofOfPossessionType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ProofOfPossessionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "PrototypeKeyBindingType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.PrototypeKeyBindingType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "QueryKeyBindingType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.QueryKeyBindingType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReasonEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ReasonEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReasonOpenEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ReasonOpenEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RecoverRequestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RecoverRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RecoverResultType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RecoverResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterRequestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RegisterRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RegisterResultType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RegisterResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReissueRequestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ReissueRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ReissueResultType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ReissueResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RequestAbstractType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RequestAbstractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RespondWithEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RespondWithEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RespondWithOpenEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RespondWithOpenEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResponseMechanismEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ResponseMechanismEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResponseMechanismOpenEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ResponseMechanismOpenEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResultMajorEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ResultMajorEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResultMajorOpenEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ResultMajorOpenEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResultMinorEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ResultMinorEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResultMinorOpenEnum");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ResultMinorOpenEnum.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ResultType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevocationCodeIdentifierType");
            cachedSerQNames.add(qName);
            cls = byte[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevocationCodeType");
            cachedSerQNames.add(qName);
            cls = byte[].class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(arraysf);
            cachedDeserFactories.add(arraydf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevokeRequestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RevokeRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings4() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RevokeResultType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RevokeResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "RSAKeyPairType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.RSAKeyPairType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "StatusRequestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.StatusRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "StatusResultType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.StatusResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "StatusType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.StatusType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "TimeInstantType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.TimeInstantType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "UnverifiedKeyBindingType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.UnverifiedKeyBindingType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "UseKeyWithType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.UseKeyWithType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidateRequestType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ValidateRequestType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidateResultType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ValidateResultType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.w3.org/2002/03/xkms#", "ValidityIntervalType");
            cachedSerQNames.add(qName);
            cls = org.w3.www._2002._03.xkms.ValidityIntervalType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "ActionType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.ActionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AdviceType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.AdviceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AssertionType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.AssertionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeDesignatorType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.AttributeDesignatorType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeStatementType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.AttributeStatementType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AttributeType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.AttributeType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AudienceRestrictionConditionType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.AudienceRestrictionConditionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthenticationStatementType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.AuthenticationStatementType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthorityBindingType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.AuthorityBindingType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "AuthorizationDecisionStatementType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.AuthorizationDecisionStatementType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "ConditionAbstractType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.ConditionAbstractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "ConditionsType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.ConditionsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "DecisionType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.DecisionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "DoNotCacheConditionType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.DoNotCacheConditionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "EvidenceType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.EvidenceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "NameIdentifierType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.NameIdentifierType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "StatementAbstractType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.StatementAbstractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectConfirmationType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.SubjectConfirmationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectLocalityType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.SubjectLocalityType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectStatementAbstractType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.SubjectStatementAbstractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("urn:oasis:names:tc:SAML:1.0:assertion", "SubjectType");
            cachedSerQNames.add(qName);
            cls = assertion._0._1.SAML.tc.names.oasis.SubjectType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }

    protected org.apache.axis.client.Call createCall() throws java.rmi.RemoteException {
        try {
            org.apache.axis.client.Call _call = super._createCall();
            if (super.maintainSessionSet) {
                _call.setMaintainSession(super.maintainSession);
            }
            if (super.cachedUsername != null) {
                _call.setUsername(super.cachedUsername);
            }
            if (super.cachedPassword != null) {
                _call.setPassword(super.cachedPassword);
            }
            if (super.cachedEndpoint != null) {
                _call.setTargetEndpointAddress(super.cachedEndpoint);
            }
            if (super.cachedTimeout != null) {
                _call.setTimeout(super.cachedTimeout);
            }
            if (super.cachedPortName != null) {
                _call.setPortName(super.cachedPortName);
            }
            java.util.Enumeration keys = super.cachedProperties.keys();
            while (keys.hasMoreElements()) {
                java.lang.String key = (java.lang.String) keys.nextElement();
                _call.setProperty(key, super.cachedProperties.get(key));
            }
            // All the type mapping information is registered
            // when the first call is made.
            // The type mapping information is actually registered in
            // the TypeMappingRegistry of the service, which
            // is the reason why registration is only needed for the first call.
            synchronized (this) {
                if (firstCall()) {
                    // must set encoding style before registering serializers
                    _call.setEncodingStyle(null);
                    for (int i = 0; i < cachedSerFactories.size(); ++i) {
                        java.lang.Class cls = (java.lang.Class) cachedSerClasses.get(i);
                        javax.xml.namespace.QName qName =
                                (javax.xml.namespace.QName) cachedSerQNames.get(i);
                        java.lang.Object x = cachedSerFactories.get(i);
                        if (x instanceof Class) {
                            java.lang.Class sf = (java.lang.Class)
                                 cachedSerFactories.get(i);
                            java.lang.Class df = (java.lang.Class)
                                 cachedDeserFactories.get(i);
                            _call.registerTypeMapping(cls, qName, sf, df, false);
                        }
                        else if (x instanceof javax.xml.rpc.encoding.SerializerFactory) {
                            org.apache.axis.encoding.SerializerFactory sf = (org.apache.axis.encoding.SerializerFactory)
                                 cachedSerFactories.get(i);
                            org.apache.axis.encoding.DeserializerFactory df = (org.apache.axis.encoding.DeserializerFactory)
                                 cachedDeserFactories.get(i);
                            _call.registerTypeMapping(cls, qName, sf, df, false);
                        }
                    }
                }
            }
            return _call;
        }
        catch (java.lang.Throwable _t) {
            throw new org.apache.axis.AxisFault("Failure trying to get the Call object", _t);
        }
    }

    public org.w3.www._2002._03.xkms.CompoundResultType compound(org.w3.www._2002._03.xkms.CompoundRequestType body) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[0]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("Compound");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("", "Compound"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {body});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (org.w3.www._2002._03.xkms.CompoundResultType) _resp;
            } catch (java.lang.Exception _exception) {
                return (org.w3.www._2002._03.xkms.CompoundResultType) org.apache.axis.utils.JavaUtils.convert(_resp, org.w3.www._2002._03.xkms.CompoundResultType.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public org.w3.www._2002._03.xkms.RegisterResultType register(org.w3.www._2002._03.xkms.RegisterRequestType body) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[1]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("Register");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("", "Register"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {body});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (org.w3.www._2002._03.xkms.RegisterResultType) _resp;
            } catch (java.lang.Exception _exception) {
                return (org.w3.www._2002._03.xkms.RegisterResultType) org.apache.axis.utils.JavaUtils.convert(_resp, org.w3.www._2002._03.xkms.RegisterResultType.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

}
