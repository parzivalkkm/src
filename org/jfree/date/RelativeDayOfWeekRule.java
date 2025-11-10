// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RelativeDayOfWeekRule.java

package org.jfree.date;


// Referenced classes of package org.jfree.date:
//            AnnualDateRule, DayAndMonthRule, SerialDate

public class RelativeDayOfWeekRule extends AnnualDateRule
{

    public RelativeDayOfWeekRule()
    {
        this(((AnnualDateRule) (new DayAndMonthRule())), 2, 1);
    }

    public RelativeDayOfWeekRule(AnnualDateRule subrule, int dayOfWeek, int relative)
    {
        this.subrule = subrule;
        this.dayOfWeek = dayOfWeek;
        this.relative = relative;
    }

    public AnnualDateRule getSubrule()
    {
        return subrule;
    }

    public void setSubrule(AnnualDateRule subrule)
    {
        this.subrule = subrule;
    }

    public int getDayOfWeek()
    {
        return dayOfWeek;
    }

    public void setDayOfWeek(int dayOfWeek)
    {
        this.dayOfWeek = dayOfWeek;
    }

    public int getRelative()
    {
        return relative;
    }

    public void setRelative(int relative)
    {
        this.relative = relative;
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        RelativeDayOfWeekRule duplicate = (RelativeDayOfWeekRule)super.clone();
        duplicate.subrule = (AnnualDateRule)duplicate.getSubrule().clone();
        return duplicate;
    }

    public SerialDate getDate(int year)
    {
        if(year < 1900 || year > 9999)
            throw new IllegalArgumentException("RelativeDayOfWeekRule.getDate(): year outside valid range.");
        SerialDate result = null;
        SerialDate base = subrule.getDate(year);
        if(base != null)
            switch(relative)
            {
            case -1: 
                result = SerialDate.getPreviousDayOfWeek(dayOfWeek, base);
                break;

            case 0: // '\0'
                result = SerialDate.getNearestDayOfWeek(dayOfWeek, base);
                break;

            case 1: // '\001'
                result = SerialDate.getFollowingDayOfWeek(dayOfWeek, base);
                break;
            }
        return result;
    }

    private AnnualDateRule subrule;
    private int dayOfWeek;
    private int relative;
}
