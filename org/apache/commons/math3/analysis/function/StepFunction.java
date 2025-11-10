// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StepFunction.java

package org.apache.commons.math3.analysis.function;

import java.util.Arrays;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.MathArrays;

public class StepFunction
    implements UnivariateFunction
{

    public StepFunction(double x[], double y[])
        throws NullArgumentException, NoDataException, DimensionMismatchException, NonMonotonicSequenceException
    {
        if(x == null || y == null)
            throw new NullArgumentException();
        if(x.length == 0 || y.length == 0)
            throw new NoDataException();
        if(y.length != x.length)
        {
            throw new DimensionMismatchException(y.length, x.length);
        } else
        {
            MathArrays.checkOrder(x);
            abscissa = MathArrays.copyOf(x);
            ordinate = MathArrays.copyOf(y);
            return;
        }
    }

    public double value(double x)
    {
        int index = Arrays.binarySearch(abscissa, x);
        double fx = 0.0D;
        if(index < -1)
            fx = ordinate[-index - 2];
        else
        if(index >= 0)
            fx = ordinate[index];
        else
            fx = ordinate[0];
        return fx;
    }

    private final double abscissa[];
    private final double ordinate[];
}
