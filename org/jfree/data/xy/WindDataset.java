// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WindDataset.java

package org.jfree.data.xy;


// Referenced classes of package org.jfree.data.xy:
//            XYDataset

public interface WindDataset
    extends XYDataset
{

    public abstract Number getWindDirection(int i, int j);

    public abstract Number getWindForce(int i, int j);
}
