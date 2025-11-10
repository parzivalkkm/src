// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BetaDistribution.java

package org.apache.commons.math.distribution;

import org.apache.commons.math.MathException;

// Referenced classes of package org.apache.commons.math.distribution:
//            ContinuousDistribution, HasDensity

public interface BetaDistribution
    extends ContinuousDistribution, HasDensity
{

    /**
     * @deprecated Method setAlpha is deprecated
     */

    public abstract void setAlpha(double d);

    public abstract double getAlpha();

    /**
     * @deprecated Method setBeta is deprecated
     */

    public abstract void setBeta(double d);

    public abstract double getBeta();

    public abstract double density(Double double1)
        throws MathException;
}
