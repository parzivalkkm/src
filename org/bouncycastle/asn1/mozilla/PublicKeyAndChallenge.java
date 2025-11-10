// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.mozilla;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

public class PublicKeyAndChallenge extends ASN1Encodable
{

    public static PublicKeyAndChallenge getInstance(Object obj)
    {
        if(obj instanceof PublicKeyAndChallenge)
            return (PublicKeyAndChallenge)obj;
        if(obj instanceof ASN1Sequence)
            return new PublicKeyAndChallenge((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unkown object in factory");
    }

    public PublicKeyAndChallenge(ASN1Sequence asn1sequence)
    {
        pkacSeq = asn1sequence;
        spki = SubjectPublicKeyInfo.getInstance(asn1sequence.getObjectAt(0));
        challenge = DERIA5String.getInstance(asn1sequence.getObjectAt(1));
    }

    public DERObject toASN1Object()
    {
        return pkacSeq;
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo()
    {
        return spki;
    }

    public DERIA5String getChallenge()
    {
        return challenge;
    }

    private ASN1Sequence pkacSeq;
    private SubjectPublicKeyInfo spki;
    private DERIA5String challenge;
}
