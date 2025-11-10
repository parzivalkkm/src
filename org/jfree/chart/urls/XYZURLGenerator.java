// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYZURLGenerator.java

package org.jfree.chart.urls;

import org.jfree.data.xy.XYZDataset;

// Referenced classes of package org.jfree.chart.urls:
//            XYURLGenerator

public interface XYZURLGenerator
    extends XYURLGenerator
{

    public abstract String generateURL(XYZDataset xyzdataset, int i, int j);
}
