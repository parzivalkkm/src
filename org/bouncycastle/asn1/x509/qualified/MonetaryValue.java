// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509.qualified;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;

// Referenced classes of package org.bouncycastle.asn1.x509.qualified:
//            Iso4217CurrencyCode

public class MonetaryValue extends ASN1Encodable
{

    public static MonetaryValue getInstance(Object obj)
    {
        if(obj == null || (obj instanceof MonetaryValue))
            return (MonetaryValue)obj;
        if(obj instanceof ASN1Sequence)
            return new MonetaryValue(ASN1Sequence.getInstance(obj));
        else
            throw new IllegalArgumentException("unknown object in getInstance");
    }

    public MonetaryValue(ASN1Sequence asn1sequence)
    {
        Enumeration enumeration = asn1sequence.getObjects();
        currency = Iso4217CurrencyCode.getInstance(enumeration.nextElement());
        amount = DERInteger.getInstance(enumeration.nextElement());
        exponent = DERInteger.getInstance(enumeration.nextElement());
    }

    public MonetaryValue(Iso4217CurrencyCode iso4217currencycode, int i, int j)
    {
        currency = iso4217currencycode;
        amount = new DERInteger(i);
        exponent = new DERInteger(j);
    }

    public Iso4217CurrencyCode getCurrency()
    {
        return currency;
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

    Iso4217CurrencyCode currency;
    DERInteger amount;
    DERInteger exponent;
}
