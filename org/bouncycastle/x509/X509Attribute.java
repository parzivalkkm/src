// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.Attribute;

public class X509Attribute extends ASN1Encodable
{

    X509Attribute(ASN1Encodable asn1encodable)
    {
        attr = Attribute.getInstance(asn1encodable);
    }

    public X509Attribute(String s, ASN1Encodable asn1encodable)
    {
        attr = new Attribute(new DERObjectIdentifier(s), new DERSet(asn1encodable));
    }

    public X509Attribute(String s, ASN1EncodableVector asn1encodablevector)
    {
        attr = new Attribute(new DERObjectIdentifier(s), new DERSet(asn1encodablevector));
    }

    public String getOID()
    {
        return attr.getAttrType().getId();
    }

    public ASN1Encodable[] getValues()
    {
        ASN1Set asn1set = attr.getAttrValues();
        ASN1Encodable aasn1encodable[] = new ASN1Encodable[asn1set.size()];
        for(int i = 0; i != asn1set.size(); i++)
            aasn1encodable[i] = (ASN1Encodable)asn1set.getObjectAt(i);

        return aasn1encodable;
    }

    public DERObject toASN1Object()
    {
        return attr.toASN1Object();
    }

    Attribute attr;
}
