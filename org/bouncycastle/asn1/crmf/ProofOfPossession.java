// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;

public class ProofOfPossession extends ASN1Encodable
    implements ASN1Choice
{

    private ProofOfPossession(ASN1TaggedObject asn1taggedobject)
    {
        tagNo = asn1taggedobject.getTagNo();
    }

    public static ProofOfPossession getInstance(Object obj1)
    {
        if(obj1 instanceof ProofOfPossession)
            return (ProofOfPossession)obj1;
        if(obj1 instanceof ASN1TaggedObject)
            return new ProofOfPossession((ASN1TaggedObject)obj1);
        else
            throw new IllegalArgumentException("Invalid object: " + obj1.getClass().getName());
    }

    public DERObject toASN1Object()
    {
        return new DERTaggedObject(tagNo, obj);
    }

    private int tagNo;
    private ASN1Encodable obj;
}
