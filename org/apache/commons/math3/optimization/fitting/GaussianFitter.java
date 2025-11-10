// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GaussianFitter.java

package org.apache.commons.math3.optimization.fitting;

import java.util.Arrays;
import java.util.Comparator;
import org.apache.commons.math3.analysis.function.Gaussian;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.optimization.DifferentiableMultivariateVectorOptimizer;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.optimization.fitting:
//            CurveFitter, WeightedObservedPoint

/**
 * @deprecated Class GaussianFitter is deprecated
 */

public class GaussianFitter extends CurveFitter
{
    public static class ParameterGuesser
    {

        public double[] guess()
        {
            return (new double[] {
                norm, mean, sigma
            });
        }

        private WeightedObservedPoint[] sortObservations(WeightedObservedPoint unsorted[])
        {
            WeightedObservedPoint observations[] = (WeightedObservedPoint[])unsorted.clone();
            Comparator cmp = new Comparator() {

                public int compare(WeightedObservedPoint p1, WeightedObservedPoint p2)
                {
                    if(p1 == null && p2 == null)
                        return 0;
                    if(p1 == null)
                        return -1;
                    if(p2 == null)
                        return 1;
                    if(p1.getX() < p2.getX())
                        return -1;
                    if(p1.getX() > p2.getX())
                        return 1;
                    if(p1.getY() < p2.getY())
                        return -1;
                    if(p1.getY() > p2.getY())
                        return 1;
                    if(p1.getWeight() < p2.getWeight())
                        return -1;
                    return p1.getWeight() <= p2.getWeight() ? 0 : 1;
                }

                public volatile int compare(Object x0, Object x1)
                {
                    return compare((WeightedObservedPoint)x0, (WeightedObservedPoint)x1);
                }

                final ParameterGuesser this$0;

                
                {
                    this$0 = ParameterGuesser.this;
                    super();
                }
            }
;
            Arrays.sort(observations, cmp);
            return observations;
        }

        private double[] basicGuess(WeightedObservedPoint points[])
        {
            int maxYIdx = findMaxY(points);
            double n = points[maxYIdx].getY();
            double m = points[maxYIdx].getX();
            double fwhmApprox;
            try
            {
                double halfY = n + (m - n) / 2D;
                double fwhmX1 = interpolateXAtY(points, maxYIdx, -1, halfY);
                double fwhmX2 = interpolateXAtY(points, maxYIdx, 1, halfY);
                fwhmApprox = fwhmX2 - fwhmX1;
            }
            catch(OutOfRangeException e)
            {
                fwhmApprox = points[points.length - 1].getX() - points[0].getX();
            }
            double s = fwhmApprox / (2D * FastMath.sqrt(2D * FastMath.log(2D)));
            return (new double[] {
                n, m, s
            });
        }

        private int findMaxY(WeightedObservedPoint points[])
        {
            int maxYIdx = 0;
            for(int i = 1; i < points.length; i++)
                if(points[i].getY() > points[maxYIdx].getY())
                    maxYIdx = i;

            return maxYIdx;
        }

        private double interpolateXAtY(WeightedObservedPoint points[], int startIdx, int idxStep, double y)
            throws OutOfRangeException
        {
            if(idxStep == 0)
                throw new ZeroException();
            WeightedObservedPoint twoPoints[] = getInterpolationPointsForY(points, startIdx, idxStep, y);
            WeightedObservedPoint p1 = twoPoints[0];
            WeightedObservedPoint p2 = twoPoints[1];
            if(p1.getY() == y)
                return p1.getX();
            if(p2.getY() == y)
                return p2.getX();
            else
                return p1.getX() + ((y - p1.getY()) * (p2.getX() - p1.getX())) / (p2.getY() - p1.getY());
        }

        private WeightedObservedPoint[] getInterpolationPointsForY(WeightedObservedPoint points[], int startIdx, int idxStep, double y)
            throws OutOfRangeException
        {
            if(idxStep == 0)
                throw new ZeroException();
            int i = startIdx;
            while(idxStep >= 0 ? i + idxStep >= points.length : i + idxStep < 0) 
            {
                WeightedObservedPoint p1 = points[i];
                WeightedObservedPoint p2 = points[i + idxStep];
                if(isBetween(y, p1.getY(), p2.getY()))
                    if(idxStep < 0)
                        return (new WeightedObservedPoint[] {
                            p2, p1
                        });
                    else
                        return (new WeightedObservedPoint[] {
                            p1, p2
                        });
                i += idxStep;
            }
            throw new OutOfRangeException(Double.valueOf(y), Double.valueOf((-1.0D / 0.0D)), Double.valueOf((1.0D / 0.0D)));
        }

        private boolean isBetween(double value, double boundary1, double boundary2)
        {
            return value >= boundary1 && value <= boundary2 || value >= boundary2 && value <= boundary1;
        }

        private final double norm;
        private final double mean;
        private final double sigma;

        public ParameterGuesser(WeightedObservedPoint observations[])
        {
            if(observations == null)
                throw new NullArgumentException(LocalizedFormats.INPUT_ARRAY, new Object[0]);
            if(observations.length < 3)
            {
                throw new NumberIsTooSmallException(Integer.valueOf(observations.length), Integer.valueOf(3), true);
            } else
            {
                WeightedObservedPoint sorted[] = sortObservations(observations);
                double params[] = basicGuess(sorted);
                norm = params[0];
                mean = params[1];
                sigma = params[2];
                return;
            }
        }
    }


    public GaussianFitter(DifferentiableMultivariateVectorOptimizer optimizer)
    {
        super(optimizer);
    }

    public double[] fit(double initialGuess[])
    {
        org.apache.commons.math3.analysis.function.Gaussian.Parametric f = new org.apache.commons.math3.analysis.function.Gaussian.Parametric() {

            public transient double value(double x, double p[])
            {
                double v = (1.0D / 0.0D);
                try
                {
                    v = super.value(x, p);
                }
                catch(NotStrictlyPositiveException e) { }
                return v;
            }

            public transient double[] gradient(double x, double p[])
            {
                double v[] = {
                    (1.0D / 0.0D), (1.0D / 0.0D), (1.0D / 0.0D)
                };
                try
                {
                    v = super.gradient(x, p);
                }
                catch(NotStrictlyPositiveException e) { }
                return v;
            }

            final GaussianFitter this$0;

            
            {
                this$0 = GaussianFitter.this;
                super();
            }
        }
;
        return fit(((org.apache.commons.math3.analysis.ParametricUnivariateFunction) (f)), initialGuess);
    }

    public double[] fit()
    {
        double guess[] = (new ParameterGuesser(getObservations())).guess();
        return fit(guess);
    }
}
