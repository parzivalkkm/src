// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigIntegerMath.java

package com.google.common.math;

import com.google.common.base.Preconditions;
import java.math.*;
import java.util.ArrayList;
import java.util.List;

// Referenced classes of package com.google.common.math:
//            DoubleUtils, MathPreconditions, LongMath, DoubleMath, 
//            IntMath

public final class BigIntegerMath
{

    public static BigInteger ceilingPowerOfTwo(BigInteger x)
    {
        return BigInteger.ZERO.setBit(log2(x, RoundingMode.CEILING));
    }

    public static BigInteger floorPowerOfTwo(BigInteger x)
    {
        return BigInteger.ZERO.setBit(log2(x, RoundingMode.FLOOR));
    }

    public static boolean isPowerOfTwo(BigInteger x)
    {
        Preconditions.checkNotNull(x);
        return x.signum() > 0 && x.getLowestSetBit() == x.bitLength() - 1;
    }

    public static int log2(BigInteger x, RoundingMode mode)
    {
        MathPreconditions.checkPositive("x", (BigInteger)Preconditions.checkNotNull(x));
        int logFloor = x.bitLength() - 1;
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
            return logFloor;

        case 4: // '\004'
        case 5: // '\005'
            return isPowerOfTwo(x) ? logFloor : logFloor + 1;

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            if(logFloor < 256)
            {
                BigInteger halfPower = SQRT2_PRECOMPUTED_BITS.shiftRight(256 - logFloor);
                if(x.compareTo(halfPower) <= 0)
                    return logFloor;
                else
                    return logFloor + 1;
            } else
            {
                BigInteger x2 = x.pow(2);
                int logX2Floor = x2.bitLength() - 1;
                return logX2Floor >= 2 * logFloor + 1 ? logFloor + 1 : logFloor;
            }

        default:
            throw new AssertionError();
        }
    }

    public static int log10(BigInteger x, RoundingMode mode)
    {
        MathPreconditions.checkPositive("x", x);
        if(fitsInLong(x))
            return LongMath.log10(x.longValue(), mode);
        int approxLog10 = (int)(((double)log2(x, RoundingMode.FLOOR) * LN_2) / LN_10);
        BigInteger approxPow = BigInteger.TEN.pow(approxLog10);
        int approxCmp = approxPow.compareTo(x);
        if(approxCmp > 0)
        {
            do
            {
                approxLog10--;
                approxPow = approxPow.divide(BigInteger.TEN);
                approxCmp = approxPow.compareTo(x);
            } while(approxCmp > 0);
        } else
        {
            BigInteger nextPow = BigInteger.TEN.multiply(approxPow);
            for(int nextCmp = nextPow.compareTo(x); nextCmp <= 0; nextCmp = nextPow.compareTo(x))
            {
                approxLog10++;
                approxPow = nextPow;
                approxCmp = nextCmp;
                nextPow = BigInteger.TEN.multiply(approxPow);
            }

        }
        int floorLog = approxLog10;
        BigInteger floorPow = approxPow;
        int floorCmp = approxCmp;
        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
            MathPreconditions.checkRoundingUnnecessary(floorCmp == 0);
            // fall through

        case 2: // '\002'
        case 3: // '\003'
            return floorLog;

        case 4: // '\004'
        case 5: // '\005'
            return floorPow.equals(x) ? floorLog : floorLog + 1;

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            BigInteger x2 = x.pow(2);
            BigInteger halfPowerSquared = floorPow.pow(2).multiply(BigInteger.TEN);
            return x2.compareTo(halfPowerSquared) > 0 ? floorLog + 1 : floorLog;

        default:
            throw new AssertionError();
        }
    }

    public static BigInteger sqrt(BigInteger x, RoundingMode mode)
    {
        MathPreconditions.checkNonNegative("x", x);
        if(fitsInLong(x))
            return BigInteger.valueOf(LongMath.sqrt(x.longValue(), mode));
        BigInteger sqrtFloor = sqrtFloor(x);
        switch(_cls1..SwitchMap.java.math.RoundingMode[mode.ordinal()])
        {
        case 1: // '\001'
            MathPreconditions.checkRoundingUnnecessary(sqrtFloor.pow(2).equals(x));
            // fall through

        case 2: // '\002'
        case 3: // '\003'
            return sqrtFloor;

        case 4: // '\004'
        case 5: // '\005'
            int sqrtFloorInt = sqrtFloor.intValue();
            boolean sqrtFloorIsExact = sqrtFloorInt * sqrtFloorInt == x.intValue() && sqrtFloor.pow(2).equals(x);
            return sqrtFloorIsExact ? sqrtFloor : sqrtFloor.add(BigInteger.ONE);

        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
            BigInteger halfSquare = sqrtFloor.pow(2).add(sqrtFloor);
            return halfSquare.compareTo(x) < 0 ? sqrtFloor.add(BigInteger.ONE) : sqrtFloor;

        default:
            throw new AssertionError();
        }
    }

    private static BigInteger sqrtFloor(BigInteger x)
    {
        int log2 = log2(x, RoundingMode.FLOOR);
        BigInteger sqrt0;
        if(log2 < 1023)
        {
            sqrt0 = sqrtApproxWithDoubles(x);
        } else
        {
            int shift = log2 - 52 & -2;
            sqrt0 = sqrtApproxWithDoubles(x.shiftRight(shift)).shiftLeft(shift >> 1);
        }
        BigInteger sqrt1 = sqrt0.add(x.divide(sqrt0)).shiftRight(1);
        if(sqrt0.equals(sqrt1))
            return sqrt0;
        do
        {
            sqrt0 = sqrt1;
            sqrt1 = sqrt0.add(x.divide(sqrt0)).shiftRight(1);
        } while(sqrt1.compareTo(sqrt0) < 0);
        return sqrt0;
    }

    private static BigInteger sqrtApproxWithDoubles(BigInteger x)
    {
        return DoubleMath.roundToBigInteger(Math.sqrt(DoubleUtils.bigToDouble(x)), RoundingMode.HALF_EVEN);
    }

    public static BigInteger divide(BigInteger p, BigInteger q, RoundingMode mode)
    {
        BigDecimal pDec = new BigDecimal(p);
        BigDecimal qDec = new BigDecimal(q);
        return pDec.divide(qDec, 0, mode).toBigIntegerExact();
    }

    public static BigInteger factorial(int n)
    {
        MathPreconditions.checkNonNegative("n", n);
        if(n < LongMath.factorials.length)
            return BigInteger.valueOf(LongMath.factorials[n]);
        int approxSize = IntMath.divide(n * IntMath.log2(n, RoundingMode.CEILING), 64, RoundingMode.CEILING);
        ArrayList bignums = new ArrayList(approxSize);
        int startingNumber = LongMath.factorials.length;
        long product = LongMath.factorials[startingNumber - 1];
        int shift = Long.numberOfTrailingZeros(product);
        product >>= shift;
        int productBits = LongMath.log2(product, RoundingMode.FLOOR) + 1;
        int bits = LongMath.log2(startingNumber, RoundingMode.FLOOR) + 1;
        int nextPowerOfTwo = 1 << bits - 1;
        for(long num = startingNumber; num <= (long)n; num++)
        {
            if((num & (long)nextPowerOfTwo) != 0L)
            {
                nextPowerOfTwo <<= 1;
                bits++;
            }
            int tz = Long.numberOfTrailingZeros(num);
            long normalizedNum = num >> tz;
            shift += tz;
            int normalizedBits = bits - tz;
            if(normalizedBits + productBits >= 64)
            {
                bignums.add(BigInteger.valueOf(product));
                product = 1L;
                productBits = 0;
            }
            product *= normalizedNum;
            productBits = LongMath.log2(product, RoundingMode.FLOOR) + 1;
        }

        if(product > 1L)
            bignums.add(BigInteger.valueOf(product));
        return listProduct(bignums).shiftLeft(shift);
    }

    static BigInteger listProduct(List nums)
    {
        return listProduct(nums, 0, nums.size());
    }

    static BigInteger listProduct(List nums, int start, int end)
    {
        switch(end - start)
        {
        case 0: // '\0'
            return BigInteger.ONE;

        case 1: // '\001'
            return (BigInteger)nums.get(start);

        case 2: // '\002'
            return ((BigInteger)nums.get(start)).multiply((BigInteger)nums.get(start + 1));

        case 3: // '\003'
            return ((BigInteger)nums.get(start)).multiply((BigInteger)nums.get(start + 1)).multiply((BigInteger)nums.get(start + 2));
        }
        int m = end + start >>> 1;
        return listProduct(nums, start, m).multiply(listProduct(nums, m, end));
    }

    public static BigInteger binomial(int n, int k)
    {
        MathPreconditions.checkNonNegative("n", n);
        MathPreconditions.checkNonNegative("k", k);
        Preconditions.checkArgument(k <= n, "k (%s) > n (%s)", k, n);
        if(k > n >> 1)
            k = n - k;
        if(k < LongMath.biggestBinomials.length && n <= LongMath.biggestBinomials[k])
            return BigInteger.valueOf(LongMath.binomial(n, k));
        BigInteger accum = BigInteger.ONE;
        long numeratorAccum = n;
        long denominatorAccum = 1L;
        int bits = LongMath.log2(n, RoundingMode.CEILING);
        int numeratorBits = bits;
        for(int i = 1; i < k; i++)
        {
            int p = n - i;
            int q = i + 1;
            if(numeratorBits + bits >= 63)
            {
                accum = accum.multiply(BigInteger.valueOf(numeratorAccum)).divide(BigInteger.valueOf(denominatorAccum));
                numeratorAccum = p;
                denominatorAccum = q;
                numeratorBits = bits;
            } else
            {
                numeratorAccum *= p;
                denominatorAccum *= q;
                numeratorBits += bits;
            }
        }

        return accum.multiply(BigInteger.valueOf(numeratorAccum)).divide(BigInteger.valueOf(denominatorAccum));
    }

    static boolean fitsInLong(BigInteger x)
    {
        return x.bitLength() <= 63;
    }

    private BigIntegerMath()
    {
    }

    static final int SQRT2_PRECOMPUTE_THRESHOLD = 256;
    static final BigInteger SQRT2_PRECOMPUTED_BITS = new BigInteger("16a09e667f3bcc908b2fb1366ea957d3e3adec17512775099da2f590b0667322a", 16);
    private static final double LN_10 = Math.log(10D);
    private static final double LN_2 = Math.log(2D);

}
