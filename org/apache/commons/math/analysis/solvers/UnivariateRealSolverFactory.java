// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateRealSolverFactory.java

package org.apache.commons.math.analysis.solvers;


// Referenced classes of package org.apache.commons.math.analysis.solvers:
//            UnivariateRealSolverFactoryImpl, UnivariateRealSolver

public abstract class UnivariateRealSolverFactory
{

    protected UnivariateRealSolverFactory()
    {
    }

    public static UnivariateRealSolverFactory newInstance()
    {
        return new UnivariateRealSolverFactoryImpl();
    }

    public abstract UnivariateRealSolver newDefaultSolver();

    public abstract UnivariateRealSolver newBisectionSolver();

    public abstract UnivariateRealSolver newBrentSolver();

    public abstract UnivariateRealSolver newNewtonSolver();

    public abstract UnivariateRealSolver newSecantSolver();
}
