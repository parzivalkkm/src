// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ChiSquaredDistribution.java

package org.apache.commons.math.distribution;


// Referenced classes of package org.apache.commons.math.distribution:
//            ContinuousDistribution, HasDensity

public interface ChiSquaredDistribution
    extends ContinuousDistribution, HasDensity
{

    /**
     * @deprecated Method setDegreesOfFreedom is deprecated
     */

    public abstract void setDegreesOfFreedom(double d);

    public abstract double getDegreesOfFreedom();

    public abstract double density(Double double1);
}
