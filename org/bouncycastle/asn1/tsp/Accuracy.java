// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.tsp;

import java.math.BigInteger;
import org.bouncycastle.asn1.*;

public class Accuracy extends ASN1Encodable
{

    protected Accuracy()
    {
    }

    public Accuracy(DERInteger derinteger, DERInteger derinteger1, DERInteger derinteger2)
    {
        seconds = derinteger;
        if(derinteger1 != null && (derinteger1.getValue().intValue() < 1 || derinteger1.getValue().intValue() > 999))
            throw new IllegalArgumentException("Invalid millis field : not in (1..999)");
        millis = derinteger1;
        if(derinteger2 != null && (derinteger2.getValue().intValue() < 1 || derinteger2.getValue().intValue() > 999))
        {
            throw new IllegalArgumentException("Invalid micros field : not in (1..999)");
        } else
        {
            micros = derinteger2;
            return;
        }
    }

    public Accuracy(ASN1Sequence asn1sequence)
    {
        seconds = null;
        millis = null;
        micros = null;
        for(int i = 0; i < asn1sequence.size(); i++)
        {
            if(asn1sequence.getObjectAt(i) instanceof DERInteger)
            {
                seconds = (DERInteger)asn1sequence.getObjectAt(i);
                continue;
            }
            if(!(asn1sequence.getObjectAt(i) instanceof DERTaggedObject))
                continue;
            DERTaggedObject dertaggedobject = (DERTaggedObject)asn1sequence.getObjectAt(i);
            switch(dertaggedobject.getTagNo())
            {
            case 0: // '\0'
                millis = DERInteger.getInstance(dertaggedobject, false);
                if(millis.getValue().intValue() < 1 || millis.getValue().intValue() > 999)
                    throw new IllegalArgumentException("Invalid millis field : not in (1..999).");
                break;

            case 1: // '\001'
                micros = DERInteger.getInstance(dertaggedobject, false);
                if(micros.getValue().intValue() < 1 || micros.getValue().intValue() > 999)
                    throw new IllegalArgumentException("Invalid micros field : not in (1..999).");
                break;

            default:
                throw new IllegalArgumentException("Invalig tag number");
            }
        }

    }

    public static Accuracy getInstance(Object obj)
    {
        if(obj == null || (obj instanceof Accuracy))
            return (Accuracy)obj;
        if(obj instanceof ASN1Sequence)
            return new Accuracy((ASN1Sequence)obj);
        else
            throw new IllegalArgumentException("Unknown object in 'Accuracy' factory : " + obj.getClass().getName() + ".");
    }

    public DERInteger getSeconds()
    {
        return seconds;
    }

    public DERInteger getMillis()
    {
        return millis;
    }

    public DERInteger getMicros()
    {
        return micros;
    }

    public DERObject toASN1Object()
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        if(seconds != null)
            asn1encodablevector.add(seconds);
        if(millis != null)
            asn1encodablevector.add(new DERTaggedObject(false, 0, millis));
        if(micros != null)
            asn1encodablevector.add(new DERTaggedObject(false, 1, micros));
        return new DERSequence(asn1encodablevector);
    }

    DERInteger seconds;
    DERInteger millis;
    DERInteger micros;
    protected static final int MIN_MILLIS = 1;
    protected static final int MAX_MILLIS = 999;
    protected static final int MIN_MICROS = 1;
    protected static final int MAX_MICROS = 999;
}
