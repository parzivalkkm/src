// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultiValueCategoryDataset.java

package org.jfree.data.statistics;

import java.util.List;
import org.jfree.data.category.CategoryDataset;

public interface MultiValueCategoryDataset
    extends CategoryDataset
{

    public abstract List getValues(int i, int j);

    public abstract List getValues(Comparable comparable, Comparable comparable1);
}
