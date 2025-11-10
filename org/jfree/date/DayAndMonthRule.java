// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DayAndMonthRule.java

package org.jfree.date;


// Referenced classes of package org.jfree.date:
//            AnnualDateRule, SerialDate

public class DayAndMonthRule extends AnnualDateRule
{

    public DayAndMonthRule()
    {
        this(1, 1);
    }

    public DayAndMonthRule(int dayOfMonth, int month)
    {
        setMonth(month);
        setDayOfMonth(dayOfMonth);
    }

    public int getDayOfMonth()
    {
        return dayOfMonth;
    }

    public void setDayOfMonth(int dayOfMonth)
    {
        if(dayOfMonth < 1 || dayOfMonth > SerialDate.LAST_DAY_OF_MONTH[month])
        {
            throw new IllegalArgumentException("DayAndMonthRule(): dayOfMonth outside valid range.");
        } else
        {
            this.dayOfMonth = dayOfMonth;
            return;
        }
    }

    public int getMonth()
    {
        return month;
    }

    public void setMonth(int month)
    {
        if(!SerialDate.isValidMonthCode(month))
        {
            throw new IllegalArgumentException("DayAndMonthRule(): month code not valid.");
        } else
        {
            this.month = month;
            return;
        }
    }

    public SerialDate getDate(int yyyy)
    {
        return SerialDate.createInstance(dayOfMonth, month, yyyy);
    }

    private int dayOfMonth;
    private int month;
}
