// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cmp:
//            InfoTypeAndValue

public class GenRepContent extends ASN1Encodable
{

    private GenRepContent(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static GenRepContent getInstance(Object obj)
    {
        if(obj instanceof GenRepContent)
            return (GenRepContent)obj;
        if(obj instanceof ASN1Sequence)
            return new GenRepContent((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public InfoTypeAndValue[] toInfoTypeAndValueArray()
    {
        InfoTypeAndValue ainfotypeandvalue[] = new InfoTypeAndValue[content.size()];
        for(int i = 0; i != ainfotypeandvalue.length; i++)
            ainfotypeandvalue[i] = InfoTypeAndValue.getInstance(content.getObjectAt(i));

        return ainfotypeandvalue;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
