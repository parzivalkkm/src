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

// Referenced classes of package org.bouncycastle.jce.provider:
//            AnnotatedException, CertPathValidatorUtilities

public class PKIXCertPathBuilderSpi extends CertPathBuilderSpi
{

    public PKIXCertPathBuilderSpi()
    {
    }

    public CertPathBuilderResult engineBuild(CertPathParameters certpathparameters)
        throws CertPathBuilderException, InvalidAlgorithmParameterException
    {
        PKIXBuilderParameters pkixbuilderparameters;
        Iterator iterator;
        ArrayList arraylist;
        HashSet hashset;
        java.security.cert.CertPath certpath;
        Object obj;
        CertificateFactory certificatefactory;
        CertPathValidator certpathvalidator;
        if(!(certpathparameters instanceof PKIXBuilderParameters))
            throw new InvalidAlgorithmParameterException("params must be a PKIXBuilderParameters instance");
        pkixbuilderparameters = (PKIXBuilderParameters)certpathparameters;
        arraylist = new ArrayList();
        hashset = new HashSet();
        certpath = null;
        obj = null;
        java.security.cert.CertSelector certselector = pkixbuilderparameters.getTargetCertConstraints();
        if(certselector == null)
            throw new CertPathBuilderException("targetCertConstraints must be non-null for CertPath building");
        Collection collection;
        try
        {
            collection = CertPathValidatorUtilities.findCertificates(certselector, pkixbuilderparameters.getCertStores());
        }
        catch(AnnotatedException annotatedexception)
        {
            throw new ExtCertPathBuilderException("Error finding target certificate.", annotatedexception.getCause());
        }
        if(collection.isEmpty())
            throw new CertPathBuilderException("no certificate found matching targetCertContraints");
        try
        {
            certificatefactory = CertificateFactory.getInstance("X.509", "BC");
            certpathvalidator = CertPathValidator.getInstance("PKIX", "BC");
        }
        catch(Exception exception)
        {
            throw new CertPathBuilderException("exception creating support classes: " + exception);
        }
        iterator = collection.iterator();
_L4:
        X509Certificate x509certificate;
        if(!iterator.hasNext())
            break MISSING_BLOCK_LABEL_379;
        x509certificate = (X509Certificate)iterator.next();
        arraylist.clear();
        hashset.clear();
_L2:
        if(x509certificate == null)
            break; /* Loop/switch isn't completed */
        arraylist.add(x509certificate);
        hashset.add(x509certificate);
        if(findTrustAnchor(x509certificate, pkixbuilderparameters.getTrustAnchors()) == null)
            break MISSING_BLOCK_LABEL_317;
        PKIXCertPathValidatorResult pkixcertpathvalidatorresult;
        certpath = certificatefactory.generateCertPath(arraylist);
        pkixcertpathvalidatorresult = (PKIXCertPathValidatorResult)certpathvalidator.validate(certpath, pkixbuilderparameters);
        return new PKIXCertPathBuilderResult(certpath, pkixcertpathvalidatorresult.getTrustAnchor(), pkixcertpathvalidatorresult.getPolicyTree(), pkixcertpathvalidatorresult.getPublicKey());
        Object obj1;
        obj1;
        obj = obj1;
        break MISSING_BLOCK_LABEL_311;
        obj1;
        obj = obj1;
        x509certificate = null;
        continue; /* Loop/switch isn't completed */
        try
        {
            X509Certificate x509certificate1 = findIssuer(x509certificate, pkixbuilderparameters.getCertStores());
            if(x509certificate1.equals(x509certificate))
            {
                x509certificate = null;
            } else
            {
                x509certificate = x509certificate1;
                if(hashset.contains(x509certificate))
                    x509certificate = null;
            }
        }
        catch(CertPathValidatorException certpathvalidatorexception)
        {
            obj = certpathvalidatorexception;
            x509certificate = null;
        }
        if(true) goto _L2; else goto _L1
_L1:
        if(true) goto _L4; else goto _L3
_L3:
        if(certpath != null)
            throw new CertPathBuilderException("found certificate chain, but could not be validated", ((Throwable) (obj)));
        else
            throw new CertPathBuilderException("unable to find certificate chain");
    }

    final TrustAnchor findTrustAnchor(X509Certificate x509certificate, Set set)
        throws CertPathBuilderException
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
            throw new CertPathBuilderException("can't get trust anchor principal", null);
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
                    X500Principal x500principal1 = new X500Principal(trustanchor.getCAName());
                    if(x500principal.equals(x500principal1))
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
            throw new CertPathBuilderException("TrustAnchor found put certificate validation failed", ((Throwable) (obj)));
        else
            return trustanchor;
    }

    private X509Certificate findIssuer(X509Certificate x509certificate, List list)
        throws CertPathValidatorException
    {
        Object obj = null;
        X509CertSelector x509certselector = new X509CertSelector();
        try
        {
            x509certselector.setSubject(x509certificate.getIssuerX500Principal().getEncoded());
        }
        catch(IOException ioexception)
        {
            throw new CertPathValidatorException("Issuer not found", null, null, -1);
        }
        Iterator iterator;
        try
        {
            iterator = CertPathValidatorUtilities.findCertificates(x509certselector, list).iterator();
        }
        catch(AnnotatedException annotatedexception)
        {
            throw new CertPathValidatorException(annotatedexception.getCause());
        }
        X509Certificate x509certificate1;
        for(x509certificate1 = null; iterator.hasNext() && x509certificate1 == null;)
        {
            x509certificate1 = (X509Certificate)iterator.next();
            try
            {
                x509certificate.verify(x509certificate1.getPublicKey());
            }
            catch(Exception exception)
            {
                obj = exception;
                x509certificate1 = null;
            }
        }

        if(x509certificate1 == null && obj == null)
            throw new CertPathValidatorException("Issuer not found", null, null, -1);
        if(x509certificate1 == null && obj != null)
            throw new CertPathValidatorException("issuer found but certificate validation failed", ((Throwable) (obj)), null, -1);
        else
            return x509certificate1;
    }
}
