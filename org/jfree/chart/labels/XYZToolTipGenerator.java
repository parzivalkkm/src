// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYZToolTipGenerator.java

package org.jfree.chart.labels;

import org.jfree.data.xy.XYZDataset;

// Referenced classes of package org.jfree.chart.labels:
//            XYToolTipGenerator

public interface XYZToolTipGenerator
    extends XYToolTipGenerator
{

    public abstract String generateToolTip(XYZDataset xyzdataset, int i, int j);
}
