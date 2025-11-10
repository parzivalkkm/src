// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HarmonicCurveFitter.java

package org.apache.commons.math3.fitting;

import java.util.*;
import org.apache.commons.math3.analysis.function.HarmonicOscillator;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.fitting.leastsquares.LeastSquaresBuilder;
import org.apache.commons.math3.fitting.leastsquares.LeastSquaresProblem;
import org.apache.commons.math3.linear.DiagonalMatrix;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.fitting:
//            AbstractCurveFitter, WeightedObservedPoint

public class HarmonicCurveFitter extends AbstractCurveFitter
{
    public static class ParameterGuesser
    {

        public double[] guess()
        {
            return (new double[] {
                a, omega, phi
            });
        }

        private List sortObservations(Collection unsorted)
        {
            List observations = new ArrayList(unsorted);
            WeightedObservedPoint curr = (WeightedObservedPoint)observations.get(0);
            int len = observations.size();
            for(int j = 1; j < len; j++)
            {
                WeightedObservedPoint prec = curr;
                curr = (WeightedObservedPoint)observations.get(j);
                if(curr.getX() >= prec.getX())
                    continue;
                int i = j - 1;
                WeightedObservedPoint mI = (WeightedObservedPoint)observations.get(i);
                do
                {
                    if(i < 0 || curr.getX() >= mI.getX())
                        break;
                    observations.set(i + 1, mI);
                    if(i-- != 0)
                        mI = (WeightedObservedPoint)observations.get(i);
                } while(true);
                observations.set(i + 1, curr);
                curr = (WeightedObservedPoint)observations.get(j);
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

        public ParameterGuesser(Collection observations)
        {
            if(observations.size() < 4)
            {
                throw new NumberIsTooSmallException(LocalizedFormats.INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE, Integer.valueOf(observations.size()), Integer.valueOf(4), true);
            } else
            {
                WeightedObservedPoint sorted[] = (WeightedObservedPoint[])sortObservations(observations).toArray(new WeightedObservedPoint[0]);
                double aOmega[] = guessAOmega(sorted);
                a = aOmega[0];
                omega = aOmega[1];
                phi = guessPhi(sorted);
                return;
            }
        }
    }


    private HarmonicCurveFitter(double initialGuess[], int maxIter)
    {
        this.initialGuess = initialGuess;
        this.maxIter = maxIter;
    }

    public static HarmonicCurveFitter create()
    {
        return new HarmonicCurveFitter(null, 0x7fffffff);
    }

    public HarmonicCurveFitter withStartPoint(double newStart[])
    {
        return new HarmonicCurveFitter((double[])newStart.clone(), maxIter);
    }

    public HarmonicCurveFitter withMaxIterations(int newMaxIter)
    {
        return new HarmonicCurveFitter(initialGuess, newMaxIter);
    }

    protected LeastSquaresProblem getProblem(Collection observations)
    {
        int len = observations.size();
        double target[] = new double[len];
        double weights[] = new double[len];
        int i = 0;
        for(Iterator i$ = observations.iterator(); i$.hasNext();)
        {
            WeightedObservedPoint obs = (WeightedObservedPoint)i$.next();
            target[i] = obs.getY();
            weights[i] = obs.getWeight();
            i++;
        }

        AbstractCurveFitter.TheoreticalValuesFunction model = new AbstractCurveFitter.TheoreticalValuesFunction(FUNCTION, observations);
        double startPoint[] = initialGuess == null ? (new ParameterGuesser(observations)).guess() : initialGuess;
        return (new LeastSquaresBuilder()).maxEvaluations(0x7fffffff).maxIterations(maxIter).start(startPoint).target(target).weight(new DiagonalMatrix(weights)).model(model.getModelFunction(), model.getModelFunctionJacobian()).build();
    }

    private static final org.apache.commons.math3.analysis.function.HarmonicOscillator.Parametric FUNCTION = new org.apache.commons.math3.analysis.function.HarmonicOscillator.Parametric();
    private final double initialGuess[];
    private final int maxIter;

}
