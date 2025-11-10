// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OutlierList.java

package org.jfree.chart.renderer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Referenced classes of package org.jfree.chart.renderer:
//            Outlier

public class OutlierList
{

    public OutlierList(Outlier outlier)
    {
        multiple = false;
        outliers = new ArrayList();
        setAveragedOutlier(outlier);
    }

    public boolean add(Outlier outlier)
    {
        return outliers.add(outlier);
    }

    public int getItemCount()
    {
        return outliers.size();
    }

    public Outlier getAveragedOutlier()
    {
        return averagedOutlier;
    }

    public void setAveragedOutlier(Outlier averagedOutlier)
    {
        this.averagedOutlier = averagedOutlier;
    }

    public boolean isMultiple()
    {
        return multiple;
    }

    public void setMultiple(boolean multiple)
    {
        this.multiple = multiple;
    }

    public boolean isOverlapped(Outlier other)
    {
        if(other == null)
        {
            return false;
        } else
        {
            boolean result = other.overlaps(getAveragedOutlier());
            return result;
        }
    }

    public void updateAveragedOutlier()
    {
        double totalXCoords = 0.0D;
        double totalYCoords = 0.0D;
        int size = getItemCount();
        for(Iterator iterator = outliers.iterator(); iterator.hasNext();)
        {
            Outlier o = (Outlier)iterator.next();
            totalXCoords += o.getX();
            totalYCoords += o.getY();
        }

        getAveragedOutlier().getPoint().setLocation(new java.awt.geom.Point2D.Double(totalXCoords / (double)size, totalYCoords / (double)size));
    }

    private List outliers;
    private Outlier averagedOutlier;
    private boolean multiple;
}
