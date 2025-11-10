// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.x509.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            CertPathValidatorUtilities, AnnotatedException, CertStatus, ReasonsMask

class RFC3281CertPathUtilities extends CertPathValidatorUtilities
{

    RFC3281CertPathUtilities()
    {
    }

    protected static void processAttrCert7(X509AttributeCertificate x509attributecertificate, CertPath certpath, CertPath certpath1, ExtendedPKIXParameters extendedpkixparameters)
        throws CertPathValidatorException
    {
        Set set = x509attributecertificate.getCriticalExtensionOIDs();
        if(set.contains(TARGET_INFORMATION))
            try
            {
                TargetInformation.getInstance(CertPathValidatorUtilities.getExtensionValue(x509attributecertificate, TARGET_INFORMATION));
            }
            catch(AnnotatedException annotatedexception)
            {
                throw new ExtCertPathValidatorException("Target information extension could not be read.", annotatedexception);
            }
            catch(IllegalArgumentException illegalargumentexception)
            {
                throw new ExtCertPathValidatorException("Target information extension could not be read.", illegalargumentexception);
            }
        set.remove(TARGET_INFORMATION);
        for(Iterator iterator = extendedpkixparameters.getAttrCertCheckers().iterator(); iterator.hasNext(); ((PKIXAttrCertChecker)iterator.next()).check(x509attributecertificate, certpath, certpath1, set));
        if(!set.isEmpty())
            throw new CertPathValidatorException("Attribute certificate contains unsupported critical extensions: " + set);
        else
            return;
    }

