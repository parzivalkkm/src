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

public class X509StoreLDAPCRLs extends X509StoreSpi
{

    public X509StoreLDAPCRLs()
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
        if(!(selector instanceof X509CRLStoreSelector))
            return Collections.EMPTY_SET;
        X509CRLStoreSelector x509crlstoreselector = (X509CRLStoreSelector)selector;
        HashSet hashset = new HashSet();
        if(x509crlstoreselector.isDeltaCRLIndicatorEnabled())
        {
            hashset.addAll(helper.getDeltaCertificateRevocationLists(x509crlstoreselector));
        } else
        {
            hashset.addAll(helper.getDeltaCertificateRevocationLists(x509crlstoreselector));
            hashset.addAll(helper.getAttributeAuthorityRevocationLists(x509crlstoreselector));
            hashset.addAll(helper.getAttributeCertificateRevocationLists(x509crlstoreselector));
            hashset.addAll(helper.getAuthorityRevocationLists(x509crlstoreselector));
            hashset.addAll(helper.getCertificateRevocationLists(x509crlstoreselector));
        }
        return hashset;
    }

    private LDAPStoreHelper helper;
}
