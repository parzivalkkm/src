// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Fraction.java

package org.apache.commons.math3.fraction;

import java.io.Serializable;
import java.math.BigInteger;
import org.apache.commons.math3.Field;
import org.apache.commons.math3.FieldElement;
import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.ArithmeticUtils;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.fraction:
//            FractionConversionException, FractionField

public class Fraction extends Number
    implements FieldElement, Comparable, Serializable
{

    public Fraction(double value)
        throws FractionConversionException
    {
        this(value, 1.0000000000000001E-005D, 100);
    }

    public Fraction(double value, double epsilon, int maxIterations)
        throws FractionConversionException
    {
        this(value, epsilon, 0x7fffffff, maxIterations);
    }

    public Fraction(double value, int maxDenominator)
        throws FractionConversionException
    {
        this(value, 0.0D, maxDenominator, 100);
    }

    private Fraction(double value, double epsilon, int maxDenominator, int maxIterations)
        throws FractionConversionException
    {
        long overflow = 0x7fffffffL;
        double r0 = value;
        long a0 = (long)FastMath.floor(r0);
        if(FastMath.abs(a0) > overflow)
            throw new FractionConversionException(value, a0, 1L);
        if(FastMath.abs((double)a0 - value) < epsilon)
        {
            numerator = (int)a0;
            denominator = 1;
            return;
        }
        long p0 = 1L;
        long q0 = 0L;
        long p1 = a0;
        long q1 = 1L;
        long p2 = 0L;
        long q2 = 1L;
        int n = 0;
        boolean stop = false;
        do
        {
            n++;
            double r1 = 1.0D / (r0 - (double)a0);
            long a1 = (long)FastMath.floor(r1);
            p2 = a1 * p1 + p0;
            q2 = a1 * q1 + q0;
            if(FastMath.abs(p2) > overflow || FastMath.abs(q2) > overflow)
            {
                if(epsilon != 0.0D || FastMath.abs(q1) >= (long)maxDenominator)
                    throw new FractionConversionException(value, p2, q2);
                break;
            }
            double convergent = (double)p2 / (double)q2;
            if(n < maxIterations && FastMath.abs(convergent - value) > epsilon && q2 < (long)maxDenominator)
            {
                p0 = p1;
                p1 = p2;
                q0 = q1;
                q1 = q2;
                a0 = a1;
                r0 = r1;
            } else
            {
                stop = true;
            }
        } while(!stop);
        if(n >= maxIterations)
            throw new FractionConversionException(value, maxIterations);
        if(q2 < (long)maxDenominator)
        {
            numerator = (int)p2;
            denominator = (int)q2;
        } else
        {
            numerator = (int)p1;
            denominator = (int)q1;
        }
    }

    public Fraction(int num)
    {
        this(num, 1);
    }

    public Fraction(int num, int den)
    {
        if(den == 0)
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR_IN_FRACTION, new Object[] {
                Integer.valueOf(num), Integer.valueOf(den)
            });
        if(den < 0)
        {
            if(num == 0x80000000 || den == 0x80000000)
                throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_FRACTION, new Object[] {
                    Integer.valueOf(num), Integer.valueOf(den)
                });
            num = -num;
            den = -den;
        }
        int d = ArithmeticUtils.gcd(num, den);
        if(d > 1)
        {
            num /= d;
            den /= d;
        }
        if(den < 0)
        {
            num = -num;
            den = -den;
        }
        numerator = num;
        denominator = den;
    }

    public Fraction abs()
    {
        Fraction ret;
        if(numerator >= 0)
            ret = this;
        else
            ret = negate();
        return ret;
    }

    public int compareTo(Fraction object)
    {
        long nOd = (long)numerator * (long)object.denominator;
        long dOn = (long)denominator * (long)object.numerator;
        return nOd >= dOn ? ((int) (nOd <= dOn ? 0 : 1)) : -1;
    }

    public double doubleValue()
    {
        return (double)numerator / (double)denominator;
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof Fraction)
        {
            Fraction rhs = (Fraction)other;
            return numerator == rhs.numerator && denominator == rhs.denominator;
        } else
        {
            return false;
        }
    }

    public float floatValue()
    {
        return (float)doubleValue();
    }

    public int getDenominator()
    {
        return denominator;
    }

    public int getNumerator()
    {
        return numerator;
    }

    public int hashCode()
    {
        return 37 * (629 + numerator) + denominator;
    }

    public int intValue()
    {
        return (int)doubleValue();
    }

    public long longValue()
    {
        return (long)doubleValue();
    }

    public Fraction negate()
    {
        if(numerator == 0x80000000)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_FRACTION, new Object[] {
                Integer.valueOf(numerator), Integer.valueOf(denominator)
            });
        else
            return new Fraction(-numerator, denominator);
    }

    public Fraction reciprocal()
    {
        return new Fraction(denominator, numerator);
    }

    public Fraction add(Fraction fraction)
    {
        return addSub(fraction, true);
    }

    public Fraction add(int i)
    {
        return new Fraction(numerator + i * denominator, denominator);
    }

    public Fraction subtract(Fraction fraction)
    {
        return addSub(fraction, false);
    }

    public Fraction subtract(int i)
    {
        return new Fraction(numerator - i * denominator, denominator);
    }

    private Fraction addSub(Fraction fraction, boolean isAdd)
    {
        if(fraction == null)
            throw new NullArgumentException(LocalizedFormats.FRACTION, new Object[0]);
        if(numerator == 0)
            return isAdd ? fraction : fraction.negate();
        if(fraction.numerator == 0)
            return this;
        int d1 = ArithmeticUtils.gcd(denominator, fraction.denominator);
        if(d1 == 1)
        {
            int uvp = ArithmeticUtils.mulAndCheck(numerator, fraction.denominator);
            int upv = ArithmeticUtils.mulAndCheck(fraction.numerator, denominator);
            return new Fraction(isAdd ? ArithmeticUtils.addAndCheck(uvp, upv) : ArithmeticUtils.subAndCheck(uvp, upv), ArithmeticUtils.mulAndCheck(denominator, fraction.denominator));
        }
        BigInteger uvp = BigInteger.valueOf(numerator).multiply(BigInteger.valueOf(fraction.denominator / d1));
        BigInteger upv = BigInteger.valueOf(fraction.numerator).multiply(BigInteger.valueOf(denominator / d1));
        BigInteger t = isAdd ? uvp.add(upv) : uvp.subtract(upv);
        int tmodd1 = t.mod(BigInteger.valueOf(d1)).intValue();
        int d2 = tmodd1 != 0 ? ArithmeticUtils.gcd(tmodd1, d1) : d1;
        BigInteger w = t.divide(BigInteger.valueOf(d2));
        if(w.bitLength() > 31)
            throw new MathArithmeticException(LocalizedFormats.NUMERATOR_OVERFLOW_AFTER_MULTIPLY, new Object[] {
                w
            });
        else
            return new Fraction(w.intValue(), ArithmeticUtils.mulAndCheck(denominator / d1, fraction.denominator / d2));
    }

    public Fraction multiply(Fraction fraction)
    {
        if(fraction == null)
            throw new NullArgumentException(LocalizedFormats.FRACTION, new Object[0]);
        if(numerator == 0 || fraction.numerator == 0)
        {
            return ZERO;
        } else
        {
            int d1 = ArithmeticUtils.gcd(numerator, fraction.denominator);
            int d2 = ArithmeticUtils.gcd(fraction.numerator, denominator);
            return getReducedFraction(ArithmeticUtils.mulAndCheck(numerator / d1, fraction.numerator / d2), ArithmeticUtils.mulAndCheck(denominator / d2, fraction.denominator / d1));
        }
    }

    public Fraction multiply(int i)
    {
        return new Fraction(numerator * i, denominator);
    }

    public Fraction divide(Fraction fraction)
    {
        if(fraction == null)
            throw new NullArgumentException(LocalizedFormats.FRACTION, new Object[0]);
        if(fraction.numerator == 0)
            throw new MathArithmeticException(LocalizedFormats.ZERO_FRACTION_TO_DIVIDE_BY, new Object[] {
                Integer.valueOf(fraction.numerator), Integer.valueOf(fraction.denominator)
            });
        else
            return multiply(fraction.reciprocal());
    }

    public Fraction divide(int i)
    {
        return new Fraction(numerator, denominator * i);
    }

    public double percentageValue()
    {
        return 100D * doubleValue();
    }

    public static Fraction getReducedFraction(int numerator, int denominator)
    {
        if(denominator == 0)
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR_IN_FRACTION, new Object[] {
                Integer.valueOf(numerator), Integer.valueOf(denominator)
            });
        if(numerator == 0)
            return ZERO;
        if(denominator == 0x80000000 && (numerator & 1) == 0)
        {
            numerator /= 2;
            denominator /= 2;
        }
        if(denominator < 0)
        {
            if(numerator == 0x80000000 || denominator == 0x80000000)
                throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_FRACTION, new Object[] {
                    Integer.valueOf(numerator), Integer.valueOf(denominator)
                });
            numerator = -numerator;
            denominator = -denominator;
        }
        int gcd = ArithmeticUtils.gcd(numerator, denominator);
        numerator /= gcd;
        denominator /= gcd;
        return new Fraction(numerator, denominator);
    }

    public String toString()
    {
        String str = null;
        if(denominator == 1)
            str = Integer.toString(numerator);
        else
        if(numerator == 0)
            str = "0";
        else
            str = (new StringBuilder()).append(numerator).append(" / ").append(denominator).toString();
        return str;
    }

    public FractionField getField()
    {
        return FractionField.getInstance();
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
        return divide((Fraction)x0);
    }

    public volatile Object multiply(Object x0)
        throws NullArgumentException
    {
        return multiply((Fraction)x0);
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
        return subtract((Fraction)x0);
    }

    public volatile Object add(Object x0)
        throws NullArgumentException
    {
        return add((Fraction)x0);
    }

    public volatile int compareTo(Object x0)
    {
        return compareTo((Fraction)x0);
    }

    public static final Fraction TWO = new Fraction(2, 1);
    public static final Fraction ONE = new Fraction(1, 1);
    public static final Fraction ZERO = new Fraction(0, 1);
    public static final Fraction FOUR_FIFTHS = new Fraction(4, 5);
    public static final Fraction ONE_FIFTH = new Fraction(1, 5);
    public static final Fraction ONE_HALF = new Fraction(1, 2);
    public static final Fraction ONE_QUARTER = new Fraction(1, 4);
    public static final Fraction ONE_THIRD = new Fraction(1, 3);
    public static final Fraction THREE_FIFTHS = new Fraction(3, 5);
    public static final Fraction THREE_QUARTERS = new Fraction(3, 4);
    public static final Fraction TWO_FIFTHS = new Fraction(2, 5);
    public static final Fraction TWO_QUARTERS = new Fraction(2, 4);
    public static final Fraction TWO_THIRDS = new Fraction(2, 3);
    public static final Fraction MINUS_ONE = new Fraction(-1, 1);
    private static final long serialVersionUID = 0x3352326b0f0153fbL;
    private static final double DEFAULT_EPSILON = 1.0000000000000001E-005D;
    private final int denominator;
    private final int numerator;

}
