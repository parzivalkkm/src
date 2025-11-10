// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumberTick.java

package org.jfree.chart.axis;

import org.jfree.ui.TextAnchor;

// Referenced classes of package org.jfree.chart.axis:
//            ValueTick, TickType

public class NumberTick extends ValueTick
{

    public NumberTick(Number number, String label, TextAnchor textAnchor, TextAnchor rotationAnchor, double angle)
    {
        super(number.doubleValue(), label, textAnchor, rotationAnchor, angle);
        this.number = number;
    }

    public NumberTick(TickType tickType, double value, String label, TextAnchor textAnchor, TextAnchor rotationAnchor, double angle)
    {
        super(tickType, value, label, textAnchor, rotationAnchor, angle);
        number = new Double(value);
    }

    public Number getNumber()
    {
        return number;
    }

    private Number number;
}
