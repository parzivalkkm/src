// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultipleLinearRegression.java

package org.apache.commons.math3.stat.regression;


public interface MultipleLinearRegression
{

    public abstract double[] estimateRegressionParameters();

    public abstract double[][] estimateRegressionParametersVariance();

    public abstract double[] estimateResiduals();

    public abstract double estimateRegressandVariance();

    public abstract double[] estimateRegressionParametersStandardErrors();
}
