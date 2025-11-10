// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LongMath.java

package com.google.common.math;

import com.google.common.base.Preconditions;
import com.google.common.primitives.UnsignedLongs;
import java.math.RoundingMode;

// Referenced classes of package com.google.common.math:
//            MathPreconditions, IntMath

public final class LongMath
{
    private static abstract class MillerRabinTester extends Enum
    {

        public static MillerRabinTester[] values()
        {
            return (MillerRabinTester[])$VALUES.clone();
        }

        public static MillerRabinTester valueOf(String name)
        {
            return (MillerRabinTester)Enum.valueOf(com/google/common/math/LongMath$MillerRabinTester, name);
        }

        static boolean test(long base, long n)
        {
            return (n > 0xb504f333L ? LARGE : SMALL).testWitness(base, n);
        }

        abstract long mulMod(long l, long l1, long l2);

        abstract long squareMod(long l, long l1);

        private long powMod(long a, long p, long m)
        {
            long res = 1L;
            for(; p != 0L; p >>= 1)
            {
                if((p & 1L) != 0L)
                    res = mulMod(res, a, m);
                a = squareMod(a, m);
            }

            return res;
        }

        private boolean testWitness(long base, long n)
        {
            int r = Long.numberOfTrailingZeros(n - 1L);
            long d = n - 1L >> r;
            base %= n;
            if(base == 0L)
                return true;
            long a = powMod(base, d, n);
            if(a == 1L)
                return true;
            int j = 0;
            for(; a != n - 1L; a = squareMod(a, n))
                if(++j == r)
                    return false;

            return true;
        }

        public static final MillerRabinTester SMALL;
        public static final MillerRabinTester LARGE;
        private static final MillerRabinTester $VALUES[];

        static 
        {
            SMALL = new MillerRabinTester("SMALL", 0) {

                long mulMod(long a, long b, long m)
                {
                    return (a * b) % m;
                }

                long squareMod(long a, long m)
                {
                    return (a * a) % m;
                }

            }
;
            LARGE = new MillerRabinTester("LARGE", 1) {

                private long plusMod(long a, long b, long m)
                {
                    return a < m - b ? a + b : (a + b) - m;
                }

                private long times2ToThe32Mod(long a, long m)
                {
                    int remainingPowersOf2 = 32;
                    do
                    {
                        int shift = Math.min(remainingPowersOf2, Long.numberOfLeadingZeros(a));
                        a = UnsignedLongs.remainder(a << shift, m);
                        remainingPowersOf2 -= shift;
                    } while(remainingPowersOf2 > 0);
                    return a;
                }

                long mulMod(long a, long b, long m)
                {
                    long aHi = a >>> 32;
                    long bHi = b >>> 32;
                    long aLo = a & 0xffffffffL;
                    long bLo = b & 0xffffffffL;
                    long result = times2ToThe32Mod(aHi * bHi, m);
                    result += aHi * bLo;
                    if(result < 0L)
                        result = UnsignedLongs.remainder(result, m);
                    result += aLo * bHi;
                    result = times2ToThe32Mod(result, m);
                    return plusMod(result, UnsignedLongs.remainder(aLo * bLo, m), m);
                }

                long squareMod(long a, long m)
                {
                    long aHi = a >>> 32;
                    long aLo = a & 0xffffffffL;
                    long result = times2ToThe32Mod(aHi * aHi, m);
                    long hiLo = aHi * aLo * 2L;
                    if(hiLo < 0L)
                        hiLo = UnsignedLongs.remainder(hiLo, m);
                    result += hiLo;
                    result = times2ToThe32Mod(result, m);
                    return plusMod(result, UnsignedLongs.remainder(aLo * aLo, m), m);
                }

            }
;
            $VALUES = (new MillerRabinTester[] {
                SMALL, LARGE
            });
        }

        private MillerRabinTester(String s, int i)
        {
            super(s, i);
        }

    }


    public static long ceilingPowerOfTwo(long x)
    {
        MathPreconditions.checkPositive("x", x);
        if(x > 0x4000000000000000L)
            throw new ArithmeticException((new StringBuilder()).append("ceilingPowerOfTwo(").append(x).append(") is not representable as a long").toString());
        else
            return 1L << -Long.numberOfLeadingZeros(x - 1L);
    }

