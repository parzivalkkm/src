// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HarmonicFitter.java

package org.apache.commons.math.optimization.fitting;

import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.optimization.DifferentiableMultivariateVectorialOptimizer;
import org.apache.commons.math.optimization.OptimizationException;

// Referenced classes of package org.apache.commons.math.optimization.fitting:
//            CurveFitter, HarmonicCoefficientsGuesser, HarmonicFunction, ParametricRealFunction

public class HarmonicFitter
{
    private static class ParametricHarmonicFunction
        implements ParametricRealFunction
    {

        public double value(double x, double parameters[])
        {
            double a = parameters[0];
            double omega = parameters[1];
            double phi = parameters[2];
            return a * Math.cos(omega * x + phi);
        }

        public double[] gradient(double x, double parameters[])
        {
            double a = parameters[0];
            double omega = parameters[1];
            double phi = parameters[2];
            double alpha = omega * x + phi;
            double cosAlpha = Math.cos(alpha);
            double sinAlpha = Math.sin(alpha);
            return (new double[] {
                cosAlpha, -a * x * sinAlpha, -a * sinAlpha
            });
        }

        private ParametricHarmonicFunction()
        {
        }

    }


    public HarmonicFitter(DifferentiableMultivariateVectorialOptimizer optimizer)
    {
        fitter = new CurveFitter(optimizer);
        parameters = null;
    }

    public HarmonicFitter(DifferentiableMultivariateVectorialOptimizer optimizer, double initialGuess[])
    {
        fitter = new CurveFitter(optimizer);
        parameters = (double[])initialGuess.clone();
    }

    public void addObservedPoint(double weight, double x, double y)
    {
        fitter.addObservedPoint(weight, x, y);
    }

    public HarmonicFunction fit()
        throws OptimizationException
    {
        try
        {
            if(parameters == null)
            {
                WeightedObservedPoint observations[] = fitter.getObservations();
                if(observations.length < 4)
                    throw new OptimizationException("sample contains {0} observed points, at least {1} are required", new Object[] {
                        Integer.valueOf(observations.length), Integer.valueOf(4)
                    });
                HarmonicCoefficientsGuesser guesser = new HarmonicCoefficientsGuesser(observations);
                guesser.guess();
                parameters = (new double[] {
                    guesser.getGuessedAmplitude(), guesser.getGuessedPulsation(), guesser.getGuessedPhase()
                });
            }
            double fitted[] = fitter.fit(new ParametricHarmonicFunction(), parameters);
            return new HarmonicFunction(fitted[0], fitted[1], fitted[2]);
        }
        catch(FunctionEvaluationException fee)
        {
            throw MathRuntimeException.createInternalError(fee);
        }
    }

    private final CurveFitter fitter;
    private double parameters[];
}
