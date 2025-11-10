// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DifferentiableMultivariateVectorMultiStartOptimizer.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.random.RandomVectorGenerator;

// Referenced classes of package org.apache.commons.math3.optimization:
//            BaseMultivariateVectorMultiStartOptimizer, DifferentiableMultivariateVectorOptimizer

/**
 * @deprecated Class DifferentiableMultivariateVectorMultiStartOptimizer is deprecated
 */

public class DifferentiableMultivariateVectorMultiStartOptimizer extends BaseMultivariateVectorMultiStartOptimizer
    implements DifferentiableMultivariateVectorOptimizer
{

    public DifferentiableMultivariateVectorMultiStartOptimizer(DifferentiableMultivariateVectorOptimizer optimizer, int starts, RandomVectorGenerator generator)
    {
        super(optimizer, starts, generator);
    }
}
