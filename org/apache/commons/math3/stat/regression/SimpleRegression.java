// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleRegression.java

package org.apache.commons.math3.stat.regression;

import java.io.Serializable;
import org.apache.commons.math3.distribution.TDistribution;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.stat.regression:
//            ModelSpecificationException, RegressionResults, UpdatingMultipleLinearRegression

public class SimpleRegression
    implements Serializable, UpdatingMultipleLinearRegression
{

    public SimpleRegression()
    {
        this(true);
    }

    public SimpleRegression(boolean includeIntercept)
    {
        sumX = 0.0D;
        sumXX = 0.0D;
        sumY = 0.0D;
        sumYY = 0.0D;
        sumXY = 0.0D;
        n = 0L;
        xbar = 0.0D;
        ybar = 0.0D;
        hasIntercept = includeIntercept;
    }

    public void addData(double x, double y)
    {
        if(n == 0L)
        {
            xbar = x;
            ybar = y;
        } else
        if(hasIntercept)
        {
            double fact1 = 1.0D + (double)n;
            double fact2 = (double)n / (1.0D + (double)n);
            double dx = x - xbar;
            double dy = y - ybar;
            sumXX += dx * dx * fact2;
            sumYY += dy * dy * fact2;
            sumXY += dx * dy * fact2;
            xbar += dx / fact1;
            ybar += dy / fact1;
        }
        if(!hasIntercept)
        {
            sumXX += x * x;
            sumYY += y * y;
            sumXY += x * y;
        }
        sumX += x;
        sumY += y;
        n++;
    }

    public void append(SimpleRegression reg)
    {
        if(n == 0L)
        {
            xbar = reg.xbar;
            ybar = reg.ybar;
            sumXX = reg.sumXX;
            sumYY = reg.sumYY;
            sumXY = reg.sumXY;
        } else
        if(hasIntercept)
        {
            double fact1 = (double)reg.n / (double)(reg.n + n);
            double fact2 = (double)(n * reg.n) / (double)(reg.n + n);
            double dx = reg.xbar - xbar;
            double dy = reg.ybar - ybar;
            sumXX += reg.sumXX + dx * dx * fact2;
            sumYY += reg.sumYY + dy * dy * fact2;
            sumXY += reg.sumXY + dx * dy * fact2;
            xbar += dx * fact1;
            ybar += dy * fact1;
        } else
        {
            sumXX += reg.sumXX;
            sumYY += reg.sumYY;
            sumXY += reg.sumXY;
        }
        sumX += reg.sumX;
        sumY += reg.sumY;
        n += reg.n;
    }

    public void removeData(double x, double y)
    {
        if(n > 0L)
        {
            if(hasIntercept)
            {
                double fact1 = (double)n - 1.0D;
                double fact2 = (double)n / ((double)n - 1.0D);
                double dx = x - xbar;
                double dy = y - ybar;
                sumXX -= dx * dx * fact2;
                sumYY -= dy * dy * fact2;
                sumXY -= dx * dy * fact2;
                xbar -= dx / fact1;
                ybar -= dy / fact1;
            } else
            {
                double fact1 = (double)n - 1.0D;
                sumXX -= x * x;
                sumYY -= y * y;
                sumXY -= x * y;
                xbar -= x / fact1;
                ybar -= y / fact1;
            }
            sumX -= x;
            sumY -= y;
            n--;
        }
    }

    public void addData(double data[][])
        throws ModelSpecificationException
    {
        for(int i = 0; i < data.length; i++)
        {
            if(data[i].length < 2)
                throw new ModelSpecificationException(LocalizedFormats.INVALID_REGRESSION_OBSERVATION, new Object[] {
                    Integer.valueOf(data[i].length), Integer.valueOf(2)
                });
            addData(data[i][0], data[i][1]);
        }

    }

    public void addObservation(double x[], double y)
        throws ModelSpecificationException
    {
        if(x == null || x.length == 0)
        {
            throw new ModelSpecificationException(LocalizedFormats.INVALID_REGRESSION_OBSERVATION, new Object[] {
                Integer.valueOf(x == null ? 0 : x.length), Integer.valueOf(1)
            });
        } else
        {
            addData(x[0], y);
            return;
        }
    }

    public void addObservations(double x[][], double y[])
        throws ModelSpecificationException
    {
        if(x == null || y == null || x.length != y.length)
            throw new ModelSpecificationException(LocalizedFormats.DIMENSIONS_MISMATCH_SIMPLE, new Object[] {
                Integer.valueOf(x != null ? x.length : 0), Integer.valueOf(y != null ? y.length : 0)
            });
        boolean obsOk = true;
        for(int i = 0; i < x.length; i++)
            if(x[i] == null || x[i].length == 0)
                obsOk = false;

        if(!obsOk)
            throw new ModelSpecificationException(LocalizedFormats.NOT_ENOUGH_DATA_FOR_NUMBER_OF_PREDICTORS, new Object[] {
                Integer.valueOf(0), Integer.valueOf(1)
            });
        for(int i = 0; i < x.length; i++)
            addData(x[i][0], y[i]);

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
        if(hasIntercept)
            return getIntercept(b1) + b1 * x;
        else
            return b1 * x;
    }

    public double getIntercept()
    {
        return hasIntercept ? getIntercept(getSlope()) : 0.0D;
    }

    public boolean hasIntercept()
    {
        return hasIntercept;
    }

    public double getSlope()
    {
        if(n < 2L)
            return (0.0D / 0.0D);
        if(FastMath.abs(sumXX) < 4.9406564584124654E-323D)
            return (0.0D / 0.0D);
        else
            return sumXY / sumXX;
    }

    public double getSumSquaredErrors()
    {
        return FastMath.max(0.0D, sumYY - (sumXY * sumXY) / sumXX);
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
            return hasIntercept ? getSumSquaredErrors() / (double)(n - 2L) : getSumSquaredErrors() / (double)(n - 1L);
    }

    public double getR()
    {
        double b1 = getSlope();
        double result = FastMath.sqrt(getRSquare());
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
        if(!hasIntercept)
            return (0.0D / 0.0D);
        else
            return FastMath.sqrt(getMeanSquareError() * (1.0D / (double)n + (xbar * xbar) / sumXX));
    }

    public double getSlopeStdErr()
    {
        return FastMath.sqrt(getMeanSquareError() / sumXX);
    }

    public double getSlopeConfidenceInterval()
        throws OutOfRangeException
    {
        return getSlopeConfidenceInterval(0.050000000000000003D);
    }

    public double getSlopeConfidenceInterval(double alpha)
        throws OutOfRangeException
    {
        if(n < 3L)
            return (0.0D / 0.0D);
        if(alpha >= 1.0D || alpha <= 0.0D)
        {
            throw new OutOfRangeException(LocalizedFormats.SIGNIFICANCE_LEVEL, Double.valueOf(alpha), Integer.valueOf(0), Integer.valueOf(1));
        } else
        {
            TDistribution distribution = new TDistribution(n - 2L);
            return getSlopeStdErr() * distribution.inverseCumulativeProbability(1.0D - alpha / 2D);
        }
    }

    public double getSignificance()
    {
        if(n < 3L)
        {
            return (0.0D / 0.0D);
        } else
        {
            TDistribution distribution = new TDistribution(n - 2L);
            return 2D * (1.0D - distribution.cumulativeProbability(FastMath.abs(getSlope()) / getSlopeStdErr()));
        }
    }

    private double getIntercept(double slope)
    {
        if(hasIntercept)
            return (sumY - slope * sumX) / (double)n;
        else
            return 0.0D;
    }

    private double getRegressionSumSquares(double slope)
    {
        return slope * slope * sumXX;
    }

    public RegressionResults regress()
        throws ModelSpecificationException, NoDataException
    {
        if(hasIntercept)
        {
            if(n < 3L)
                throw new NoDataException(LocalizedFormats.NOT_ENOUGH_DATA_REGRESSION);
            if(FastMath.abs(sumXX) > Precision.SAFE_MIN)
            {
                double params[] = {
                    getIntercept(), getSlope()
                };
                double mse = getMeanSquareError();
                double _syy = sumYY + (sumY * sumY) / (double)n;
                double vcv[] = {
                    mse * ((xbar * xbar) / sumXX + 1.0D / (double)n), (-xbar * mse) / sumXX, mse / sumXX
                };
                return new RegressionResults(params, new double[][] {
                    vcv
                }, true, n, 2, sumY, _syy, getSumSquaredErrors(), true, false);
            } else
            {
                double params[] = {
                    sumY / (double)n, (0.0D / 0.0D)
                };
                double vcv[] = {
                    ybar / ((double)n - 1.0D), (0.0D / 0.0D), (0.0D / 0.0D)
                };
                return new RegressionResults(params, new double[][] {
                    vcv
                }, true, n, 1, sumY, sumYY, getSumSquaredErrors(), true, false);
            }
        }
        if(n < 2L)
            throw new NoDataException(LocalizedFormats.NOT_ENOUGH_DATA_REGRESSION);
        if(!Double.isNaN(sumXX))
        {
            double vcv[] = {
                getMeanSquareError() / sumXX
            };
            double params[] = {
                sumXY / sumXX
            };
            return new RegressionResults(params, new double[][] {
                vcv
            }, true, n, 1, sumY, sumYY, getSumSquaredErrors(), false, false);
        } else
        {
            double vcv[] = {
                (0.0D / 0.0D)
            };
            double params[] = {
                (0.0D / 0.0D)
            };
            return new RegressionResults(params, new double[][] {
                vcv
            }, true, n, 1, (0.0D / 0.0D), (0.0D / 0.0D), (0.0D / 0.0D), false, false);
        }
    }

    public RegressionResults regress(int variablesToInclude[])
        throws MathIllegalArgumentException
    {
        if(variablesToInclude == null || variablesToInclude.length == 0)
            throw new MathIllegalArgumentException(LocalizedFormats.ARRAY_ZERO_LENGTH_OR_NULL_NOT_ALLOWED, new Object[0]);
        if(variablesToInclude.length > 2 || variablesToInclude.length > 1 && !hasIntercept)
            throw new ModelSpecificationException(LocalizedFormats.ARRAY_SIZE_EXCEEDS_MAX_VARIABLES, new Object[] {
                Integer.valueOf(variablesToInclude.length <= 1 || hasIntercept ? 2 : 1)
            });
        if(hasIntercept)
        {
            if(variablesToInclude.length == 2)
            {
                if(variablesToInclude[0] == 1)
                    throw new ModelSpecificationException(LocalizedFormats.NOT_INCREASING_SEQUENCE, new Object[0]);
                if(variablesToInclude[0] != 0)
                    throw new OutOfRangeException(Integer.valueOf(variablesToInclude[0]), Integer.valueOf(0), Integer.valueOf(1));
                if(variablesToInclude[1] != 1)
                    throw new OutOfRangeException(Integer.valueOf(variablesToInclude[0]), Integer.valueOf(0), Integer.valueOf(1));
                else
                    return regress();
            }
            if(variablesToInclude[0] != 1 && variablesToInclude[0] != 0)
                throw new OutOfRangeException(Integer.valueOf(variablesToInclude[0]), Integer.valueOf(0), Integer.valueOf(1));
            double _mean = (sumY * sumY) / (double)n;
            double _syy = sumYY + _mean;
            if(variablesToInclude[0] == 0)
            {
                double vcv[] = {
                    sumYY / (double)((n - 1L) * n)
                };
                double params[] = {
                    ybar
                };
                return new RegressionResults(params, new double[][] {
                    vcv
                }, true, n, 1, sumY, _syy + _mean, sumYY, true, false);
            }
            if(variablesToInclude[0] == 1)
            {
                double _sxx = sumXX + (sumX * sumX) / (double)n;
                double _sxy = sumXY + (sumX * sumY) / (double)n;
                double _sse = FastMath.max(0.0D, _syy - (_sxy * _sxy) / _sxx);
                double _mse = _sse / (double)(n - 1L);
                if(!Double.isNaN(_sxx))
                {
                    double vcv[] = {
                        _mse / _sxx
                    };
                    double params[] = {
                        _sxy / _sxx
                    };
                    return new RegressionResults(params, new double[][] {
                        vcv
                    }, true, n, 1, sumY, _syy, _sse, false, false);
                } else
                {
                    double vcv[] = {
                        (0.0D / 0.0D)
                    };
                    double params[] = {
                        (0.0D / 0.0D)
                    };
                    return new RegressionResults(params, new double[][] {
                        vcv
                    }, true, n, 1, (0.0D / 0.0D), (0.0D / 0.0D), (0.0D / 0.0D), false, false);
                }
            } else
            {
                return null;
            }
        }
        if(variablesToInclude[0] != 0)
            throw new OutOfRangeException(Integer.valueOf(variablesToInclude[0]), Integer.valueOf(0), Integer.valueOf(0));
        else
            return regress();
    }

    private static final long serialVersionUID = 0xd64d3339ab37bdd9L;
    private double sumX;
    private double sumXX;
    private double sumY;
    private double sumYY;
    private double sumXY;
    private long n;
    private double xbar;
    private double ybar;
    private final boolean hasIntercept;
}
