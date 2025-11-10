// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

public class AlgorithmIdentifier extends ASN1Encodable
{

    public static AlgorithmIdentifier getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public static AlgorithmIdentifier getInstance(Object obj)
    {
        if(obj == null || (obj instanceof AlgorithmIdentifier))
            return (AlgorithmIdentifier)obj;
        if(obj instanceof DERObjectIdentifier)
            return new AlgorithmIdentifier((DERObjectIdentifier)obj);
        if(obj instanceof String)
            return new AlgorithmIdentifier((String)obj);
        if(obj instanceof ASN1Sequence)
            return new AlgorithmIdentifier((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public AlgorithmIdentifier(DERObjectIdentifier derobjectidentifier)
    {
        parametersDefined = false;
        objectId = derobjectidentifier;
    }

    public AlgorithmIdentifier(String s)
    {
        parametersDefined = false;
        objectId = new DERObjectIdentifier(s);
    }

    public AlgorithmIdentifier(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        parametersDefined = false;
        parametersDefined = true;
        objectId = derobjectidentifier;
        parameters = derencodable;
    }

    public AlgorithmIdentifier(ASN1Sequence asn1sequence)
    {
        parametersDefined = false;
        if(asn1sequence.size() < 1 || asn1sequence.size() > 2)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        objectId = DERObjectIdentifier.getInstance(asn1sequence.getObjectAt(0));
        if(asn1sequence.size() == 2)
        {
            parametersDefined = true;
            parameters = asn1sequence.getObjectAt(1);
        } else
        {
            parameters = null;
        }
    }

    public DERObjectIdentifier getObjectId()
    {
        return objectId;
    }

    public DEREncodable getParameters()
    {
        return parameters;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(objectId);
        if(parametersDefined)
            asn1encodablevector.add(parameters);
        return new DERSequence(asn1encodablevector);
    }

    private DERObjectIdentifier objectId;
    private DEREncodable parameters;
    private boolean parametersDefined;
}
