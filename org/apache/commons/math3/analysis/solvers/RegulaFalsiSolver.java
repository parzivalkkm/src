// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RegulaFalsiSolver.java

package org.apache.commons.math3.analysis.solvers;


// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            BaseSecantSolver

public class RegulaFalsiSolver extends BaseSecantSolver
{

    public RegulaFalsiSolver()
    {
        super(9.9999999999999995E-007D, BaseSecantSolver.Method.REGULA_FALSI);
    }

    public RegulaFalsiSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy, BaseSecantSolver.Method.REGULA_FALSI);
    }

    public RegulaFalsiSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, BaseSecantSolver.Method.REGULA_FALSI);
    }

    public RegulaFalsiSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy, BaseSecantSolver.Method.REGULA_FALSI);
    }
}
