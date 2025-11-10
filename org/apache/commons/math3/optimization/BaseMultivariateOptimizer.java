// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMultivariateOptimizer.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.analysis.MultivariateFunction;

// Referenced classes of package org.apache.commons.math3.optimization:
//            BaseOptimizer, GoalType, PointValuePair

/**
 * @deprecated Interface BaseMultivariateOptimizer is deprecated
 */

public interface BaseMultivariateOptimizer
    extends BaseOptimizer
{

    /**
     * @deprecated Method optimize is deprecated
     */

    public abstract PointValuePair optimize(int i, MultivariateFunction multivariatefunction, GoalType goaltype, double ad[]);
}
