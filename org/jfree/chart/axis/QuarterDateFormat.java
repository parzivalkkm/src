// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QuarterDateFormat.java

package org.jfree.chart.axis;

import java.io.Serializable;
import java.text.*;
import java.util.*;

public class QuarterDateFormat extends DateFormat
    implements Cloneable, Serializable
{

    public QuarterDateFormat()
    {
        this(TimeZone.getDefault());
    }

    public QuarterDateFormat(TimeZone zone)
    {
        this(zone, REGULAR_QUARTERS);
    }

    public QuarterDateFormat(TimeZone zone, String quarterSymbols[])
    {
        this(zone, quarterSymbols, false);
    }

    public QuarterDateFormat(TimeZone zone, String quarterSymbols[], boolean quarterFirst)
    {
        quarters = REGULAR_QUARTERS;
        if(zone == null)
        {
            throw new IllegalArgumentException("Null 'zone' argument.");
        } else
        {
            calendar = new GregorianCalendar(zone);
            quarters = quarterSymbols;
            this.quarterFirst = quarterFirst;
            numberFormat = NumberFormat.getNumberInstance();
            return;
        }
    }

    public StringBuffer format(Date date, StringBuffer toAppendTo, FieldPosition fieldPosition)
    {
        calendar.setTime(date);
        int year = calendar.get(1);
        int month = calendar.get(2);
        int quarter = month / 3;
        if(quarterFirst)
        {
            toAppendTo.append(quarters[quarter]);
            toAppendTo.append(" ");
            toAppendTo.append(year);
        } else
        {
            toAppendTo.append(year);
            toAppendTo.append(" ");
            toAppendTo.append(quarters[quarter]);
        }
        return toAppendTo;
    }

    public Date parse(String source, ParsePosition pos)
    {
        return null;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof QuarterDateFormat))
            return false;
        QuarterDateFormat that = (QuarterDateFormat)obj;
        if(!Arrays.equals(quarters, that.quarters))
            return false;
        if(quarterFirst != that.quarterFirst)
            return false;
        else
            return super.equals(obj);
    }

    private static final long serialVersionUID = 0xa27c298ef2112fc8L;
    public static final String REGULAR_QUARTERS[] = {
        "1", "2", "3", "4"
    };
    public static final String ROMAN_QUARTERS[] = {
        "I", "II", "III", "IV"
    };
    public static final String GREEK_QUARTERS[] = {
        "\u0391", "\u0392", "\u0393", "\u0394"
    };
    private String quarters[];
    private boolean quarterFirst;

}
