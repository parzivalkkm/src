// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RangeInfo.java

package org.jfree.data;


// Referenced classes of package org.jfree.data:
//            Range

public interface RangeInfo
{

    public abstract double getRangeLowerBound(boolean flag);

    public abstract double getRangeUpperBound(boolean flag);

    public abstract Range getRangeBounds(boolean flag);
}
