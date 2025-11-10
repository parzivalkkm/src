// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            RecipientIdentifier

public class KeyTransRecipientInfo extends ASN1Encodable
{

    public KeyTransRecipientInfo(RecipientIdentifier recipientidentifier, AlgorithmIdentifier algorithmidentifier, ASN1OctetString asn1octetstring)
    {
        if(recipientidentifier.getDERObject() instanceof ASN1TaggedObject)
            version = new DERInteger(2);
        else
            version = new DERInteger(0);
        rid = recipientidentifier;
        keyEncryptionAlgorithm = algorithmidentifier;
        encryptedKey = asn1octetstring;
    }

    public KeyTransRecipientInfo(ASN1Sequence asn1sequence)
    {
        version = (DERInteger)asn1sequence.getObjectAt(0);
        rid = RecipientIdentifier.getInstance(asn1sequence.getObjectAt(1));
        keyEncryptionAlgorithm = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(2));
        encryptedKey = (ASN1OctetString)asn1sequence.getObjectAt(3);
    }

    public static KeyTransRecipientInfo getInstance(Object obj)
    {
        if(obj == null || (obj instanceof KeyTransRecipientInfo))
            return (KeyTransRecipientInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new KeyTransRecipientInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Illegal object in KeyTransRecipientInfo: " + obj.getClass().getName());
    }

    public DERInteger getVersion()
    {
        return version;
    }

    public RecipientIdentifier getRecipientIdentifier()
    {
        return rid;
    }

    public AlgorithmIdentifier getKeyEncryptionAlgorithm()
    {
        return keyEncryptionAlgorithm;
    }

    public ASN1OctetString getEncryptedKey()
    {
        return encryptedKey;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(version);
        asn1encodablevector.add(rid);
        asn1encodablevector.add(keyEncryptionAlgorithm);
        asn1encodablevector.add(encryptedKey);
        return new DERSequence(asn1encodablevector);
    }

    private DERInteger version;
    private RecipientIdentifier rid;
    private AlgorithmIdentifier keyEncryptionAlgorithm;
    private ASN1OctetString encryptedKey;
}
