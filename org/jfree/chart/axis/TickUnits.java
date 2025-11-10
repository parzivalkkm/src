// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TickUnits.java

package org.jfree.chart.axis;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.*;

// Referenced classes of package org.jfree.chart.axis:
//            TickUnit, NumberTickUnit, TickUnitSource

public class TickUnits
    implements TickUnitSource, Cloneable, Serializable
{

    public TickUnits()
    {
        tickUnits = new ArrayList();
    }

    public void add(TickUnit unit)
    {
        if(unit == null)
        {
            throw new NullPointerException("Null 'unit' argument.");
        } else
        {
            tickUnits.add(unit);
            Collections.sort(tickUnits);
            return;
        }
    }

    public int size()
    {
        return tickUnits.size();
    }

    public TickUnit get(int pos)
    {
        return (TickUnit)tickUnits.get(pos);
    }

    public TickUnit getLargerTickUnit(TickUnit unit)
    {
        int index = Collections.binarySearch(tickUnits, unit);
        if(index >= 0)
            index++;
        else
            index = -index;
        return (TickUnit)tickUnits.get(Math.min(index, tickUnits.size() - 1));
    }

    public TickUnit getCeilingTickUnit(TickUnit unit)
    {
        int index = Collections.binarySearch(tickUnits, unit);
        if(index >= 0)
        {
            return (TickUnit)tickUnits.get(index);
        } else
        {
            index = -(index + 1);
            return (TickUnit)tickUnits.get(Math.min(index, tickUnits.size() - 1));
        }
    }

    public TickUnit getCeilingTickUnit(double size)
    {
        return getCeilingTickUnit(((TickUnit) (new NumberTickUnit(size, NumberFormat.getInstance()))));
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        TickUnits clone = (TickUnits)super.clone();
        clone.tickUnits = new ArrayList(tickUnits);
        return clone;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof TickUnits))
        {
            return false;
        } else
        {
            TickUnits that = (TickUnits)obj;
            return that.tickUnits.equals(tickUnits);
        }
    }

    private static final long serialVersionUID = 0xfbd6546cb60cb99L;
    private List tickUnits;
}
