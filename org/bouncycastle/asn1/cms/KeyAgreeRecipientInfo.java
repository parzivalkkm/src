// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            OriginatorIdentifierOrKey

public class KeyAgreeRecipientInfo extends ASN1Encodable
{

    public KeyAgreeRecipientInfo(OriginatorIdentifierOrKey originatoridentifierorkey, ASN1OctetString asn1octetstring, AlgorithmIdentifier algorithmidentifier, ASN1Sequence asn1sequence)
    {
        version = new DERInteger(3);
        originator = originatoridentifierorkey;
        ukm = asn1octetstring;
        keyEncryptionAlgorithm = algorithmidentifier;
        recipientEncryptedKeys = asn1sequence;
    }

    public KeyAgreeRecipientInfo(ASN1Sequence asn1sequence)
    {
        int i = 0;
        version = (DERInteger)asn1sequence.getObjectAt(i++);
        originator = OriginatorIdentifierOrKey.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(i++), true);
        if(asn1sequence.getObjectAt(i) instanceof ASN1TaggedObject)
            ukm = ASN1OctetString.getInstance((ASN1TaggedObject)asn1sequence.getObjectAt(i++), true);
        keyEncryptionAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(i++));
        recipientEncryptedKeys = (ASN1Sequence)asn1sequence.getObjectAt(i++);
    }

    public static KeyAgreeRecipientInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static KeyAgreeRecipientInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof KeyAgreeRecipientInfo))
            return (KeyAgreeRecipientInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new KeyAgreeRecipientInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Illegal object in KeyAgreeRecipientInfo: " + obj.getClass().getName());
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public OriginatorIdentifierOrKey getOriginator()
    {
        return originator;
    }

    public ASN1OctetString getUserKeyingMaterial()
    {
        return ukm;
    }

    public AlgorithmIdentifier getKeyEncryptionAlgorithm()
    {
        return keyEncryptionAlgorithm;
    }

    public ASN1Sequence getRecipientEncryptedKeys()
    {
        return recipientEncryptedKeys;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(new DERTaggedObject(true, 0, originator));
        if(ukm != null)
            asn1encodablevector.add(new DERTaggedObject(true, 1, ukm));
        asn1encodablevector.add(keyEncryptionAlgorithm);
        asn1encodablevector.add(recipientEncryptedKeys);
        return new DERSequence(asn1encodablevector);
    }

    private DERInteger version;
    private OriginatorIdentifierOrKey originator;
    private ASN1OctetString ukm;
    private AlgorithmIdentifier keyEncryptionAlgorithm;
    private ASN1Sequence recipientEncryptedKeys;
}
