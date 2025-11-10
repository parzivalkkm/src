// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SymbolicXYItemLabelGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import org.jfree.data.time.*;
import org.jfree.data.xy.*;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            XYItemLabelGenerator, XYToolTipGenerator

public class SymbolicXYItemLabelGenerator
    implements XYItemLabelGenerator, XYToolTipGenerator, Cloneable, PublicCloneable, Serializable
{

    public SymbolicXYItemLabelGenerator()
    {
    }

    public String generateToolTip(XYDataset data, int series, int item)
    {
        String yStr;
        if(data instanceof YisSymbolic)
        {
            yStr = ((YisSymbolic)data).getYSymbolicValue(series, item);
        } else
        {
            double y = data.getYValue(series, item);
            yStr = Double.toString(round(y, 2));
        }
        String xStr;
        if(data instanceof XisSymbolic)
            xStr = ((XisSymbolic)data).getXSymbolicValue(series, item);
        else
        if(data instanceof TimeSeriesCollection)
        {
            RegularTimePeriod p = ((TimeSeriesCollection)data).getSeries(series).getTimePeriod(item);
            xStr = p.toString();
        } else
        {
            double x = data.getXValue(series, item);
            xStr = Double.toString(round(x, 2));
        }
        return "X: " + xStr + ", Y: " + yStr;
    }

    public String generateLabel(XYDataset dataset, int series, int category)
    {
        return null;
    }

    private static double round(double value, int nb)
    {
        if(nb <= 0)
        {
            return Math.floor(value + 0.5D);
        } else
        {
            double p = Math.pow(10D, nb);
            double tempval = Math.floor(value * p + 0.5D);
            return tempval / p;
        }
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        return super.clone();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        return obj instanceof SymbolicXYItemLabelGenerator;
    }

    public int hashCode()
    {
        int result = 127;
        return result;
    }

    private static final long serialVersionUID = 0x3700d39f972b4bfbL;
}
