// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            AlgorithmIdentifier

public class DigestInfo extends ASN1Encodable
{

    public static DigestInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static DigestInfo getInstance(Object obj)
    {
        if(obj instanceof DigestInfo)
            return (DigestInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new DigestInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public DigestInfo(AlgorithmIdentifier algorithmidentifier, byte abyte0[])
    {
        digest = abyte0;
        algId = algorithmidentifier;
    }

    public DigestInfo(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        algId = AlgorithmIdentifier.getInstance(enumeration.nextElement());
        digest = ASN1OctetString.getInstance(enumeration.nextElement()).getOctets();
    }

    public AlgorithmIdentifier getAlgorithmId()
    {
        return algId;
    }

    public byte[] getDigest()
    {
        return digest;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(algId);
        asn1encodablevector.add(new DEROctetString(digest));
        return new DERSequence(asn1encodablevector);
    }

    private byte digest[];
    private AlgorithmIdentifier algId;
}
