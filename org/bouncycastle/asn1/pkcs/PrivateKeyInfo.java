// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.pkcs;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PrivateKeyInfo extends ASN1Encodable
{

    public static PrivateKeyInfo getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static PrivateKeyInfo getInstance(Object obj)
    {
        if(obj instanceof PrivateKeyInfo)
            return (PrivateKeyInfo)obj;
        if(obj instanceof ASN1Sequence)
            return new PrivateKeyInfo((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public PrivateKeyInfo(AlgorithmIdentifier algorithmidentifier, DERObject derobject)
    {
        this(algorithmidentifier, derobject, null);
    }

    public PrivateKeyInfo(AlgorithmIdentifier algorithmidentifier, DERObject derobject, ASN1Set asn1set)
    {
        privKey = derobject;
        algId = algorithmidentifier;
        attributes = asn1set;
    }

    public PrivateKeyInfo(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        BigInteger biginteger = ((DERInteger)enumeration.nextElement()).getValue();
        if(biginteger.intValue() != 0)
            throw new IllegalArgumentException("wrong version for private key info");
        algId = new AlgorithmIdentifier((ASN1Sequence)enumeration.nextElement());
        try
        {
            ASN1InputStream asn1inputstream = new ASN1InputStream(((ASN1OctetString)enumeration.nextElement()).getOctets());
            privKey = asn1inputstream.readObject();
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("Error recoverying private key from sequence");
        }
        if(enumeration.hasMoreElements())
            attributes = ASN1Set.getInstance((ASN1TaggedObject)enumeration.nextElement(), false);
    }

    public AlgorithmIdentifier getAlgorithmId()
    {
        return algId;
    }

    public DERObject getPrivateKey()
    {
        return privKey;
    }

    public ASN1Set getAttributes()
    {
        return attributes;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(new DERInteger(0));
        asn1encodablevector.add(algId);
        asn1encodablevector.add(new DEROctetString(privKey));
        if(attributes != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, attributes));
        return new DERSequence(asn1encodablevector);
    }

    private DERObject privKey;
    private AlgorithmIdentifier algId;
    private ASN1Set attributes;
}
