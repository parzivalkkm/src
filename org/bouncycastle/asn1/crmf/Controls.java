// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.crmf:
//            AttributeTypeAndValue

public class Controls extends ASN1Encodable
{

    private Controls(ASN1Sequence asn1sequence)
    {
        content = asn1sequence;
    }

    public static Controls getInstance(Object obj)
    {
        if(obj instanceof Controls)
            return (Controls)obj;
        if(obj instanceof ASN1Sequence)
            return new Controls((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public AttributeTypeAndValue[] toAttributeTypeAndValueArray()
    {
        AttributeTypeAndValue aattributetypeandvalue[] = new AttributeTypeAndValue[content.size()];
        for(int i = 0; i != aattributetypeandvalue.length; i++)
            aattributetypeandvalue[i] = AttributeTypeAndValue.getInstance(content.getObjectAt(i));

        return aattributetypeandvalue;
    }

    public DERObject toASN1Object()
    {
        return content;
    }

    private ASN1Sequence content;
}
