// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateRealSolverFactoryImpl.java

package org.apache.commons.math.analysis.solvers;


// Referenced classes of package org.apache.commons.math.analysis.solvers:
//            UnivariateRealSolverFactory, BisectionSolver, BrentSolver, NewtonSolver, 
//            SecantSolver, UnivariateRealSolver

public class UnivariateRealSolverFactoryImpl extends UnivariateRealSolverFactory
{

    public UnivariateRealSolverFactoryImpl()
    {
    }

    public UnivariateRealSolver newDefaultSolver()
    {
        return newBrentSolver();
    }

    public UnivariateRealSolver newBisectionSolver()
    {
        return new BisectionSolver();
    }

    public UnivariateRealSolver newBrentSolver()
    {
        return new BrentSolver();
    }

    public UnivariateRealSolver newNewtonSolver()
    {
        return new NewtonSolver();
    }

    public UnivariateRealSolver newSecantSolver()
    {
        return new SecantSolver();
    }
}
