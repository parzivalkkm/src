// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.cms;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.X509Name;

public class IssuerAndSerialNumber extends ASN1Encodable
{

    public static IssuerAndSerialNumber getInstance(Object obj)
    {
        if(obj instanceof IssuerAndSerialNumber)
            return (IssuerAndSerialNumber)obj;
        if(obj instanceof ASN1Sequence)
            return new IssuerAndSerialNumber((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Illegal object in IssuerAndSerialNumber: " + obj.getClass().getName());
    }

    public IssuerAndSerialNumber(ASN1Sequence asn1sequence)
    {
        name = X509Name.getInstance(asn1sequence.getObjectAt(0));
        serialNumber = (DERInteger)asn1sequence.getObjectAt(1);
    }

    public IssuerAndSerialNumber(X509Name x509name, BigInteger biginteger)
    {
        name = x509name;
        serialNumber = new DERInteger(biginteger);
    }

    public IssuerAndSerialNumber(X509Name x509name, DERInteger derinteger)
    {
        name = x509name;
        serialNumber = derinteger;
    }

    public X509Name getName()
    {
        return name;
    }

    public DERInteger getSerialNumber()
    {
        return serialNumber;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(name);
        asn1encodablevector.add(serialNumber);
        return new DERSequence(asn1encodablevector);
    }

    X509Name name;
    DERInteger serialNumber;
}
