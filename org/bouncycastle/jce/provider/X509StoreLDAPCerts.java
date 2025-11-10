// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.util.*;
import org.bouncycastle.jce.X509LDAPCertStoreParameters;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.StoreException;
import org.bouncycastle.x509.*;
import org.bouncycastle.x509.util.LDAPStoreHelper;

public class X509StoreLDAPCerts extends X509StoreSpi
{

    public X509StoreLDAPCerts()
    {
    }

    public void engineInit(X509StoreParameters x509storeparameters)
    {
        if(!(x509storeparameters instanceof X509LDAPCertStoreParameters))
        {
            throw new IllegalArgumentException("Initialization parameters must be an instance of " + (org.bouncycastle.jce.X509LDAPCertStoreParameters.class).getName() + ".");
        } else
        {
            helper = new LDAPStoreHelper((X509LDAPCertStoreParameters)x509storeparameters);
            return;
        }
    }

    public Collection engineGetMatches(Selector selector)
        throws StoreException
    {
        if(!(selector instanceof X509CertStoreSelector))
            return Collections.EMPTY_SET;
        X509CertStoreSelector x509certstoreselector = (X509CertStoreSelector)selector;
        HashSet hashset = new HashSet();
        if(x509certstoreselector.getBasicConstraints() > 0)
        {
            hashset.addAll(helper.getCACertificates(x509certstoreselector));
            hashset.addAll(getCertificatesFromCrossCertificatePairs(x509certstoreselector));
        } else
        if(x509certstoreselector.getBasicConstraints() == -2)
        {
            hashset.addAll(helper.getUserCertificates(x509certstoreselector));
        } else
        {
            hashset.addAll(helper.getUserCertificates(x509certstoreselector));
            hashset.addAll(helper.getCACertificates(x509certstoreselector));
            hashset.addAll(getCertificatesFromCrossCertificatePairs(x509certstoreselector));
        }
        return hashset;
    }

    private Collection getCertificatesFromCrossCertificatePairs(X509CertStoreSelector x509certstoreselector)
        throws StoreException
    {
        HashSet hashset = new HashSet();
        X509CertPairStoreSelector x509certpairstoreselector = new X509CertPairStoreSelector();
        x509certpairstoreselector.setForwardSelector(x509certstoreselector);
        x509certpairstoreselector.setReverseSelector(new X509CertStoreSelector());
        HashSet hashset1 = new HashSet(helper.getCrossCertificatePairs(x509certpairstoreselector));
        HashSet hashset2 = new HashSet();
        HashSet hashset3 = new HashSet();
        Iterator iterator = hashset1.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            X509CertificatePair x509certificatepair = (X509CertificatePair)iterator.next();
            if(x509certificatepair.getForward() != null)
                hashset2.add(x509certificatepair.getForward());
            if(x509certificatepair.getReverse() != null)
                hashset3.add(x509certificatepair.getReverse());
        } while(true);
        hashset.addAll(hashset2);
        hashset.addAll(hashset3);
        return hashset;
    }

    private LDAPStoreHelper helper;
}
