// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Values.java

package org.graphstream.ui.graphicGraph.stylesheet;

import java.util.ArrayList;
import java.util.Iterator;

// Referenced classes of package org.graphstream.ui.graphicGraph.stylesheet:
//            Value, StyleConstants

public class Values
    implements Iterable
{

    public transient Values(StyleConstants.Units units, double values[])
    {
        this.values = new ArrayList();
        this.units = units;
        double arr$[] = values;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double value = arr$[i$];
            this.values.add(Double.valueOf(value));
        }

    }

    public Values(Values other)
    {
        values = new ArrayList();
        values = new ArrayList(other.values);
        units = other.units;
    }

    public Values(Value value)
    {
        values = new ArrayList();
        values = new ArrayList();
        units = value.units;
        values.add(Double.valueOf(value.value));
    }

    public int size()
    {
        return values.size();
    }

    public int getValueCount()
    {
        return values.size();
    }

    public double get(int i)
    {
        if(i < 0)
            return ((Double)values.get(0)).doubleValue();
        if(i >= values.size())
            return ((Double)values.get(values.size() - 1)).doubleValue();
        else
            return ((Double)values.get(i)).doubleValue();
    }

    public StyleConstants.Units getUnits()
    {
        return units;
    }

    public boolean equals(Object o)
    {
        if(o != this)
        {
            if(!(o instanceof Values))
                return false;
            Values other = (Values)o;
            if(other.units != units)
                return false;
            int n = values.size();
            if(other.values.size() != n)
                return false;
            for(int i = 0; i < n; i++)
                if(!((Double)other.values.get(i)).equals(values.get(i)))
                    return false;

        }
        return true;
    }

    public Iterator iterator()
    {
        return values.iterator();
    }

    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        builder.append('(');
        double value;
        for(Iterator i$ = values.iterator(); i$.hasNext(); builder.append(value))
        {
            value = ((Double)i$.next()).doubleValue();
            builder.append(' ');
        }

        builder.append(" )");
        static class _cls1
        {

            static final int $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[];

            static 
            {
                $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units = new int[StyleConstants.Units.values().length];
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[StyleConstants.Units.GU.ordinal()] = 1;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[StyleConstants.Units.PX.ordinal()] = 2;
                }
                catch(NoSuchFieldError ex) { }
                try
                {
                    $SwitchMap$org$graphstream$ui$graphicGraph$stylesheet$StyleConstants$Units[StyleConstants.Units.PERCENTS.ordinal()] = 3;
                }
                catch(NoSuchFieldError ex) { }
            }
        }

        switch(_cls1..SwitchMap.org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units[units.ordinal()])
        {
        case 1: // '\001'
            builder.append("gu");
            break;

        case 2: // '\002'
            builder.append("px");
            break;

        case 3: // '\003'
            builder.append("%");
            break;

        default:
            builder.append("wtf (what's the fuck?)");
            break;
        }
        return builder.toString();
    }

    public void copy(Values values)
    {
        units = values.units;
        this.values.clear();
        this.values.addAll(values.values);
    }

    public transient void addValues(double values[])
    {
        double arr$[] = values;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            double value = arr$[i$];
            this.values.add(Double.valueOf(value));
        }

    }

    public void insertValue(int i, double value)
    {
        values.add(i, Double.valueOf(value));
    }

    public void setValue(int i, double value)
    {
        values.set(i, Double.valueOf(value));
    }

    public void removeValue(int i)
    {
        values.remove(i);
    }

    public void setUnits(StyleConstants.Units units)
    {
        this.units = units;
    }

    public ArrayList values;
    public StyleConstants.Units units;
}
