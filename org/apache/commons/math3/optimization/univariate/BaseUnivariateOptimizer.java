// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseUnivariateOptimizer.java

package org.apache.commons.math3.optimization.univariate;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.optimization.BaseOptimizer;
import org.apache.commons.math3.optimization.GoalType;

// Referenced classes of package org.apache.commons.math3.optimization.univariate:
//            UnivariatePointValuePair

/**
 * @deprecated Interface BaseUnivariateOptimizer is deprecated
 */

public interface BaseUnivariateOptimizer
    extends BaseOptimizer
{

    public abstract UnivariatePointValuePair optimize(int i, UnivariateFunction univariatefunction, GoalType goaltype, double d, double d1);

    public abstract UnivariatePointValuePair optimize(int i, UnivariateFunction univariatefunction, GoalType goaltype, double d, double d1, 
            double d2);
}
