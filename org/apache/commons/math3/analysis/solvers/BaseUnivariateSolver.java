// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseUnivariateSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.TooManyEvaluationsException;

public interface BaseUnivariateSolver
{

    public abstract int getMaxEvaluations();

    public abstract int getEvaluations();

    public abstract double getAbsoluteAccuracy();

    public abstract double getRelativeAccuracy();

    public abstract double getFunctionValueAccuracy();

    public abstract double solve(int i, UnivariateFunction univariatefunction, double d, double d1)
        throws MathIllegalArgumentException, TooManyEvaluationsException;

    public abstract double solve(int i, UnivariateFunction univariatefunction, double d, double d1, double d2)
        throws MathIllegalArgumentException, TooManyEvaluationsException;

    public abstract double solve(int i, UnivariateFunction univariatefunction, double d);
}
