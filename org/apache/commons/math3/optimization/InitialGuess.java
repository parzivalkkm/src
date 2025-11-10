// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitialGuess.java

package org.apache.commons.math3.optimization;


// Referenced classes of package org.apache.commons.math3.optimization:
//            OptimizationData

/**
 * @deprecated Class InitialGuess is deprecated
 */

public class InitialGuess
    implements OptimizationData
{

    public InitialGuess(double startPoint[])
    {
        init = (double[])startPoint.clone();
    }

    public double[] getInitialGuess()
    {
        return (double[])init.clone();
    }

    private final double init[];
}
