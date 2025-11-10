// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERObject;

public class SPuri
{

    public static SPuri getInstance(Object obj)
    {
        if(obj instanceof SPuri)
            return (SPuri)obj;
        if(obj instanceof DERIA5String)
            return new SPuri((DERIA5String)obj);
        else
            throw new IllegalArgumentException("unknown object in 'SPuri' factory: " + obj.getClass().getName() + ".");
    }

    public SPuri(DERIA5String deria5string)
    {
        uri = deria5string;
    }

    public DERIA5String getUri()
    {
        return uri;
    }

    public DERObject toASN1Object()
    {
        return uri.getDERObject();
    }

    private DERIA5String uri;
}
