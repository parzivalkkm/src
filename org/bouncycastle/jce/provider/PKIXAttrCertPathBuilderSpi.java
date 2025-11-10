// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.cert.*;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.jce.exception.ExtCertPathBuilderException;
import org.bouncycastle.x509.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            AnnotatedException, CertPathValidatorUtilities

public class PKIXAttrCertPathBuilderSpi extends CertPathBuilderSpi
{

    public PKIXAttrCertPathBuilderSpi()
    {
    }

    public CertPathBuilderResult engineBuild(CertPathParameters certpathparameters)
        throws CertPathBuilderException, InvalidAlgorithmParameterException
    {
        if(!(certpathparameters instanceof PKIXBuilderParameters) && !(certpathparameters instanceof ExtendedPKIXBuilderParameters))
            throw new InvalidAlgorithmParameterException("Parameters must be an instance of " + (java.security.cert.PKIXBuilderParameters.class).getName() + " or " + (org.bouncycastle.x509.ExtendedPKIXBuilderParameters.class).getName() + ".");
        ExtendedPKIXBuilderParameters extendedpkixbuilderparameters;
        if(certpathparameters instanceof ExtendedPKIXBuilderParameters)
            extendedpkixbuilderparameters = (ExtendedPKIXBuilderParameters)certpathparameters;
        else
            extendedpkixbuilderparameters = (ExtendedPKIXBuilderParameters)ExtendedPKIXBuilderParameters.getInstance((PKIXBuilderParameters)certpathparameters);
        ArrayList arraylist = new ArrayList();
        org.bouncycastle.util.Selector selector = extendedpkixbuilderparameters.getTargetConstraints();
        if(!(selector instanceof X509AttributeCertStoreSelector))
            throw new CertPathBuilderException("TargetConstraints must be an instance of " + (org.bouncycastle.x509.X509AttributeCertStoreSelector.class).getName() + " for " + getClass().getName() + " class.");
        Collection collection;
        try
        {
            collection = CertPathValidatorUtilities.findCertificates(selector, extendedpkixbuilderparameters.getStores());
        }
        catch(AnnotatedException annotatedexception)
        {
            throw new ExtCertPathBuilderException("Error finding target attribute certificate.", annotatedexception);
        }
        if(collection.isEmpty())
            throw new CertPathBuilderException("No attribute certificate found matching targetContraints.");
        CertPathBuilderResult certpathbuilderresult = null;
        for(Iterator iterator = collection.iterator(); iterator.hasNext() && certpathbuilderresult == null;)
        {
            X509AttributeCertificate x509attributecertificate = (X509AttributeCertificate)iterator.next();
            X509CertStoreSelector x509certstoreselector = new X509CertStoreSelector();
            java.security.Principal aprincipal[] = x509attributecertificate.getIssuer().getPrincipals();
            HashSet hashset = new HashSet();
            for(int i = 0; i < aprincipal.length; i++)
                try
                {
                    if(aprincipal[i] instanceof X500Principal)
                        x509certstoreselector.setSubject(((X500Principal)aprincipal[i]).getEncoded());
                    hashset.addAll(CertPathValidatorUtilities.findCertificates(x509certstoreselector, extendedpkixbuilderparameters.getStores()));
                }
                catch(AnnotatedException annotatedexception1)
                {
                    throw new ExtCertPathBuilderException("Public key certificate for attribute certificate cannot be searched.", annotatedexception1);
                }
                catch(IOException ioexception)
                {
                    throw new ExtCertPathBuilderException("cannot encode X500Proncipal.", ioexception);
                }

            if(hashset.isEmpty())
                throw new CertPathBuilderException("Public key certificate for attribute certificate cannot be found.");
            Iterator iterator1 = hashset.iterator();
            while(iterator1.hasNext() && certpathbuilderresult == null) 
                certpathbuilderresult = build(x509attributecertificate, (X509Certificate)iterator1.next(), extendedpkixbuilderparameters, arraylist);
        }

        if(certpathbuilderresult == null && certPathException != null)
            throw new ExtCertPathBuilderException("Possible certificate chain could not be validated.", certPathException);
        if(certpathbuilderresult == null && certPathException == null)
            throw new CertPathBuilderException("Unable to find certificate chain.");
        else
            return certpathbuilderresult;
    }

