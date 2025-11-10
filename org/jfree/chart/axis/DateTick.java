// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DateTick.java

package org.jfree.chart.axis;

import java.util.Date;
import org.jfree.ui.TextAnchor;
import org.jfree.util.ObjectUtilities;

// Referenced classes of package org.jfree.chart.axis:
//            ValueTick, TickType

public class DateTick extends ValueTick
{

    public DateTick(Date date, String label, TextAnchor textAnchor, TextAnchor rotationAnchor, double angle)
    {
        this(TickType.MAJOR, date, label, textAnchor, rotationAnchor, angle);
    }

    public DateTick(TickType tickType, Date date, String label, TextAnchor textAnchor, TextAnchor rotationAnchor, double angle)
    {
        super(tickType, date.getTime(), label, textAnchor, rotationAnchor, angle);
        this.date = date;
    }

    public Date getDate()
    {
        return date;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof DateTick))
            return false;
        DateTick that = (DateTick)obj;
        if(!ObjectUtilities.equal(date, that.date))
            return false;
        else
            return super.equals(obj);
    }

    public int hashCode()
    {
        return date.hashCode();
    }

    private Date date;
}
