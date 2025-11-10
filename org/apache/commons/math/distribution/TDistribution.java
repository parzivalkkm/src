// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDistribution.java

package org.apache.commons.math.distribution;


// Referenced classes of package org.apache.commons.math.distribution:
//            ContinuousDistribution

public interface TDistribution
    extends ContinuousDistribution
{

    /**
     * @deprecated Method setDegreesOfFreedom is deprecated
     */

    public abstract void setDegreesOfFreedom(double d);

    public abstract double getDegreesOfFreedom();
}
