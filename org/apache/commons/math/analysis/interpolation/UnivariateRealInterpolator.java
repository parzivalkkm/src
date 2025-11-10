// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateRealInterpolator.java

package org.apache.commons.math.analysis.interpolation;

import org.apache.commons.math.MathException;
import org.apache.commons.math.analysis.UnivariateRealFunction;

public interface UnivariateRealInterpolator
{

    public abstract UnivariateRealFunction interpolate(double ad[], double ad1[])
        throws MathException;
}
