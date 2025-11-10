// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValueTick.java

package org.jfree.chart.axis;

import org.jfree.ui.TextAnchor;

// Referenced classes of package org.jfree.chart.axis:
//            Tick, TickType

public abstract class ValueTick extends Tick
{

    public ValueTick(double value, String label, TextAnchor textAnchor, TextAnchor rotationAnchor, double angle)
    {
        this(TickType.MAJOR, value, label, textAnchor, rotationAnchor, angle);
        this.value = value;
    }

    public ValueTick(TickType tickType, double value, String label, TextAnchor textAnchor, TextAnchor rotationAnchor, double angle)
    {
        super(label, textAnchor, rotationAnchor, angle);
        this.value = value;
        this.tickType = tickType;
    }

    public double getValue()
    {
        return value;
    }

    public TickType getTickType()
    {
        return tickType;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof ValueTick))
            return false;
        ValueTick that = (ValueTick)obj;
        if(value != that.value)
            return false;
        if(!tickType.equals(that.tickType))
            return false;
        else
            return super.equals(obj);
    }

    private double value;
    private TickType tickType;
}
