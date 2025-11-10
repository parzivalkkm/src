// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.security.*;
import java.util.Collection;
import org.bouncycastle.util.Selector;
import org.bouncycastle.util.Store;

// Referenced classes of package org.bouncycastle.x509:
//            NoSuchStoreException, X509StoreSpi, X509Util, X509StoreParameters

public class X509Store
    implements Store
{

    public static X509Store getInstance(String s, X509StoreParameters x509storeparameters)
        throws NoSuchStoreException
    {
        X509Util.Implementation implementation = X509Util.getImplementation("X509Store", s);
        return createStore(implementation, x509storeparameters);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        throw new NoSuchStoreException(nosuchalgorithmexception.getMessage());
    }

    public static X509Store getInstance(String s, X509StoreParameters x509storeparameters, String s1)
        throws NoSuchStoreException, NoSuchProviderException
    {
        return getInstance(s, x509storeparameters, X509Util.getProvider(s1));
    }

    public static X509Store getInstance(String s, X509StoreParameters x509storeparameters, Provider provider)
        throws NoSuchStoreException, NoSuchProviderException
    {
        X509Util.Implementation implementation = X509Util.getImplementation("X509Store", s, provider);
        return createStore(implementation, x509storeparameters);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        throw new NoSuchStoreException(nosuchalgorithmexception.getMessage());
    }

    private static X509Store createStore(X509Util.Implementation implementation, X509StoreParameters x509storeparameters)
    {
        X509StoreSpi x509storespi = (X509StoreSpi)implementation.getEngine();
        x509storespi.engineInit(x509storeparameters);
        return new X509Store(implementation.getProvider(), x509storespi);
    }

    private X509Store(Provider provider, X509StoreSpi x509storespi)
    {
        _provider = provider;
        _spi = x509storespi;
    }

    public Provider getProvider()
    {
        return _provider;
    }

    public Collection getMatches(Selector selector)
    {
        return _spi.engineGetMatches(selector);
    }

    private Provider _provider;
    private X509StoreSpi _spi;
}
