// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OutlierListCollection.java

package org.jfree.chart.renderer;

import java.util.*;

// Referenced classes of package org.jfree.chart.renderer:
//            OutlierList, Outlier

public class OutlierListCollection
{

    public OutlierListCollection()
    {
        highFarOut = false;
        lowFarOut = false;
        outlierLists = new ArrayList();
    }

    public boolean isHighFarOut()
    {
        return highFarOut;
    }

    public void setHighFarOut(boolean farOut)
    {
        highFarOut = farOut;
    }

    public boolean isLowFarOut()
    {
        return lowFarOut;
    }

    public void setLowFarOut(boolean farOut)
    {
        lowFarOut = farOut;
    }

    public boolean add(Outlier outlier)
    {
        if(outlierLists.isEmpty())
            return outlierLists.add(new OutlierList(outlier));
        boolean updated = false;
        Iterator iterator = outlierLists.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            OutlierList list = (OutlierList)iterator.next();
            if(list.isOverlapped(outlier))
                updated = updateOutlierList(list, outlier);
        } while(true);
        if(!updated)
            updated = outlierLists.add(new OutlierList(outlier));
        return updated;
    }

    public Iterator iterator()
    {
        return outlierLists.iterator();
    }

    private boolean updateOutlierList(OutlierList list, Outlier outlier)
    {
        boolean result = false;
        result = list.add(outlier);
        list.updateAveragedOutlier();
        list.setMultiple(true);
        return result;
    }

    private List outlierLists;
    private boolean highFarOut;
    private boolean lowFarOut;
}