    public static long floorPowerOfTwo(long x)
    {
        MathPreconditions.checkPositive("x", x);
        return 1L << 63 - Long.numberOfLeadingZeros(x);
    }

    public static boolean isPowerOfTwo(long x)
    {
        return (x > 0L) & ((x & x - 1L) == 0L);
    }

    static int lessThanBranchFree(long x, long y)
    {
        return (int)(~~(x - y) >>> 63);
    }

    public static int log2(long x, RoundingMode mode)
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
            return 63 - Long.numberOfLeadingZeros(x);

        case 4: // '\004'
        case 5: // '\005'
            return 64 - Long.numberOfLeadingZeros(x - 1L);

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            int leadingZeros = Long.numberOfLeadingZeros(x);
            long cmp = 0xb504f333f9de6484L >>> leadingZeros;
            int logFloor = 63 - leadingZeros;
            return logFloor + lessThanBranchFree(cmp, x);

        default:
            throw new AssertionError("impossible");
        }
    }

    public static int log10(long x, RoundingMode mode)
    {
        MathPreconditions.checkPositive("x", x);
        int logFloor = log10Floor(x);
        long floorPow = powersOf10[logFloor];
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

    static int log10Floor(long x)
    {
        int y = maxLog10ForLeadingZeros[Long.numberOfLeadingZeros(x)];
        return y - lessThanBranchFree(x, powersOf10[y]);
    }

    public static long pow(long b, int k)
    {
        MathPreconditions.checkNonNegative("exponent", k);
        if(-2L <= b && b <= 2L)
        {
            switch((int)b)
            {
            case 0: // '\0'
                return k != 0 ? 0L : 1L;

            case 1: // '\001'
                return 1L;

            case -1: 
                return (k & 1) != 0 ? -1L : 1L;

            case 2: // '\002'
                return k >= 64 ? 0L : 1L << k;

            case -2: 
                if(k < 64)
                    return (k & 1) != 0 ? -(1L << k) : 1L << k;
                else
                    return 0L;
            }
            throw new AssertionError();
        }
        long accum = 1L;
        do
        {
            switch(k)
            {
            case 0: // '\0'
                return accum;

            case 1: // '\001'
                return accum * b;
            }
            accum *= (k & 1) != 0 ? b : 1L;
            b *= b;
            k >>= 1;
        } while(true);
    }

    public static long sqrt(long x, RoundingMode mode)
    {
        MathPreconditions.checkNonNegative("x", x);
        if(fitsInInt(x))
            return (long)IntMath.sqrt((int)x, mode);
        long guess = (long)Math.sqrt(x);
        long guessSquared = guess * guess;
        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
            MathPreconditions.checkRoundingUnnecessary(guessSquared == x);
            return guess;

        case 2: // '\002'
        case 3: // '\003'
            if(x < guessSquared)
                return guess - 1L;
            else
                return guess;

        case 4: // '\004'
        case 5: // '\005'
            if(x > guessSquared)
                return guess + 1L;
            else
                return guess;

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            long sqrtFloor = guess - (long)(x >= guessSquared ? 0 : 1);
            long halfSquare = sqrtFloor * sqrtFloor + sqrtFloor;
            return sqrtFloor + (long)lessThanBranchFree(halfSquare, x);
        }
        throw new AssertionError();
    }

    public static long divide(long p, long q, RoundingMode mode)
    {
        Preconditions.checkNotNull(mode);
        long div = p / q;
        long rem = p - q * div;
        if(rem == 0L)
            return div;
        int signum = 1 | (int)((p ^ q) >> 63);
        boolean increment;
        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
            MathPreconditions.checkRoundingUnnecessary(rem == 0L);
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
            long absRem = Math.abs(rem);
            long cmpRemToHalfDivisor = absRem - (Math.abs(q) - absRem);
            if(cmpRemToHalfDivisor == 0L)
                increment = (mode == RoundingMode.HALF_UP) | (mode == RoundingMode.HALF_EVEN) & ((div & 1L) != 0L);
            else
                increment = cmpRemToHalfDivisor > 0L;
            break;

        default:
            throw new AssertionError();
        }
        return increment ? div + (long)signum : div;
    }

    public static int mod(long x, int m)
    {
        return (int)mod(x, m);
    }

    public static long mod(long x, long m)
    {
        if(m <= 0L)
        {
            throw new ArithmeticException("Modulus must be positive");
        } else
        {
            long result = x % m;
            return result < 0L ? result + m : result;
        }
    }

    public static long gcd(long a, long b)
    {
        MathPreconditions.checkNonNegative("a", a);
        MathPreconditions.checkNonNegative("b", b);
        if(a == 0L)
            return b;
        if(b == 0L)
            return a;
        int aTwos = Long.numberOfTrailingZeros(a);
        a >>= aTwos;
        int bTwos = Long.numberOfTrailingZeros(b);
        for(b >>= bTwos; a != b; a >>= Long.numberOfTrailingZeros(a))
        {
            long delta = a - b;
            long minDeltaOrZero = delta & delta >> 63;
            a = delta - minDeltaOrZero - minDeltaOrZero;
            b += minDeltaOrZero;
        }

        return a << Math.min(aTwos, bTwos);
    }

    public static long checkedAdd(long a, long b)
    {
        long result = a + b;
        MathPreconditions.checkNoOverflow(((a ^ b) < 0L) | ((a ^ result) >= 0L), "checkedAdd", a, b);
        return result;
    }

    public static long checkedSubtract(long a, long b)
    {
        long result = a - b;
        MathPreconditions.checkNoOverflow(((a ^ b) >= 0L) | ((a ^ result) >= 0L), "checkedSubtract", a, b);
        return result;
    }

    public static long checkedMultiply(long a, long b)
    {
        int leadingZeros = Long.numberOfLeadingZeros(a) + Long.numberOfLeadingZeros(~a) + Long.numberOfLeadingZeros(b) + Long.numberOfLeadingZeros(~b);
        if(leadingZeros > 65)
        {
            return a * b;
        } else
        {
            MathPreconditions.checkNoOverflow(leadingZeros >= 64, "checkedMultiply", a, b);
            MathPreconditions.checkNoOverflow((a >= 0L) | (b != 0x8000000000000000L), "checkedMultiply", a, b);
            long result = a * b;
            MathPreconditions.checkNoOverflow(a == 0L || result / a == b, "checkedMultiply", a, b);
            return result;
        }
    }

    public static long checkedPow(long b, int k)
    {
        MathPreconditions.checkNonNegative("exponent", k);
        if((b >= -2L) & (b <= 2L))
        {
            switch((int)b)
            {
            case 0: // '\0'
                return k != 0 ? 0L : 1L;

            case 1: // '\001'
                return 1L;

            case -1: 
                return (k & 1) != 0 ? -1L : 1L;

            case 2: // '\002'
                MathPreconditions.checkNoOverflow(k < 63, "checkedPow", b, k);
                return 1L << k;

            case -2: 
                MathPreconditions.checkNoOverflow(k < 64, "checkedPow", b, k);
                return (k & 1) != 0 ? -1L << k : 1L << k;
            }
            throw new AssertionError();
        }
        long accum = 1L;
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
            MathPreconditions.checkNoOverflow(0xffffffff4afb0ccdL <= b && b <= 0xb504f333L, "checkedPow", b, k);
            b *= b;
        } while(true);
    }

    public static long saturatedAdd(long a, long b)
    {
        long naiveSum = a + b;
        if(((a ^ b) < 0L) | ((a ^ naiveSum) >= 0L))
            return naiveSum;
        else
            return 0x7fffffffffffffffL + (naiveSum >>> 63 ^ 1L);
    }

    public static long saturatedSubtract(long a, long b)
    {
        long naiveDifference = a - b;
        if(((a ^ b) >= 0L) | ((a ^ naiveDifference) >= 0L))
            return naiveDifference;
        else
            return 0x7fffffffffffffffL + (naiveDifference >>> 63 ^ 1L);
    }

    public static long saturatedMultiply(long a, long b)
    {
        int leadingZeros = Long.numberOfLeadingZeros(a) + Long.numberOfLeadingZeros(~a) + Long.numberOfLeadingZeros(b) + Long.numberOfLeadingZeros(~b);
        if(leadingZeros > 65)
            return a * b;
        long limit = 0x7fffffffffffffffL + ((a ^ b) >>> 63);
        if((leadingZeros < 64) | (a < 0L) & (b == 0x8000000000000000L))
            return limit;
        long result = a * b;
        if(a == 0L || result / a == b)
            return result;
        else
            return limit;
    }

    public static long saturatedPow(long b, int k)
    {
        MathPreconditions.checkNonNegative("exponent", k);
        if((b >= -2L) & (b <= 2L))
        {
            switch((int)b)
            {
            case 0: // '\0'
                return k != 0 ? 0L : 1L;

            case 1: // '\001'
                return 1L;

            case -1: 
                return (k & 1) != 0 ? -1L : 1L;

            case 2: // '\002'
                if(k >= 63)
                    return 0x7fffffffffffffffL;
                else
                    return 1L << k;

            case -2: 
                if(k >= 64)
                    return 0x7fffffffffffffffL + (long)(k & 1);
                else
                    return (k & 1) != 0 ? -1L << k : 1L << k;
            }
            throw new AssertionError();
        }
        long accum = 1L;
        long limit = 0x7fffffffffffffffL + (b >>> 63 & (long)(k & 1));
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
            if((0xffffffff4afb0ccdL > b) | (b > 0xb504f333L))
                return limit;
            b *= b;
        } while(true);
    }

    public static long factorial(int n)
    {
        MathPreconditions.checkNonNegative("n", n);
        return n >= factorials.length ? 0x7fffffffffffffffL : factorials[n];
    }

    public static long binomial(int n, int k)
    {
        MathPreconditions.checkNonNegative("n", n);
        MathPreconditions.checkNonNegative("k", k);
        Preconditions.checkArgument(k <= n, "k (%s) > n (%s)", k, n);
        if(k > n >> 1)
            k = n - k;
        switch(k)
        {
        case 0: // '\0'
            return 1L;

        case 1: // '\001'
            return (long)n;
        }
        if(n < factorials.length)
            return factorials[n] / (factorials[k] * factorials[n - k]);
        if(k >= biggestBinomials.length || n > biggestBinomials[k])
            return 0x7fffffffffffffffL;
        if(k < biggestSimpleBinomials.length && n <= biggestSimpleBinomials[k])
        {
            long result = n--;
            for(int i = 2; i <= k; i++)
            {
                result *= n;
                result /= i;
                n--;
            }

            return result;
        }
        int nBits = log2(n, RoundingMode.CEILING);
        long result = 1L;
        long numerator = n--;
        long denominator = 1L;
        int numeratorBits = nBits;
        for(int i = 2; i <= k;)
        {
            if(numeratorBits + nBits < 63)
            {
                numerator *= n;
                denominator *= i;
                numeratorBits += nBits;
            } else
            {
                result = multiplyFraction(result, numerator, denominator);
                numerator = n;
                denominator = i;
                numeratorBits = nBits;
            }
            i++;
            n--;
        }

        return multiplyFraction(result, numerator, denominator);
    }

    static long multiplyFraction(long x, long numerator, long denominator)
    {
        if(x == 1L)
        {
            return numerator / denominator;
        } else
        {
            long commonDivisor = gcd(x, denominator);
            x /= commonDivisor;
            denominator /= commonDivisor;
            return x * (numerator / denominator);
        }
    }

    static boolean fitsInInt(long x)
    {
        return (long)(int)x == x;
    }

    public static long mean(long x, long y)
    {
        return (x & y) + ((x ^ y) >> 1);
    }

    public static boolean isPrime(long n)
    {
        if(n < 2L)
        {
            MathPreconditions.checkNonNegative("n", n);
            return false;
        }
        if(n == 2L || n == 3L || n == 5L || n == 7L || n == 11L || n == 13L)
            return true;
        if((0xdf75d77d & 1 << (int)(n % 30L)) != 0)
            return false;
        if(n % 7L == 0L || n % 11L == 0L || n % 13L == 0L)
            return false;
        if(n < 289L)
            return true;
        long al[][] = millerRabinBaseSets;
        int j = al.length;
        for(int k = 0; k < j; k++)
        {
            long baseSet[] = al[k];
            if(n <= baseSet[0])
            {
                for(int i = 1; i < baseSet.length; i++)
                    if(!MillerRabinTester.test(baseSet[i], n))
                        return false;

                return true;
            }
        }

        throw new AssertionError();
    }

    private LongMath()
    {
    }

    static final long MAX_SIGNED_POWER_OF_TWO = 0x4000000000000000L;
    static final long MAX_POWER_OF_SQRT2_UNSIGNED = 0xb504f333f9de6484L;
    static final byte maxLog10ForLeadingZeros[] = {
        19, 18, 18, 18, 18, 17, 17, 17, 16, 16, 
        16, 15, 15, 15, 15, 14, 14, 14, 13, 13, 
        13, 12, 12, 12, 12, 11, 11, 11, 10, 10, 
        10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 
        7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 
        4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 
        1, 0, 0, 0
    };
    static final long powersOf10[] = {
        1L, 10L, 100L, 1000L, 10000L, 0x186a0L, 0xf4240L, 0x989680L, 0x5f5e100L, 0x3b9aca00L, 
        0x2540be400L, 0x174876e800L, 0xe8d4a51000L, 0x9184e72a000L, 0x5af3107a4000L, 0x38d7ea4c68000L, 0x2386f26fc10000L, 0x16345785d8a0000L, 0xde0b6b3a7640000L
    };
    static final long halfPowersOf10[] = {
        3L, 31L, 316L, 3162L, 31622L, 0x4d343L, 0x3040a5L, 0x1e28678L, 0x12d940b6L, 0xbc7c871cL, 
        0x75cdd4719L, 0x49a0a4c700L, 0x2e0466fc608L, 0x1cc2c05dbc53L, 0x11f9b83a95b45L, 0xb3c13249d90bbL, 0x7058bf6e27a751L, 0x463777a4d8c892dL, 0x2be2aac7077d5bc3L
    };
    static final long FLOOR_SQRT_MAX_LONG = 0xb504f333L;
    static final long factorials[] = {
        1L, 1L, 2L, 6L, 24L, 120L, 720L, 5040L, 40320L, 0x58980L, 
        0x375f00L, 0x2611500L, 0x1c8cfc00L, 0x17328cc00L, 0x144c3b2800L, 0x13077775800L, 0x130777758000L, 0x1437eeecd8000L, 0x16beecca730000L, 0x1b02b9306890000L, 
        0x21c3677c82b40000L
    };
    static final int biggestBinomials[] = {
        0x7fffffff, 0x7fffffff, 0x7fffffff, 0x3a25db, 0x1dc79, 16175, 4337, 1733, 887, 534, 
        361, 265, 206, 169, 143, 125, 111, 101, 94, 88, 
        83, 79, 76, 74, 72, 70, 69, 68, 67, 67, 
        66, 66, 66, 66
    };
    static final int biggestSimpleBinomials[] = {
        0x7fffffff, 0x7fffffff, 0x7fffffff, 0x285146, 0x150eb, 11724, 3218, 1313, 684, 419, 
        287, 214, 169, 139, 119, 105, 95, 87, 81, 76, 
        73, 70, 68, 66, 64, 63, 62, 62, 61, 61, 
        61
    };
    private static final int SIEVE_30 = 0xdf75d77d;
    private static final long millerRabinBaseSets[][] = {
        {
            0x473f6L, 0x1c1111acd0b9428L
        }, {
            0x34c91838L, 0xa10ad7d5c6610c1L, 0x318a8c12ce9c70e7L
        }, {
            0x3fc6e038e0L, 15L, 0x1b6ebec62L, 0x386c87553e12cL
        }, {
            0x2b5343fd6a30L, 2L, 0x273abcL, 0xca2b9d9L, 0xdf8286ccL
        }, {
            0x1c6b470864f682L, 2L, 0x3c1c7396f6dL, 0x2142e2e3f22de5cL, 0x297105b6b7b29ddL, 0x370eb221a5f176ddL
        }, {
            0x81f23f390affe88L, 2L, 0x70722e8f5cd0L, 0x20cd6bd5ace2d1L, 0x9bbc940c751630L, 0xa90404784bfcb4dL, 0x1189b3f265c2b0c7L
        }, {
            0x7fffffffffffffffL, 2L, 325L, 9375L, 28178L, 0x6e0d7L, 0x953d18L, 0x6b0191feL
        }
    };

}
