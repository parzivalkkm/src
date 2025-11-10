// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509:
//            GeneralNames

public class IssuerSerial extends ASN1Encodable
{

    public static IssuerSerial getInstance(Object obj)
    {
        if(obj == null || (obj instanceof IssuerSerial))
            return (IssuerSerial)obj;
        if(obj instanceof ASN1Sequence)
            return new IssuerSerial((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static IssuerSerial getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(ASN1Sequence.getInstance(asn1taggedobject, flag));
    }

    public IssuerSerial(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 2 && asn1sequence.size() != 3)
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        issuer = GeneralNames.getInstance(asn1sequence.getObjectAt(0));
        serial = DERInteger.getInstance(asn1sequence.getObjectAt(1));
        if(asn1sequence.size() == 3)
            issuerUID = DERBitString.getInstance(asn1sequence.getObjectAt(2));
    }

    public IssuerSerial(GeneralNames generalnames, DERInteger derinteger)
    {
        issuer = generalnames;
        serial = derinteger;
    }

    public GeneralNames getIssuer()
    {
        return issuer;
    }

    public DERInteger getSerial()
    {
        return serial;
    }

    public DERBitString getIssuerUID()
    {
        return issuerUID;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(issuer);
        asn1encodablevector.add(serial);
        if(issuerUID != null)
            asn1encodablevector.add(issuerUID);
        return new DERSequence(asn1encodablevector);
    }

    GeneralNames issuer;
    DERInteger serial;
    DERBitString issuerUID;
}
