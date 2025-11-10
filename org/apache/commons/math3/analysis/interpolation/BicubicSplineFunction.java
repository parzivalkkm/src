// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BicubicSplineInterpolatingFunction.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.BivariateFunction;
import org.apache.commons.math3.exception.OutOfRangeException;

class BicubicSplineFunction
    implements BivariateFunction
{

    public BicubicSplineFunction(double coeff[])
    {
        this(coeff, false);
    }

    public BicubicSplineFunction(double coeff[], boolean initializeDerivatives)
    {
        a = new double[4][4];
        for(int i = 0; i < 4; i++)
        {
            for(int j = 0; j < 4; j++)
                a[i][j] = coeff[i * 4 + j];

        }

        if(initializeDerivatives)
        {
            final double aX[][] = new double[4][4];
            final double aY[][] = new double[4][4];
            final double aXX[][] = new double[4][4];
            final double aYY[][] = new double[4][4];
            final double aXY[][] = new double[4][4];
            for(int i = 0; i < 4; i++)
            {
                for(int j = 0; j < 4; j++)
                {
                    double c = a[i][j];
                    aX[i][j] = (double)i * c;
                    aY[i][j] = (double)j * c;
                    aXX[i][j] = (double)(i - 1) * aX[i][j];
                    aYY[i][j] = (double)(j - 1) * aY[i][j];
                    aXY[i][j] = (double)j * aX[i][j];
                }

            }

            partialDerivativeX = new BivariateFunction() {

                public double value(double x, double y)
                {
                    double x2 = x * x;
                    double pX[] = {
                        0.0D, 1.0D, x, x2
                    };
                    double y2 = y * y;
                    double y3 = y2 * y;
                    double pY[] = {
                        1.0D, y, y2, y3
                    };
                    return apply(pX, pY, aX);
                }

                final double val$aX[][];
                final BicubicSplineFunction this$0;

            
            {
                this$0 = BicubicSplineFunction.this;
                aX = ad;
                super();
            }
            }
;
            partialDerivativeY = new BivariateFunction() {

                public double value(double x, double y)
                {
                    double x2 = x * x;
                    double x3 = x2 * x;
                    double pX[] = {
                        1.0D, x, x2, x3
                    };
                    double y2 = y * y;
                    double pY[] = {
                        0.0D, 1.0D, y, y2
                    };
                    return apply(pX, pY, aY);
                }

                final double val$aY[][];
                final BicubicSplineFunction this$0;

            
            {
                this$0 = BicubicSplineFunction.this;
                aY = ad;
                super();
            }
            }
;
            partialDerivativeXX = new BivariateFunction() {

                public double value(double x, double y)
                {
                    double pX[] = {
                        0.0D, 0.0D, 1.0D, x
                    };
                    double y2 = y * y;
                    double y3 = y2 * y;
                    double pY[] = {
                        1.0D, y, y2, y3
                    };
                    return apply(pX, pY, aXX);
                }

                final double val$aXX[][];
                final BicubicSplineFunction this$0;

            
            {
                this$0 = BicubicSplineFunction.this;
                aXX = ad;
                super();
            }
            }
;
            partialDerivativeYY = new BivariateFunction() {

                public double value(double x, double y)
                {
                    double x2 = x * x;
                    double x3 = x2 * x;
                    double pX[] = {
                        1.0D, x, x2, x3
                    };
                    double pY[] = {
                        0.0D, 0.0D, 1.0D, y
                    };
                    return apply(pX, pY, aYY);
                }

                final double val$aYY[][];
                final BicubicSplineFunction this$0;

            
            {
                this$0 = BicubicSplineFunction.this;
                aYY = ad;
                super();
            }
            }
;
            partialDerivativeXY = new BivariateFunction() {

                public double value(double x, double y)
                {
                    double x2 = x * x;
                    double pX[] = {
                        0.0D, 1.0D, x, x2
                    };
                    double y2 = y * y;
                    double pY[] = {
                        0.0D, 1.0D, y, y2
                    };
                    return apply(pX, pY, aXY);
                }

                final double val$aXY[][];
                final BicubicSplineFunction this$0;

            
            {
                this$0 = BicubicSplineFunction.this;
                aXY = ad;
                super();
            }
            }
;
        } else
        {
            partialDerivativeX = null;
            partialDerivativeY = null;
            partialDerivativeXX = null;
            partialDerivativeYY = null;
            partialDerivativeXY = null;
        }
    }

    public double value(double x, double y)
    {
        if(x < 0.0D || x > 1.0D)
            throw new OutOfRangeException(Double.valueOf(x), Integer.valueOf(0), Integer.valueOf(1));
        if(y < 0.0D || y > 1.0D)
        {
            throw new OutOfRangeException(Double.valueOf(y), Integer.valueOf(0), Integer.valueOf(1));
        } else
        {
            double x2 = x * x;
            double x3 = x2 * x;
            double pX[] = {
                1.0D, x, x2, x3
            };
            double y2 = y * y;
            double y3 = y2 * y;
            double pY[] = {
                1.0D, y, y2, y3
            };
            return apply(pX, pY, a);
        }
    }

    private double apply(double pX[], double pY[], double coeff[][])
    {
        double result = 0.0D;
        for(int i = 0; i < 4; i++)
        {
            for(int j = 0; j < 4; j++)
                result += coeff[i][j] * pX[i] * pY[j];

        }

        return result;
    }

    public BivariateFunction partialDerivativeX()
    {
        return partialDerivativeX;
    }

    public BivariateFunction partialDerivativeY()
    {
        return partialDerivativeY;
    }

    public BivariateFunction partialDerivativeXX()
    {
        return partialDerivativeXX;
    }

    public BivariateFunction partialDerivativeYY()
    {
        return partialDerivativeYY;
    }

    public BivariateFunction partialDerivativeXY()
    {
        return partialDerivativeXY;
    }

    private static final short N = 4;
    private final double a[][];
    private final BivariateFunction partialDerivativeX;
    private final BivariateFunction partialDerivativeY;
    private final BivariateFunction partialDerivativeXX;
    private final BivariateFunction partialDerivativeYY;
    private final BivariateFunction partialDerivativeXY;

}
