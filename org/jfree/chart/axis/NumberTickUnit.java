// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberTickUnit.java

package org.jfree.chart.axis;

import java.io.Serializable;
import java.text.NumberFormat;

// Referenced classes of package org.jfree.chart.axis:
//            TickUnit

public class NumberTickUnit extends TickUnit
    implements Serializable
{

    public NumberTickUnit(double size)
    {
        this(size, NumberFormat.getNumberInstance());
    }

    public NumberTickUnit(double size, NumberFormat formatter)
    {
        super(size);
        if(formatter == null)
        {
            throw new IllegalArgumentException("Null 'formatter' argument.");
        } else
        {
            this.formatter = formatter;
            return;
        }
    }

    public NumberTickUnit(double size, NumberFormat formatter, int minorTickCount)
    {
        super(size, minorTickCount);
        if(formatter == null)
        {
            throw new IllegalArgumentException("Null 'formatter' argument.");
        } else
        {
            this.formatter = formatter;
            return;
        }
    }

    public String valueToString(double value)
    {
        return formatter.format(value);
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof NumberTickUnit))
            return false;
        if(!super.equals(obj))
            return false;
        NumberTickUnit that = (NumberTickUnit)obj;
        return formatter.equals(that.formatter);
    }

    public String toString()
    {
        return "[size=" + valueToString(getSize()) + "]";
    }

    public int hashCode()
    {
        int result = super.hashCode();
        result = 29 * result + (formatter == null ? 0 : formatter.hashCode());
        return result;
    }

    private static final long serialVersionUID = 0x356c0706a5cab32aL;
    private NumberFormat formatter;
}
