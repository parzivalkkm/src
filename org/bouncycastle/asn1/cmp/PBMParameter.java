// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PBMParameter extends ASN1Encodable
{

    private PBMParameter(ASN1Sequence asn1sequence)
    {
        salt = ASN1OctetString.getInstance(asn1sequence.getObjectAt(0));
        owf = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(1));
        iterationCount = DERInteger.getInstance(asn1sequence.getObjectAt(2));
        mac = AlgorithmIdentifier.getInstance(asn1sequence.getObjectAt(3));
    }

    public static PBMParameter getInstance(Object obj)
    {
        if(obj instanceof PBMParameter)
            return (PBMParameter)obj;
        if(obj instanceof ASN1Sequence)
            return new PBMParameter((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public AlgorithmIdentifier getOwf()
    {
        return owf;
    }

    public DERInteger getIterationCount()
    {
        return iterationCount;
    }

    public AlgorithmIdentifier getMac()
    {
        return mac;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(salt);
        asn1encodablevector.add(owf);
        asn1encodablevector.add(iterationCount);
        asn1encodablevector.add(mac);
        return new DERSequence(asn1encodablevector);
    }

    private ASN1OctetString salt;
    private AlgorithmIdentifier owf;
    private DERInteger iterationCount;
    private AlgorithmIdentifier mac;
}
