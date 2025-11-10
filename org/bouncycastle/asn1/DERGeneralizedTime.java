// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.asn1;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

// Referenced classes of package org.bouncycastle.asn1:
//            ASN1Object, ASN1OctetString, ASN1TaggedObject, DEROutputStream, 
//            DERObject

public class DERGeneralizedTime extends ASN1Object
{

    public static DERGeneralizedTime getInstance(Object obj)
    {
        if(obj == null || (obj instanceof DERGeneralizedTime))
            return (DERGeneralizedTime)obj;
        if(obj instanceof ASN1OctetString)
            return new DERGeneralizedTime(((ASN1OctetString)obj).getOctets());
        else
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public static DERGeneralizedTime getInstance(ASN1TaggedObject asn1taggedobject, boolean flag)
    {
        return getInstance(asn1taggedobject.getObject());
    }

    public DERGeneralizedTime(String s)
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

    public DERGeneralizedTime(Date date)
    {
        SimpleDateFormat simpledateformat = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
        simpledateformat.setTimeZone(new SimpleTimeZone(0, "Z"));
        time = simpledateformat.format(date);
    }

    DERGeneralizedTime(byte abyte0[])
    {
        char ac[] = new char[abyte0.length];
        for(int i = 0; i != ac.length; i++)
            ac[i] = (char)(abyte0[i] & 0xff);

        time = new String(ac);
    }

    public String getTimeString()
    {
        return time;
    }

    public String getTime()
    {
        if(time.charAt(time.length() - 1) == 'Z')
            return time.substring(0, time.length() - 1) + "GMT+00:00";
        int i = time.length() - 5;
        char c = time.charAt(i);
        if(c == '-' || c == '+')
            return time.substring(0, i) + "GMT" + time.substring(i, i + 3) + ":" + time.substring(i + 3);
        i = time.length() - 3;
        c = time.charAt(i);
        if(c == '-' || c == '+')
            return time.substring(0, i) + "GMT" + time.substring(i) + ":00";
        else
            return time + calculateGMTOffset();
    }

    private String calculateGMTOffset()
    {
        String s = "+";
        TimeZone timezone = TimeZone.getDefault();
        int i = timezone.getRawOffset();
        if(i < 0)
        {
            s = "-";
            i = -i;
        }
        int j = i / 0x36ee80;
        int k = (i - j * 60 * 60 * 1000) / 60000;
        try
        {
            if(timezone.useDaylightTime() && timezone.inDaylightTime(getDate()))
                j += s.equals("+") ? 1 : -1;
        }
        catch(ParseException parseexception) { }
        return "GMT" + s + convert(j) + ":" + convert(k);
    }

    private String convert(int i)
    {
        if(i < 10)
            return "0" + i;
        else
            return Integer.toString(i);
    }

    public Date getDate()
        throws ParseException
    {
        String s = time;
        SimpleDateFormat simpledateformat;
        if(time.endsWith("Z"))
        {
            if(hasFractionalSeconds())
                simpledateformat = new SimpleDateFormat("yyyyMMddHHmmss.SSSS'Z'");
            else
                simpledateformat = new SimpleDateFormat("yyyyMMddHHmmss'Z'");
            simpledateformat.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else
        if(time.indexOf('-') > 0 || time.indexOf('+') > 0)
        {
            s = getTime();
            if(hasFractionalSeconds())
                simpledateformat = new SimpleDateFormat("yyyyMMddHHmmss.SSSSz");
            else
                simpledateformat = new SimpleDateFormat("yyyyMMddHHmmssz");
            simpledateformat.setTimeZone(new SimpleTimeZone(0, "Z"));
        } else
        {
            if(hasFractionalSeconds())
                simpledateformat = new SimpleDateFormat("yyyyMMddHHmmss.SSSS");
            else
                simpledateformat = new SimpleDateFormat("yyyyMMddHHmmss");
            simpledateformat.setTimeZone(new SimpleTimeZone(0, TimeZone.getDefault().getID()));
        }
        return simpledateformat.parse(s);
    }

    private boolean hasFractionalSeconds()
    {
        return time.indexOf('.') == 14;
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
        deroutputstream.writeEncoded(24, getOctets());
    }

    boolean asn1Equals(DERObject derobject)
    {
        if(!(derobject instanceof DERGeneralizedTime))
            return false;
        else
            return time.equals(((DERGeneralizedTime)derobject).time);
    }

    public int hashCode()
    {
        return time.hashCode();
    }

    String time;
}
