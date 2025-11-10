// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateRealInterpolator.java

package org.apache.commons.math.analysis.interpolation;

import org.apache.commons.math.MathException;
import org.apache.commons.math.analysis.MultivariateRealFunction;

public interface MultivariateRealInterpolator
{

    public abstract MultivariateRealFunction interpolate(double ad[][], double ad1[])
        throws MathException, IllegalArgumentException;
}
