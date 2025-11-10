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

public class X509StoreLDAPCertPairs extends X509StoreSpi
{

    public X509StoreLDAPCertPairs()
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
        if(!(selector instanceof X509CertPairStoreSelector))
        {
            return Collections.EMPTY_SET;
        } else
        {
            X509CertPairStoreSelector x509certpairstoreselector = (X509CertPairStoreSelector)selector;
            HashSet hashset = new HashSet();
            hashset.addAll(helper.getCrossCertificatePairs(x509certpairstoreselector));
            return hashset;
        }
    }

    private LDAPStoreHelper helper;
}
