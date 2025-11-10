// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleBounds.java

package org.apache.commons.math3.optim;

import java.util.Arrays;

// Referenced classes of package org.apache.commons.math3.optim:
//            OptimizationData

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

    public static SimpleBounds unbounded(int dim)
    {
        double lB[] = new double[dim];
        Arrays.fill(lB, (-1.0D / 0.0D));
        double uB[] = new double[dim];
        Arrays.fill(uB, (1.0D / 0.0D));
        return new SimpleBounds(lB, uB);
    }

    private final double lower[];
    private final double upper[];
}
