// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class PKIFreeText extends ASN1Encodable
{

    public static PKIFreeText getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static PKIFreeText getInstance(Object obj)
    {
        if(obj instanceof PKIFreeText)
            return (PKIFreeText)obj;
        if(obj instanceof ASN1Sequence)
            return new PKIFreeText((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Unknown object in factory");
    }

    public PKIFreeText(ASN1Sequence asn1sequence)
    {
        for(Enumeration enumeration = asn1sequence.getObjects(); enumeration.hasMoreElements();)
            if(!(enumeration.nextElement() instanceof DERUTF8String))
                throw new IllegalArgumentException("attempt to insert non UTF8 STRING into PKIFreeText");

        strings = asn1sequence;
    }

    public PKIFreeText(DERUTF8String derutf8string)
    {
        strings = new DERSequence(derutf8string);
    }

    public int size()
    {
        return strings.size();
    }

    public DERUTF8String getStringAt(int i)
    {
        return (DERUTF8String)strings.getObjectAt(i);
    }

    public DERObject toASN1Object()
    {
        return strings;
    }

    ASN1Sequence strings;
}
