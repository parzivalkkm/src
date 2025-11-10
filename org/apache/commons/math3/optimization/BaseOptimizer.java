// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseOptimizer.java

package org.apache.commons.math3.optimization;


// Referenced classes of package org.apache.commons.math3.optimization:
//            ConvergenceChecker

/**
 * @deprecated Interface BaseOptimizer is deprecated
 */

public interface BaseOptimizer
{

    public abstract int getMaxEvaluations();

    public abstract int getEvaluations();

    public abstract ConvergenceChecker getConvergenceChecker();
}
