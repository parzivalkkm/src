// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HarmonicFunction.java

package org.apache.commons.math.optimization.fitting;

import org.apache.commons.math.analysis.DifferentiableUnivariateRealFunction;
import org.apache.commons.math.analysis.UnivariateRealFunction;

public class HarmonicFunction
    implements DifferentiableUnivariateRealFunction
{

    public HarmonicFunction(double a, double omega, double phi)
    {
        this.a = a;
        this.omega = omega;
        this.phi = phi;
    }

    public double value(double x)
    {
        return a * Math.cos(omega * x + phi);
    }

    public HarmonicFunction derivative()
    {
        return new HarmonicFunction(a * omega, omega, phi + 1.5707963267948966D);
    }

    public double getAmplitude()
    {
        return a;
    }

    public double getPulsation()
    {
        return omega;
    }

    public double getPhase()
    {
        return phi;
    }

    public volatile UnivariateRealFunction derivative()
    {
        return derivative();
    }

    private final double a;
    private final double omega;
    private final double phi;
}
