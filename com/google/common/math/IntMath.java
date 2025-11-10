// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntMath.java

package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.math.RoundingMode;

// Referenced classes of package com.google.common.math:
//            MathPreconditions, LongMath

public final class IntMath
{

    public static int ceilingPowerOfTwo(int x)
    {
        MathPreconditions.checkPositive("x", x);
        if(x > 0x40000000)
            throw new ArithmeticException((new StringBuilder()).append("ceilingPowerOfTwo(").append(x).append(") not representable as an int").toString());
        else
            return 1 << -Integer.numberOfLeadingZeros(x - 1);
    }

    public static int floorPowerOfTwo(int x)
    {
        MathPreconditions.checkPositive("x", x);
        return Integer.highestOneBit(x);
    }

    public static boolean isPowerOfTwo(int x)
    {
        return (x > 0) & ((x & x - 1) == 0);
    }

    static int lessThanBranchFree(int x, int y)
    {
        return ~~(x - y) >>> 31;
    }

    public static int log2(int x, RoundingMode mode)
    {
        MathPreconditions.checkPositive("x", x);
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
                    $SwitchMap$java$math$RoundingMode[RoundingMode.DOWN.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.FLOOR.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.UP.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.CEILING.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_DOWN.ordinal()] = 6;
                }
                catch(NoSuchFieldError nosuchfielderror5) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_UP.ordinal()] = 7;
                }
                catch(NoSuchFieldError nosuchfielderror6) { }
                try
                {
                    $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_EVEN.ordinal()] = 8;
                }
                catch(NoSuchFieldError nosuchfielderror7) { }
            }
        }

        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
            MathPreconditions.checkRoundingUnnecessary(isPowerOfTwo(x));
            // fall through

        case 2: // '\002'
        case 3: // '\003'
            return 31 - Integer.numberOfLeadingZeros(x);

        case 4: // '\004'
        case 5: // '\005'
            return 32 - Integer.numberOfLeadingZeros(x - 1);

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            int leadingZeros = Integer.numberOfLeadingZeros(x);
            int cmp = 0xb504f333 >>> leadingZeros;
            int logFloor = 31 - leadingZeros;
            return logFloor + lessThanBranchFree(cmp, x);

        default:
            throw new AssertionError();
        }
    }

    public static int log10(int x, RoundingMode mode)
    {
        MathPreconditions.checkPositive("x", x);
        int logFloor = log10Floor(x);
        int floorPow = powersOf10[logFloor];
        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
            MathPreconditions.checkRoundingUnnecessary(x == floorPow);
            // fall through

        case 2: // '\002'
        case 3: // '\003'
            return logFloor;

        case 4: // '\004'
        case 5: // '\005'
            return logFloor + lessThanBranchFree(floorPow, x);

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            return logFloor + lessThanBranchFree(halfPowersOf10[logFloor], x);

        default:
            throw new AssertionError();
        }
    }

    private static int log10Floor(int x)
    {
        int y = maxLog10ForLeadingZeros[Integer.numberOfLeadingZeros(x)];
        return y - lessThanBranchFree(x, powersOf10[y]);
    }

    public static int pow(int b, int k)
    {
        MathPreconditions.checkNonNegative("exponent", k);
        int accum;
        switch(b)
        {
        case 0: // '\0'
            return k != 0 ? 0 : 1;

        case 1: // '\001'
            return 1;

        case -1: 
            return (k & 1) != 0 ? -1 : 1;

        case 2: // '\002'
            return k >= 32 ? 0 : 1 << k;

        case -2: 
            if(k < 32)
                return (k & 1) != 0 ? -(1 << k) : 1 << k;
            else
                return 0;

        default:
            accum = 1;
            break;
        }
        do
        {
            switch(k)
            {
            case 0: // '\0'
                return accum;

            case 1: // '\001'
                return b * accum;
            }
            accum *= (k & 1) != 0 ? b : 1;
            b *= b;
            k >>= 1;
        } while(true);
    }

    public static int sqrt(int x, RoundingMode mode)
    {
        MathPreconditions.checkNonNegative("x", x);
        int sqrtFloor = sqrtFloor(x);
        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
            MathPreconditions.checkRoundingUnnecessary(sqrtFloor * sqrtFloor == x);
            // fall through

        case 2: // '\002'
        case 3: // '\003'
            return sqrtFloor;

        case 4: // '\004'
        case 5: // '\005'
            return sqrtFloor + lessThanBranchFree(sqrtFloor * sqrtFloor, x);

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            int halfSquare = sqrtFloor * sqrtFloor + sqrtFloor;
            return sqrtFloor + lessThanBranchFree(halfSquare, x);

        default:
            throw new AssertionError();
        }
    }

    private static int sqrtFloor(int x)
    {
        return (int)Math.sqrt(x);
    }

    public static int divide(int p, int q, RoundingMode mode)
    {
        Preconditions.checkNotNull(mode);
        if(q == 0)
            throw new ArithmeticException("/ by zero");
        int div = p / q;
        int rem = p - q * div;
        if(rem == 0)
            return div;
        int signum = 1 | (p ^ q) >> 31;
        boolean increment;
        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
            MathPreconditions.checkRoundingUnnecessary(rem == 0);
            // fall through

        case 2: // '\002'
            increment = false;
            break;

        case 4: // '\004'
            increment = true;
            break;

        case 5: // '\005'
            increment = signum > 0;
            break;

        case 3: // '\003'
            increment = signum < 0;
            break;

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            int absRem = Math.abs(rem);
            int cmpRemToHalfDivisor = absRem - (Math.abs(q) - absRem);
            if(cmpRemToHalfDivisor == 0)
                increment = mode == RoundingMode.HALF_UP || (mode == RoundingMode.HALF_EVEN) & ((div & 1) != 0);
            else
                increment = cmpRemToHalfDivisor > 0;
            break;

        default:
            throw new AssertionError();
        }
        return increment ? div + signum : div;
    }

    public static int mod(int x, int m)
    {
        if(m <= 0)
        {
            throw new ArithmeticException((new StringBuilder()).append("Modulus ").append(m).append(" must be > 0").toString());
        } else
        {
            int result = x % m;
            return result < 0 ? result + m : result;
        }
    }

    public static int gcd(int a, int b)
    {
        MathPreconditions.checkNonNegative("a", a);
        MathPreconditions.checkNonNegative("b", b);
        if(a == 0)
            return b;
        if(b == 0)
            return a;
        int aTwos = Integer.numberOfTrailingZeros(a);
        a >>= aTwos;
        int bTwos = Integer.numberOfTrailingZeros(b);
        for(b >>= bTwos; a != b; a >>= Integer.numberOfTrailingZeros(a))
        {
            int delta = a - b;
            int minDeltaOrZero = delta & delta >> 31;
            a = delta - minDeltaOrZero - minDeltaOrZero;
            b += minDeltaOrZero;
        }

        return a << Math.min(aTwos, bTwos);
    }

    public static int checkedAdd(int a, int b)
    {
        long result = (long)a + (long)b;
        MathPreconditions.checkNoOverflow(result == (long)(int)result, "checkedAdd", a, b);
        return (int)result;
    }

    public static int checkedSubtract(int a, int b)
    {
        long result = (long)a - (long)b;
        MathPreconditions.checkNoOverflow(result == (long)(int)result, "checkedSubtract", a, b);
        return (int)result;
    }

    public static int checkedMultiply(int a, int b)
    {
        long result = (long)a * (long)b;
        MathPreconditions.checkNoOverflow(result == (long)(int)result, "checkedMultiply", a, b);
        return (int)result;
    }

    public static int checkedPow(int b, int k)
    {
        MathPreconditions.checkNonNegative("exponent", k);
        int accum;
        switch(b)
        {
        case 0: // '\0'
            return k != 0 ? 0 : 1;

        case 1: // '\001'
            return 1;

        case -1: 
            return (k & 1) != 0 ? -1 : 1;

        case 2: // '\002'
            MathPreconditions.checkNoOverflow(k < 31, "checkedPow", b, k);
            return 1 << k;

        case -2: 
            MathPreconditions.checkNoOverflow(k < 32, "checkedPow", b, k);
            return (k & 1) != 0 ? -1 << k : 1 << k;

        default:
            accum = 1;
            break;
        }
        do
        {
            do
            {
                switch(k)
                {
                case 0: // '\0'
                    return accum;

                case 1: // '\001'
                    return checkedMultiply(accum, b);
                }
                if((k & 1) != 0)
                    accum = checkedMultiply(accum, b);
                k >>= 1;
            } while(k <= 0);
            MathPreconditions.checkNoOverflow((-46340 <= b) & (b <= 46340), "checkedPow", b, k);
            b *= b;
        } while(true);
    }

    public static int saturatedAdd(int a, int b)
    {
        return Ints.saturatedCast((long)a + (long)b);
    }

    public static int saturatedSubtract(int a, int b)
    {
        return Ints.saturatedCast((long)a - (long)b);
    }

    public static int saturatedMultiply(int a, int b)
    {
        return Ints.saturatedCast((long)a * (long)b);
    }

    public static int saturatedPow(int b, int k)
    {
        MathPreconditions.checkNonNegative("exponent", k);
        switch(b)
        {
        case 0: // '\0'
            return k != 0 ? 0 : 1;

        case 1: // '\001'
            return 1;

        case -1: 
            return (k & 1) != 0 ? -1 : 1;

        case 2: // '\002'
            if(k >= 31)
                return 0x7fffffff;
            else
                return 1 << k;

        case -2: 
            if(k >= 32)
                return 0x7fffffff + (k & 1);
            else
                return (k & 1) != 0 ? -1 << k : 1 << k;
        }
        int accum = 1;
        int limit = 0x7fffffff + (b >>> 31 & (k & 1));
        do
        {
            do
            {
                switch(k)
                {
                case 0: // '\0'
                    return accum;

                case 1: // '\001'
                    return saturatedMultiply(accum, b);
                }
                if((k & 1) != 0)
                    accum = saturatedMultiply(accum, b);
                k >>= 1;
            } while(k <= 0);
            if((-46340 > b) | (b > 46340))
                return limit;
            b *= b;
        } while(true);
    }

    public static int factorial(int n)
    {
        MathPreconditions.checkNonNegative("n", n);
        return n >= factorials.length ? 0x7fffffff : factorials[n];
    }

    public static int binomial(int n, int k)
    {
        MathPreconditions.checkNonNegative("n", n);
        MathPreconditions.checkNonNegative("k", k);
        Preconditions.checkArgument(k <= n, "k (%s) > n (%s)", k, n);
        if(k > n >> 1)
            k = n - k;
        if(k >= biggestBinomials.length || n > biggestBinomials[k])
            return 0x7fffffff;
        switch(k)
        {
        case 0: // '\0'
            return 1;

        case 1: // '\001'
            return n;
        }
        long result = 1L;
        for(int i = 0; i < k; i++)
        {
            result *= n - i;
            result /= i + 1;
        }

        return (int)result;
    }

    public static int mean(int x, int y)
    {
        return (x & y) + ((x ^ y) >> 1);
    }

    public static boolean isPrime(int n)
    {
        return LongMath.isPrime(n);
    }

    private IntMath()
    {
    }

    static final int MAX_SIGNED_POWER_OF_TWO = 0x40000000;
    static final int MAX_POWER_OF_SQRT2_UNSIGNED = 0xb504f333;
    static final byte maxLog10ForLeadingZeros[] = {
        9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 
        6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 
        3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 
        0, 0, 0
    };
    static final int powersOf10[] = {
        1, 10, 100, 1000, 10000, 0x186a0, 0xf4240, 0x989680, 0x5f5e100, 0x3b9aca00
    };
    static final int halfPowersOf10[] = {
        3, 31, 316, 3162, 31622, 0x4d343, 0x3040a5, 0x1e28678, 0x12d940b6, 0x7fffffff
    };
    static final int FLOOR_SQRT_MAX_INT = 46340;
    private static final int factorials[] = {
        1, 1, 2, 6, 24, 120, 720, 5040, 40320, 0x58980, 
        0x375f00, 0x2611500, 0x1c8cfc00
    };
    static int biggestBinomials[] = {
        0x7fffffff, 0x7fffffff, 0x10000, 2345, 477, 193, 110, 75, 58, 49, 
        43, 39, 37, 35, 34, 34, 33
    };

}
