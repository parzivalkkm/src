// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VectorXYDataset.java

package org.jfree.data.xy;


// Referenced classes of package org.jfree.data.xy:
//            XYDataset, Vector

public interface VectorXYDataset
    extends XYDataset
{

    public abstract double getVectorXValue(int i, int j);

    public abstract double getVectorYValue(int i, int j);

    public abstract Vector getVector(int i, int j);
}
