// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.icao;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class DataGroupHash extends ASN1Encodable
{

    public static DataGroupHash getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DataGroupHash))
            return (DataGroupHash)obj;
        if(obj instanceof ASN1Sequence)
            return new DataGroupHash(ASN1Sequence.getInstance(obj));
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    public DataGroupHash(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        dataGroupNumber = DERInteger.getInstance(enumeration.nextElement());
        dataGroupHashValue = ASN1OctetString.getInstance(enumeration.nextElement());
    }

    public DataGroupHash(int i, ASN1OctetString asn1octetstring)
    {
        dataGroupNumber = new DERInteger(i);
        dataGroupHashValue = asn1octetstring;
    }

    public int getDataGroupNumber()
    {
        return dataGroupNumber.getValue().intValue();
    }

    public ASN1OctetString getDataGroupHashValue()
    {
        return dataGroupHashValue;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(dataGroupNumber);
        asn1encodablevector.add(dataGroupHashValue);
        return new DERSequence(asn1encodablevector);
    }

    DERInteger dataGroupNumber;
    ASN1OctetString dataGroupHashValue;
}
