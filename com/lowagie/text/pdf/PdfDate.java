// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf;

import java.util.*;

// Referenced classes of package com.lowagie.text.pdf:
//            PdfString

public class PdfDate extends PdfString
{

    public PdfDate(Calendar calendar)
    {
        StringBuffer stringbuffer = new StringBuffer("D:");
        stringbuffer.append(setLength(calendar.get(1), 4));
        stringbuffer.append(setLength(calendar.get(2) + 1, 2));
        stringbuffer.append(setLength(calendar.get(5), 2));
        stringbuffer.append(setLength(calendar.get(11), 2));
        stringbuffer.append(setLength(calendar.get(12), 2));
        stringbuffer.append(setLength(calendar.get(13), 2));
        int i = (calendar.get(15) + calendar.get(16)) / 0x36ee80;
        if(i == 0)
            stringbuffer.append('Z');
        else
        if(i < 0)
        {
            stringbuffer.append('-');
            i = -i;
        } else
        {
            stringbuffer.append('+');
        }
        if(i != 0)
        {
            stringbuffer.append(setLength(i, 2)).append('\'');
            int j = Math.abs((calendar.get(15) + calendar.get(16)) / 60000) - i * 60;
            stringbuffer.append(setLength(j, 2)).append('\'');
        }
        value = stringbuffer.toString();
    }

    public PdfDate()
    {
        this(((Calendar) (new GregorianCalendar())));
    }

    private String setLength(int i, int j)
    {
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append(i);
        for(; stringbuffer.length() < j; stringbuffer.insert(0, "0"));
        stringbuffer.setLength(j);
        return stringbuffer.toString();
    }

    public String getW3CDate()
    {
        return getW3CDate(value);
    }

    public static String getW3CDate(String s)
    {
        if(s.startsWith("D:"))
            s = s.substring(2);
        StringBuffer stringbuffer = new StringBuffer();
        if(s.length() < 4)
            return "0000";
        stringbuffer.append(s.substring(0, 4));
        s = s.substring(4);
        if(s.length() < 2)
            return stringbuffer.toString();
        stringbuffer.append('-').append(s.substring(0, 2));
        s = s.substring(2);
        if(s.length() < 2)
            return stringbuffer.toString();
        stringbuffer.append('-').append(s.substring(0, 2));
        s = s.substring(2);
        if(s.length() < 2)
            return stringbuffer.toString();
        stringbuffer.append('T').append(s.substring(0, 2));
        s = s.substring(2);
        if(s.length() < 2)
        {
            stringbuffer.append(":00Z");
            return stringbuffer.toString();
        }
        stringbuffer.append(':').append(s.substring(0, 2));
        s = s.substring(2);
        if(s.length() < 2)
        {
            stringbuffer.append('Z');
            return stringbuffer.toString();
        }
        stringbuffer.append(':').append(s.substring(0, 2));
        s = s.substring(2);
        if(s.startsWith("-") || s.startsWith("+"))
        {
            String s1 = s.substring(0, 1);
            s = s.substring(1);
            String s2 = "00";
            String s4 = "00";
            if(s.length() >= 2)
            {
                String s3 = s.substring(0, 2);
                if(s.length() > 2)
                {
                    s = s.substring(3);
                    if(s.length() >= 2)
                        s4 = s.substring(0, 2);
                }
                stringbuffer.append(s1).append(s3).append(':').append(s4);
                return stringbuffer.toString();
            }
        }
        stringbuffer.append('Z');
        return stringbuffer.toString();
    }

    public static Calendar decode(String s)
    {
        try
        {
            if(s.startsWith("D:"))
                s = s.substring(2);
            int i = s.length();
            int j = s.indexOf('Z');
            GregorianCalendar gregoriancalendar;
            if(j >= 0)
            {
                i = j;
                gregoriancalendar = new GregorianCalendar(new SimpleTimeZone(0, "ZPDF"));
            } else
            {
                byte byte0 = 1;
                j = s.indexOf('+');
                if(j < 0)
                {
                    j = s.indexOf('-');
                    if(j >= 0)
                        byte0 = -1;
                }
                if(j < 0)
                {
                    gregoriancalendar = new GregorianCalendar();
                } else
                {
                    int l = Integer.parseInt(s.substring(j + 1, j + 3)) * 60;
                    if(j + 5 < s.length())
                        l += Integer.parseInt(s.substring(j + 4, j + 6));
                    gregoriancalendar = new GregorianCalendar(new SimpleTimeZone(l * byte0 * 60000, "ZPDF"));
                    i = j;
                }
            }
            gregoriancalendar.clear();
            j = 0;
            for(int k = 0; k < DATE_SPACE.length && j < i; k += 3)
            {
                gregoriancalendar.set(DATE_SPACE[k], Integer.parseInt(s.substring(j, j + DATE_SPACE[k + 1])) + DATE_SPACE[k + 2]);
                j += DATE_SPACE[k + 1];
            }

            return gregoriancalendar;
        }
        catch(Exception exception)
        {
            return null;
        }
    }

    private static final int DATE_SPACE[] = {
        1, 4, 0, 2, 2, -1, 5, 2, 0, 11, 
        2, 0, 12, 2, 0, 13, 2, 0
    };

}
