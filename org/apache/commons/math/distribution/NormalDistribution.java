// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalDistribution.java

package org.apache.commons.math.distribution;


// Referenced classes of package org.apache.commons.math.distribution:
//            ContinuousDistribution, HasDensity

public interface NormalDistribution
    extends ContinuousDistribution, HasDensity
{

    public abstract double getMean();

    /**
     * @deprecated Method setMean is deprecated
     */

    public abstract void setMean(double d);

    public abstract double getStandardDeviation();

    /**
     * @deprecated Method setStandardDeviation is deprecated
     */

    public abstract void setStandardDeviation(double d);

    public abstract double density(Double double1);
}
