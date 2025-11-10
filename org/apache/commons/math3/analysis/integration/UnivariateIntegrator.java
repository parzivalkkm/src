// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateIntegrator.java

package org.apache.commons.math3.analysis.integration;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;

public interface UnivariateIntegrator
{

    public abstract double getRelativeAccuracy();

    public abstract double getAbsoluteAccuracy();

    public abstract int getMinimalIterationCount();

    public abstract int getMaximalIterationCount();

    public abstract double integrate(int i, UnivariateFunction univariatefunction, double d, double d1)
        throws TooManyEvaluationsException, MaxCountExceededException, MathIllegalArgumentException, NullArgumentException;

    public abstract int getEvaluations();

    public abstract int getIterations();
}
