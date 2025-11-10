// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringUtils.java

package org.jfree.util;


public class StringUtils
{

    private StringUtils()
    {
    }

    public static boolean startsWithIgnoreCase(String base, String start)
    {
        if(base.length() < start.length())
            return false;
        else
            return base.regionMatches(true, 0, start, 0, start.length());
    }

    public static boolean endsWithIgnoreCase(String base, String end)
    {
        if(base.length() < end.length())
            return false;
        else
            return base.regionMatches(true, base.length() - end.length(), end, 0, end.length());
    }

    public static String getLineSeparator()
    {
        return System.getProperty("line.separator", "\n");
        Exception e;
        e;
        return "\n";
    }
}
