// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMultivariateSimpleBoundsOptimizer.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.analysis.MultivariateFunction;

// Referenced classes of package org.apache.commons.math3.optimization:
//            BaseMultivariateOptimizer, GoalType, PointValuePair

/**
 * @deprecated Interface BaseMultivariateSimpleBoundsOptimizer is deprecated
 */

public interface BaseMultivariateSimpleBoundsOptimizer
    extends BaseMultivariateOptimizer
{

    public abstract PointValuePair optimize(int i, MultivariateFunction multivariatefunction, GoalType goaltype, double ad[], double ad1[], double ad2[]);
}
