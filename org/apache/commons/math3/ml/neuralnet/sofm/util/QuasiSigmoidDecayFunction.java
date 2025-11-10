// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QuasiSigmoidDecayFunction.java

package org.apache.commons.math3.ml.neuralnet.sofm.util;

import org.apache.commons.math3.analysis.function.Logistic;
import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.NumberIsTooLargeException;

public class QuasiSigmoidDecayFunction
{

    public QuasiSigmoidDecayFunction(double initValue, double slope, long numCall)
    {
        if(initValue <= 0.0D)
            throw new NotStrictlyPositiveException(Double.valueOf(initValue));
        if(slope >= 0.0D)
            throw new NumberIsTooLargeException(Double.valueOf(slope), Integer.valueOf(0), false);
        if(numCall <= 1L)
        {
            throw new NotStrictlyPositiveException(Long.valueOf(numCall));
        } else
        {
            double k = initValue;
            double m = numCall;
            double b = (4D * slope) / initValue;
            double q = 1.0D;
            double a = 0.0D;
            double n = 1.0D;
            sigmoid = new Logistic(k, m, b, 1.0D, 0.0D, 1.0D);
            double y0 = sigmoid.value(0.0D);
            scale = k / y0;
            return;
        }
    }

    public double value(long numCall)
    {
        return scale * sigmoid.value(numCall);
    }

    private final Logistic sigmoid;
    private final double scale;
}
