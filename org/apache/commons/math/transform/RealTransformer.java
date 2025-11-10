// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RealTransformer.java

package org.apache.commons.math.transform;

import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.analysis.UnivariateRealFunction;

public interface RealTransformer
{

    public abstract double[] transform(double ad[])
        throws IllegalArgumentException;

    public abstract double[] transform(UnivariateRealFunction univariaterealfunction, double d, double d1, int i)
        throws FunctionEvaluationException, IllegalArgumentException;

    public abstract double[] inversetransform(double ad[])
        throws IllegalArgumentException;

    public abstract double[] inversetransform(UnivariateRealFunction univariaterealfunction, double d, double d1, int i)
        throws FunctionEvaluationException, IllegalArgumentException;
}
