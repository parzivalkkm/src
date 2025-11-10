// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.x509;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x500.DirectoryString;

public class AdditionalInformationSyntax extends ASN1Encodable
{

    public static AdditionalInformationSyntax getInstance(Object obj)
    {
        if(obj == null || (obj instanceof AdditionalInformationSyntax))
            return (AdditionalInformationSyntax)obj;
        if(obj instanceof DERString)
            return new AdditionalInformationSyntax(DirectoryString.getInstance(obj));
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    private AdditionalInformationSyntax(DirectoryString directorystring)
    {
        information = directorystring;
    }

    public AdditionalInformationSyntax(String s)
    {
        this(new DirectoryString(s));
    }

    public DirectoryString getInformation()
    {
        return information;
    }

    public DERObject toASN1Object()
    {
        return information.toASN1Object();
    }

    private DirectoryString information;
}
