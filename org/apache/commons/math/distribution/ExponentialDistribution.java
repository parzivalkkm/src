// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExponentialDistribution.java

package org.apache.commons.math.distribution;


// Referenced classes of package org.apache.commons.math.distribution:
//            ContinuousDistribution, HasDensity

public interface ExponentialDistribution
    extends ContinuousDistribution, HasDensity
{

    /**
     * @deprecated Method setMean is deprecated
     */

    public abstract void setMean(double d);

    public abstract double getMean();

    public abstract double density(Double double1);
}
