// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolynomialFunction2D.java

package org.jfree.data.function;

import java.io.Serializable;
import java.util.Arrays;
import org.jfree.chart.HashUtilities;

// Referenced classes of package org.jfree.data.function:
//            Function2D

public class PolynomialFunction2D
    implements Function2D, Serializable
{

    public PolynomialFunction2D(double coefficients[])
    {
        if(coefficients == null)
        {
            throw new IllegalArgumentException("Null 'coefficients' argument");
        } else
        {
            this.coefficients = (double[])(double[])coefficients.clone();
            return;
        }
    }

    public double[] getCoefficients()
    {
        return (double[])(double[])coefficients.clone();
    }

    public int getOrder()
    {
        return coefficients.length - 1;
    }

    public double getValue(double x)
    {
        double y = 0.0D;
        for(int i = 0; i < coefficients.length; i++)
            y += coefficients[i] * Math.pow(x, i);

        return y;
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof PolynomialFunction2D))
        {
            return false;
        } else
        {
            PolynomialFunction2D that = (PolynomialFunction2D)obj;
            return Arrays.equals(coefficients, that.coefficients);
        }
    }

    public int hashCode()
    {
        return HashUtilities.hashCodeForDoubleArray(coefficients);
    }

    private double coefficients[];
}
