// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            AlgorithmIdentifier

public class SubjectPublicKeyInfo extends ASN1Encodable
{

    public static SubjectPublicKeyInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static SubjectPublicKeyInfo getInstance(Object obj)
    {
        if(obj instanceof SubjectPublicKeyInfo)
            return (SubjectPublicKeyInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new SubjectPublicKeyInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public SubjectPublicKeyInfo(AlgorithmIdentifier algorithmidentifier, DEREncodable derencodable)
    {
        keyData = new DERBitString(derencodable);
        algId = algorithmidentifier;
    }

    public SubjectPublicKeyInfo(AlgorithmIdentifier algorithmidentifier, byte abyte0[])
    {
        keyData = new DERBitString(abyte0);
        algId = algorithmidentifier;
    }

    public SubjectPublicKeyInfo(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            Enumeration enumeration = asn1sequence.getObjects();
            algId = AlgorithmIdentifier.getInstance(enumeration.nextElement());
            keyData = DERBitString.getInstance(enumeration.nextElement());
            return;
        }
    }

    public AlgorithmIdentifier getAlgorithmId()
    {
        return algId;
    }

    public DERObject getPublicKey()
        throws IOException
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(keyData.getBytes());
        return asn1inputstream.readObject();
    }

    public DERBitString getPublicKeyData()
    {
        return keyData;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(algId);
        asn1encodablevector.add(keyData);
        return new DERSequence(asn1encodablevector);
    }

    private AlgorithmIdentifier algId;
    private DERBitString keyData;
}
