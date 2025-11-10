// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.DERInteger;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.x509.X509Extensions;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Selector;
import org.bouncycastle.x509.extension.X509ExtensionUtil;

// Referenced classes of package org.bouncycastle.x509:
//            X509AttributeCertificate

public class X509CRLStoreSelector extends X509CRLSelector
    implements Selector
{

    public X509CRLStoreSelector()
    {
        issuers = new HashSet();
        deltaCRLIndicator = false;
        completeCRLEnabled = false;
        maxBaseCRLNumber = null;
        issuingDistributionPoint = null;
        issuingDistributionPointEnabled = false;
    }

    public boolean isIssuingDistributionPointEnabled()
    {
        return issuingDistributionPointEnabled;
    }

    public void setIssuingDistributionPointEnabled(boolean flag)
    {
        issuingDistributionPointEnabled = flag;
    }

    public void setAttrCertificateChecking(X509AttributeCertificate x509attributecertificate)
    {
        attrCertChecking = x509attributecertificate;
    }

    public X509AttributeCertificate getAttrCertificateChecking()
    {
        return attrCertChecking;
    }

    public boolean match(Object obj)
    {
        if(!(obj instanceof X509CRL))
            return false;
        X509CRL x509crl = (X509CRL)obj;
        DERInteger derinteger = null;
        try
        {
            byte abyte0[] = x509crl.getExtensionValue(X509Extensions.DeltaCRLIndicator.getId());
            if(abyte0 != null)
                derinteger = DERInteger.getInstance(X509ExtensionUtil.fromExtensionValue(abyte0));
        }
        catch(Exception exception)
        {
            return false;
        }
        if(isDeltaCRLIndicatorEnabled() && derinteger == null)
            return false;
        if(isCompleteCRLEnabled() && derinteger != null)
            return false;
        if(derinteger != null && maxBaseCRLNumber != null && derinteger.getPositiveValue().compareTo(maxBaseCRLNumber) == 1)
            return false;
        if(issuingDistributionPointEnabled)
        {
            byte abyte1[] = x509crl.getExtensionValue(X509Extensions.IssuingDistributionPoint.getId());
            if(issuingDistributionPoint == null)
            {
                if(abyte1 != null)
                    return false;
            } else
            if(!Arrays.areEqual(abyte1, issuingDistributionPoint))
                return false;
        }
        return super.match((X509CRL)obj);
    }

    public boolean isDeltaCRLIndicatorEnabled()
    {
        return deltaCRLIndicator;
    }

    public void setDeltaCRLIndicatorEnabled(boolean flag)
    {
        deltaCRLIndicator = flag;
    }

    public static X509CRLStoreSelector getInstance(X509CRLSelector x509crlselector)
    {
        if(x509crlselector == null)
            throw new IllegalArgumentException("cannot create from null selector");
        X509CRLStoreSelector x509crlstoreselector = new X509CRLStoreSelector();
        x509crlstoreselector.setCertificateChecking(x509crlselector.getCertificateChecking());
        x509crlstoreselector.setDateAndTime(x509crlselector.getDateAndTime());
        try
        {
            x509crlstoreselector.setIssuerNames(x509crlselector.getIssuerNames());
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException(ioexception.getMessage());
        }
        x509crlstoreselector.setMaxCRLNumber(x509crlselector.getMaxCRL());
        x509crlstoreselector.setMinCRLNumber(x509crlselector.getMinCRL());
        return x509crlstoreselector;
    }

    public Object clone()
    {
        X509CRLStoreSelector x509crlstoreselector = getInstance(this);
        x509crlstoreselector.deltaCRLIndicator = deltaCRLIndicator;
        x509crlstoreselector.completeCRLEnabled = completeCRLEnabled;
        x509crlstoreselector.maxBaseCRLNumber = maxBaseCRLNumber;
        x509crlstoreselector.attrCertChecking = attrCertChecking;
        x509crlstoreselector.issuingDistributionPointEnabled = issuingDistributionPointEnabled;
        x509crlstoreselector.issuingDistributionPoint = Arrays.clone(issuingDistributionPoint);
        return x509crlstoreselector;
    }

    public void setIssuers(Collection collection)
    {
        issuers = new HashSet(collection);
        HashSet hashset = new HashSet();
        for(Iterator iterator = collection.iterator(); iterator.hasNext(); hashset.add(((X500Principal)iterator.next()).getEncoded()));
        try
        {
            setIssuerNames(hashset);
        }
        catch(IOException ioexception)
        {
            throw new IllegalStateException("malformed issuer name set");
        }
    }

    public Collection getIssuers()
    {
        return new HashSet(issuers);
    }

    public boolean isCompleteCRLEnabled()
    {
        return completeCRLEnabled;
    }

    public void setCompleteCRLEnabled(boolean flag)
    {
        completeCRLEnabled = flag;
    }

    public BigInteger getMaxBaseCRLNumber()
    {
        return maxBaseCRLNumber;
    }

    public void setMaxBaseCRLNumber(BigInteger biginteger)
    {
        maxBaseCRLNumber = biginteger;
    }

    public byte[] getIssuingDistributionPoint()
    {
        return Arrays.clone(issuingDistributionPoint);
    }

    public void setIssuingDistributionPoint(byte abyte0[])
    {
        issuingDistributionPoint = Arrays.clone(abyte0);
    }

    private Set issuers;
    private boolean deltaCRLIndicator;
    private boolean completeCRLEnabled;
    private BigInteger maxBaseCRLNumber;
    private byte issuingDistributionPoint[];
    private boolean issuingDistributionPointEnabled;
    private X509AttributeCertificate attrCertChecking;
}
