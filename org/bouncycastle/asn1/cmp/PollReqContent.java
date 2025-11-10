// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

public class PollReqContent extends ASN1Encodable
{

    private PollReqContent(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static PollReqContent getInstance(Object obj)
    {
        if(obj instanceof PollReqContent)
            return (PollReqContent)obj;
        if(obj instanceof ASN1Sequence)
            return new PollReqContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERInteger[][] getCertReqIds()
    {
        DERInteger aderinteger[][] = new DERInteger[content.size()][];
        for(int i = 0; i != aderinteger.length; i++)
            aderinteger[i] = seqenceToDERIntegerArray((ASN1Sequence)content.getObjectAt(i));

        return aderinteger;
    }

    private DERInteger[] seqenceToDERIntegerArray(ASN1Sequence asn1sequence)
    {
        DERInteger aderinteger[] = new DERInteger[asn1sequence.size()];
        for(int i = 0; i != aderinteger.length; i++)
            aderinteger[i] = DERInteger.getInstance(asn1sequence.getObjectAt(i));

        return aderinteger;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
