// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HermiteInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import java.util.*;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableVectorFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.CombinatoricsUtils;

public class HermiteInterpolator
    implements UnivariateDifferentiableVectorFunction
{

    public HermiteInterpolator()
    {
    }

    public transient void addSamplePoint(double x, double value[][])
        throws ZeroException, MathArithmeticException
    {
        for(int i = 0; i < value.length; i++)
        {
            double y[] = (double[])value[i].clone();
            if(i > 1)
            {
                double inv = 1.0D / (double)CombinatoricsUtils.factorial(i);
                for(int j = 0; j < y.length; j++)
                    y[j] *= inv;

            }
            int n = abscissae.size();
            bottomDiagonal.add(n - i, y);
            double bottom0[] = y;
            for(int j = i; j < n; j++)
            {
                double bottom1[] = (double[])bottomDiagonal.get(n - (j + 1));
                double inv = 1.0D / (x - ((Double)abscissae.get(n - (j + 1))).doubleValue());
                if(Double.isInfinite(inv))
                    throw new ZeroException(LocalizedFormats.DUPLICATED_ABSCISSA_DIVISION_BY_ZERO, new Object[] {
                        Double.valueOf(x)
                    });
                for(int k = 0; k < y.length; k++)
                    bottom1[k] = inv * (bottom0[k] - bottom1[k]);

                bottom0 = bottom1;
            }

            topDiagonal.add(bottom0.clone());
            abscissae.add(Double.valueOf(x));
        }

    }

    public PolynomialFunction[] getPolynomials()
        throws NoDataException
    {
        checkInterpolation();
        PolynomialFunction zero = polynomial(new double[] {
            0.0D
        });
        PolynomialFunction polynomials[] = new PolynomialFunction[((double[])topDiagonal.get(0)).length];
        for(int i = 0; i < polynomials.length; i++)
            polynomials[i] = zero;

        PolynomialFunction coeff = polynomial(new double[] {
            1.0D
        });
        for(int i = 0; i < topDiagonal.size(); i++)
        {
            double tdi[] = (double[])topDiagonal.get(i);
            for(int k = 0; k < polynomials.length; k++)
                polynomials[k] = polynomials[k].add(coeff.multiply(polynomial(new double[] {
                    tdi[k]
                })));

            coeff = coeff.multiply(polynomial(new double[] {
                -((Double)abscissae.get(i)).doubleValue(), 1.0D
            }));
        }

        return polynomials;
    }

    public double[] value(double x)
        throws NoDataException
    {
        checkInterpolation();
        double value[] = new double[((double[])topDiagonal.get(0)).length];
        double valueCoeff = 1.0D;
        for(int i = 0; i < topDiagonal.size(); i++)
        {
            double dividedDifference[] = (double[])topDiagonal.get(i);
            for(int k = 0; k < value.length; k++)
                value[k] += dividedDifference[k] * valueCoeff;

            double deltaX = x - ((Double)abscissae.get(i)).doubleValue();
            valueCoeff *= deltaX;
        }

        return value;
    }

    public DerivativeStructure[] value(DerivativeStructure x)
        throws NoDataException
    {
        checkInterpolation();
        DerivativeStructure value[] = new DerivativeStructure[((double[])topDiagonal.get(0)).length];
        Arrays.fill(value, x.getField().getZero());
        DerivativeStructure valueCoeff = (DerivativeStructure)x.getField().getOne();
        for(int i = 0; i < topDiagonal.size(); i++)
        {
            double dividedDifference[] = (double[])topDiagonal.get(i);
            for(int k = 0; k < value.length; k++)
                value[k] = value[k].add(valueCoeff.multiply(dividedDifference[k]));

            DerivativeStructure deltaX = x.subtract(((Double)abscissae.get(i)).doubleValue());
            valueCoeff = valueCoeff.multiply(deltaX);
        }

        return value;
    }

    private void checkInterpolation()
        throws NoDataException
    {
        if(abscissae.isEmpty())
            throw new NoDataException(LocalizedFormats.EMPTY_INTERPOLATION_SAMPLE);
        else
            return;
    }

    private transient PolynomialFunction polynomial(double c[])
    {
        return new PolynomialFunction(c);
    }

    private final List abscissae = new ArrayList();
    private final List topDiagonal = new ArrayList();
    private final List bottomDiagonal = new ArrayList();
}
