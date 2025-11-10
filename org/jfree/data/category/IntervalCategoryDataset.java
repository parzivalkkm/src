// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntervalCategoryDataset.java

package org.jfree.data.category;


// Referenced classes of package org.jfree.data.category:
//            CategoryDataset

public interface IntervalCategoryDataset
    extends CategoryDataset
{

    public abstract Number getStartValue(int i, int j);

    public abstract Number getStartValue(Comparable comparable, Comparable comparable1);

    public abstract Number getEndValue(int i, int j);

    public abstract Number getEndValue(Comparable comparable, Comparable comparable1);
}
