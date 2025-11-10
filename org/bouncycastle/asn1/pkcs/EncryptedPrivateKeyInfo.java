// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

// Referenced classes of package org.bouncycastle.asn1.pkcs:
//            EncryptedData

public class EncryptedPrivateKeyInfo extends ASN1Encodable
{

    public EncryptedPrivateKeyInfo(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        algId = AlgorithmIdentifier.getInstance(enumeration.nextElement());
        data = (ASN1OctetString)enumeration.nextElement();
    }

    public EncryptedPrivateKeyInfo(AlgorithmIdentifier algorithmidentifier, byte abyte0[])
    {
        algId = algorithmidentifier;
        data = new DEROctetString(abyte0);
    }

    public static EncryptedPrivateKeyInfo getInstance(Object obj)
    {
        if(obj instanceof EncryptedData)
            return (EncryptedPrivateKeyInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new EncryptedPrivateKeyInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public AlgorithmIdentifier getEncryptionAlgorithm()
    {
        return algId;
    }

    public byte[] getEncryptedData()
    {
        return data.getOctets();
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(algId);
        asn1encodablevector.add(data);
        return new DERSequence(asn1encodablevector);
    }

    private AlgorithmIdentifier algId;
    private ASN1OctetString data;
}
