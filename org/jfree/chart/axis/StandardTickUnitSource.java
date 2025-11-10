// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardTickUnitSource.java

package org.jfree.chart.axis;

import java.io.Serializable;
import java.text.DecimalFormat;

// Referenced classes of package org.jfree.chart.axis:
//            NumberTickUnit, TickUnitSource, TickUnit

public class StandardTickUnitSource
    implements TickUnitSource, Serializable
{

    public StandardTickUnitSource()
    {
    }

    public TickUnit getLargerTickUnit(TickUnit unit)
    {
        double x = unit.getSize();
        double log = Math.log(x) / LOG_10_VALUE;
        double higher = Math.ceil(log);
        return new NumberTickUnit(Math.pow(10D, higher), new DecimalFormat("0.0E0"));
    }

    public TickUnit getCeilingTickUnit(TickUnit unit)
    {
        return getLargerTickUnit(unit);
    }

    public TickUnit getCeilingTickUnit(double size)
    {
        double log = Math.log(size) / LOG_10_VALUE;
        double higher = Math.ceil(log);
        return new NumberTickUnit(Math.pow(10D, higher), new DecimalFormat("0.0E0"));
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        else
            return obj instanceof StandardTickUnitSource;
    }

    public int hashCode()
    {
        return 0;
    }

    private static final double LOG_10_VALUE = Math.log(10D);

}
