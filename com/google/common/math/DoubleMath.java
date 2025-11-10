// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DoubleMath.java

package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Booleans;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Iterator;

// Referenced classes of package com.google.common.math:
//            DoubleUtils, MathPreconditions

public final class DoubleMath
{

    static double roundIntermediate(double x, RoundingMode mode)
    {
        if(!DoubleUtils.isFinite(x))
            throw new ArithmeticException("input is infinite or NaN");
        static class _cls1
        {

            static final int $SwitchMap$java$math$RoundingMode[];

            static 
            {
                $SwitchMap$java$math$RoundingMode = new int[RoundingMode.values().length];
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.UNNECESSARY.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.FLOOR.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.CEILING.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.DOWN.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.UP.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_EVEN.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_UP.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_DOWN.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
            }
        }

        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
        {
            MathPreconditions.checkRoundingUnnecessary(isMathematicalInteger(x));
            return x;
        }

        case 2: // '\002'
        {
            if(x >= 0.0D || isMathematicalInteger(x))
                return x;
            else
                return (double)((long)x - 1L);
        }

        case 3: // '\003'
        {
            if(x <= 0.0D || isMathematicalInteger(x))
                return x;
            else
                return (double)((long)x + 1L);
        }

        case 4: // '\004'
        {
            return x;
        }

        case 5: // '\005'
        {
            if(isMathematicalInteger(x))
                return x;
            else
                return (double)((long)x + (long)(x <= 0.0D ? -1 : 1));
        }

        case 6: // '\006'
        {
            return Math.rint(x);
        }

        case 7: // '\007'
        {
            double z = Math.rint(x);
            if(Math.abs(x - z) == 0.5D)
                return x + Math.copySign(0.5D, x);
            else
                return z;
        }

        case 8: // '\b'
        {
            double z = Math.rint(x);
            if(Math.abs(x - z) == 0.5D)
                return x;
            else
                return z;
        }
        }
        throw new AssertionError();
    }

    public static int roundToInt(double x, RoundingMode mode)
    {
        double z = roundIntermediate(x, mode);
        MathPreconditions.checkInRangeForRoundingInputs((z > -2147483649D) & (z < 2147483648D), x, mode);
        return (int)z;
    }

    public static long roundToLong(double x, RoundingMode mode)
    {
        double z = roundIntermediate(x, mode);
        MathPreconditions.checkInRangeForRoundingInputs((-9.2233720368547758E+018D - z < 1.0D) & (z < 9.2233720368547758E+018D), x, mode);
        return (long)z;
    }

    public static BigInteger roundToBigInteger(double x, RoundingMode mode)
    {
        x = roundIntermediate(x, mode);
        if((-9.2233720368547758E+018D - x < 1.0D) & (x < 9.2233720368547758E+018D))
        {
            return BigInteger.valueOf((long)x);
        } else
        {
            int exponent = Math.getExponent(x);
            long significand = DoubleUtils.getSignificand(x);
            BigInteger result = BigInteger.valueOf(significand).shiftLeft(exponent - 52);
            return x >= 0.0D ? result : result.negate();
        }
    }

    public static boolean isPowerOfTwo(double x)
    {
        if(x > 0.0D && DoubleUtils.isFinite(x))
        {
            long significand = DoubleUtils.getSignificand(x);
            return (significand & significand - 1L) == 0L;
        } else
        {
            return false;
        }
    }

    public static double log2(double x)
    {
        return Math.log(x) / LN_2;
    }

    public static int log2(double x, RoundingMode mode)
    {
        Preconditions.checkArgument(x > 0.0D && DoubleUtils.isFinite(x), "x must be positive and finite");
        int exponent = Math.getExponent(x);
        if(!DoubleUtils.isNormal(x))
            return log2(x * 4503599627370496D, mode) - 52;
        boolean increment;
        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
            MathPreconditions.checkRoundingUnnecessary(isPowerOfTwo(x));
            // fall through

        case 2: // '\002'
            increment = false;
            break;

        case 3: // '\003'
            increment = !isPowerOfTwo(x);
            break;

        case 4: // '\004'
            increment = (exponent < 0) & (!isPowerOfTwo(x));
            break;

        case 5: // '\005'
            increment = (exponent >= 0) & (!isPowerOfTwo(x));
            break;

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            double xScaled = DoubleUtils.scaleNormalize(x);
            increment = xScaled * xScaled > 2D;
            break;

        default:
            throw new AssertionError();
        }
        return increment ? exponent + 1 : exponent;
    }

    public static boolean isMathematicalInteger(double x)
    {
        return DoubleUtils.isFinite(x) && (x == 0.0D || 52 - Long.numberOfTrailingZeros(DoubleUtils.getSignificand(x)) <= Math.getExponent(x));
    }

    public static double factorial(int n)
    {
        MathPreconditions.checkNonNegative("n", n);
        if(n > 170)
            return (1.0D / 0.0D);
        double accum = 1.0D;
        for(int i = 1 + (n & 0xfffffff0); i <= n; i++)
            accum *= i;

        return accum * everySixteenthFactorial[n >> 4];
    }

    public static boolean fuzzyEquals(double a, double b, double tolerance)
    {
        MathPreconditions.checkNonNegative("tolerance", tolerance);
        return Math.copySign(a - b, 1.0D) <= tolerance || a == b || Double.isNaN(a) && Double.isNaN(b);
    }

    public static int fuzzyCompare(double a, double b, double tolerance)
    {
        if(fuzzyEquals(a, b, tolerance))
            return 0;
        if(a < b)
            return -1;
        if(a > b)
            return 1;
        else
            return Booleans.compare(Double.isNaN(a), Double.isNaN(b));
    }

    /**
     * @deprecated Method mean is deprecated
     */

    public static transient double mean(double values[])
    {
        Preconditions.checkArgument(values.length > 0, "Cannot take mean of 0 values");
        long count = 1L;
        double mean = checkFinite(values[0]);
        for(int index = 1; index < values.length; index++)
        {
            checkFinite(values[index]);
            count++;
            mean += (values[index] - mean) / (double)count;
        }

        return mean;
    }

    /**
     * @deprecated Method mean is deprecated
     */

    public static transient double mean(int values[])
    {
        Preconditions.checkArgument(values.length > 0, "Cannot take mean of 0 values");
        long sum = 0L;
        for(int index = 0; index < values.length; index++)
            sum += values[index];

        return (double)sum / (double)values.length;
    }

    /**
     * @deprecated Method mean is deprecated
     */

    public static transient double mean(long values[])
    {
        Preconditions.checkArgument(values.length > 0, "Cannot take mean of 0 values");
        long count = 1L;
        double mean = values[0];
        for(int index = 1; index < values.length; index++)
        {
            count++;
            mean += ((double)values[index] - mean) / (double)count;
        }

        return mean;
    }

    /**
     * @deprecated Method mean is deprecated
     */

    public static double mean(Iterable values)
    {
        return mean(values.iterator());
    }

    /**
     * @deprecated Method mean is deprecated
     */

    public static double mean(Iterator values)
    {
        Preconditions.checkArgument(values.hasNext(), "Cannot take mean of 0 values");
        long count = 1L;
        double mean;
        double value;
        for(mean = checkFinite(((Number)values.next()).doubleValue()); values.hasNext(); mean += (value - mean) / (double)count)
        {
            value = checkFinite(((Number)values.next()).doubleValue());
            count++;
        }

        return mean;
    }

    private static double checkFinite(double argument)
    {
        Preconditions.checkArgument(DoubleUtils.isFinite(argument));
        return argument;
    }

    private DoubleMath()
    {
    }

    private static final double MIN_INT_AS_DOUBLE = -2147483648D;
    private static final double MAX_INT_AS_DOUBLE = 2147483647D;
    private static final double MIN_LONG_AS_DOUBLE = -9.2233720368547758E+018D;
    private static final double MAX_LONG_AS_DOUBLE_PLUS_ONE = 9.2233720368547758E+018D;
    private static final double LN_2 = Math.log(2D);
    static final int MAX_FACTORIAL = 170;
    static final double everySixteenthFactorial[] = {
        1.0D, 20922789888000D, 2.6313083693369352E+035D, 1.2413915592536073E+061D, 1.2688693218588417E+089D, 7.1569457046263806E+118D, 9.9167793487094965E+149D, 1.974506857221074E+182D, 3.8562048236258041E+215D, 5.5502938327393044E+249D, 
        4.7147236359920616E+284D
    };

}