    private CertPathBuilderResult build(X509AttributeCertificate x509attributecertificate, X509Certificate x509certificate, ExtendedPKIXBuilderParameters extendedpkixbuilderparameters, List list)
    {
        CertificateFactory certificatefactory;
        CertPathValidator certpathvalidator;
        CertPathBuilderResult certpathbuilderresult;
        if(list.contains(x509certificate))
            return null;
        if(extendedpkixbuilderparameters.getExcludedCerts().contains(x509certificate))
            return null;
        if(extendedpkixbuilderparameters.getMaxPathLength() != -1 && list.size() - 1 > extendedpkixbuilderparameters.getMaxPathLength())
            return null;
        list.add(x509certificate);
        certpathbuilderresult = null;
        try
        {
            certificatefactory = CertificateFactory.getInstance("X.509", "BC");
            certpathvalidator = CertPathValidator.getInstance("PKIX", "BC");
        }
        catch(Exception exception)
        {
            throw new RuntimeException("Exception creating support classes.");
        }
        java.security.cert.CertPath certpath;
        PKIXCertPathValidatorResult pkixcertpathvalidatorresult;
        if(findTrustAnchor(x509certificate, extendedpkixbuilderparameters.getTrustAnchors()) == null)
            break MISSING_BLOCK_LABEL_192;
        try
        {
            certpath = certificatefactory.generateCertPath(list);
        }
        catch(Exception exception1)
        {
            throw new AnnotatedException("Certification path could not be constructed from certificate list.", exception1);
        }
        try
        {
            pkixcertpathvalidatorresult = (PKIXCertPathValidatorResult)certpathvalidator.validate(certpath, extendedpkixbuilderparameters);
        }
        catch(Exception exception2)
        {
            throw new AnnotatedException("Certification path could not be validated.", exception2);
        }
        return new PKIXCertPathBuilderResult(certpath, pkixcertpathvalidatorresult.getTrustAnchor(), pkixcertpathvalidatorresult.getPolicyTree(), pkixcertpathvalidatorresult.getPublicKey());
        try
        {
            try
            {
                addAdditionalStoresFromAltNames(x509certificate, extendedpkixbuilderparameters);
            }
            catch(CertificateParsingException certificateparsingexception)
            {
                throw new AnnotatedException("No additiontal X.509 stores can be added from certificate locations.", certificateparsingexception);
            }
            HashSet hashset = new HashSet();
            try
            {
                hashset.addAll(findIssuerCerts(x509certificate, extendedpkixbuilderparameters.getStores()));
                if(hashset.isEmpty())
                    hashset.addAll(findIssuerCerts(x509certificate, extendedpkixbuilderparameters.getAddionalStores()));
            }
            catch(AnnotatedException annotatedexception1)
            {
                throw new AnnotatedException("Cannot find issuer certificate for certificate in certification path.", annotatedexception1);
            }
            if(hashset.isEmpty())
                throw new AnnotatedException("No issuer certificate for certificate in certification path found.");
            Iterator iterator = hashset.iterator();
            do
            {
                if(!iterator.hasNext() || certpathbuilderresult != null)
                    break;
                X509Certificate x509certificate1 = (X509Certificate)iterator.next();
                if(!x509certificate1.getIssuerX500Principal().equals(x509certificate1.getSubjectX500Principal()))
                    certpathbuilderresult = build(x509attributecertificate, x509certificate1, extendedpkixbuilderparameters, list);
            } while(true);
        }
        catch(AnnotatedException annotatedexception)
        {
            certPathException = new AnnotatedException("No valid certification path could be build.", annotatedexception);
        }
        if(certpathbuilderresult == null)
            list.remove(x509certificate);
        return certpathbuilderresult;
    }

