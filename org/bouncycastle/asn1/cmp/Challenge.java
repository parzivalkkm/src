// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class Challenge extends ASN1Encodable
{

    private Challenge(ASN1Sequence asn1sequence)
    {
        int i = 0;
        if(asn1sequence.size() == 3)
            owf = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(i++));
        witness = ASN1OctetString.getInstance(asn1sequence.getObjectAt(i++));
        challenge = ASN1OctetString.getInstance(asn1sequence.getObjectAt(i));
    }

    public static Challenge getInstance(Object obj)
    {
        if(obj instanceof Challenge)
            return (Challenge)obj;
        if(obj instanceof ASN1Sequence)
            return new Challenge((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public AlgorithmIdentifier getOwf()
    {
        return owf;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        addOptional(asn1encodablevector, owf);
        asn1encodablevector.add(witness);
        asn1encodablevector.add(challenge);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(asn1encodable);
    }

    private AlgorithmIdentifier owf;
    private ASN1OctetString witness;
    private ASN1OctetString challenge;
}
