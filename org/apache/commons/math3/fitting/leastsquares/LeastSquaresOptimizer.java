// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeastSquaresOptimizer.java

package org.apache.commons.math3.fitting.leastsquares;


// Referenced classes of package org.apache.commons.math3.fitting.leastsquares:
//            LeastSquaresProblem

public interface LeastSquaresOptimizer
{
    public static interface Optimum
        extends LeastSquaresProblem.Evaluation
    {

        public abstract int getEvaluations();

        public abstract int getIterations();
    }


    public abstract Optimum optimize(LeastSquaresProblem leastsquaresproblem);
}