    private void addAdditionalStoresFromAltNames(X509Certificate x509certificate, ExtendedPKIXParameters extendedpkixparameters)
        throws CertificateParsingException
    {
        if(x509certificate.getIssuerAlternativeNames() != null)
        {
            Iterator iterator = x509certificate.getIssuerAlternativeNames().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                List list = (List)iterator.next();
                if(list.get(0).equals(new Integer(6)))
                {
                    String s = (String)list.get(1);
                    CertPathValidatorUtilities.addAdditionalStoreFromLocation(s, extendedpkixparameters);
                }
            } while(true);
        }
    }

    private TrustAnchor findTrustAnchor(X509Certificate x509certificate, Set set)
        throws AnnotatedException
    {
        Iterator iterator = set.iterator();
        TrustAnchor trustanchor = null;
        java.security.PublicKey publickey = null;
        Object obj = null;
        X509CertSelector x509certselector = new X509CertSelector();
        try
        {
            x509certselector.setSubject(x509certificate.getIssuerX500Principal().getEncoded());
        }
        catch(IOException ioexception)
        {
            throw new AnnotatedException("Cannot set subject search criteria for trust anchor.", ioexception);
        }
        do
        {
            if(!iterator.hasNext() || trustanchor != null)
                break;
            trustanchor = (TrustAnchor)iterator.next();
            if(trustanchor.getTrustedCert() != null)
            {
                if(x509certselector.match(trustanchor.getTrustedCert()))
                    publickey = trustanchor.getTrustedCert().getPublicKey();
                else
                    trustanchor = null;
            } else
            if(trustanchor.getCAName() != null && trustanchor.getCAPublicKey() != null)
                try
                {
                    X500Principal x500principal = x509certificate.getIssuerX500Principal();
                    if(x500principal.getName().equals(trustanchor.getCAName()))
                        publickey = trustanchor.getCAPublicKey();
                    else
                        trustanchor = null;
                }
                catch(IllegalArgumentException illegalargumentexception)
                {
                    trustanchor = null;
                }
            else
                trustanchor = null;
            if(publickey != null)
                try
                {
                    x509certificate.verify(publickey);
                }
                catch(Exception exception)
                {
                    obj = exception;
                    trustanchor = null;
                }
        } while(true);
        if(trustanchor == null && obj != null)
            throw new AnnotatedException("Trust anchor found, but certificate validation failed for certificate.", ((Throwable) (obj)));
        else
            return trustanchor;
    }

    private Collection findIssuerCerts(X509Certificate x509certificate, List list)
        throws AnnotatedException
    {
        X509CertStoreSelector x509certstoreselector = new X509CertStoreSelector();
        HashSet hashset = new HashSet();
        try
        {
            x509certstoreselector.setSubject(x509certificate.getIssuerX500Principal().getEncoded());
        }
        catch(IOException ioexception)
        {
            throw new AnnotatedException("Subject criteria for certificate selector to find issuer certificate could not be set.", ioexception);
        }
        Iterator iterator;
        try
        {
            iterator = CertPathValidatorUtilities.findCertificates(x509certstoreselector, list).iterator();
        }
        catch(AnnotatedException annotatedexception)
        {
            throw new AnnotatedException("Issuer certificate cannot be searched.", annotatedexception);
        }
        Object obj = null;
        boolean flag = false;
        while(iterator.hasNext()) 
        {
            X509Certificate x509certificate1 = (X509Certificate)iterator.next();
            try
            {
                x509certificate.verify(x509certificate1.getPublicKey());
                hashset.add(x509certificate1);
                flag = true;
            }
            catch(Exception exception)
            {
                obj = new AnnotatedException("Issued certificate could not be verified with issuer certificate.", exception);
            }
        }
        if(!flag && obj != null)
            throw new AnnotatedException("Issuer certificate found but certificate validation failed for certificate.", ((Throwable) (obj)));
        else
            return hashset;
    }

    private Exception certPathException;
}
