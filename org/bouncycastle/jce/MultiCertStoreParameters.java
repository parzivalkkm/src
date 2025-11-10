// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.security.cert.CertStoreParameters;
import java.util.Collection;

public class MultiCertStoreParameters
    implements CertStoreParameters
{

    public MultiCertStoreParameters(Collection collection)
    {
        this(collection, true);
    }

    public MultiCertStoreParameters(Collection collection, boolean flag)
    {
        certStores = collection;
        searchAllStores = flag;
    }

    public Collection getCertStores()
    {
        return certStores;
    }

    public boolean getSearchAllStores()
    {
        return searchAllStores;
    }

    public Object clone()
    {
        return this;
    }

    private Collection certStores;
    private boolean searchAllStores;
}
