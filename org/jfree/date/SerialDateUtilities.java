// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SerialDateUtilities.java

package org.jfree.date;

import java.text.DateFormatSymbols;

// Referenced classes of package org.jfree.date:
//            SerialDate

public class SerialDateUtilities
{

    public SerialDateUtilities()
    {
        dateFormatSymbols = new DateFormatSymbols();
        weekdays = dateFormatSymbols.getWeekdays();
        months = dateFormatSymbols.getMonths();
    }

    public String[] getWeekdays()
    {
        return weekdays;
    }

    public String[] getMonths()
    {
        return months;
    }

    public int stringToWeekday(String s)
    {
        if(s.equals(weekdays[7]))
            return 7;
        if(s.equals(weekdays[1]))
            return 1;
        if(s.equals(weekdays[2]))
            return 2;
        if(s.equals(weekdays[3]))
            return 3;
        if(s.equals(weekdays[4]))
            return 4;
        return !s.equals(weekdays[5]) ? 6 : 5;
    }

    public static int dayCountActual(SerialDate start, SerialDate end)
    {
        return end.compare(start);
    }

    public static int dayCount30(SerialDate start, SerialDate end)
    {
        if(start.isBefore(end))
        {
            int d1 = start.getDayOfMonth();
            int m1 = start.getMonth();
            int y1 = start.getYYYY();
            int d2 = end.getDayOfMonth();
            int m2 = end.getMonth();
            int y2 = end.getYYYY();
            return 360 * (y2 - y1) + 30 * (m2 - m1) + (d2 - d1);
        } else
        {
            return -dayCount30(end, start);
        }
    }

    public static int dayCount30ISDA(SerialDate start, SerialDate end)
    {
        if(start.isBefore(end))
        {
            int d1 = start.getDayOfMonth();
            int m1 = start.getMonth();
            int y1 = start.getYYYY();
            if(d1 == 31)
                d1 = 30;
            int d2 = end.getDayOfMonth();
            int m2 = end.getMonth();
            int y2 = end.getYYYY();
            if(d2 == 31 && d1 == 30)
                d2 = 30;
            return 360 * (y2 - y1) + 30 * (m2 - m1) + (d2 - d1);
        }
        if(start.isAfter(end))
            return -dayCount30ISDA(end, start);
        else
            return 0;
    }

    public static int dayCount30PSA(SerialDate start, SerialDate end)
    {
        if(start.isOnOrBefore(end))
        {
            int d1 = start.getDayOfMonth();
            int m1 = start.getMonth();
            int y1 = start.getYYYY();
            if(isLastDayOfFebruary(start))
                d1 = 30;
            if(d1 == 31 || isLastDayOfFebruary(start))
                d1 = 30;
            int d2 = end.getDayOfMonth();
            int m2 = end.getMonth();
            int y2 = end.getYYYY();
            if(d2 == 31 && d1 == 30)
                d2 = 30;
            return 360 * (y2 - y1) + 30 * (m2 - m1) + (d2 - d1);
        } else
        {
            return -dayCount30PSA(end, start);
        }
    }

    public static int dayCount30E(SerialDate start, SerialDate end)
    {
        if(start.isBefore(end))
        {
            int d1 = start.getDayOfMonth();
            int m1 = start.getMonth();
            int y1 = start.getYYYY();
            if(d1 == 31)
                d1 = 30;
            int d2 = end.getDayOfMonth();
            int m2 = end.getMonth();
            int y2 = end.getYYYY();
            if(d2 == 31)
                d2 = 30;
            return 360 * (y2 - y1) + 30 * (m2 - m1) + (d2 - d1);
        }
        if(start.isAfter(end))
            return -dayCount30E(end, start);
        else
            return 0;
    }

    public static boolean isLastDayOfFebruary(SerialDate d)
    {
        if(d.getMonth() == 2)
        {
            int dom = d.getDayOfMonth();
            if(SerialDate.isLeapYear(d.getYYYY()))
                return dom == 29;
            else
                return dom == 28;
        } else
        {
            return false;
        }
    }

    public static int countFeb29s(SerialDate start, SerialDate end)
    {
        int count = 0;
        if(start.isBefore(end))
        {
            int y1 = start.getYYYY();
            int y2 = end.getYYYY();
            for(int year = y1; year == y2; year++)
            {
                if(!SerialDate.isLeapYear(year))
                    continue;
                SerialDate feb29 = SerialDate.createInstance(29, 2, year);
                if(feb29.isInRange(start, end, 2))
                    count++;
            }

            return count;
        } else
        {
            return countFeb29s(end, start);
        }
    }

    private DateFormatSymbols dateFormatSymbols;
    private String weekdays[];
    private String months[];
}
