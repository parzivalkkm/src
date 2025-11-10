// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import org.bouncycastle.util.Selector;

// Referenced classes of package org.bouncycastle.x509:
//            X509CertStoreSelector, X509CertificatePair

public class X509CertPairStoreSelector
    implements Selector
{

    public X509CertPairStoreSelector()
    {
    }

    public X509CertificatePair getCertPair()
    {
        return certPair;
    }

    public void setCertPair(X509CertificatePair x509certificatepair)
    {
        certPair = x509certificatepair;
    }

    public void setForwardSelector(X509CertStoreSelector x509certstoreselector)
    {
        forwardSelector = x509certstoreselector;
    }

    public void setReverseSelector(X509CertStoreSelector x509certstoreselector)
    {
        reverseSelector = x509certstoreselector;
    }

    public Object clone()
    {
        X509CertPairStoreSelector x509certpairstoreselector = new X509CertPairStoreSelector();
        x509certpairstoreselector.certPair = certPair;
        if(forwardSelector != null)
            x509certpairstoreselector.setForwardSelector((X509CertStoreSelector)forwardSelector.clone());
        if(reverseSelector != null)
            x509certpairstoreselector.setReverseSelector((X509CertStoreSelector)reverseSelector.clone());
        return x509certpairstoreselector;
    }

    public boolean match(Object obj)
    {
        if(!(obj instanceof X509CertificatePair))
            return false;
        X509CertificatePair x509certificatepair = (X509CertificatePair)obj;
        if(forwardSelector != null && !forwardSelector.match(x509certificatepair.getForward()))
            return false;
        if(reverseSelector != null && !reverseSelector.match(x509certificatepair.getReverse()))
            return false;
        if(certPair != null)
            return certPair.equals(obj);
        return true;
        Exception exception;
        exception;
        return false;
    }

    public X509CertStoreSelector getForwardSelector()
    {
        return forwardSelector;
    }

    public X509CertStoreSelector getReverseSelector()
    {
        return reverseSelector;
    }

    private X509CertStoreSelector forwardSelector;
    private X509CertStoreSelector reverseSelector;
    private X509CertificatePair certPair;
}
