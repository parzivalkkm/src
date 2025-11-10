// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.isismtt.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

public class MonetaryLimit extends ASN1Encodable
{

    public static MonetaryLimit getInstance(Object obj)
    {
        if(obj == null || (obj instanceof MonetaryLimit))
            return (MonetaryLimit)obj;
        if(obj instanceof ASN1Sequence)
            return new MonetaryLimit(ASN1Sequence.getInstance(obj));
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    private MonetaryLimit(ASN1Sequence asn1sequence)
    {
        if(asn1sequence.size() != 3)
        {
            throw new IllegalArgumentException("Bad sequence size: " + asn1sequence.size());
        } else
        {
            Enumeration enumeration = asn1sequence.getObjects();
            currency = DERPrintableString.getInstance(enumeration.nextElement());
            amount = DERInteger.getInstance(enumeration.nextElement());
            exponent = DERInteger.getInstance(enumeration.nextElement());
            return;
        }
    }

    public MonetaryLimit(String s, int i, int j)
    {
        currency = new DERPrintableString(s, true);
        amount = new DERInteger(i);
        exponent = new DERInteger(j);
    }

    public String getCurrency()
    {
        return currency.getString();
    }

    public BigInteger getAmount()
    {
        return amount.getValue();
    }

    public BigInteger getExponent()
    {
        return exponent.getValue();
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(currency);
        asn1encodablevector.add(amount);
        asn1encodablevector.add(exponent);
        return new DERSequence(asn1encodablevector);
    }

    DERPrintableString currency;
    DERInteger amount;
    DERInteger exponent;
}
