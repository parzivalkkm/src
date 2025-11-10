// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BracketedUnivariateSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.UnivariateFunction;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            BaseUnivariateSolver, AllowedSolution

public interface BracketedUnivariateSolver
    extends BaseUnivariateSolver
{

    public abstract double solve(int i, UnivariateFunction univariatefunction, double d, double d1, AllowedSolution allowedsolution);

    public abstract double solve(int i, UnivariateFunction univariatefunction, double d, double d1, double d2, AllowedSolution allowedsolution);
}
