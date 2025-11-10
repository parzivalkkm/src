// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PoissonDistribution.java

package org.apache.commons.math.distribution;

import org.apache.commons.math.MathException;

// Referenced classes of package org.apache.commons.math.distribution:
//            IntegerDistribution

public interface PoissonDistribution
    extends IntegerDistribution
{

    public abstract double getMean();

    /**
     * @deprecated Method setMean is deprecated
     */

    public abstract void setMean(double d);

    public abstract double normalApproximateProbability(int i)
        throws MathException;
}
