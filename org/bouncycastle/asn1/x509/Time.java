// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1.x509;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;
import org.bouncycastle.asn1.*;

public class Time extends ASN1Encodable
    implements ASN1Choice
{

    public static Time getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public Time(DERObject derobject)
    {
        if(!(derobject instanceof DERUTCTime) && !(derobject instanceof DERGeneralizedTime))
        {
            throw new IllegalArgumentException("unknown object passed to Time");
        } else
        {
            time = derobject;
            return;
        }
    }

    public Time(Date date)
    {
        SimpleTimeZone simpletimezone = new SimpleTimeZone(0, "Z");
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMddHHmmss");
        simpledateformat.setTimeZone(simpletimezone);
        String s = simpledateformat.format(date) + "Z";
        int i = Integer.parseInt(s.substring(0, 4));
        if(i < 1950 || i > 2049)
            time = new DERGeneralizedTime(s);
        else
            time = new DERUTCTime(s.substring(2));
    }

    public static Time getInstance(Object obj)
    {
        if(obj instanceof Time)
            return (Time)obj;
        if(obj instanceof DERUTCTime)
            return new Time((DERUTCTime)obj);
        if(obj instanceof DERGeneralizedTime)
            return new Time((DERGeneralizedTime)obj);
        else
            throw new IllegalArgumentException("unknown object in factory");
    }

    public String getTime()
    {
        if(time instanceof DERUTCTime)
            return ((DERUTCTime)time).getAdjustedTime();
        else
            return ((DERGeneralizedTime)time).getTime();
    }

    public Date getDate()
    {
        if(time instanceof DERUTCTime)
            return ((DERUTCTime)time).getAdjustedDate();
        return ((DERGeneralizedTime)time).getDate();
        ParseException parseexception;
        parseexception;
        throw new IllegalStateException("invalid date string: " + parseexception.getMessage());
    }

    public DERObject toASN1Object()
    {
        return time;
    }

    public String toString()
    {
        return getTime();
    }

    DERObject time;
}
