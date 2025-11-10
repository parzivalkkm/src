// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CombinationDataset.java

package org.jfree.data.general;


// Referenced classes of package org.jfree.data.general:
//            SeriesDataset

/**
 * @deprecated Interface CombinationDataset is deprecated
 */

public interface CombinationDataset
{

    public abstract SeriesDataset getParent();

    public abstract int[] getMap();
}
