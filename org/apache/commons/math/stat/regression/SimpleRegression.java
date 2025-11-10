// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleRegression.java

package org.apache.commons.math.stat.regression;

import java.io.Serializable;
import org.apache.commons.math.MathException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.distribution.TDistribution;
import org.apache.commons.math.distribution.TDistributionImpl;

public class SimpleRegression
    implements Serializable
{

    public SimpleRegression()
    {
        this(((TDistribution) (new TDistributionImpl(1.0D))));
    }

    public SimpleRegression(TDistribution t)
    {
        sumX = 0.0D;
        sumXX = 0.0D;
        sumY = 0.0D;
        sumYY = 0.0D;
        sumXY = 0.0D;
        n = 0L;
        xbar = 0.0D;
        ybar = 0.0D;
        setDistribution(t);
    }

    public void addData(double x, double y)
    {
        if(n == 0L)
        {
            xbar = x;
            ybar = y;
        } else
        {
            double dx = x - xbar;
            double dy = y - ybar;
            sumXX += (dx * dx * (double)n) / ((double)n + 1.0D);
            sumYY += (dy * dy * (double)n) / ((double)n + 1.0D);
            sumXY += (dx * dy * (double)n) / ((double)n + 1.0D);
            xbar += dx / ((double)n + 1.0D);
            ybar += dy / ((double)n + 1.0D);
        }
        sumX += x;
        sumY += y;
        n++;
        if(n > 2L)
            distribution.setDegreesOfFreedom(n - 2L);
    }

    public void removeData(double x, double y)
    {
        if(n > 0L)
        {
            double dx = x - xbar;
            double dy = y - ybar;
            sumXX -= (dx * dx * (double)n) / ((double)n - 1.0D);
            sumYY -= (dy * dy * (double)n) / ((double)n - 1.0D);
            sumXY -= (dx * dy * (double)n) / ((double)n - 1.0D);
            xbar -= dx / ((double)n - 1.0D);
            ybar -= dy / ((double)n - 1.0D);
            sumX -= x;
            sumY -= y;
            n--;
            if(n > 2L)
                distribution.setDegreesOfFreedom(n - 2L);
        }
    }

    public void addData(double data[][])
    {
        for(int i = 0; i < data.length; i++)
            addData(data[i][0], data[i][1]);

    }

    public void removeData(double data[][])
    {
        for(int i = 0; i < data.length && n > 0L; i++)
            removeData(data[i][0], data[i][1]);

    }

    public void clear()
    {
        sumX = 0.0D;
        sumXX = 0.0D;
        sumY = 0.0D;
        sumYY = 0.0D;
        sumXY = 0.0D;
        n = 0L;
    }

    public long getN()
    {
        return n;
    }

    public double predict(double x)
    {
        double b1 = getSlope();
        return getIntercept(b1) + b1 * x;
    }

    public double getIntercept()
    {
        return getIntercept(getSlope());
    }

    public double getSlope()
    {
        if(n < 2L)
            return (0.0D / 0.0D);
        if(Math.abs(sumXX) < 4.9406564584124654E-323D)
            return (0.0D / 0.0D);
        else
            return sumXY / sumXX;
    }

    public double getSumSquaredErrors()
    {
        return Math.max(0.0D, sumYY - (sumXY * sumXY) / sumXX);
    }

    public double getTotalSumSquares()
    {
        if(n < 2L)
            return (0.0D / 0.0D);
        else
            return sumYY;
    }

    public double getXSumSquares()
    {
        if(n < 2L)
            return (0.0D / 0.0D);
        else
            return sumXX;
    }

    public double getSumOfCrossProducts()
    {
        return sumXY;
    }

    public double getRegressionSumSquares()
    {
        return getRegressionSumSquares(getSlope());
    }

    public double getMeanSquareError()
    {
        if(n < 3L)
            return (0.0D / 0.0D);
        else
            return getSumSquaredErrors() / (double)(n - 2L);
    }

    public double getR()
    {
        double b1 = getSlope();
        double result = Math.sqrt(getRSquare());
        if(b1 < 0.0D)
            result = -result;
        return result;
    }

    public double getRSquare()
    {
        double ssto = getTotalSumSquares();
        return (ssto - getSumSquaredErrors()) / ssto;
    }

    public double getInterceptStdErr()
    {
        return Math.sqrt(getMeanSquareError() * (1.0D / (double)n + (xbar * xbar) / sumXX));
    }

    public double getSlopeStdErr()
    {
        return Math.sqrt(getMeanSquareError() / sumXX);
    }

    public double getSlopeConfidenceInterval()
        throws MathException
    {
        return getSlopeConfidenceInterval(0.050000000000000003D);
    }

    public double getSlopeConfidenceInterval(double alpha)
        throws MathException
    {
        if(alpha >= 1.0D || alpha <= 0.0D)
            throw MathRuntimeException.createIllegalArgumentException("out of bounds significance level {0}, must be between {1} and {2}", new Object[] {
                Double.valueOf(alpha), Double.valueOf(0.0D), Double.valueOf(1.0D)
            });
        else
            return getSlopeStdErr() * distribution.inverseCumulativeProbability(1.0D - alpha / 2D);
    }

    public double getSignificance()
        throws MathException
    {
        return 2D * (1.0D - distribution.cumulativeProbability(Math.abs(getSlope()) / getSlopeStdErr()));
    }

    private double getIntercept(double slope)
    {
        return (sumY - slope * sumX) / (double)n;
    }

    private double getRegressionSumSquares(double slope)
    {
        return slope * slope * sumXX;
    }

    public void setDistribution(TDistribution value)
    {
        distribution = value;
        if(n > 2L)
            distribution.setDegreesOfFreedom(n - 2L);
    }

    private static final long serialVersionUID = 0xd64d3339ab37bdd9L;
    private TDistribution distribution;
    private double sumX;
    private double sumXX;
    private double sumY;
    private double sumYY;
    private double sumXY;
    private long n;
    private double xbar;
    private double ybar;
}
