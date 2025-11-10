// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParametricUnivariateFunction.java

package org.apache.commons.math3.analysis;


public interface ParametricUnivariateFunction
{

    public transient abstract double value(double d, double ad[]);

    public transient abstract double[] gradient(double d, double ad[]);
}
