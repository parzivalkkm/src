// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CategoryRangeInfo.java

package org.jfree.data.category;

import java.util.List;
import org.jfree.data.Range;

public interface CategoryRangeInfo
{

    public abstract Range getRangeBounds(List list, boolean flag);
}
