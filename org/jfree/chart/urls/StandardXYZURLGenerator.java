// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StandardXYZURLGenerator.java

package org.jfree.chart.urls;

import org.jfree.data.xy.XYZDataset;

// Referenced classes of package org.jfree.chart.urls:
//            StandardXYURLGenerator, XYZURLGenerator

public class StandardXYZURLGenerator extends StandardXYURLGenerator
    implements XYZURLGenerator
{

    public StandardXYZURLGenerator()
    {
    }

    public String generateURL(XYZDataset dataset, int series, int item)
    {
        return super.generateURL(dataset, series, item);
    }
}
