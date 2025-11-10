// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;

public class POPOSigningKeyInput extends ASN1Encodable
{

    private POPOSigningKeyInput(ASN1Sequence asn1sequence)
    {
        authInfo = (ASN1Encodable)asn1sequence.getObjectAt(0);
        publicKey = SubjectPublicKeyInfo.getInstance(asn1sequence.getObjectAt(1));
    }

    public static POPOSigningKeyInput getInstance(Object obj)
    {
        if(obj instanceof POPOSigningKeyInput)
            return (POPOSigningKeyInput)obj;
        if(obj instanceof ASN1Sequence)
            return new POPOSigningKeyInput((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public SubjectPublicKeyInfo getPublicKey()
    {
        return publicKey;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(authInfo);
        asn1encodablevector.add(publicKey);
        return new DERSequence(asn1encodablevector);
    }

    private ASN1Encodable authInfo;
    private SubjectPublicKeyInfo publicKey;
}
