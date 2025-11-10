// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PegasusSolver.java

package org.apache.commons.math3.analysis.solvers;


// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            BaseSecantSolver

public class PegasusSolver extends BaseSecantSolver
{

    public PegasusSolver()
    {
        super(9.9999999999999995E-007D, BaseSecantSolver.Method.PEGASUS);
    }

    public PegasusSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy, BaseSecantSolver.Method.PEGASUS);
    }

    public PegasusSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, BaseSecantSolver.Method.PEGASUS);
    }

    public PegasusSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy, BaseSecantSolver.Method.PEGASUS);
    }
}
