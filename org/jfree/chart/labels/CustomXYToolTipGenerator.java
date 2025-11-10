// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CustomXYToolTipGenerator.java

package org.jfree.chart.labels;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.jfree.data.xy.XYDataset;
import org.jfree.util.PublicCloneable;

// Referenced classes of package org.jfree.chart.labels:
//            XYToolTipGenerator

public class CustomXYToolTipGenerator
    implements XYToolTipGenerator, Cloneable, PublicCloneable, Serializable
{

    public CustomXYToolTipGenerator()
    {
        toolTipSeries = new ArrayList();
    }

    public int getListCount()
    {
        return toolTipSeries.size();
    }

    public int getToolTipCount(int list)
    {
        int result = 0;
        List tooltips = (List)toolTipSeries.get(list);
        if(tooltips != null)
            result = tooltips.size();
        return result;
    }

    public String getToolTipText(int series, int item)
    {
        String result = null;
        if(series < getListCount())
        {
            List tooltips = (List)toolTipSeries.get(series);
            if(tooltips != null && item < tooltips.size())
                result = (String)tooltips.get(item);
        }
        return result;
    }

    public void addToolTipSeries(List toolTips)
    {
        toolTipSeries.add(toolTips);
    }

    public String generateToolTip(XYDataset data, int series, int item)
    {
        return getToolTipText(series, item);
    }

    public Object clone()
        throws CloneNotSupportedException
    {
        CustomXYToolTipGenerator clone = (CustomXYToolTipGenerator)super.clone();
        if(toolTipSeries != null)
            clone.toolTipSeries = new ArrayList(toolTipSeries);
        return clone;
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(obj instanceof CustomXYToolTipGenerator)
        {
            CustomXYToolTipGenerator generator = (CustomXYToolTipGenerator)obj;
            boolean result = true;
            for(int series = 0; series < getListCount(); series++)
            {
                for(int item = 0; item < getToolTipCount(series); item++)
                {
                    String t1 = getToolTipText(series, item);
                    String t2 = generator.getToolTipText(series, item);
                    if(t1 != null)
                        result = result && t1.equals(t2);
                    else
                        result = result && t2 == null;
                }

            }

            return result;
        } else
        {
            return false;
        }
    }

    private static final long serialVersionUID = 0x77d9578899fa93b2L;
    private List toolTipSeries;
}
