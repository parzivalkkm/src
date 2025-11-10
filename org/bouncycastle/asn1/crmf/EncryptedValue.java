// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class EncryptedValue extends ASN1Encodable
{

    private EncryptedValue(ASN1Sequence asn1sequence)
    {
        int i;
        for(i = 0; asn1sequence.getObjectAt(i) instanceof ASN1TaggedObject; i++)
        {
            ASN1TaggedObject asn1taggedobject = (ASN1TaggedObject)asn1sequence.getObjectAt(i);
            switch(asn1taggedobject.getTagNo())
            {
            case 0: // '\0'
                intendedAlg = AlgorithmIdentifier.getInstance(asn1taggedobject, false);
                break;

            case 1: // '\001'
                symmAlg = AlgorithmIdentifier.getInstance(asn1taggedobject, false);
                break;

            case 2: // '\002'
                encSymmKey = DERBitString.getInstance(asn1taggedobject, false);
                break;

            case 3: // '\003'
                keyAlg = AlgorithmIdentifier.getInstance(asn1taggedobject, false);
                break;

            case 4: // '\004'
                valueHint = ASN1OctetString.getInstance(asn1taggedobject, false);
                break;
            }
        }

        encValue = DERBitString.getInstance(asn1sequence.getObjectAt(i));
    }

    public static EncryptedValue getInstance(Object obj)
    {
        if(obj instanceof EncryptedValue)
            return (EncryptedValue)obj;
        if(obj instanceof ASN1Sequence)
            return new EncryptedValue((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        addOptional(asn1encodablevector, 0, intendedAlg);
        addOptional(asn1encodablevector, 1, symmAlg);
        addOptional(asn1encodablevector, 2, encSymmKey);
        addOptional(asn1encodablevector, 3, keyAlg);
        addOptional(asn1encodablevector, 4, valueHint);
        asn1encodablevector.add(encValue);
        return new DERSequence(asn1encodablevector);
    }

    private void addOptional(ASN1EncodableVector asn1encodablevector, int i, ASN1Encodable asn1encodable)
    {
        if(asn1encodable != null)
            asn1encodablevector.add(new DERTaggedObject(false, i, asn1encodable));
    }

    private AlgorithmIdentifier intendedAlg;
    private AlgorithmIdentifier symmAlg;
    private DERBitString encSymmKey;
    private AlgorithmIdentifier keyAlg;
    private ASN1OctetString valueHint;
    private DERBitString encValue;
}
