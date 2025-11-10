// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateUtilities.java

package org.jfree.date;

import java.util.Calendar;
import java.util.Date;

public class DateUtilities
{

    private DateUtilities()
    {
    }

    public static synchronized Date createDate(int yyyy, int month, int day)
    {
        CALENDAR.clear();
        CALENDAR.set(yyyy, month - 1, day);
        return CALENDAR.getTime();
    }

    public static synchronized Date createDate(int yyyy, int month, int day, int hour, int min)
    {
        CALENDAR.clear();
        CALENDAR.set(yyyy, month - 1, day, hour, min);
        return CALENDAR.getTime();
    }

    private static final Calendar CALENDAR = Calendar.getInstance();

}
