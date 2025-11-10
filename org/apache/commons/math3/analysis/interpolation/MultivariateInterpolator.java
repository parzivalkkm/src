// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.*;

public interface MultivariateInterpolator
{

    public abstract MultivariateFunction interpolate(double ad[][], double ad1[])
        throws MathIllegalArgumentException, DimensionMismatchException, NoDataException, NullArgumentException;
}
