// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExponentialDecayFunction.java

package org.apache.commons.math3.ml.neuralnet.sofm.util;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.util.FastMath;

public class ExponentialDecayFunction
{

    public ExponentialDecayFunction(double initValue, double valueAtNumCall, long numCall)
    {
        if(initValue <= 0.0D)
            throw new NotStrictlyPositiveException(Double.valueOf(initValue));
        if(valueAtNumCall <= 0.0D)
            throw new NotStrictlyPositiveException(Double.valueOf(valueAtNumCall));
        if(valueAtNumCall >= initValue)
            throw new NumberIsTooLargeException(Double.valueOf(valueAtNumCall), Double.valueOf(initValue), false);
        if(numCall <= 0L)
        {
            throw new NotStrictlyPositiveException(Long.valueOf(numCall));
        } else
        {
            a = initValue;
            oneOverB = -FastMath.log(valueAtNumCall / initValue) / (double)numCall;
            return;
        }
    }

    public double value(long numCall)
    {
        return a * FastMath.exp((double)(-numCall) * oneOverB);
    }

    private final double a;
    private final double oneOverB;
}
