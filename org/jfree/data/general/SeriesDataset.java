// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeriesDataset.java

package org.jfree.data.general;


// Referenced classes of package org.jfree.data.general:
//            Dataset

public interface SeriesDataset
    extends Dataset
{

    public abstract int getSeriesCount();

    public abstract Comparable getSeriesKey(int i);

    public abstract int indexOf(Comparable comparable);
}
