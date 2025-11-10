// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HypergeometricDistribution.java

package org.apache.commons.math.distribution;


// Referenced classes of package org.apache.commons.math.distribution:
//            IntegerDistribution

public interface HypergeometricDistribution
    extends IntegerDistribution
{

    public abstract int getNumberOfSuccesses();

    public abstract int getPopulationSize();

    public abstract int getSampleSize();

    /**
     * @deprecated Method setNumberOfSuccesses is deprecated
     */

    public abstract void setNumberOfSuccesses(int i);

    /**
     * @deprecated Method setPopulationSize is deprecated
     */

    public abstract void setPopulationSize(int i);

    /**
     * @deprecated Method setSampleSize is deprecated
     */

    public abstract void setSampleSize(int i);
}
