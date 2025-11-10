// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.util.Collection;
import org.bouncycastle.util.CollectionStore;
import org.bouncycastle.util.Selector;
import org.bouncycastle.x509.*;

public class X509StoreCertPairCollection extends X509StoreSpi
{

    public X509StoreCertPairCollection()
    {
    }

    public void engineInit(X509StoreParameters x509storeparameters)
    {
        if(!(x509storeparameters instanceof X509CollectionStoreParameters))
        {
            throw new IllegalArgumentException("Initialization parameters must be an instance of " + (org.bouncycastle.x509.X509CollectionStoreParameters.class).getName() + ".");
        } else
        {
            _store = new CollectionStore(((X509CollectionStoreParameters)x509storeparameters).getCollection());
            return;
        }
    }

    public Collection engineGetMatches(Selector selector)
    {
        return _store.getMatches(selector);
    }

    private CollectionStore _store;
}
