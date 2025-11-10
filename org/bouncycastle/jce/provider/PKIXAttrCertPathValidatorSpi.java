// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.*;
import java.util.List;
import org.bouncycastle.jce.exception.ExtCertPathValidatorException;
import org.bouncycastle.x509.ExtendedPKIXParameters;
import org.bouncycastle.x509.X509AttributeCertStoreSelector;

// Referenced classes of package org.bouncycastle.jce.provider:
//            AnnotatedException, RFC3281CertPathUtilities, CertPathValidatorUtilities

public class PKIXAttrCertPathValidatorSpi extends CertPathValidatorSpi
{

    public PKIXAttrCertPathValidatorSpi()
    {
    }

    public CertPathValidatorResult engineValidate(CertPath certpath, CertPathParameters certpathparameters)
        throws CertPathValidatorException, InvalidAlgorithmParameterException
    {
        if(!(certpathparameters instanceof ExtendedPKIXParameters))
            throw new InvalidAlgorithmParameterException("Parameters must be a " + (org.bouncycastle.x509.ExtendedPKIXParameters.class).getName() + " instance.");
        ExtendedPKIXParameters extendedpkixparameters = (ExtendedPKIXParameters)certpathparameters;
        org.bouncycastle.util.Selector selector = extendedpkixparameters.getTargetConstraints();
        if(!(selector instanceof X509AttributeCertStoreSelector))
            throw new InvalidAlgorithmParameterException("TargetConstraints must be an instance of " + (org.bouncycastle.x509.X509AttributeCertStoreSelector.class).getName() + " for " + getClass().getName() + " class.");
        org.bouncycastle.x509.X509AttributeCertificate x509attributecertificate = ((X509AttributeCertStoreSelector)selector).getAttributeCert();
        CertPath certpath1 = RFC3281CertPathUtilities.processAttrCert1(x509attributecertificate, extendedpkixparameters);
        CertPathValidatorResult certpathvalidatorresult = RFC3281CertPathUtilities.processAttrCert2(certpath, extendedpkixparameters);
        X509Certificate x509certificate = (X509Certificate)certpath.getCertificates().get(0);
        RFC3281CertPathUtilities.processAttrCert3(x509certificate, extendedpkixparameters);
        RFC3281CertPathUtilities.processAttrCert4(x509certificate, extendedpkixparameters);
        RFC3281CertPathUtilities.processAttrCert5(x509attributecertificate, extendedpkixparameters);
        RFC3281CertPathUtilities.processAttrCert7(x509attributecertificate, certpath, certpath1, extendedpkixparameters);
        RFC3281CertPathUtilities.additionalChecks(x509attributecertificate, extendedpkixparameters);
        java.util.Date date = null;
        try
        {
            date = CertPathValidatorUtilities.getValidCertDateFromValidityModel(extendedpkixparameters, null, -1);
        }
        catch(AnnotatedException annotatedexception)
        {
            throw new ExtCertPathValidatorException("Could not get validity date from attribute certificate.", annotatedexception);
        }
        RFC3281CertPathUtilities.checkCRLs(x509attributecertificate, extendedpkixparameters, x509certificate, date);
        return certpathvalidatorresult;
    }
}
