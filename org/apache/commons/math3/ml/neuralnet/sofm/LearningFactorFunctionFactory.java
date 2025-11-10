// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LearningFactorFunctionFactory.java

package org.apache.commons.math3.ml.neuralnet.sofm;

import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.ml.neuralnet.sofm.util.ExponentialDecayFunction;
import org.apache.commons.math3.ml.neuralnet.sofm.util.QuasiSigmoidDecayFunction;

// Referenced classes of package org.apache.commons.math3.ml.neuralnet.sofm:
//            LearningFactorFunction

public class LearningFactorFunctionFactory
{

    private LearningFactorFunctionFactory()
    {
    }

    public static LearningFactorFunction exponentialDecay(double initValue, double valueAtNumCall, long numCall)
    {
        if(initValue <= 0.0D || initValue > 1.0D)
            throw new OutOfRangeException(Double.valueOf(initValue), Integer.valueOf(0), Integer.valueOf(1));
        else
            return new LearningFactorFunction(initValue, valueAtNumCall, numCall) {

                public double value(long n)
                {
                    return decay.value(n);
                }

                private final ExponentialDecayFunction decay;
                final double val$initValue;
                final double val$valueAtNumCall;
                final long val$numCall;

            
            {
                initValue = d;
                valueAtNumCall = d1;
                numCall = l;
                super();
                decay = new ExponentialDecayFunction(initValue, valueAtNumCall, numCall);
            }
            }
;
    }

    public static LearningFactorFunction quasiSigmoidDecay(double initValue, double slope, long numCall)
    {
        if(initValue <= 0.0D || initValue > 1.0D)
            throw new OutOfRangeException(Double.valueOf(initValue), Integer.valueOf(0), Integer.valueOf(1));
        else
            return new LearningFactorFunction(initValue, slope, numCall) {

                public double value(long n)
                {
                    return decay.value(n);
                }

                private final QuasiSigmoidDecayFunction decay;
                final double val$initValue;
                final double val$slope;
                final long val$numCall;

            
            {
                initValue = d;
                slope = d1;
                numCall = l;
                super();
                decay = new QuasiSigmoidDecayFunction(initValue, slope, numCall);
            }
            }
;
    }
}
