// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.esf:
//            SigPolicyQualifierInfo

public class SigPolicyQualifiers extends ASN1Encodable
{

    public static SigPolicyQualifiers getInstance(Object obj)
    {
        if(obj instanceof SigPolicyQualifiers)
            return (SigPolicyQualifiers)obj;
        if(obj instanceof ASN1Sequence)
            return new SigPolicyQualifiers((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in 'SigPolicyQualifiers' factory: " + obj.getClass().getName() + ".");
    }

    public SigPolicyQualifiers(ASN1Sequence asn1sequence)
    {
        qualifiers = asn1sequence;
    }

    public SigPolicyQualifiers(SigPolicyQualifierInfo asigpolicyqualifierinfo[])
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        for(int i = 0; i < asigpolicyqualifierinfo.length; i++)
            asn1encodablevector.add(asigpolicyqualifierinfo[i]);

        qualifiers = new DERSequence(asn1encodablevector);
    }

    public int size()
    {
        return qualifiers.size();
    }

    public SigPolicyQualifierInfo getStringAt(int i)
    {
        return SigPolicyQualifierInfo.getInstance(qualifiers.getObjectAt(i));
    }

    public DERObject toASN1Object()
    {
        return qualifiers;
    }

    ASN1Sequence qualifiers;
}
