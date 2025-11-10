// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Complex.java

package org.apache.commons.math3.complex;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.*;

// Referenced classes of package org.apache.commons.math3.complex:
//            ComplexField

public class Complex
    implements FieldElement, Serializable
{

    public Complex(double real)
    {
        this(real, 0.0D);
    }

    public Complex(double real, double imaginary)
    {
        this.real = real;
        this.imaginary = imaginary;
        isNaN = Double.isNaN(real) || Double.isNaN(imaginary);
        isInfinite = !isNaN && (Double.isInfinite(real) || Double.isInfinite(imaginary));
    }

    public double abs()
    {
        if(isNaN)
            return (0.0D / 0.0D);
        if(isInfinite())
            return (1.0D / 0.0D);
        if(FastMath.abs(real) < FastMath.abs(imaginary))
            if(imaginary == 0.0D)
            {
                return FastMath.abs(real);
            } else
            {
                double q = real / imaginary;
                return FastMath.abs(imaginary) * FastMath.sqrt(1.0D + q * q);
            }
        if(real == 0.0D)
        {
            return FastMath.abs(imaginary);
        } else
        {
            double q = imaginary / real;
            return FastMath.abs(real) * FastMath.sqrt(1.0D + q * q);
        }
    }

    public Complex add(Complex addend)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(addend);
        if(isNaN || addend.isNaN)
            return NaN;
        else
            return createComplex(real + addend.getReal(), imaginary + addend.getImaginary());
    }

    public Complex add(double addend)
    {
        if(isNaN || Double.isNaN(addend))
            return NaN;
        else
            return createComplex(real + addend, imaginary);
    }

    public Complex conjugate()
    {
        if(isNaN)
            return NaN;
        else
            return createComplex(real, -imaginary);
    }

    public Complex divide(Complex divisor)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(divisor);
        if(isNaN || divisor.isNaN)
            return NaN;
        double c = divisor.getReal();
        double d = divisor.getImaginary();
        if(c == 0.0D && d == 0.0D)
            return NaN;
        if(divisor.isInfinite() && !isInfinite())
            return ZERO;
        if(FastMath.abs(c) < FastMath.abs(d))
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

    public Complex divide(double divisor)
    {
        if(isNaN || Double.isNaN(divisor))
            return NaN;
        if(divisor == 0.0D)
            return NaN;
        if(Double.isInfinite(divisor))
            return isInfinite() ? NaN : ZERO;
        else
            return createComplex(real / divisor, imaginary / divisor);
    }

    public Complex reciprocal()
    {
        if(isNaN)
            return NaN;
        if(real == 0.0D && imaginary == 0.0D)
            return INF;
        if(isInfinite)
            return ZERO;
        if(FastMath.abs(real) < FastMath.abs(imaginary))
        {
            double q = real / imaginary;
            double scale = 1.0D / (real * q + imaginary);
            return createComplex(scale * q, -scale);
        } else
        {
            double q = imaginary / real;
            double scale = 1.0D / (imaginary * q + real);
            return createComplex(scale, -scale * q);
        }
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof Complex)
        {
            Complex c = (Complex)other;
            if(c.isNaN)
                return isNaN;
            else
                return MathUtils.equals(real, c.real) && MathUtils.equals(imaginary, c.imaginary);
        } else
        {
            return false;
        }
    }

    public static boolean equals(Complex x, Complex y, int maxUlps)
    {
        return Precision.equals(x.real, y.real, maxUlps) && Precision.equals(x.imaginary, y.imaginary, maxUlps);
    }

    public static boolean equals(Complex x, Complex y)
    {
        return equals(x, y, 1);
    }

    public static boolean equals(Complex x, Complex y, double eps)
    {
        return Precision.equals(x.real, y.real, eps) && Precision.equals(x.imaginary, y.imaginary, eps);
    }

    public static boolean equalsWithRelativeTolerance(Complex x, Complex y, double eps)
    {
        return Precision.equalsWithRelativeTolerance(x.real, y.real, eps) && Precision.equalsWithRelativeTolerance(x.imaginary, y.imaginary, eps);
    }

    public int hashCode()
    {
        if(isNaN)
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

    public Complex multiply(Complex factor)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(factor);
        if(isNaN || factor.isNaN)
            return NaN;
        if(Double.isInfinite(real) || Double.isInfinite(imaginary) || Double.isInfinite(factor.real) || Double.isInfinite(factor.imaginary))
            return INF;
        else
            return createComplex(real * factor.real - imaginary * factor.imaginary, real * factor.imaginary + imaginary * factor.real);
    }

    public Complex multiply(int factor)
    {
        if(isNaN)
            return NaN;
        if(Double.isInfinite(real) || Double.isInfinite(imaginary))
            return INF;
        else
            return createComplex(real * (double)factor, imaginary * (double)factor);
    }

    public Complex multiply(double factor)
    {
        if(isNaN || Double.isNaN(factor))
            return NaN;
        if(Double.isInfinite(real) || Double.isInfinite(imaginary) || Double.isInfinite(factor))
            return INF;
        else
            return createComplex(real * factor, imaginary * factor);
    }

    public Complex negate()
    {
        if(isNaN)
            return NaN;
        else
            return createComplex(-real, -imaginary);
    }

    public Complex subtract(Complex subtrahend)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(subtrahend);
        if(isNaN || subtrahend.isNaN)
            return NaN;
        else
            return createComplex(real - subtrahend.getReal(), imaginary - subtrahend.getImaginary());
    }

    public Complex subtract(double subtrahend)
    {
        if(isNaN || Double.isNaN(subtrahend))
            return NaN;
        else
            return createComplex(real - subtrahend, imaginary);
    }

    public Complex acos()
    {
        if(isNaN)
            return NaN;
        else
            return add(sqrt1z().multiply(I)).log().multiply(I.negate());
    }

    public Complex asin()
    {
        if(isNaN)
            return NaN;
        else
            return sqrt1z().add(multiply(I)).log().multiply(I.negate());
    }

    public Complex atan()
    {
        if(isNaN)
            return NaN;
        else
            return add(I).divide(I.subtract(this)).log().multiply(I.divide(createComplex(2D, 0.0D)));
    }

    public Complex cos()
    {
        if(isNaN)
            return NaN;
        else
            return createComplex(FastMath.cos(real) * FastMath.cosh(imaginary), -FastMath.sin(real) * FastMath.sinh(imaginary));
    }

    public Complex cosh()
    {
        if(isNaN)
            return NaN;
        else
            return createComplex(FastMath.cosh(real) * FastMath.cos(imaginary), FastMath.sinh(real) * FastMath.sin(imaginary));
    }

    public Complex exp()
    {
        if(isNaN)
        {
            return NaN;
        } else
        {
            double expReal = FastMath.exp(real);
            return createComplex(expReal * FastMath.cos(imaginary), expReal * FastMath.sin(imaginary));
        }
    }

    public Complex log()
    {
        if(isNaN)
            return NaN;
        else
            return createComplex(FastMath.log(abs()), FastMath.atan2(imaginary, real));
    }

    public Complex pow(Complex x)
        throws NullArgumentException
    {
        MathUtils.checkNotNull(x);
        return log().multiply(x).exp();
    }

    public Complex pow(double x)
    {
        return log().multiply(x).exp();
    }

    public Complex sin()
    {
        if(isNaN)
            return NaN;
        else
            return createComplex(FastMath.sin(real) * FastMath.cosh(imaginary), FastMath.cos(real) * FastMath.sinh(imaginary));
    }

    public Complex sinh()
    {
        if(isNaN)
            return NaN;
        else
            return createComplex(FastMath.sinh(real) * FastMath.cos(imaginary), FastMath.cosh(real) * FastMath.sin(imaginary));
    }

    public Complex sqrt()
    {
        if(isNaN)
            return NaN;
        if(real == 0.0D && imaginary == 0.0D)
            return createComplex(0.0D, 0.0D);
        double t = FastMath.sqrt((FastMath.abs(real) + abs()) / 2D);
        if(real >= 0.0D)
            return createComplex(t, imaginary / (2D * t));
        else
            return createComplex(FastMath.abs(imaginary) / (2D * t), FastMath.copySign(1.0D, imaginary) * t);
    }

    public Complex sqrt1z()
    {
        return createComplex(1.0D, 0.0D).subtract(multiply(this)).sqrt();
    }

    public Complex tan()
    {
        if(isNaN || Double.isInfinite(real))
            return NaN;
        if(imaginary > 20D)
            return createComplex(0.0D, 1.0D);
        if(imaginary < -20D)
        {
            return createComplex(0.0D, -1D);
        } else
        {
            double real2 = 2D * real;
            double imaginary2 = 2D * imaginary;
            double d = FastMath.cos(real2) + FastMath.cosh(imaginary2);
            return createComplex(FastMath.sin(real2) / d, FastMath.sinh(imaginary2) / d);
        }
    }

    public Complex tanh()
    {
        if(isNaN || Double.isInfinite(imaginary))
            return NaN;
        if(real > 20D)
            return createComplex(1.0D, 0.0D);
        if(real < -20D)
        {
            return createComplex(-1D, 0.0D);
        } else
        {
            double real2 = 2D * real;
            double imaginary2 = 2D * imaginary;
            double d = FastMath.cosh(real2) + FastMath.cos(imaginary2);
            return createComplex(FastMath.sinh(real2) / d, FastMath.sin(imaginary2) / d);
        }
    }

    public double getArgument()
    {
        return FastMath.atan2(getImaginary(), getReal());
    }

    public List nthRoot(int n)
        throws NotPositiveException
    {
        if(n <= 0)
            throw new NotPositiveException(LocalizedFormats.CANNOT_COMPUTE_NTH_ROOT_FOR_NEGATIVE_N, Integer.valueOf(n));
        List result = new ArrayList();
        if(isNaN)
        {
            result.add(NaN);
            return result;
        }
        if(isInfinite())
        {
            result.add(INF);
            return result;
        }
        double nthRootOfAbs = FastMath.pow(abs(), 1.0D / (double)n);
        double nthPhi = getArgument() / (double)n;
        double slice = 6.2831853071795862D / (double)n;
        double innerPart = nthPhi;
        for(int k = 0; k < n; k++)
        {
            double realPart = nthRootOfAbs * FastMath.cos(innerPart);
            double imaginaryPart = nthRootOfAbs * FastMath.sin(innerPart);
            result.add(createComplex(realPart, imaginaryPart));
            innerPart += slice;
        }

        return result;
    }

    protected Complex createComplex(double realPart, double imaginaryPart)
    {
        return new Complex(realPart, imaginaryPart);
    }

    public static Complex valueOf(double realPart, double imaginaryPart)
    {
        if(Double.isNaN(realPart) || Double.isNaN(imaginaryPart))
            return NaN;
        else
            return new Complex(realPart, imaginaryPart);
    }

    public static Complex valueOf(double realPart)
    {
        if(Double.isNaN(realPart))
            return NaN;
        else
            return new Complex(realPart);
    }

    protected final Object readResolve()
    {
        return createComplex(real, imaginary);
    }

    public ComplexField getField()
    {
        return ComplexField.getInstance();
    }

    public String toString()
    {
        return (new StringBuilder()).append("(").append(real).append(", ").append(imaginary).append(")").toString();
    }

    public volatile Field getField()
    {
        return getField();
    }

    public volatile Object reciprocal()
        throws MathArithmeticException
    {
        return reciprocal();
    }

    public volatile Object divide(Object x0)
        throws NullArgumentException, MathArithmeticException
    {
        return divide((Complex)x0);
    }

    public volatile Object multiply(Object x0)
        throws NullArgumentException
    {
        return multiply((Complex)x0);
    }

    public volatile Object multiply(int x0)
    {
        return multiply(x0);
    }

    public volatile Object negate()
    {
        return negate();
    }

    public volatile Object subtract(Object x0)
        throws NullArgumentException
    {
        return subtract((Complex)x0);
    }

    public volatile Object add(Object x0)
        throws NullArgumentException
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
