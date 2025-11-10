// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlotUtilities.java

package org.jfree.chart.plot;

import org.jfree.data.general.DatasetUtilities;

// Referenced classes of package org.jfree.chart.plot:
//            XYPlot

public class PlotUtilities
{

    public PlotUtilities()
    {
    }

    public static boolean isEmptyOrNull(XYPlot plot)
    {
        if(plot != null)
        {
            int i = 0;
            for(int n = plot.getDatasetCount(); i < n; i++)
            {
                org.jfree.data.xy.XYDataset dataset = plot.getDataset(i);
                if(!DatasetUtilities.isEmptyOrNull(dataset))
                    return false;
            }

        }
        return true;
    }
}
