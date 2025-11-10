// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.*;
import java.util.*;

public class CertStoreCollectionSpi extends CertStoreSpi
{

    public CertStoreCollectionSpi(CertStoreParameters certstoreparameters)
        throws InvalidAlgorithmParameterException
    {
        super(certstoreparameters);
        if(!(certstoreparameters instanceof CollectionCertStoreParameters))
        {
            throw new InvalidAlgorithmParameterException("org.bouncycastle.jce.provider.CertStoreCollectionSpi: parameter must be a CollectionCertStoreParameters object\n" + certstoreparameters.toString());
        } else
        {
            params = (CollectionCertStoreParameters)certstoreparameters;
            return;
        }
    }

    public Collection engineGetCertificates(CertSelector certselector)
        throws CertStoreException
    {
        ArrayList arraylist = new ArrayList();
        Iterator iterator = params.getCollection().iterator();
        if(certselector == null)
            do
            {
                if(!iterator.hasNext())
                    break;
                Object obj = iterator.next();
                if(obj instanceof Certificate)
                    arraylist.add(obj);
            } while(true);
        else
            do
            {
                if(!iterator.hasNext())
                    break;
                Object obj1 = iterator.next();
                if((obj1 instanceof Certificate) && certselector.match((Certificate)obj1))
                    arraylist.add(obj1);
            } while(true);
        return arraylist;
    }

    public Collection engineGetCRLs(CRLSelector crlselector)
        throws CertStoreException
    {
        ArrayList arraylist = new ArrayList();
        Iterator iterator = params.getCollection().iterator();
        if(crlselector == null)
            do
            {
                if(!iterator.hasNext())
                    break;
                Object obj = iterator.next();
                if(obj instanceof CRL)
                    arraylist.add(obj);
            } while(true);
        else
            do
            {
                if(!iterator.hasNext())
                    break;
                Object obj1 = iterator.next();
                if((obj1 instanceof CRL) && crlselector.match((CRL)obj1))
                    arraylist.add(obj1);
            } while(true);
        return arraylist;
    }

    private CollectionCertStoreParameters params;
}
