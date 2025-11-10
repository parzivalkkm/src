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

public class X509StoreLDAPAttrCerts extends X509StoreSpi
{

    public X509StoreLDAPAttrCerts()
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
        if(!(selector instanceof X509AttributeCertStoreSelector))
        {
            return Collections.EMPTY_SET;
        } else
        {
            X509AttributeCertStoreSelector x509attributecertstoreselector = (X509AttributeCertStoreSelector)selector;
            HashSet hashset = new HashSet();
            hashset.addAll(helper.getAACertificates(x509attributecertstoreselector));
            hashset.addAll(helper.getAttributeCertificateAttributes(x509attributecertstoreselector));
            hashset.addAll(helper.getAttributeDescriptorCertificates(x509attributecertstoreselector));
            return hashset;
        }
    }

    private LDAPStoreHelper helper;
}
