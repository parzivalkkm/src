// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompositeFormat.java

package org.apache.commons.math3.util;

import java.text.*;
import java.util.Locale;

public class CompositeFormat
{

    private CompositeFormat()
    {
    }

    public static NumberFormat getDefaultNumberFormat()
    {
        return getDefaultNumberFormat(Locale.getDefault());
    }

    public static NumberFormat getDefaultNumberFormat(Locale locale)
    {
        NumberFormat nf = NumberFormat.getInstance(locale);
        nf.setMaximumFractionDigits(10);
        return nf;
    }

    public static void parseAndIgnoreWhitespace(String source, ParsePosition pos)
    {
        parseNextCharacter(source, pos);
        pos.setIndex(pos.getIndex() - 1);
    }

    public static char parseNextCharacter(String source, ParsePosition pos)
    {
        int index = pos.getIndex();
        int n = source.length();
        char ret = '\0';
        if(index < n)
        {
            char c;
            do
                c = source.charAt(index++);
            while(Character.isWhitespace(c) && index < n);
            pos.setIndex(index);
            if(index < n)
                ret = c;
        }
        return ret;
    }

    private static Number parseNumber(String source, double value, ParsePosition pos)
    {
        Number ret = null;
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        sb.append(value);
        sb.append(')');
        int n = sb.length();
        int startIndex = pos.getIndex();
        int endIndex = startIndex + n;
        if(endIndex < source.length() && source.substring(startIndex, endIndex).compareTo(sb.toString()) == 0)
        {
            ret = Double.valueOf(value);
            pos.setIndex(endIndex);
        }
        return ret;
    }

    public static Number parseNumber(String source, NumberFormat format, ParsePosition pos)
    {
        int startIndex = pos.getIndex();
        Number number = format.parse(source, pos);
        int endIndex = pos.getIndex();
        if(startIndex == endIndex)
        {
            double special[] = {
                (0.0D / 0.0D), (1.0D / 0.0D), (-1.0D / 0.0D)
            };
            int i = 0;
            do
            {
                if(i >= special.length)
                    break;
                number = parseNumber(source, special[i], pos);
                if(number != null)
                    break;
                i++;
            } while(true);
        }
        return number;
    }

    public static boolean parseFixedstring(String source, String expected, ParsePosition pos)
    {
        int startIndex = pos.getIndex();
        int endIndex = startIndex + expected.length();
        if(startIndex >= source.length() || endIndex > source.length() || source.substring(startIndex, endIndex).compareTo(expected) != 0)
        {
            pos.setIndex(startIndex);
            pos.setErrorIndex(startIndex);
            return false;
        } else
        {
            pos.setIndex(endIndex);
            return true;
        }
    }

    public static StringBuffer formatDouble(double value, NumberFormat format, StringBuffer toAppendTo, FieldPosition pos)
    {
        if(Double.isNaN(value) || Double.isInfinite(value))
        {
            toAppendTo.append('(');
            toAppendTo.append(value);
            toAppendTo.append(')');
        } else
        {
            format.format(value, toAppendTo, pos);
        }
        return toAppendTo;
    }
}
