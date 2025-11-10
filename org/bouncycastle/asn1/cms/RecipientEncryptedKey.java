// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            KeyAgreeRecipientIdentifier

public class RecipientEncryptedKey extends ASN1Encodable
{

    private RecipientEncryptedKey(ASN1Sequence asn1sequence)
    {
        identifier = KeyAgreeRecipientIdentifier.getInstance(asn1sequence.getObjectAt(0));
        encryptedKey = (ASN1OctetString)asn1sequence.getObjectAt(1);
    }

    public static RecipientEncryptedKey getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static RecipientEncryptedKey getInstance(Object obj)
    {
        if(obj == null || (obj instanceof RecipientEncryptedKey))
            return (RecipientEncryptedKey)obj;
        if(obj instanceof ASN1Sequence)
            return new RecipientEncryptedKey((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid RecipientEncryptedKey: " + obj.getClass().getName());
    }

    public RecipientEncryptedKey(KeyAgreeRecipientIdentifier keyagreerecipientidentifier, ASN1OctetString asn1octetstring)
    {
        identifier = keyagreerecipientidentifier;
        encryptedKey = asn1octetstring;
    }

    public KeyAgreeRecipientIdentifier getIdentifier()
    {
        return identifier;
    }

    public ASN1OctetString getEncryptedKey()
    {
        return encryptedKey;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(identifier);
        asn1encodablevector.add(encryptedKey);
        return new DERSequence(asn1encodablevector);
    }

    private KeyAgreeRecipientIdentifier identifier;
    private ASN1OctetString encryptedKey;
}
