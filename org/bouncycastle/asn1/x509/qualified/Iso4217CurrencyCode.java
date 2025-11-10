// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509.qualified;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;

public class Iso4217CurrencyCode extends ASN1Encodable
    implements ASN1Choice
{

    public static Iso4217CurrencyCode getInstance(Object obj1)
    {
        if(obj1 == null || (obj1 instanceof Iso4217CurrencyCode))
            return (Iso4217CurrencyCode)obj1;
        if(obj1 instanceof DERInteger)
        {
            DERInteger derinteger = DERInteger.getInstance(obj1);
            int i = derinteger.getValue().intValue();
            return new Iso4217CurrencyCode(i);
        }
        if(obj1 instanceof DERPrintableString)
        {
            DERPrintableString derprintablestring = DERPrintableString.getInstance(obj1);
            return new Iso4217CurrencyCode(derprintablestring.getString());
        } else
        {
            throw new IllegalArgumentException("unknown object in getInstance");
        }
    }

    public Iso4217CurrencyCode(int i)
    {
        if(i > 999 || i < 1)
        {
            throw new IllegalArgumentException("wrong size in numeric code : not in (1..999)");
        } else
        {
            obj = new DERInteger(i);
            return;
        }
    }

    public Iso4217CurrencyCode(String s)
    {
        if(s.length() > 3)
        {
            throw new IllegalArgumentException("wrong size in alphabetic code : max size is 3");
        } else
        {
            obj = new DERPrintableString(s);
            return;
        }
    }

    public boolean isAlphabetic()
    {
        return obj instanceof DERPrintableString;
    }

    public String getAlphabetic()
    {
        return ((DERPrintableString)obj).getString();
    }

    public int getNumeric()
    {
        return ((DERInteger)obj).getValue().intValue();
    }

    public DERObject toASN1Object()
    {
        return obj.getDERObject();
    }

    final int ALPHABETIC_MAXSIZE = 3;
    final int NUMERIC_MINSIZE = 1;
    final int NUMERIC_MAXSIZE = 999;
    DEREncodable obj;
    int numeric;
}
