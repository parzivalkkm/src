// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NeighbourhoodSizeFunctionFactory.java

package org.apache.commons.math3.ml.neuralnet.sofm;

import org.apache.commons.math3.ml.neuralnet.sofm.util.ExponentialDecayFunction;
import org.apache.commons.math3.ml.neuralnet.sofm.util.QuasiSigmoidDecayFunction;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.ml.neuralnet.sofm:
//            NeighbourhoodSizeFunction

public class NeighbourhoodSizeFunctionFactory
{

    private NeighbourhoodSizeFunctionFactory()
    {
    }

    public static NeighbourhoodSizeFunction exponentialDecay(double initValue, double valueAtNumCall, long numCall)
    {
        return new NeighbourhoodSizeFunction(initValue, valueAtNumCall, numCall) {

            public int value(long n)
            {
                return (int)FastMath.rint(decay.value(n));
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

    public static NeighbourhoodSizeFunction quasiSigmoidDecay(double initValue, double slope, long numCall)
    {
        return new NeighbourhoodSizeFunction(initValue, slope, numCall) {

            public int value(long n)
            {
                return (int)FastMath.rint(decay.value(n));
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
