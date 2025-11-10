// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.*;
import java.util.*;
import org.bouncycastle.jce.MultiCertStoreParameters;

public class MultiCertStoreSpi extends CertStoreSpi
{

    public MultiCertStoreSpi(CertStoreParameters certstoreparameters)
        throws InvalidAlgorithmParameterException
    {
        super(certstoreparameters);
        if(!(certstoreparameters instanceof MultiCertStoreParameters))
        {
            throw new InvalidAlgorithmParameterException("org.bouncycastle.jce.provider.MultiCertStoreSpi: parameter must be a MultiCertStoreParameters object\n" + certstoreparameters.toString());
        } else
        {
            params = (MultiCertStoreParameters)certstoreparameters;
            return;
        }
    }

    public Collection engineGetCertificates(CertSelector certselector)
        throws CertStoreException
    {
        Object obj;
label0:
        {
            boolean flag = params.getSearchAllStores();
            Iterator iterator = params.getCertStores().iterator();
            obj = flag ? ((Object) (new ArrayList())) : ((Object) (Collections.EMPTY_LIST));
            Collection collection;
label1:
            do
            {
                for(; iterator.hasNext(); ((List) (obj)).addAll(collection))
                {
                    CertStore certstore = (CertStore)iterator.next();
                    collection = certstore.getCertificates(certselector);
                    if(!flag)
                        continue label1;
                }

                break label0;
            } while(collection.isEmpty());
            return collection;
        }
        return ((Collection) (obj));
    }

    public Collection engineGetCRLs(CRLSelector crlselector)
        throws CertStoreException
    {
        Object obj;
label0:
        {
            boolean flag = params.getSearchAllStores();
            Iterator iterator = params.getCertStores().iterator();
            obj = flag ? ((Object) (new ArrayList())) : ((Object) (Collections.EMPTY_LIST));
            Collection collection;
label1:
            do
            {
                for(; iterator.hasNext(); ((List) (obj)).addAll(collection))
                {
                    CertStore certstore = (CertStore)iterator.next();
                    collection = certstore.getCRLs(crlselector);
                    if(!flag)
                        continue label1;
                }

                break label0;
            } while(collection.isEmpty());
            return collection;
        }
        return ((Collection) (obj));
    }

    private MultiCertStoreParameters params;
}
