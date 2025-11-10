// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.cms:
//            IssuerAndSerialNumber, RecipientKeyIdentifier

public class KeyAgreeRecipientIdentifier extends ASN1Encodable
{

    private KeyAgreeRecipientIdentifier(ASN1Sequence asn1sequence)
    {
        issuerSerial = IssuerAndSerialNumber.getInstance(asn1sequence);
        rKeyID = null;
    }

    public static KeyAgreeRecipientIdentifier getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static KeyAgreeRecipientIdentifier getInstance(Object obj)
    {
        if(obj == null || (obj instanceof KeyAgreeRecipientIdentifier))
            return (KeyAgreeRecipientIdentifier)obj;
        if(obj instanceof ASN1Sequence)
            return new KeyAgreeRecipientIdentifier((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid KeyAgreeRecipientIdentifier: " + obj.getClass().getName());
    }

    public KeyAgreeRecipientIdentifier(IssuerAndSerialNumber issuerandserialnumber)
    {
        issuerSerial = issuerandserialnumber;
        rKeyID = null;
    }

    public IssuerAndSerialNumber getIssuerAndSerialNumber()
    {
        return issuerSerial;
    }

    public RecipientKeyIdentifier getRKeyID()
    {
        return rKeyID;
    }

    public DERObject toASN1Object()
    {
        if(issuerSerial != null)
            return issuerSerial.toASN1Object();
        else
            return new DERTaggedObject(false, 0, rKeyID);
    }

    private IssuerAndSerialNumber issuerSerial;
    private RecipientKeyIdentifier rKeyID;
}
