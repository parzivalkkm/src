// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractXYDataset.java

package org.jfree.data.xy;

import org.jfree.data.DomainOrder;
import org.jfree.data.general.AbstractSeriesDataset;

// Referenced classes of package org.jfree.data.xy:
//            XYDataset

public abstract class AbstractXYDataset extends AbstractSeriesDataset
    implements XYDataset
{

    public AbstractXYDataset()
    {
    }

    public DomainOrder getDomainOrder()
    {
        return DomainOrder.NONE;
    }

    public double getXValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number x = getX(series, item);
        if(x != null)
            result = x.doubleValue();
        return result;
    }

    public double getYValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number y = getY(series, item);
        if(y != null)
            result = y.doubleValue();
        return result;
    }
}
