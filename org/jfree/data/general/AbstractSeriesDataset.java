// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractSeriesDataset.java

package org.jfree.data.general;

import java.io.Serializable;

// Referenced classes of package org.jfree.data.general:
//            AbstractDataset, SeriesDataset, SeriesChangeListener, SeriesChangeEvent

public abstract class AbstractSeriesDataset extends AbstractDataset
    implements SeriesDataset, SeriesChangeListener, Serializable
{

    protected AbstractSeriesDataset()
    {
    }

    public abstract int getSeriesCount();

    public abstract Comparable getSeriesKey(int i);

    public int indexOf(Comparable seriesKey)
    {
        int seriesCount = getSeriesCount();
        for(int s = 0; s < seriesCount; s++)
            if(getSeriesKey(s).equals(seriesKey))
                return s;

        return -1;
    }

    public void seriesChanged(SeriesChangeEvent event)
    {
        fireDatasetChanged();
    }

    private static final long serialVersionUID = 0xabb1471ff8a3fe2dL;
}
