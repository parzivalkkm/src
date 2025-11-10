// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x500;

import org.bouncycastle.asn1.*;

public class DirectoryString extends ASN1Encodable
    implements ASN1Choice, DERString
{

    public static DirectoryString getInstance(Object obj)
    {
        if(obj instanceof DirectoryString)
            return (DirectoryString)obj;
        if(obj instanceof DERT61String)
            return new DirectoryString((DERT61String)obj);
        if(obj instanceof DERPrintableString)
            return new DirectoryString((DERPrintableString)obj);
        if(obj instanceof DERUniversalString)
            return new DirectoryString((DERUniversalString)obj);
        if(obj instanceof DERUTF8String)
            return new DirectoryString((DERUTF8String)obj);
        if(obj instanceof DERBMPString)
            return new DirectoryString((DERBMPString)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance");
    }

    public static DirectoryString getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        if(!flag)
            throw new IllegalArgumentException("choice item must be explicitly tagged");
        else
            return getInstance(asn1taggedobject.getObject());
    }

    private DirectoryString(DERT61String dert61string)
    {
        string = dert61string;
    }

    private DirectoryString(DERPrintableString derprintablestring)
    {
        string = derprintablestring;
    }

    private DirectoryString(DERUniversalString deruniversalstring)
    {
        string = deruniversalstring;
    }

    private DirectoryString(DERUTF8String derutf8string)
    {
        string = derutf8string;
    }

    private DirectoryString(DERBMPString derbmpstring)
    {
        string = derbmpstring;
    }

    public DirectoryString(String s)
    {
        string = new DERUTF8String(s);
    }

    public String getString()
    {
        return string.getString();
    }

    public String toString()
    {
        return string.getString();
    }

    public DERObject toASN1Object()
    {
        return ((DEREncodable)string).getDERObject();
    }

    private DERString string;
}