    protected static void checkCRLs(X509AttributeCertificate x509attributecertificate, ExtendedPKIXParameters extendedpkixparameters, X509Certificate x509certificate, Date date)
        throws CertPathValidatorException
    {
        if(extendedpkixparameters.isRevocationEnabled())
            if(x509attributecertificate.getExtensionValue(NO_REV_AVAIL) == null)
            {
                CRLDistPoint crldistpoint = null;
                try
                {
                    crldistpoint = CRLDistPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509attributecertificate, CRL_DISTRIBUTION_POINTS));
                }
                catch(AnnotatedException annotatedexception)
                {
                    throw new CertPathValidatorException("CRL distribution point extension could not be read.", annotatedexception);
                }
                try
                {
                    CertPathValidatorUtilities.addAdditionalStoresFromCRLDistributionPoint(crldistpoint, extendedpkixparameters);
                }
                catch(AnnotatedException annotatedexception1)
                {
                    throw new CertPathValidatorException("No additional CRL locations could be decoded from CRL distribution point extension.", annotatedexception1);
                }
                CertStatus certstatus = new CertStatus();
                ReasonsMask reasonsmask = new ReasonsMask();
                Object obj = null;
                boolean flag = false;
                if(crldistpoint != null)
                {
                    DistributionPoint adistributionpoint[] = null;
                    try
                    {
                        adistributionpoint = crldistpoint.getDistributionPoints();
                    }
                    catch(Exception exception)
                    {
                        throw new ExtCertPathValidatorException("Distribution points could not be read.", exception);
                    }
                    try
                    {
                        for(int i = 0; i < adistributionpoint.length && certstatus.getCertStatus() == 11 && !reasonsmask.isAllReasons(); i++)
                        {
                            ExtendedPKIXParameters extendedpkixparameters1 = (ExtendedPKIXParameters)extendedpkixparameters.clone();
                            checkCRL(adistributionpoint[i], x509attributecertificate, extendedpkixparameters1, date, x509certificate, certstatus, reasonsmask);
                            flag = true;
                        }

                    }
                    catch(AnnotatedException annotatedexception3)
                    {
                        obj = new AnnotatedException("No valid CRL for distribution point found.", annotatedexception3);
                    }
                }
                if(certstatus.getCertStatus() == 11 && !reasonsmask.isAllReasons())
                    try
                    {
                        DERObject derobject = null;
                        try
                        {
                            derobject = (new ASN1InputStream(((X500Principal)x509attributecertificate.getIssuer().getPrincipals()[0]).getEncoded())).readObject();
                        }
                        catch(Exception exception1)
                        {
                            throw new AnnotatedException("Issuer from certificate for CRL could not be reencoded.", exception1);
                        }
                        DistributionPoint distributionpoint = new DistributionPoint(new DistributionPointName(0, new GeneralNames(new GeneralName(4, derobject))), null, null);
                        ExtendedPKIXParameters extendedpkixparameters2 = (ExtendedPKIXParameters)extendedpkixparameters.clone();
                        checkCRL(distributionpoint, x509attributecertificate, extendedpkixparameters2, date, x509certificate, certstatus, reasonsmask);
                        flag = true;
                    }
                    catch(AnnotatedException annotatedexception2)
                    {
                        obj = new AnnotatedException("No valid CRL for distribution point found.", annotatedexception2);
                    }
                if(!flag)
                    throw new ExtCertPathValidatorException("No valid CRL found.", ((Throwable) (obj)));
                if(certstatus.getCertStatus() != 11)
                {
                    String s = "Attribute certificate revocation after " + certstatus.getRevocationDate();
                    s = s + ", reason: " + crlReasons[certstatus.getCertStatus()];
                    throw new CertPathValidatorException(s);
                }
                if(!reasonsmask.isAllReasons() && certstatus.getCertStatus() == 11)
                    certstatus.setCertStatus(12);
                if(certstatus.getCertStatus() == 12)
                    throw new CertPathValidatorException("Attribute certificate status could not be determined.");
            } else
            if(x509attributecertificate.getExtensionValue(CRL_DISTRIBUTION_POINTS) != null || x509attributecertificate.getExtensionValue(AUTHORITY_INFO_ACCESS) != null)
                throw new CertPathValidatorException("No rev avail extension is set, but also an AC revocation pointer.");
    }

    protected static void additionalChecks(X509AttributeCertificate x509attributecertificate, ExtendedPKIXParameters extendedpkixparameters)
        throws CertPathValidatorException
    {
        for(Iterator iterator = extendedpkixparameters.getProhibitedACAttributes().iterator(); iterator.hasNext();)
        {
            String s = (String)iterator.next();
            if(x509attributecertificate.getAttributes(s) != null)
                throw new CertPathValidatorException("Attribute certificate contains prohibited attribute: " + s + ".");
        }

        for(Iterator iterator1 = extendedpkixparameters.getNecessaryACAttributes().iterator(); iterator1.hasNext();)
        {
            String s1 = (String)iterator1.next();
            if(x509attributecertificate.getAttributes(s1) == null)
                throw new CertPathValidatorException("Attribute certificate does not contain necessary attribute: " + s1 + ".");
        }

    }

    protected static void processAttrCert5(X509AttributeCertificate x509attributecertificate, ExtendedPKIXParameters extendedpkixparameters)
        throws CertPathValidatorException
    {
        try
        {
            x509attributecertificate.checkValidity(CertPathValidatorUtilities.getValidDate(extendedpkixparameters));
        }
        catch(CertificateExpiredException certificateexpiredexception)
        {
            throw new ExtCertPathValidatorException("Attribute certificate is not valid.", certificateexpiredexception);
        }
        catch(CertificateNotYetValidException certificatenotyetvalidexception)
        {
            throw new ExtCertPathValidatorException("Attribute certificate is not valid.", certificatenotyetvalidexception);
        }
    }

    protected static void processAttrCert4(X509Certificate x509certificate, ExtendedPKIXParameters extendedpkixparameters)
        throws CertPathValidatorException
    {
        Set set = extendedpkixparameters.getTrustedACIssuers();
        boolean flag = false;
        Iterator iterator = set.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            TrustAnchor trustanchor = (TrustAnchor)iterator.next();
            if(x509certificate.getSubjectX500Principal().getName("RFC2253").equals(trustanchor.getCAName()) || x509certificate.equals(trustanchor.getTrustedCert()))
                flag = true;
        } while(true);
        if(!flag)
            throw new CertPathValidatorException("Attribute certificate issuer is not directly trusted.");
        else
            return;
    }

    protected static void processAttrCert3(X509Certificate x509certificate, ExtendedPKIXParameters extendedpkixparameters)
        throws CertPathValidatorException
    {
        if(x509certificate.getKeyUsage() != null && !x509certificate.getKeyUsage()[0] && !x509certificate.getKeyUsage()[1])
            throw new CertPathValidatorException("Attribute certificate issuer public key cannot be used to validate digital signatures.");
        if(x509certificate.getBasicConstraints() != -1)
            throw new CertPathValidatorException("Attribute certificate issuer is also a public key certificate issuer.");
        else
            return;
    }

    protected static CertPathValidatorResult processAttrCert2(CertPath certpath, ExtendedPKIXParameters extendedpkixparameters)
        throws CertPathValidatorException
    {
        CertPathValidator certpathvalidator;
        certpathvalidator = null;
        try
        {
            certpathvalidator = CertPathValidator.getInstance("PKIX", "BC");
        }
        catch(NoSuchProviderException nosuchproviderexception)
        {
            throw new ExtCertPathValidatorException("Support class could not be created.", nosuchproviderexception);
        }
        catch(NoSuchAlgorithmException nosuchalgorithmexception)
        {
            throw new ExtCertPathValidatorException("Support class could not be created.", nosuchalgorithmexception);
        }
        return certpathvalidator.validate(certpath, extendedpkixparameters);
        Object obj;
        obj;
        throw new ExtCertPathValidatorException("Certification path for issuer certificate of attribute certificate could not be validated.", ((Throwable) (obj)));
        obj;
        throw new RuntimeException(((InvalidAlgorithmParameterException) (obj)).getMessage());
    }

    protected static CertPath processAttrCert1(X509AttributeCertificate x509attributecertificate, ExtendedPKIXParameters extendedpkixparameters)
        throws CertPathValidatorException
    {
        CertPathBuilderResult certpathbuilderresult = null;
        HashSet hashset = new HashSet();
        if(x509attributecertificate.getHolder().getIssuer() != null)
        {
            X509CertStoreSelector x509certstoreselector = new X509CertStoreSelector();
            x509certstoreselector.setSerialNumber(x509attributecertificate.getHolder().getSerialNumber());
            java.security.Principal aprincipal[] = x509attributecertificate.getHolder().getIssuer();
            for(int i = 0; i < aprincipal.length; i++)
                try
                {
                    if(aprincipal[i] instanceof X500Principal)
                        x509certstoreselector.setIssuer(((X500Principal)aprincipal[i]).getEncoded());
                    hashset.addAll(CertPathValidatorUtilities.findCertificates(x509certstoreselector, extendedpkixparameters.getStores()));
                }
                catch(AnnotatedException annotatedexception)
                {
                    throw new ExtCertPathValidatorException("Public key certificate for attribute certificate cannot be searched.", annotatedexception);
                }
                catch(IOException ioexception)
                {
                    throw new ExtCertPathValidatorException("Unable to encode X500 principal.", ioexception);
                }

            if(hashset.isEmpty())
                throw new CertPathValidatorException("Public key certificate specified in base certificate ID for attribute certificate cannot be found.");
        }
        if(x509attributecertificate.getHolder().getEntityNames() != null)
        {
            X509CertStoreSelector x509certstoreselector1 = new X509CertStoreSelector();
            java.security.Principal aprincipal1[] = x509attributecertificate.getHolder().getEntityNames();
            for(int j = 0; j < aprincipal1.length; j++)
                try
                {
                    if(aprincipal1[j] instanceof X500Principal)
                        x509certstoreselector1.setIssuer(((X500Principal)aprincipal1[j]).getEncoded());
                    hashset.addAll(CertPathValidatorUtilities.findCertificates(x509certstoreselector1, extendedpkixparameters.getStores()));
                }
                catch(AnnotatedException annotatedexception1)
                {
                    throw new ExtCertPathValidatorException("Public key certificate for attribute certificate cannot be searched.", annotatedexception1);
                }
                catch(IOException ioexception1)
                {
                    throw new ExtCertPathValidatorException("Unable to encode X500 principal.", ioexception1);
                }

            if(hashset.isEmpty())
                throw new CertPathValidatorException("Public key certificate specified in entity name for attribute certificate cannot be found.");
        }
        ExtendedPKIXBuilderParameters extendedpkixbuilderparameters = (ExtendedPKIXBuilderParameters)ExtendedPKIXBuilderParameters.getInstance(extendedpkixparameters);
        ExtCertPathValidatorException extcertpathvalidatorexception = null;
        for(Iterator iterator = hashset.iterator(); iterator.hasNext();)
        {
            X509CertStoreSelector x509certstoreselector2 = new X509CertStoreSelector();
            x509certstoreselector2.setCertificate((X509Certificate)iterator.next());
            extendedpkixbuilderparameters.setTargetConstraints(x509certstoreselector2);
            CertPathBuilder certpathbuilder = null;
            try
            {
                certpathbuilder = CertPathBuilder.getInstance("PKIX", "BC");
            }
            catch(NoSuchProviderException nosuchproviderexception)
            {
                throw new ExtCertPathValidatorException("Support class could not be created.", nosuchproviderexception);
            }
            catch(NoSuchAlgorithmException nosuchalgorithmexception)
            {
                throw new ExtCertPathValidatorException("Support class could not be created.", nosuchalgorithmexception);
            }
            try
            {
                certpathbuilderresult = certpathbuilder.build(ExtendedPKIXBuilderParameters.getInstance(extendedpkixbuilderparameters));
            }
            catch(CertPathBuilderException certpathbuilderexception)
            {
                extcertpathvalidatorexception = new ExtCertPathValidatorException("Certification path for public key certificate of attribute certificate could not be build.", certpathbuilderexception);
            }
            catch(InvalidAlgorithmParameterException invalidalgorithmparameterexception)
            {
                throw new RuntimeException(invalidalgorithmparameterexception.getMessage());
            }
        }

        if(extcertpathvalidatorexception != null)
            throw extcertpathvalidatorexception;
        else
            return certpathbuilderresult.getCertPath();
    }

    private static void checkCRL(DistributionPoint distributionpoint, X509AttributeCertificate x509attributecertificate, ExtendedPKIXParameters extendedpkixparameters, Date date, X509Certificate x509certificate, CertStatus certstatus, ReasonsMask reasonsmask)
        throws AnnotatedException
    {
        Date date1;
        boolean flag;
        AnnotatedException annotatedexception;
        Iterator iterator;
        if(x509attributecertificate.getExtensionValue(X509Extensions.NoRevAvail.getId()) != null)
            return;
        date1 = new Date(System.currentTimeMillis());
        if(date.getTime() > date1.getTime())
            throw new AnnotatedException("Validation time is in future.");
        Set set = CertPathValidatorUtilities.getCompleteCRLs(distributionpoint, x509attributecertificate, date1, extendedpkixparameters);
        flag = false;
        annotatedexception = null;
        iterator = set.iterator();
_L2:
        if(!iterator.hasNext() || certstatus.getCertStatus() != 11 || reasonsmask.isAllReasons())
            break; /* Loop/switch isn't completed */
        X509CRL x509crl;
        ReasonsMask reasonsmask1;
        x509crl = (X509CRL)iterator.next();
        reasonsmask1 = processCRLD(x509crl, distributionpoint);
        if(reasonsmask1.hasNewReasons(reasonsmask))
            try
            {
                Set set1 = processCRLF(x509crl, x509attributecertificate, null, null, extendedpkixparameters);
                PublicKey publickey = processCRLG(x509crl, set1);
                X509CRL x509crl1 = null;
                if(extendedpkixparameters.isUseDeltasEnabled())
                {
                    Set set2 = CertPathValidatorUtilities.getDeltaCRLs(date1, extendedpkixparameters, x509crl);
                    x509crl1 = processCRLH(set2, publickey);
                }
                if(extendedpkixparameters.getValidityModel() != 1 && x509attributecertificate.getNotAfter().getTime() < x509crl.getThisUpdate().getTime())
                    throw new AnnotatedException("No valid CRL for current time found.");
                processCRLB1(distributionpoint, x509attributecertificate, x509crl);
                processCRLB2(distributionpoint, x509attributecertificate, x509crl);
                processCRLC(x509crl1, x509crl, extendedpkixparameters);
                processCRLI(date, x509crl1, x509attributecertificate.getSerialNumber(), certstatus, extendedpkixparameters);
                processCRLJ(date, x509crl, x509attributecertificate.getSerialNumber(), certstatus);
                if(certstatus.getCertStatus() == 8)
                    certstatus.setCertStatus(11);
                reasonsmask.addReasons(reasonsmask1);
                flag = true;
            }
            catch(AnnotatedException annotatedexception1)
            {
                annotatedexception = annotatedexception1;
            }
        if(true) goto _L2; else goto _L1
_L1:
        if(!flag)
            throw annotatedexception;
        else
            return;
    }

    protected static void processCRLB2(DistributionPoint distributionpoint, Object obj, X509CRL x509crl)
        throws AnnotatedException
    {
        IssuingDistributionPoint issuingdistributionpoint = null;
        try
        {
            issuingdistributionpoint = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
        }
        catch(Exception exception)
        {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", exception);
        }
        if(issuingdistributionpoint != null && issuingdistributionpoint.getDistributionPoint() != null)
        {
            DistributionPointName distributionpointname = IssuingDistributionPoint.getInstance(issuingdistributionpoint).getDistributionPoint();
            ArrayList arraylist = new ArrayList();
            if(distributionpointname.getType() == 0)
            {
                GeneralName ageneralname[] = GeneralNames.getInstance(distributionpointname.getName()).getNames();
                for(int i = 0; i < ageneralname.length; i++)
                    arraylist.add(ageneralname[i].getDEREncoded());

            }
            boolean flag = false;
            if(distributionpoint.getDistributionPoint() != null)
            {
                DistributionPointName distributionpointname1 = distributionpoint.getDistributionPoint();
                if(distributionpointname1.getType() == 0)
                {
                    GeneralName ageneralname1[] = GeneralNames.getInstance(distributionpointname1.getName()).getNames();
                    int j = 0;
                    do
                    {
                        if(j >= ageneralname1.length)
                            break;
                        if(arraylist.contains(ageneralname1[j]))
                        {
                            flag = true;
                            break;
                        }
                        j++;
                    } while(true);
                }
                if(!flag)
                    throw new AnnotatedException("None of the names in the CRL issuing distribution point matches one of the names in a distributionPoint field of the certificate CRL distribution point.");
            } else
            {
                if(distributionpoint.getCRLIssuer() == null)
                    throw new AnnotatedException("Either the cRLIssuer or the distributionPoint field must be contained in DistributionPoint.");
                GeneralName ageneralname2[] = distributionpoint.getCRLIssuer().getNames();
                int k = 0;
                do
                {
                    if(k >= ageneralname2.length)
                        break;
                    if(arraylist.contains(ageneralname2[k]))
                    {
                        flag = true;
                        break;
                    }
                    k++;
                } while(true);
                if(!flag)
                    throw new AnnotatedException("None of the names in the CRL issuing distribution point matches one of the names in a cRLIssuer field of the certificate CRL distribution point.");
            }
            BasicConstraints basicconstraints = null;
            try
            {
                basicconstraints = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue((X509Extension)obj, BASIC_CONSTRAINTS));
            }
            catch(Exception exception1)
            {
                throw new AnnotatedException("Basic constraints extension could not be decoded.", exception1);
            }
            if(obj instanceof X509Certificate)
            {
                if(issuingdistributionpoint.onlyContainsUserCerts() && basicconstraints != null && basicconstraints.isCA())
                    throw new AnnotatedException("CA Cert CRL only contains user certificates.");
                if(issuingdistributionpoint.onlyContainsCACerts() && (basicconstraints == null || !basicconstraints.isCA()))
                    throw new AnnotatedException("End CRL only contains CA certificates.");
            }
            if(issuingdistributionpoint.onlyContainsAttributeCerts())
                throw new AnnotatedException("onlyContainsAttributeCerts boolean is asserted.");
        }
    }

    protected static void processCRLB1(DistributionPoint distributionpoint, Object obj, X509CRL x509crl)
        throws AnnotatedException
    {
        DERObject derobject = CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT);
        boolean flag = false;
        if(derobject != null && IssuingDistributionPoint.getInstance(derobject).isIndirectCRL())
            flag = true;
        byte abyte0[] = CertPathValidatorUtilities.getIssuerPrincipal(x509crl).getEncoded();
        boolean flag1 = false;
        if(distributionpoint.getCRLIssuer() != null)
        {
            GeneralName ageneralname[] = distributionpoint.getCRLIssuer().getNames();
            for(int i = 0; i < ageneralname.length; i++)
            {
                if(ageneralname[i].getTagNo() != 4)
                    continue;
                try
                {
                    if(ageneralname[i].getName().getDERObject().getEncoded().equals(abyte0))
                        flag1 = true;
                }
                catch(IOException ioexception)
                {
                    throw new AnnotatedException("CRL issuer information from distribution point cannot be decoded.", ioexception);
                }
            }

            if(flag1 && !flag)
                throw new AnnotatedException("Distribution point contains cRLIssuer field but CRL is not indirect.");
            if(!flag1)
                throw new AnnotatedException("CRL issuer of CRL does not match CRL issuer of distribution point.");
        } else
        if(CertPathValidatorUtilities.getIssuerPrincipal(x509crl).equals(CertPathValidatorUtilities.getEncodedIssuerPrincipal(obj)))
            flag1 = true;
        if(!flag1)
            throw new AnnotatedException("Cannot find matching CRL issuer for certificate.");
        else
            return;
    }

    protected static ReasonsMask processCRLD(X509CRL x509crl, DistributionPoint distributionpoint)
        throws AnnotatedException
    {
        IssuingDistributionPoint issuingdistributionpoint = null;
        try
        {
            issuingdistributionpoint = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
        }
        catch(Exception exception)
        {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", exception);
        }
        if(issuingdistributionpoint != null && issuingdistributionpoint.getOnlySomeReasons() != null && distributionpoint.getReasons() != null)
            return (new ReasonsMask(distributionpoint.getReasons().intValue())).intersect(new ReasonsMask(issuingdistributionpoint.getOnlySomeReasons().intValue()));
        if((issuingdistributionpoint == null || issuingdistributionpoint.getOnlySomeReasons() == null) && distributionpoint.getReasons() == null)
            return ReasonsMask.allReasons;
        else
            return (distributionpoint.getReasons() != null ? new ReasonsMask(distributionpoint.getReasons().intValue()) : ReasonsMask.allReasons).intersect(issuingdistributionpoint != null ? new ReasonsMask(issuingdistributionpoint.getOnlySomeReasons().intValue()) : ReasonsMask.allReasons);
    }

    protected static Set processCRLF(X509CRL x509crl, Object obj, X509Certificate x509certificate, PublicKey publickey, ExtendedPKIXParameters extendedpkixparameters)
        throws AnnotatedException
    {
        X509CertStoreSelector x509certstoreselector = new X509CertStoreSelector();
        try
        {
            x509certstoreselector.setSubject(CertPathValidatorUtilities.getIssuerPrincipal(x509crl).getEncoded());
        }
        catch(IOException ioexception)
        {
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate for CRL could not be set.", ioexception);
        }
        Collection collection = null;
        try
        {
            collection = CertPathValidatorUtilities.findCertificates(x509certstoreselector, extendedpkixparameters.getStores());
            collection = CertPathValidatorUtilities.findCertificates(x509certstoreselector, extendedpkixparameters.getAddionalStores());
        }
        catch(AnnotatedException annotatedexception)
        {
            throw new AnnotatedException("Issuer certificate for CRL cannot be searched.", annotatedexception);
        }
        if(x509certificate != null)
            collection.add(x509certificate);
        Iterator iterator = collection.iterator();
        HashSet hashset = new HashSet();
        while(iterator.hasNext()) 
        {
            X509Certificate x509certificate1 = (X509Certificate)iterator.next();
            if(CertPathValidatorUtilities.getEncodedIssuerPrincipal(obj).equals(x509certificate1.getSubjectX500Principal()) && x509certificate1.getPublicKey().equals(publickey))
                hashset.add(x509certificate1);
            else
                try
                {
                    CertPathBuilder certpathbuilder = CertPathBuilder.getInstance("PKIX", "BC");
                    X509CertStoreSelector x509certstoreselector1 = new X509CertStoreSelector();
                    x509certstoreselector1.setCertificate(x509certificate1);
                    ExtendedPKIXBuilderParameters extendedpkixbuilderparameters = (ExtendedPKIXBuilderParameters)ExtendedPKIXBuilderParameters.getInstance(extendedpkixparameters);
                    extendedpkixbuilderparameters.setTargetConstraints(x509certstoreselector1);
                    HashSet hashset2 = new HashSet();
                    hashset2.add(obj);
                    extendedpkixbuilderparameters.setExcludedCerts(hashset2);
                    certpathbuilder.build(extendedpkixbuilderparameters);
                    hashset.add(x509certificate1);
                }
                catch(Exception exception) { }
        }
        HashSet hashset1 = new HashSet();
        if(x509certificate == null && publickey != null)
            hashset1.add(publickey);
        AnnotatedException annotatedexception1 = null;
        for(Iterator iterator1 = hashset.iterator(); iterator1.hasNext();)
        {
            X509Certificate x509certificate2 = (X509Certificate)iterator1.next();
            boolean aflag[] = x509certificate2.getKeyUsage();
            if(aflag != null && (aflag.length < 7 || !aflag[6]))
                annotatedexception1 = new AnnotatedException("Issuer certificate key usage extension does not permit CRL signing.");
            else
                hashset1.add(x509certificate2.getPublicKey());
        }

        if(hashset1.isEmpty() && annotatedexception1 == null)
            throw new AnnotatedException("Cannot find a valid issuer certificate.");
        if(hashset1.isEmpty() && annotatedexception1 != null)
            throw annotatedexception1;
        else
            return hashset1;
    }

    protected static PublicKey processCRLG(X509CRL x509crl, Set set)
        throws AnnotatedException
    {
        Object obj = null;
        PublicKey publickey;
        Iterator iterator = set.iterator();
        if(!iterator.hasNext())
            break MISSING_BLOCK_LABEL_44;
        publickey = (PublicKey)iterator.next();
        x509crl.verify(publickey);
        return publickey;
        Exception exception;
        exception;
        obj = exception;
        throw new AnnotatedException("Cannot verify CRL.", ((Throwable) (obj)));
    }

    protected static X509CRL processCRLH(Set set, PublicKey publickey)
        throws AnnotatedException
    {
        Object obj = null;
        X509CRL x509crl;
        Iterator iterator = set.iterator();
        if(!iterator.hasNext())
            break MISSING_BLOCK_LABEL_44;
        x509crl = (X509CRL)iterator.next();
        x509crl.verify(publickey);
        return x509crl;
        Exception exception;
        exception;
        obj = exception;
        throw new AnnotatedException("Cannot verify delta CRL.", ((Throwable) (obj)));
    }

    protected static Set processCRLA1i(Date date, ExtendedPKIXParameters extendedpkixparameters, X509Certificate x509certificate, X509CRL x509crl)
        throws AnnotatedException
    {
        HashSet hashset = new HashSet();
        if(extendedpkixparameters.isUseDeltasEnabled())
        {
            CRLDistPoint crldistpoint = null;
            try
            {
                crldistpoint = CRLDistPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509certificate, FRESHEST_CRL));
            }
            catch(AnnotatedException annotatedexception)
            {
                throw new AnnotatedException("Freshest CRL extension could not be decoded from certificate.", annotatedexception);
            }
            if(crldistpoint == null)
                try
                {
                    crldistpoint = CRLDistPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, FRESHEST_CRL));
                }
                catch(AnnotatedException annotatedexception1)
                {
                    throw new AnnotatedException("Freshest CRL extension could not be decoded from CRL.", annotatedexception1);
                }
            if(crldistpoint != null)
            {
                try
                {
                    CertPathValidatorUtilities.addAdditionalStoresFromCRLDistributionPoint(crldistpoint, extendedpkixparameters);
                }
                catch(AnnotatedException annotatedexception2)
                {
                    throw new AnnotatedException("No new delta CRL locations could be added from Freshest CRL extension.", annotatedexception2);
                }
                try
                {
                    hashset.addAll(CertPathValidatorUtilities.getDeltaCRLs(date, extendedpkixparameters, x509crl));
                }
                catch(AnnotatedException annotatedexception3)
                {
                    throw new AnnotatedException("Exception obtaining delta CRLs.", annotatedexception3);
                }
            }
        }
        return hashset;
    }

    protected static Set[] processCRLA1ii(Date date, ExtendedPKIXParameters extendedpkixparameters, X509Certificate x509certificate, X509CRL x509crl)
        throws AnnotatedException
    {
        HashSet hashset = new HashSet();
        HashSet hashset1 = new HashSet();
        X509CRLStoreSelector x509crlstoreselector = new X509CRLStoreSelector();
        x509crlstoreselector.setCertificateChecking(x509certificate);
        x509crlstoreselector.setCompleteCRLEnabled(true);
        x509crlstoreselector.setDateAndTime(date);
        try
        {
            x509crlstoreselector.addIssuerName(x509crl.getIssuerX500Principal().getEncoded());
        }
        catch(IOException ioexception)
        {
            throw new AnnotatedException("Cannot extract issuer from CRL." + ioexception, ioexception);
        }
        try
        {
            hashset.addAll(CertPathValidatorUtilities.findCRLs(x509crlstoreselector, extendedpkixparameters.getAddionalStores()));
            hashset.addAll(CertPathValidatorUtilities.findCRLs(x509crlstoreselector, extendedpkixparameters.getStores()));
        }
        catch(AnnotatedException annotatedexception)
        {
            throw new AnnotatedException("Exception obtaining complete CRLs.", annotatedexception);
        }
        if(extendedpkixparameters.isUseDeltasEnabled())
            try
            {
                hashset1.addAll(CertPathValidatorUtilities.getDeltaCRLs(date, extendedpkixparameters, x509crl));
            }
            catch(AnnotatedException annotatedexception1)
            {
                throw new AnnotatedException("Exception obtaining delta CRLs.", annotatedexception1);
            }
        return (new Set[] {
            hashset, hashset1
        });
    }

    protected static void processCRLC(X509CRL x509crl, X509CRL x509crl1, ExtendedPKIXParameters extendedpkixparameters)
        throws AnnotatedException
    {
        IssuingDistributionPoint issuingdistributionpoint = null;
        try
        {
            issuingdistributionpoint = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl1, ISSUING_DISTRIBUTION_POINT));
        }
        catch(Exception exception)
        {
            throw new AnnotatedException("Issuing distribution point extension could not be decoded.", exception);
        }
        if(extendedpkixparameters.isUseDeltasEnabled())
        {
            if(!x509crl.getIssuerX500Principal().equals(x509crl1.getIssuerX500Principal()))
                throw new AnnotatedException("Complete CRL issuer does not match delta CRL issuer.");
            if(issuingdistributionpoint != null)
            {
                IssuingDistributionPoint issuingdistributionpoint1 = null;
                try
                {
                    issuingdistributionpoint1 = IssuingDistributionPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509crl, ISSUING_DISTRIBUTION_POINT));
                }
                catch(Exception exception1)
                {
                    throw new AnnotatedException("Issuing distribution point extension from delta CRL could not be decoded.", exception1);
                }
                boolean flag = false;
                if(issuingdistributionpoint == null)
                {
                    if(issuingdistributionpoint1 == null)
                        flag = true;
                } else
                if(issuingdistributionpoint.equals(issuingdistributionpoint1))
                    flag = true;
                if(!flag)
                    throw new AnnotatedException("Issuing distribution point extension from delta CRL and complete CRL does not match.");
            }
            DERObject derobject = null;
            try
            {
                derobject = CertPathValidatorUtilities.getExtensionValue(x509crl, AUTHORITY_KEY_IDENTIFIER);
            }
            catch(AnnotatedException annotatedexception)
            {
                throw new AnnotatedException("Authority key identifier extension could not be extracted from complete CRL.", annotatedexception);
            }
            DERObject derobject1 = null;
            try
            {
                derobject1 = CertPathValidatorUtilities.getExtensionValue(x509crl, AUTHORITY_KEY_IDENTIFIER);
            }
            catch(AnnotatedException annotatedexception1)
            {
                throw new AnnotatedException("Authority key identifier extension could not be extracted from delta CRL.", annotatedexception1);
            }
            if(!derobject.equals(derobject1))
                throw new AnnotatedException("Delta CRL authority key identifier does not match complete CRL authority key identifier.");
        }
    }

    protected static void processCRLI(Date date, X509CRL x509crl, BigInteger biginteger, CertStatus certstatus, ExtendedPKIXParameters extendedpkixparameters)
        throws AnnotatedException
    {
        if(extendedpkixparameters.isUseDeltasEnabled())
            CertPathValidatorUtilities.getCertStatus(date, x509crl, biginteger, certstatus);
    }

    protected static void processCRLJ(Date date, X509CRL x509crl, BigInteger biginteger, CertStatus certstatus)
        throws AnnotatedException
    {
        CertPathValidatorUtilities.getCertStatus(date, x509crl, biginteger, certstatus);
    }

    private static void checkCRL(DistributionPoint distributionpoint, ExtendedPKIXParameters extendedpkixparameters, X509Certificate x509certificate, Date date, X509Certificate x509certificate1, PublicKey publickey, CertStatus certstatus, ReasonsMask reasonsmask, 
            List list)
        throws AnnotatedException
    {
        Date date1;
        boolean flag;
        AnnotatedException annotatedexception;
        Iterator iterator;
        date1 = new Date(System.currentTimeMillis());
        if(date.getTime() > date1.getTime())
            throw new AnnotatedException("Validation time is in future.");
        Set set = CertPathValidatorUtilities.getCompleteCRLs(distributionpoint, x509certificate, date1, extendedpkixparameters);
        flag = false;
        annotatedexception = null;
        iterator = set.iterator();
_L2:
        if(!iterator.hasNext() || certstatus.getCertStatus() != 11 || reasonsmask.isAllReasons())
            break; /* Loop/switch isn't completed */
        X509CRL x509crl;
        ReasonsMask reasonsmask1;
        x509crl = (X509CRL)iterator.next();
        reasonsmask1 = processCRLD(x509crl, distributionpoint);
        if(reasonsmask1.hasNewReasons(reasonsmask))
            try
            {
                Set set1 = processCRLF(x509crl, x509certificate, x509certificate1, publickey, extendedpkixparameters);
                PublicKey publickey1 = processCRLG(x509crl, set1);
                X509CRL x509crl1 = null;
                if(extendedpkixparameters.isUseDeltasEnabled())
                {
                    Set set2 = CertPathValidatorUtilities.getDeltaCRLs(date1, extendedpkixparameters, x509crl);
                    x509crl1 = processCRLH(set2, publickey1);
                }
                if(extendedpkixparameters.getValidityModel() != 1 && x509certificate.getNotAfter().getTime() < x509crl.getThisUpdate().getTime())
                    throw new AnnotatedException("No valid CRL for current time found.");
                processCRLB1(distributionpoint, x509certificate, x509crl);
                processCRLB2(distributionpoint, x509certificate, x509crl);
                processCRLC(x509crl1, x509crl, extendedpkixparameters);
                processCRLI(date, x509crl1, x509certificate.getSerialNumber(), certstatus, extendedpkixparameters);
                processCRLJ(date, x509crl, x509certificate.getSerialNumber(), certstatus);
                if(certstatus.getCertStatus() == 8)
                    certstatus.setCertStatus(11);
                reasonsmask.addReasons(reasonsmask1);
                flag = true;
            }
            catch(AnnotatedException annotatedexception1)
            {
                annotatedexception = annotatedexception1;
            }
        if(true) goto _L2; else goto _L1
_L1:
        if(!flag)
            throw annotatedexception;
        else
            return;
    }

    private static void checkCRLs(ExtendedPKIXParameters extendedpkixparameters, X509Certificate x509certificate, Date date, X509Certificate x509certificate1, PublicKey publickey, List list)
        throws AnnotatedException
    {
        Object obj = null;
        CRLDistPoint crldistpoint = null;
        try
        {
            crldistpoint = CRLDistPoint.getInstance(CertPathValidatorUtilities.getExtensionValue(x509certificate, CRL_DISTRIBUTION_POINTS));
        }
        catch(Exception exception)
        {
            throw new AnnotatedException("CRL distribution point extension could not be read.", exception);
        }
        try
        {
            CertPathValidatorUtilities.addAdditionalStoresFromCRLDistributionPoint(crldistpoint, extendedpkixparameters);
        }
        catch(AnnotatedException annotatedexception)
        {
            throw new AnnotatedException("No additional CRL locations could be decoded from CRL distribution point extension.", annotatedexception);
        }
        CertStatus certstatus = new CertStatus();
        ReasonsMask reasonsmask = new ReasonsMask();
        boolean flag = false;
        if(crldistpoint != null)
        {
            DistributionPoint adistributionpoint[] = null;
            try
            {
                adistributionpoint = crldistpoint.getDistributionPoints();
            }
            catch(Exception exception1)
            {
                throw new AnnotatedException("Distribution points could not be read.", exception1);
            }
            try
            {
                for(int i = 0; i < adistributionpoint.length && certstatus.getCertStatus() == 11 && !reasonsmask.isAllReasons(); i++)
                {
                    ExtendedPKIXParameters extendedpkixparameters1 = (ExtendedPKIXParameters)extendedpkixparameters.clone();
                    checkCRL(adistributionpoint[i], extendedpkixparameters1, x509certificate, date, x509certificate1, publickey, certstatus, reasonsmask, list);
                    flag = true;
                }

            }
            catch(AnnotatedException annotatedexception2)
            {
                obj = new AnnotatedException("No valid CRL for distribution point found.", annotatedexception2);
            }
        }
        if(certstatus.getCertStatus() == 11 && !reasonsmask.isAllReasons())
            try
            {
                DERObject derobject = null;
                try
                {
                    derobject = (new ASN1InputStream(CertPathValidatorUtilities.getEncodedIssuerPrincipal(x509certificate).getEncoded())).readObject();
                }
                catch(Exception exception2)
                {
                    throw new AnnotatedException("Issuer from certificate for CRL could not be reencoded.", exception2);
                }
                DistributionPoint distributionpoint = new DistributionPoint(new DistributionPointName(0, new GeneralNames(new GeneralName(4, derobject))), null, null);
                ExtendedPKIXParameters extendedpkixparameters2 = (ExtendedPKIXParameters)extendedpkixparameters.clone();
                checkCRL(distributionpoint, extendedpkixparameters2, x509certificate, date, x509certificate1, publickey, certstatus, reasonsmask, list);
                flag = true;
            }
            catch(AnnotatedException annotatedexception1)
            {
                obj = new AnnotatedException("No valid CRL for distribution point found.", annotatedexception1);
            }
        if(!flag)
            throw new AnnotatedException("No valid CRL found.", ((Throwable) (obj)));
        if(certstatus.getCertStatus() != 11)
        {
            String s = "Certificate revocation after " + certstatus.getRevocationDate();
            s = s + ", reason: " + crlReasons[certstatus.getCertStatus()];
            throw new AnnotatedException(s);
        }
        if(!reasonsmask.isAllReasons() && certstatus.getCertStatus() == 11)
            certstatus.setCertStatus(12);
        if(certstatus.getCertStatus() == 12)
            throw new AnnotatedException("Certificate status could not be determined.");
        else
            return;
    }

    private static final String TARGET_INFORMATION;
    private static final String NO_REV_AVAIL;
    private static final String AUTHORITY_INFO_ACCESS;

    static 
    {
        TARGET_INFORMATION = X509Extensions.TargetInformation.getId();
        NO_REV_AVAIL = X509Extensions.NoRevAvail.getId();
        AUTHORITY_INFO_ACCESS = X509Extensions.AuthorityInfoAccess.getId();
    }
}
