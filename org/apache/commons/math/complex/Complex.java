// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Complex.java

package org.apache.commons.math.complex;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math.*;
import org.apache.commons.math.util.MathUtils;

// Referenced classes of package org.apache.commons.math.complex:
//            ComplexField

public class Complex
    implements FieldElement, Serializable
{

    public Complex(double real, double imaginary)
    {
        this.real = real;
        this.imaginary = imaginary;
        isNaN = Double.isNaN(real) || Double.isNaN(imaginary);
        isInfinite = !isNaN && (Double.isInfinite(real) || Double.isInfinite(imaginary));
    }

    public double abs()
    {
        if(isNaN())
            return (0.0D / 0.0D);
        if(isInfinite())
            return (1.0D / 0.0D);
        if(Math.abs(real) < Math.abs(imaginary))
            if(imaginary == 0.0D)
            {
                return Math.abs(real);
            } else
            {
                double q = real / imaginary;
                return Math.abs(imaginary) * Math.sqrt(1.0D + q * q);
            }
        if(real == 0.0D)
        {
            return Math.abs(imaginary);
        } else
        {
            double q = imaginary / real;
            return Math.abs(real) * Math.sqrt(1.0D + q * q);
        }
    }

    public Complex add(Complex rhs)
    {
        return createComplex(real + rhs.getReal(), imaginary + rhs.getImaginary());
    }

    public Complex conjugate()
    {
        if(isNaN())
            return NaN;
        else
            return createComplex(real, -imaginary);
    }

    public Complex divide(Complex rhs)
    {
        if(isNaN() || rhs.isNaN())
            return NaN;
        double c = rhs.getReal();
        double d = rhs.getImaginary();
        if(c == 0.0D && d == 0.0D)
            return NaN;
        if(rhs.isInfinite() && !isInfinite())
            return ZERO;
        if(Math.abs(c) < Math.abs(d))
        {
            double q = c / d;
            double denominator = c * q + d;
            return createComplex((real * q + imaginary) / denominator, (imaginary * q - real) / denominator);
        } else
        {
            double q = d / c;
            double denominator = d * q + c;
            return createComplex((imaginary * q + real) / denominator, (imaginary - real * q) / denominator);
        }
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof Complex)
        {
            Complex rhs = (Complex)other;
            if(rhs.isNaN())
                return isNaN();
            else
                return real == rhs.real && imaginary == rhs.imaginary;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        if(isNaN())
            return 7;
        else
            return 37 * (17 * MathUtils.hash(imaginary) + MathUtils.hash(real));
    }

    public double getImaginary()
    {
        return imaginary;
    }

    public double getReal()
    {
        return real;
    }

    public boolean isNaN()
    {
        return isNaN;
    }

    public boolean isInfinite()
    {
        return isInfinite;
    }

    public Complex multiply(Complex rhs)
    {
        if(isNaN() || rhs.isNaN())
            return NaN;
        if(Double.isInfinite(real) || Double.isInfinite(imaginary) || Double.isInfinite(rhs.real) || Double.isInfinite(rhs.imaginary))
            return INF;
        else
            return createComplex(real * rhs.real - imaginary * rhs.imaginary, real * rhs.imaginary + imaginary * rhs.real);
    }

    public Complex multiply(double rhs)
    {
        if(isNaN() || Double.isNaN(rhs))
            return NaN;
        if(Double.isInfinite(real) || Double.isInfinite(imaginary) || Double.isInfinite(rhs))
            return INF;
        else
            return createComplex(real * rhs, imaginary * rhs);
    }

    public Complex negate()
    {
        if(isNaN())
            return NaN;
        else
            return createComplex(-real, -imaginary);
    }

    public Complex subtract(Complex rhs)
    {
        if(isNaN() || rhs.isNaN())
            return NaN;
        else
            return createComplex(real - rhs.getReal(), imaginary - rhs.getImaginary());
    }

    public Complex acos()
    {
        if(isNaN())
            return NaN;
        else
            return add(sqrt1z().multiply(I)).log().multiply(I.negate());
    }

    public Complex asin()
    {
        if(isNaN())
            return NaN;
        else
            return sqrt1z().add(multiply(I)).log().multiply(I.negate());
    }

    public Complex atan()
    {
        if(isNaN())
            return NaN;
        else
            return add(I).divide(I.subtract(this)).log().multiply(I.divide(createComplex(2D, 0.0D)));
    }

    public Complex cos()
    {
        if(isNaN())
            return NaN;
        else
            return createComplex(Math.cos(real) * MathUtils.cosh(imaginary), -Math.sin(real) * MathUtils.sinh(imaginary));
    }

    public Complex cosh()
    {
        if(isNaN())
            return NaN;
        else
            return createComplex(MathUtils.cosh(real) * Math.cos(imaginary), MathUtils.sinh(real) * Math.sin(imaginary));
    }

    public Complex exp()
    {
        if(isNaN())
        {
            return NaN;
        } else
        {
            double expReal = Math.exp(real);
            return createComplex(expReal * Math.cos(imaginary), expReal * Math.sin(imaginary));
        }
    }

    public Complex log()
    {
        if(isNaN())
            return NaN;
        else
            return createComplex(Math.log(abs()), Math.atan2(imaginary, real));
    }

    public Complex pow(Complex x)
    {
        if(x == null)
            throw new NullPointerException();
        else
            return log().multiply(x).exp();
    }

    public Complex sin()
    {
        if(isNaN())
            return NaN;
        else
            return createComplex(Math.sin(real) * MathUtils.cosh(imaginary), Math.cos(real) * MathUtils.sinh(imaginary));
    }

    public Complex sinh()
    {
        if(isNaN())
            return NaN;
        else
            return createComplex(MathUtils.sinh(real) * Math.cos(imaginary), MathUtils.cosh(real) * Math.sin(imaginary));
    }

    public Complex sqrt()
    {
        if(isNaN())
            return NaN;
        if(real == 0.0D && imaginary == 0.0D)
            return createComplex(0.0D, 0.0D);
        double t = Math.sqrt((Math.abs(real) + abs()) / 2D);
        if(real >= 0.0D)
            return createComplex(t, imaginary / (2D * t));
        else
            return createComplex(Math.abs(imaginary) / (2D * t), MathUtils.indicator(imaginary) * t);
    }

    public Complex sqrt1z()
    {
        return createComplex(1.0D, 0.0D).subtract(multiply(this)).sqrt();
    }

    public Complex tan()
    {
        if(isNaN())
        {
            return NaN;
        } else
        {
            double real2 = 2D * real;
            double imaginary2 = 2D * imaginary;
            double d = Math.cos(real2) + MathUtils.cosh(imaginary2);
            return createComplex(Math.sin(real2) / d, MathUtils.sinh(imaginary2) / d);
        }
    }

    public Complex tanh()
    {
        if(isNaN())
        {
            return NaN;
        } else
        {
            double real2 = 2D * real;
            double imaginary2 = 2D * imaginary;
            double d = MathUtils.cosh(real2) + Math.cos(imaginary2);
            return createComplex(MathUtils.sinh(real2) / d, Math.sin(imaginary2) / d);
        }
    }

    public double getArgument()
    {
        return Math.atan2(getImaginary(), getReal());
    }

    public List nthRoot(int n)
        throws IllegalArgumentException
    {
        if(n <= 0)
            throw MathRuntimeException.createIllegalArgumentException("cannot compute nth root for null or negative n: {0}", new Object[] {
                Integer.valueOf(n)
            });
        List result = new ArrayList();
        if(isNaN())
        {
            result.add(NaN);
            return result;
        }
        if(isInfinite())
        {
            result.add(INF);
            return result;
        }
        double nthRootOfAbs = Math.pow(abs(), 1.0D / (double)n);
        double nthPhi = getArgument() / (double)n;
        double slice = 6.2831853071795862D / (double)n;
        double innerPart = nthPhi;
        for(int k = 0; k < n; k++)
        {
            double realPart = nthRootOfAbs * Math.cos(innerPart);
            double imaginaryPart = nthRootOfAbs * Math.sin(innerPart);
            result.add(createComplex(realPart, imaginaryPart));
            innerPart += slice;
        }

        return result;
    }

    protected Complex createComplex(double realPart, double imaginaryPart)
    {
        return new Complex(realPart, imaginaryPart);
    }

    protected final Object readResolve()
    {
        return createComplex(real, imaginary);
    }

    public ComplexField getField()
    {
        return ComplexField.getInstance();
    }

    public volatile Field getField()
    {
        return getField();
    }

    public volatile Object divide(Object x0)
        throws ArithmeticException
    {
        return divide((Complex)x0);
    }

    public volatile Object multiply(Object x0)
    {
        return multiply((Complex)x0);
    }

    public volatile Object subtract(Object x0)
    {
        return subtract((Complex)x0);
    }

    public volatile Object add(Object x0)
    {
        return add((Complex)x0);
    }

    public static final Complex I = new Complex(0.0D, 1.0D);
    public static final Complex NaN = new Complex((0.0D / 0.0D), (0.0D / 0.0D));
    public static final Complex INF = new Complex((1.0D / 0.0D), (1.0D / 0.0D));
    public static final Complex ONE = new Complex(1.0D, 0.0D);
    public static final Complex ZERO = new Complex(0.0D, 0.0D);
    private static final long serialVersionUID = 0xaa0493f2b75b00f4L;
    private final double imaginary;
    private final double real;
    private final transient boolean isNaN;
    private final transient boolean isInfinite;

}
