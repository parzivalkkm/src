// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMultivariateVectorOptimizer.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.analysis.MultivariateVectorFunction;

// Referenced classes of package org.apache.commons.math3.optimization:
//            BaseOptimizer, PointVectorValuePair

/**
 * @deprecated Interface BaseMultivariateVectorOptimizer is deprecated
 */

public interface BaseMultivariateVectorOptimizer
    extends BaseOptimizer
{

    /**
     * @deprecated Method optimize is deprecated
     */

    public abstract PointVectorValuePair optimize(int i, MultivariateVectorFunction multivariatevectorfunction, double ad[], double ad1[], double ad2[]);
}
