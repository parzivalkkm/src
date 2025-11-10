// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BinomialDistribution.java

package org.apache.commons.math.distribution;


// Referenced classes of package org.apache.commons.math.distribution:
//            IntegerDistribution

public interface BinomialDistribution
    extends IntegerDistribution
{

    public abstract int getNumberOfTrials();

    public abstract double getProbabilityOfSuccess();

    /**
     * @deprecated Method setNumberOfTrials is deprecated
     */

    public abstract void setNumberOfTrials(int i);

    /**
     * @deprecated Method setProbabilityOfSuccess is deprecated
     */

    public abstract void setProbabilityOfSuccess(double d);
}
