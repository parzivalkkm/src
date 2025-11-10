// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateDifferentiableMultiStartOptimizer.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.random.RandomVectorGenerator;

// Referenced classes of package org.apache.commons.math3.optimization:
//            BaseMultivariateMultiStartOptimizer, MultivariateDifferentiableOptimizer

/**
 * @deprecated Class MultivariateDifferentiableMultiStartOptimizer is deprecated
 */

public class MultivariateDifferentiableMultiStartOptimizer extends BaseMultivariateMultiStartOptimizer
    implements MultivariateDifferentiableOptimizer
{

    public MultivariateDifferentiableMultiStartOptimizer(MultivariateDifferentiableOptimizer optimizer, int starts, RandomVectorGenerator generator)
    {
        super(optimizer, starts, generator);
    }
}
