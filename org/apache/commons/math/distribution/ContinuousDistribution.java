// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContinuousDistribution.java

package org.apache.commons.math.distribution;

import org.apache.commons.math.MathException;

// Referenced classes of package org.apache.commons.math.distribution:
//            Distribution

public interface ContinuousDistribution
    extends Distribution
{

    public abstract double inverseCumulativeProbability(double d)
        throws MathException;
}
