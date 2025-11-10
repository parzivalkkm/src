// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.crmf;

import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.GeneralName;

public class CertId extends ASN1Encodable
{

    private CertId(ASN1Sequence asn1sequence)
    {
        issuer = GeneralName.getInstance(asn1sequence.getObjectAt(0));
        serialNumber = DERInteger.getInstance(asn1sequence.getObjectAt(1));
    }

    public static CertId getInstance(Object obj)
    {
        if(obj instanceof CertId)
            return (CertId)obj;
        if(obj instanceof ASN1Sequence)
            return new CertId((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Invalid object: " + obj.getClass().getName());
    }

    public static CertId getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public GeneralName getIssuer()
    {
        return issuer;
    }

    public DERInteger getSerialNumber()
    {
        return serialNumber;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(issuer);
        asn1encodablevector.add(serialNumber);
        return new DERSequence(asn1encodablevector);
    }

    private GeneralName issuer;
    private DERInteger serialNumber;
}
