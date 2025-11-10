// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HarmonicFitter.java

package org.apache.commons.math3.optimization.fitting;

import org.apache.commons.math3.analysis.function.HarmonicOscillator;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.optimization.DifferentiableMultivariateVectorOptimizer;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.optimization.fitting:
//            CurveFitter, WeightedObservedPoint

/**
 * @deprecated Class HarmonicFitter is deprecated
 */

public class HarmonicFitter extends CurveFitter
{
    public static class ParameterGuesser
    {

        public double[] guess()
        {
            return (new double[] {
                a, omega, phi
            });
        }

        private WeightedObservedPoint[] sortObservations(WeightedObservedPoint unsorted[])
        {
            WeightedObservedPoint observations[] = (WeightedObservedPoint[])unsorted.clone();
            WeightedObservedPoint curr = observations[0];
            for(int j = 1; j < observations.length; j++)
            {
                WeightedObservedPoint prec = curr;
                curr = observations[j];
                if(curr.getX() >= prec.getX())
                    continue;
                int i = j - 1;
                WeightedObservedPoint mI = observations[i];
                do
                {
                    if(i < 0 || curr.getX() >= mI.getX())
                        break;
                    observations[i + 1] = mI;
                    if(i-- != 0)
                        mI = observations[i];
                } while(true);
                observations[i + 1] = curr;
                curr = observations[j];
            }

            return observations;
        }

        private double[] guessAOmega(WeightedObservedPoint observations[])
        {
            double aOmega[] = new double[2];
            double sx2 = 0.0D;
            double sy2 = 0.0D;
            double sxy = 0.0D;
            double sxz = 0.0D;
            double syz = 0.0D;
            double currentX = observations[0].getX();
            double currentY = observations[0].getY();
            double f2Integral = 0.0D;
            double fPrime2Integral = 0.0D;
            double startX = currentX;
            for(int i = 1; i < observations.length; i++)
            {
                double previousX = currentX;
                double previousY = currentY;
                currentX = observations[i].getX();
                currentY = observations[i].getY();
                double dx = currentX - previousX;
                double dy = currentY - previousY;
                double f2StepIntegral = (dx * (previousY * previousY + previousY * currentY + currentY * currentY)) / 3D;
                double fPrime2StepIntegral = (dy * dy) / dx;
                double x = currentX - startX;
                f2Integral += f2StepIntegral;
                fPrime2Integral += fPrime2StepIntegral;
                sx2 += x * x;
                sy2 += f2Integral * f2Integral;
                sxy += x * f2Integral;
                sxz += x * fPrime2Integral;
                syz += f2Integral * fPrime2Integral;
            }

            double c1 = sy2 * sxz - sxy * syz;
            double c2 = sxy * sxz - sx2 * syz;
            double c3 = sx2 * sy2 - sxy * sxy;
            if(c1 / c2 < 0.0D || c2 / c3 < 0.0D)
            {
                int last = observations.length - 1;
                double xRange = observations[last].getX() - observations[0].getX();
                if(xRange == 0.0D)
                    throw new ZeroException();
                aOmega[1] = 6.2831853071795862D / xRange;
                double yMin = (1.0D / 0.0D);
                double yMax = (-1.0D / 0.0D);
                for(int i = 1; i < observations.length; i++)
                {
                    double y = observations[i].getY();
                    if(y < yMin)
                        yMin = y;
                    if(y > yMax)
                        yMax = y;
                }

                aOmega[0] = 0.5D * (yMax - yMin);
            } else
            {
                if(c2 == 0.0D)
                    throw new MathIllegalStateException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
                aOmega[0] = FastMath.sqrt(c1 / c2);
                aOmega[1] = FastMath.sqrt(c2 / c3);
            }
            return aOmega;
        }

        private double guessPhi(WeightedObservedPoint observations[])
        {
            double fcMean = 0.0D;
            double fsMean = 0.0D;
            double currentX = observations[0].getX();
            double currentY = observations[0].getY();
            for(int i = 1; i < observations.length; i++)
            {
                double previousX = currentX;
                double previousY = currentY;
                currentX = observations[i].getX();
                currentY = observations[i].getY();
                double currentYPrime = (currentY - previousY) / (currentX - previousX);
                double omegaX = omega * currentX;
                double cosine = FastMath.cos(omegaX);
                double sine = FastMath.sin(omegaX);
                fcMean += omega * currentY * cosine - currentYPrime * sine;
                fsMean += omega * currentY * sine + currentYPrime * cosine;
            }

            return FastMath.atan2(-fsMean, fcMean);
        }

        private final double a;
        private final double omega;
        private final double phi;

        public ParameterGuesser(WeightedObservedPoint observations[])
        {
            if(observations.length < 4)
            {
                throw new NumberIsTooSmallException(LocalizedFormats.INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE, Integer.valueOf(observations.length), Integer.valueOf(4), true);
            } else
            {
                WeightedObservedPoint sorted[] = sortObservations(observations);
                double aOmega[] = guessAOmega(sorted);
                a = aOmega[0];
                omega = aOmega[1];
                phi = guessPhi(sorted);
                return;
            }
        }
    }


    public HarmonicFitter(DifferentiableMultivariateVectorOptimizer optimizer)
    {
        super(optimizer);
    }

    public double[] fit(double initialGuess[])
    {
        return fit(((org.apache.commons.math3.analysis.ParametricUnivariateFunction) (new org.apache.commons.math3.analysis.function.HarmonicOscillator.Parametric())), initialGuess);
    }

    public double[] fit()
    {
        return fit((new ParameterGuesser(getObservations())).guess());
    }
}
