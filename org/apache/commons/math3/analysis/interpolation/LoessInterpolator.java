// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoessInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import java.io.Serializable;
import java.util.Arrays;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            SplineInterpolator, UnivariateInterpolator

public class LoessInterpolator
    implements UnivariateInterpolator, Serializable
{

    public LoessInterpolator()
    {
        bandwidth = 0.29999999999999999D;
        robustnessIters = 2;
        accuracy = 9.9999999999999998E-013D;
    }

    public LoessInterpolator(double bandwidth, int robustnessIters)
    {
        this(bandwidth, robustnessIters, 9.9999999999999998E-013D);
    }

    public LoessInterpolator(double bandwidth, int robustnessIters, double accuracy)
        throws OutOfRangeException, NotPositiveException
    {
        if(bandwidth < 0.0D || bandwidth > 1.0D)
            throw new OutOfRangeException(LocalizedFormats.BANDWIDTH, Double.valueOf(bandwidth), Integer.valueOf(0), Integer.valueOf(1));
        this.bandwidth = bandwidth;
        if(robustnessIters < 0)
        {
            throw new NotPositiveException(LocalizedFormats.ROBUSTNESS_ITERATIONS, Integer.valueOf(robustnessIters));
        } else
        {
            this.robustnessIters = robustnessIters;
            this.accuracy = accuracy;
            return;
        }
    }

    public final PolynomialSplineFunction interpolate(double xval[], double yval[])
        throws NonMonotonicSequenceException, DimensionMismatchException, NoDataException, NotFiniteNumberException, NumberIsTooSmallException
    {
        return (new SplineInterpolator()).interpolate(xval, smooth(xval, yval));
    }

    public final double[] smooth(double xval[], double yval[], double weights[])
        throws NonMonotonicSequenceException, DimensionMismatchException, NoDataException, NotFiniteNumberException, NumberIsTooSmallException
    {
        if(xval.length != yval.length)
            throw new DimensionMismatchException(xval.length, yval.length);
        int n = xval.length;
        if(n == 0)
            throw new NoDataException();
        checkAllFiniteReal(xval);
        checkAllFiniteReal(yval);
        checkAllFiniteReal(weights);
        MathArrays.checkOrder(xval);
        if(n == 1)
            return (new double[] {
                yval[0]
            });
        if(n == 2)
            return (new double[] {
                yval[0], yval[1]
            });
        int bandwidthInPoints = (int)(bandwidth * (double)n);
        if(bandwidthInPoints < 2)
            throw new NumberIsTooSmallException(LocalizedFormats.BANDWIDTH, Integer.valueOf(bandwidthInPoints), Integer.valueOf(2), true);
        double res[] = new double[n];
        double residuals[] = new double[n];
        double sortedResiduals[] = new double[n];
        double robustnessWeights[] = new double[n];
        Arrays.fill(robustnessWeights, 1.0D);
        int iter = 0;
        do
        {
            if(iter > robustnessIters)
                break;
            int bandwidthInterval[] = {
                0, bandwidthInPoints - 1
            };
            for(int i = 0; i < n; i++)
            {
                double x = xval[i];
                if(i > 0)
                    updateBandwidthInterval(xval, weights, i, bandwidthInterval);
                int ileft = bandwidthInterval[0];
                int iright = bandwidthInterval[1];
                int edge;
                if(xval[i] - xval[ileft] > xval[iright] - xval[i])
                    edge = ileft;
                else
                    edge = iright;
                double sumWeights = 0.0D;
                double sumX = 0.0D;
                double sumXSquared = 0.0D;
                double sumY = 0.0D;
                double sumXY = 0.0D;
                double denom = FastMath.abs(1.0D / (xval[edge] - x));
                for(int k = ileft; k <= iright; k++)
                {
                    double xk = xval[k];
                    double yk = yval[k];
                    double dist = k >= i ? xk - x : x - xk;
                    double w = tricube(dist * denom) * robustnessWeights[k] * weights[k];
                    double xkw = xk * w;
                    sumWeights += w;
                    sumX += xkw;
                    sumXSquared += xk * xkw;
                    sumY += yk * w;
                    sumXY += yk * xkw;
                }

                double meanX = sumX / sumWeights;
                double meanY = sumY / sumWeights;
                double meanXY = sumXY / sumWeights;
                double meanXSquared = sumXSquared / sumWeights;
                double beta;
                if(FastMath.sqrt(FastMath.abs(meanXSquared - meanX * meanX)) < accuracy)
                    beta = 0.0D;
                else
                    beta = (meanXY - meanX * meanY) / (meanXSquared - meanX * meanX);
                double alpha = meanY - beta * meanX;
                res[i] = beta * x + alpha;
                residuals[i] = FastMath.abs(yval[i] - res[i]);
            }

            if(iter == robustnessIters)
                break;
            System.arraycopy(residuals, 0, sortedResiduals, 0, n);
            Arrays.sort(sortedResiduals);
            double medianResidual = sortedResiduals[n / 2];
            if(FastMath.abs(medianResidual) < accuracy)
                break;
            for(int i = 0; i < n; i++)
            {
                double arg = residuals[i] / (6D * medianResidual);
                if(arg >= 1.0D)
                {
                    robustnessWeights[i] = 0.0D;
                } else
                {
                    double w = 1.0D - arg * arg;
                    robustnessWeights[i] = w * w;
                }
            }

            iter++;
        } while(true);
        return res;
    }

    public final double[] smooth(double xval[], double yval[])
        throws NonMonotonicSequenceException, DimensionMismatchException, NoDataException, NotFiniteNumberException, NumberIsTooSmallException
    {
        if(xval.length != yval.length)
        {
            throw new DimensionMismatchException(xval.length, yval.length);
        } else
        {
            double unitWeights[] = new double[xval.length];
            Arrays.fill(unitWeights, 1.0D);
            return smooth(xval, yval, unitWeights);
        }
    }

    private static void updateBandwidthInterval(double xval[], double weights[], int i, int bandwidthInterval[])
    {
        int left = bandwidthInterval[0];
        int right = bandwidthInterval[1];
        int nextRight = nextNonzero(weights, right);
        if(nextRight < xval.length && xval[nextRight] - xval[i] < xval[i] - xval[left])
        {
            int nextLeft = nextNonzero(weights, bandwidthInterval[0]);
            bandwidthInterval[0] = nextLeft;
            bandwidthInterval[1] = nextRight;
        }
    }

    private static int nextNonzero(double weights[], int i)
    {
        int j;
        for(j = i + 1; j < weights.length && weights[j] == 0.0D; j++);
        return j;
    }

    private static double tricube(double x)
    {
        double absX = FastMath.abs(x);
        if(absX >= 1.0D)
        {
            return 0.0D;
        } else
        {
            double tmp = 1.0D - absX * absX * absX;
            return tmp * tmp * tmp;
        }
    }

    private static void checkAllFiniteReal(double values[])
    {
        for(int i = 0; i < values.length; i++)
            MathUtils.checkFinite(values[i]);

    }

    public volatile UnivariateFunction interpolate(double x0[], double x1[])
        throws MathIllegalArgumentException, DimensionMismatchException
    {
        return interpolate(x0, x1);
    }

    public static final double DEFAULT_BANDWIDTH = 0.29999999999999999D;
    public static final int DEFAULT_ROBUSTNESS_ITERS = 2;
    public static final double DEFAULT_ACCURACY = 9.9999999999999998E-013D;
    private static final long serialVersionUID = 0x483b9da904604c5dL;
    private final double bandwidth;
    private final int robustnessIters;
    private final double accuracy;
}
