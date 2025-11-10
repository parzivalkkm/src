// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DEROutputStream, 
//            DERObject

public class DERUTCTime extends ASN1Object
{

    public static DERUTCTime getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERUTCTime))
            return (DERUTCTime)obj;
        if(obj instanceof ASN1OctetString)
            return new DERUTCTime(((ASN1OctetString)obj).getOctets());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERUTCTime getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERUTCTime(String s)
    {
        time = s;
        try
        {
            getDate();
        }
        catch(ParseException parseexception)
        {
            throw new IllegalArgumentException("invalid date string: " + parseexception.getMessage());
        }
    }

    public DERUTCTime(Date date)
    {
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyMMddHHmmss'Z'");
        simpledateformat.setTimeZone(new SimpleTimeZone(0, "Z"));
        time = simpledateformat.format(date);
    }

    DERUTCTime(byte abyte0[])
    {
        char ac[] = new char[abyte0.length];
        for(int i = 0; i != ac.length; i++)
            ac[i] = (char)(abyte0[i] & 0xff);

        time = new String(ac);
    }

    public Date getDate()
        throws ParseException
    {
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyMMddHHmmssz");
        return simpledateformat.parse(getTime());
    }

    public Date getAdjustedDate()
        throws ParseException
    {
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMddHHmmssz");
        simpledateformat.setTimeZone(new SimpleTimeZone(0, "Z"));
        return simpledateformat.parse(getAdjustedTime());
    }

    public String getTime()
    {
        if(time.indexOf('-') < 0 && time.indexOf('+') < 0)
            if(time.length() == 11)
                return time.substring(0, 10) + "00GMT+00:00";
            else
                return time.substring(0, 12) + "GMT+00:00";
        int i = time.indexOf('-');
        if(i < 0)
            i = time.indexOf('+');
        String s = time;
        if(i == time.length() - 3)
            s = s + "00";
        if(i == 10)
            return s.substring(0, 10) + "00GMT" + s.substring(10, 13) + ":" + s.substring(13, 15);
        else
            return s.substring(0, 12) + "GMT" + s.substring(12, 15) + ":" + s.substring(15, 17);
    }

    public String getAdjustedTime()
    {
        String s = getTime();
        if(s.charAt(0) < '5')
            return "20" + s;
        else
            return "19" + s;
    }

    private byte[] getOctets()
    {
        char ac[] = time.toCharArray();
        byte abyte0[] = new byte[ac.length];
        for(int i = 0; i != ac.length; i++)
            abyte0[i] = (byte)ac[i];

        return abyte0;
    }

    void encode(DEROutputStream deroutputstream)
        throws IOException
    {
        deroutputstream.writeEncoded(23, getOctets());
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERUTCTime))
            return false;
        else
            return time.equals(((DERUTCTime)derobject).time);
    }

    public int hashCode()
    {
        return time.hashCode();
    }

    public String toString()
    {
        return time;
    }

    String time;
}
