// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.PRTokeniser;
import java.io.*;
import java.net.*;
import java.util.*;

public class Utilities
{

    public Utilities()
    {
    }

    public static Set getKeySet(Hashtable hashtable)
    {
        return hashtable != null ? hashtable.keySet() : Collections.EMPTY_SET;
    }

    public static Object[][] addToArray(Object aobj[][], Object aobj1[])
    {
        if(aobj == null)
        {
            aobj = new Object[1][];
            aobj[0] = aobj1;
            return aobj;
        } else
        {
            Object aobj2[][] = new Object[aobj.length + 1][];
            System.arraycopy(((Object) (aobj)), 0, ((Object) (aobj2)), 0, aobj.length);
            aobj2[aobj.length] = aobj1;
            return aobj2;
        }
    }

    public static boolean checkTrueOrFalse(Properties properties, String s)
    {
        return "true".equalsIgnoreCase(properties.getProperty(s));
    }

    public static String unEscapeURL(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        char ac[] = s.toCharArray();
        for(int i = 0; i < ac.length; i++)
        {
            char c = ac[i];
            if(c == '%')
            {
                if(i + 2 >= ac.length)
                {
                    stringbuffer.append(c);
                    continue;
                }
                int j = PRTokeniser.getHex(ac[i + 1]);
                int k = PRTokeniser.getHex(ac[i + 2]);
                if(j < 0 || k < 0)
                {
                    stringbuffer.append(c);
                } else
                {
                    stringbuffer.append((char)(j * 16 + k));
                    i += 2;
                }
            } else
            {
                stringbuffer.append(c);
            }
        }

        return stringbuffer.toString();
    }

    public static URL toURL(String s)
        throws MalformedURLException
    {
        try
        {
            return new URL(s);
        }
        catch(Exception exception)
        {
            return (new File(s)).toURI().toURL();
        }
    }

    public static void skip(InputStream inputstream, int i)
        throws IOException
    {
        do
        {
            if(i <= 0)
                break;
            long l = inputstream.skip(i);
            if(l <= 0L)
                break;
            i = (int)((long)i - l);
        } while(true);
    }

    public static final float millimetersToPoints(float f)
    {
        return inchesToPoints(millimetersToInches(f));
    }

    public static final float millimetersToInches(float f)
    {
        return f / 25.4F;
    }

    public static final float pointsToMillimeters(float f)
    {
        return inchesToMillimeters(pointsToInches(f));
    }

    public static final float pointsToInches(float f)
    {
        return f / 72F;
    }

    public static final float inchesToMillimeters(float f)
    {
        return f * 25.4F;
    }

    public static final float inchesToPoints(float f)
    {
        return f * 72F;
    }

    public static boolean isSurrogateHigh(char c)
    {
        return c >= '\uD800' && c <= '\uDBFF';
    }

    public static boolean isSurrogateLow(char c)
    {
        return c >= '\uDC00' && c <= '\uDFFF';
    }

    public static boolean isSurrogatePair(String s, int i)
    {
        if(i < 0 || i > s.length() - 2)
            return false;
        else
            return isSurrogateHigh(s.charAt(i)) && isSurrogateLow(s.charAt(i + 1));
    }

    public static boolean isSurrogatePair(char ac[], int i)
    {
        if(i < 0 || i > ac.length - 2)
            return false;
        else
            return isSurrogateHigh(ac[i]) && isSurrogateLow(ac[i + 1]);
    }

    public static int convertToUtf32(char c, char c1)
    {
        return (c - 55296) * 1024 + (c1 - 56320) + 0x10000;
    }

    public static int convertToUtf32(char ac[], int i)
    {
        return (ac[i] - 55296) * 1024 + (ac[i + 1] - 56320) + 0x10000;
    }

    public static int convertToUtf32(String s, int i)
    {
        return (s.charAt(i) - 55296) * 1024 + (s.charAt(i + 1) - 56320) + 0x10000;
    }

    public static String convertFromUtf32(int i)
    {
        if(i < 0x10000)
        {
            return Character.toString((char)i);
        } else
        {
            i -= 0x10000;
            return new String(new char[] {
                (char)(i / 1024 + 55296), (char)(i % 1024 + 56320)
            });
        }
    }
}
