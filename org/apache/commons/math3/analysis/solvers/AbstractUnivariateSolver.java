// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnivariateSolver.java

package org.apache.commons.math3.analysis.solvers;


// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            BaseAbstractUnivariateSolver, UnivariateSolver

public abstract class AbstractUnivariateSolver extends BaseAbstractUnivariateSolver
    implements UnivariateSolver
{

    protected AbstractUnivariateSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    protected AbstractUnivariateSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy);
    }

    protected AbstractUnivariateSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy);
    }
}
