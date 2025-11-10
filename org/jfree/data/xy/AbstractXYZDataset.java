// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractXYZDataset.java

package org.jfree.data.xy;


// Referenced classes of package org.jfree.data.xy:
//            AbstractXYDataset, XYZDataset

public abstract class AbstractXYZDataset extends AbstractXYDataset
    implements XYZDataset
{

    public AbstractXYZDataset()
    {
    }

    public double getZValue(int series, int item)
    {
        double result = (0.0D / 0.0D);
        Number z = getZ(series, item);
        if(z != null)
            result = z.doubleValue();
        return result;
    }
}
