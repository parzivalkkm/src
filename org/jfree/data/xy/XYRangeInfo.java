// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYRangeInfo.java

package org.jfree.data.xy;

import java.util.List;
import org.jfree.data.Range;

public interface XYRangeInfo
{

    public abstract Range getRangeBounds(List list, Range range, boolean flag);
}
