// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Target.java

package org.apache.commons.math3.optimization;


// Referenced classes of package org.apache.commons.math3.optimization:
//            OptimizationData

/**
 * @deprecated Class Target is deprecated
 */

public class Target
    implements OptimizationData
{

    public Target(double observations[])
    {
        target = (double[])observations.clone();
    }

    public double[] getTarget()
    {
        return (double[])target.clone();
    }

    private final double target[];
}
