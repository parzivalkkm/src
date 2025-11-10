// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

public class POPODecKeyRespContent extends ASN1Encodable
{

    private POPODecKeyRespContent(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static POPODecKeyRespContent getInstance(Object obj)
    {
        if(obj instanceof POPODecKeyRespContent)
            return (POPODecKeyRespContent)obj;
        if(obj instanceof ASN1Sequence)
            return new POPODecKeyRespContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERInteger[] toDERIntegerArray()
    {
        DERInteger aderinteger[] = new DERInteger[content.size()];
        for(int i = 0; i != aderinteger.length; i++)
            aderinteger[i] = DERInteger.getInstance(content.getObjectAt(i));

        return aderinteger;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
