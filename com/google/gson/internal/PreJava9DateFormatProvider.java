// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PreJava9DateFormatProvider.java

package com.google.gson.internal;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

public class PreJava9DateFormatProvider
{

    public PreJava9DateFormatProvider()
    {
    }

    public static DateFormat getUSDateFormat(int style)
    {
        return new SimpleDateFormat(getDateFormatPattern(style), Locale.US);
    }

    public static DateFormat getUSDateTimeFormat(int dateStyle, int timeStyle)
    {
        String pattern = (new StringBuilder()).append(getDatePartOfDateTimePattern(dateStyle)).append(" ").append(getTimePartOfDateTimePattern(timeStyle)).toString();
        return new SimpleDateFormat(pattern, Locale.US);
    }

    private static String getDateFormatPattern(int style)
    {
        switch(style)
        {
        case 3: // '\003'
            return "M/d/yy";

        case 2: // '\002'
            return "MMM d, y";

        case 1: // '\001'
            return "MMMM d, y";

        case 0: // '\0'
            return "EEEE, MMMM d, y";
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Unknown DateFormat style: ").append(style).toString());
    }

    private static String getDatePartOfDateTimePattern(int dateStyle)
    {
        switch(dateStyle)
        {
        case 3: // '\003'
            return "M/d/yy";

        case 2: // '\002'
            return "MMM d, yyyy";

        case 1: // '\001'
            return "MMMM d, yyyy";

        case 0: // '\0'
            return "EEEE, MMMM d, yyyy";
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Unknown DateFormat style: ").append(dateStyle).toString());
    }

    private static String getTimePartOfDateTimePattern(int timeStyle)
    {
        switch(timeStyle)
        {
        case 3: // '\003'
            return "h:mm a";

        case 2: // '\002'
            return "h:mm:ss a";

        case 0: // '\0'
        case 1: // '\001'
            return "h:mm:ss a z";
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Unknown DateFormat style: ").append(timeStyle).toString());
    }
}
