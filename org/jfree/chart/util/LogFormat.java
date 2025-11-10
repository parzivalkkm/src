// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogFormat.java

package org.jfree.chart.util;

import java.text.*;

public class LogFormat extends NumberFormat
{

    public LogFormat()
    {
        this(10D, "10", true);
    }

    public LogFormat(double base, String baseLabel, boolean showBase)
    {
        this(base, baseLabel, "^", showBase);
    }

    public LogFormat(double base, String baseLabel, String powerLabel, boolean showBase)
    {
        formatter = new DecimalFormat("0.0#");
        if(baseLabel == null)
            throw new IllegalArgumentException("Null 'baseLabel' argument.");
        if(powerLabel == null)
        {
            throw new IllegalArgumentException("Null 'powerLabel' argument.");
        } else
        {
            this.base = base;
            baseLog = Math.log(this.base);
            this.baseLabel = baseLabel;
            this.showBase = showBase;
            this.powerLabel = powerLabel;
            return;
        }
    }

    public NumberFormat getExponentFormat()
    {
        return (NumberFormat)formatter.clone();
    }

    public void setExponentFormat(NumberFormat format)
    {
        if(format == null)
        {
            throw new IllegalArgumentException("Null 'format' argument.");
        } else
        {
            formatter = format;
            return;
        }
    }

    private double calculateLog(double value)
    {
        return Math.log(value) / baseLog;
    }

    public StringBuffer format(double number, StringBuffer toAppendTo, FieldPosition pos)
    {
        StringBuffer result = new StringBuffer();
        if(showBase)
        {
            result.append(baseLabel);
            result.append(powerLabel);
        }
        result.append(formatter.format(calculateLog(number)));
        return result;
    }

    public StringBuffer format(long number, StringBuffer toAppendTo, FieldPosition pos)
    {
        StringBuffer result = new StringBuffer();
        if(showBase)
        {
            result.append(baseLabel);
            result.append(powerLabel);
        }
        result.append(formatter.format(calculateLog(number)));
        return result;
    }

    public Number parse(String source, ParsePosition parsePosition)
    {
        return null;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof LogFormat))
            return false;
        LogFormat that = (LogFormat)obj;
        if(base != that.base)
            return false;
        if(!baseLabel.equals(that.baseLabel))
            return false;
        if(baseLog != that.baseLog)
            return false;
        if(showBase != that.showBase)
            return false;
        if(!formatter.equals(that.formatter))
            return false;
        else
            return super.equals(obj);
    }

    public Object clone()
    {
        LogFormat clone = (LogFormat)super.clone();
        clone.formatter = (NumberFormat)formatter.clone();
        return clone;
    }

    private double base;
    private double baseLog;
    private String baseLabel;
    private String powerLabel;
    private boolean showBase;
    private NumberFormat formatter;
}
