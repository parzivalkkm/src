// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleBounds.java

package org.apache.commons.math3.optimization;


// Referenced classes of package org.apache.commons.math3.optimization:
//            OptimizationData

/**
 * @deprecated Class SimpleBounds is deprecated
 */

public class SimpleBounds
    implements OptimizationData
{

    public SimpleBounds(double lB[], double uB[])
    {
        lower = (double[])lB.clone();
        upper = (double[])uB.clone();
    }

    public double[] getLower()
    {
        return (double[])lower.clone();
    }

    public double[] getUpper()
    {
        return (double[])upper.clone();
    }

    private final double lower[];
    private final double upper[];
}
