// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x500.DirectoryString;

public class Restriction extends ASN1Encodable
{

    public static Restriction getInstance(Object obj)
    {
        if(obj == null || (obj instanceof Restriction))
            return (Restriction)obj;
        if(obj instanceof DERString)
            return new Restriction(DirectoryString.getInstance(obj));
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private Restriction(DirectoryString directorystring)
    {
        restriction = directorystring;
    }

    public Restriction(String s)
    {
        restriction = new DirectoryString(s);
    }

    public DirectoryString getRestriction()
    {
        return restriction;
    }

    public DERObject toASN1Object()
    {
        return restriction.toASN1Object();
    }

    private DirectoryString restriction;
}
