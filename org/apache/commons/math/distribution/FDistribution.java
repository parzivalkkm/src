// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FDistribution.java

package org.apache.commons.math.distribution;


// Referenced classes of package org.apache.commons.math.distribution:
//            ContinuousDistribution

public interface FDistribution
    extends ContinuousDistribution
{

    /**
     * @deprecated Method setNumeratorDegreesOfFreedom is deprecated
     */

    public abstract void setNumeratorDegreesOfFreedom(double d);

    public abstract double getNumeratorDegreesOfFreedom();

    /**
     * @deprecated Method setDenominatorDegreesOfFreedom is deprecated
     */

    public abstract void setDenominatorDegreesOfFreedom(double d);

    public abstract double getDenominatorDegreesOfFreedom();
}
