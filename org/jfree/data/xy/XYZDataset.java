// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XYZDataset.java

package org.jfree.data.xy;


// Referenced classes of package org.jfree.data.xy:
//            XYDataset

public interface XYZDataset
    extends XYDataset
{

    public abstract Number getZ(int i, int j);

    public abstract double getZValue(int i, int j);
}
