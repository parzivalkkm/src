// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArithmeticUtils.java

package org.apache.commons.math3.util;

import java.math.BigInteger;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.*;

// Referenced classes of package org.apache.commons.math3.util:
//            CombinatoricsUtils, FastMath

public final class ArithmeticUtils
{

    private ArithmeticUtils()
    {
    }

    public static int addAndCheck(int x, int y)
        throws MathArithmeticException
    {
        long s = (long)x + (long)y;
        if(s < 0xffffffff80000000L || s > 0x7fffffffL)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] {
                Integer.valueOf(x), Integer.valueOf(y)
            });
        else
            return (int)s;
    }

    public static long addAndCheck(long a, long b)
        throws MathArithmeticException
    {
        return addAndCheck(a, b, ((Localizable) (LocalizedFormats.OVERFLOW_IN_ADDITION)));
    }

    /**
     * @deprecated Method binomialCoefficient is deprecated
     */

    public static long binomialCoefficient(int n, int k)
        throws NotPositiveException, NumberIsTooLargeException, MathArithmeticException
    {
        return CombinatoricsUtils.binomialCoefficient(n, k);
    }

    /**
     * @deprecated Method binomialCoefficientDouble is deprecated
     */

    public static double binomialCoefficientDouble(int n, int k)
        throws NotPositiveException, NumberIsTooLargeException, MathArithmeticException
    {
        return CombinatoricsUtils.binomialCoefficientDouble(n, k);
    }

    /**
     * @deprecated Method binomialCoefficientLog is deprecated
     */

    public static double binomialCoefficientLog(int n, int k)
        throws NotPositiveException, NumberIsTooLargeException, MathArithmeticException
    {
        return CombinatoricsUtils.binomialCoefficientLog(n, k);
    }

    /**
     * @deprecated Method factorial is deprecated
     */

    public static long factorial(int n)
        throws NotPositiveException, MathArithmeticException
    {
        return CombinatoricsUtils.factorial(n);
    }

    /**
     * @deprecated Method factorialDouble is deprecated
     */

    public static double factorialDouble(int n)
        throws NotPositiveException
    {
        return CombinatoricsUtils.factorialDouble(n);
    }

    /**
     * @deprecated Method factorialLog is deprecated
     */

    public static double factorialLog(int n)
        throws NotPositiveException
    {
        return CombinatoricsUtils.factorialLog(n);
    }

    public static int gcd(int p, int q)
        throws MathArithmeticException
    {
        int a = p;
        int b = q;
        if(a == 0 || b == 0)
            if(a == 0x80000000 || b == 0x80000000)
                throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_32_BITS, new Object[] {
                    Integer.valueOf(p), Integer.valueOf(q)
                });
            else
                return FastMath.abs(a + b);
        long al = a;
        long bl = b;
        boolean useLong = false;
        if(a < 0)
        {
            if(0x80000000 == a)
                useLong = true;
            else
                a = -a;
            al = -al;
        }
        if(b < 0)
        {
            if(0x80000000 == b)
                useLong = true;
            else
                b = -b;
            bl = -bl;
        }
        if(useLong)
        {
            if(al == bl)
                throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_32_BITS, new Object[] {
                    Integer.valueOf(p), Integer.valueOf(q)
                });
            long blbu = bl;
            bl = al;
            al = blbu % al;
            if(al == 0L)
                if(bl > 0x7fffffffL)
                    throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_32_BITS, new Object[] {
                        Integer.valueOf(p), Integer.valueOf(q)
                    });
                else
                    return (int)bl;
            blbu = bl;
            b = (int)al;
            a = (int)(blbu % al);
        }
        return gcdPositive(a, b);
    }

    private static int gcdPositive(int a, int b)
    {
        if(a == 0)
            return b;
        if(b == 0)
            return a;
        int aTwos = Integer.numberOfTrailingZeros(a);
        a >>= aTwos;
        int bTwos = Integer.numberOfTrailingZeros(b);
        b >>= bTwos;
        int shift = FastMath.min(aTwos, bTwos);
        for(; a != b; a >>= Integer.numberOfTrailingZeros(a))
        {
            int delta = a - b;
            b = Math.min(a, b);
            a = Math.abs(delta);
        }

        return a << shift;
    }

    public static long gcd(long p, long q)
        throws MathArithmeticException
    {
        long u = p;
        long v = q;
        if(u == 0L || v == 0L)
            if(u == 0x8000000000000000L || v == 0x8000000000000000L)
                throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_64_BITS, new Object[] {
                    Long.valueOf(p), Long.valueOf(q)
                });
            else
                return FastMath.abs(u) + FastMath.abs(v);
        if(u > 0L)
            u = -u;
        if(v > 0L)
            v = -v;
        int k;
        for(k = 0; (u & 1L) == 0L && (v & 1L) == 0L && k < 63; k++)
        {
            u /= 2L;
            v /= 2L;
        }

        if(k == 63)
            throw new MathArithmeticException(LocalizedFormats.GCD_OVERFLOW_64_BITS, new Object[] {
                Long.valueOf(p), Long.valueOf(q)
            });
        long t;
        do
        {
            for(t = (u & 1L) != 1L ? -(u / 2L) : v; (t & 1L) == 0L; t /= 2L);
            if(t > 0L)
                u = -t;
            else
                v = t;
            t = (v - u) / 2L;
        } while(t != 0L);
        return -u * (1L << k);
    }

    public static int lcm(int a, int b)
        throws MathArithmeticException
    {
        if(a == 0 || b == 0)
            return 0;
        int lcm = FastMath.abs(mulAndCheck(a / gcd(a, b), b));
        if(lcm == 0x80000000)
            throw new MathArithmeticException(LocalizedFormats.LCM_OVERFLOW_32_BITS, new Object[] {
                Integer.valueOf(a), Integer.valueOf(b)
            });
        else
            return lcm;
    }

    public static long lcm(long a, long b)
        throws MathArithmeticException
    {
        if(a == 0L || b == 0L)
            return 0L;
        long lcm = FastMath.abs(mulAndCheck(a / gcd(a, b), b));
        if(lcm == 0x8000000000000000L)
            throw new MathArithmeticException(LocalizedFormats.LCM_OVERFLOW_64_BITS, new Object[] {
                Long.valueOf(a), Long.valueOf(b)
            });
        else
            return lcm;
    }

    public static int mulAndCheck(int x, int y)
        throws MathArithmeticException
    {
        long m = (long)x * (long)y;
        if(m < 0xffffffff80000000L || m > 0x7fffffffL)
            throw new MathArithmeticException();
        else
            return (int)m;
    }

    public static long mulAndCheck(long a, long b)
        throws MathArithmeticException
    {
        long ret;
        if(a > b)
            ret = mulAndCheck(b, a);
        else
        if(a < 0L)
        {
            if(b < 0L)
            {
                if(a >= 0x7fffffffffffffffL / b)
                    ret = a * b;
                else
                    throw new MathArithmeticException();
            } else
            if(b > 0L)
            {
                if(0x8000000000000000L / b <= a)
                    ret = a * b;
                else
                    throw new MathArithmeticException();
            } else
            {
                ret = 0L;
            }
        } else
        if(a > 0L)
        {
            if(a <= 0x7fffffffffffffffL / b)
                ret = a * b;
            else
                throw new MathArithmeticException();
        } else
        {
            ret = 0L;
        }
        return ret;
    }

    public static int subAndCheck(int x, int y)
        throws MathArithmeticException
    {
        long s = (long)x - (long)y;
        if(s < 0xffffffff80000000L || s > 0x7fffffffL)
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, new Object[] {
                Integer.valueOf(x), Integer.valueOf(y)
            });
        else
            return (int)s;
    }

    public static long subAndCheck(long a, long b)
        throws MathArithmeticException
    {
        long ret;
        if(b == 0x8000000000000000L)
        {
            if(a < 0L)
                ret = a - b;
            else
                throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, new Object[] {
                    Long.valueOf(a), Long.valueOf(-b)
                });
        } else
        {
            ret = addAndCheck(a, -b, LocalizedFormats.OVERFLOW_IN_ADDITION);
        }
        return ret;
    }

    public static int pow(int k, int e)
        throws NotPositiveException, MathArithmeticException
    {
        if(e < 0)
            throw new NotPositiveException(LocalizedFormats.EXPONENT, Integer.valueOf(e));
        try
        {
            int exp = e;
            int result = 1;
            int k2p = k;
            do
            {
                if((exp & 1) != 0)
                    result = mulAndCheck(result, k2p);
                exp >>= 1;
                if(exp != 0)
                    k2p = mulAndCheck(k2p, k2p);
                else
                    return result;
            } while(true);
        }
        catch(MathArithmeticException mae)
        {
            mae.getContext().addMessage(LocalizedFormats.OVERFLOW, new Object[0]);
            mae.getContext().addMessage(LocalizedFormats.BASE, new Object[] {
                Integer.valueOf(k)
            });
            mae.getContext().addMessage(LocalizedFormats.EXPONENT, new Object[] {
                Integer.valueOf(e)
            });
            throw mae;
        }
    }

    /**
     * @deprecated Method pow is deprecated
     */

    public static int pow(int k, long e)
        throws NotPositiveException
    {
        if(e < 0L)
            throw new NotPositiveException(LocalizedFormats.EXPONENT, Long.valueOf(e));
        int result = 1;
        int k2p = k;
        for(; e != 0L; e >>= 1)
        {
            if((e & 1L) != 0L)
                result *= k2p;
            k2p *= k2p;
        }

        return result;
    }

    public static long pow(long k, int e)
        throws NotPositiveException, MathArithmeticException
    {
        if(e < 0)
            throw new NotPositiveException(LocalizedFormats.EXPONENT, Integer.valueOf(e));
        try
        {
            int exp = e;
            long result = 1L;
            long k2p = k;
            do
            {
                if((exp & 1) != 0)
                    result = mulAndCheck(result, k2p);
                exp >>= 1;
                if(exp != 0)
                    k2p = mulAndCheck(k2p, k2p);
                else
                    return result;
            } while(true);
        }
        catch(MathArithmeticException mae)
        {
            mae.getContext().addMessage(LocalizedFormats.OVERFLOW, new Object[0]);
            mae.getContext().addMessage(LocalizedFormats.BASE, new Object[] {
                Long.valueOf(k)
            });
            mae.getContext().addMessage(LocalizedFormats.EXPONENT, new Object[] {
                Integer.valueOf(e)
            });
            throw mae;
        }
    }

    /**
     * @deprecated Method pow is deprecated
     */

    public static long pow(long k, long e)
        throws NotPositiveException
    {
        if(e < 0L)
            throw new NotPositiveException(LocalizedFormats.EXPONENT, Long.valueOf(e));
        long result = 1L;
        long k2p = k;
        for(; e != 0L; e >>= 1)
        {
            if((e & 1L) != 0L)
                result *= k2p;
            k2p *= k2p;
        }

        return result;
    }

    public static BigInteger pow(BigInteger k, int e)
        throws NotPositiveException
    {
        if(e < 0)
            throw new NotPositiveException(LocalizedFormats.EXPONENT, Integer.valueOf(e));
        else
            return k.pow(e);
    }

    public static BigInteger pow(BigInteger k, long e)
        throws NotPositiveException
    {
        if(e < 0L)
            throw new NotPositiveException(LocalizedFormats.EXPONENT, Long.valueOf(e));
        BigInteger result = BigInteger.ONE;
        BigInteger k2p = k;
        for(; e != 0L; e >>= 1)
        {
            if((e & 1L) != 0L)
                result = result.multiply(k2p);
            k2p = k2p.multiply(k2p);
        }

        return result;
    }

    public static BigInteger pow(BigInteger k, BigInteger e)
        throws NotPositiveException
    {
        if(e.compareTo(BigInteger.ZERO) < 0)
            throw new NotPositiveException(LocalizedFormats.EXPONENT, e);
        BigInteger result = BigInteger.ONE;
        BigInteger k2p = k;
        for(; !BigInteger.ZERO.equals(e); e = e.shiftRight(1))
        {
            if(e.testBit(0))
                result = result.multiply(k2p);
            k2p = k2p.multiply(k2p);
        }

        return result;
    }

    /**
     * @deprecated Method stirlingS2 is deprecated
     */

    public static long stirlingS2(int n, int k)
        throws NotPositiveException, NumberIsTooLargeException, MathArithmeticException
    {
        return CombinatoricsUtils.stirlingS2(n, k);
    }

    private static long addAndCheck(long a, long b, Localizable pattern)
        throws MathArithmeticException
    {
        long result = a + b;
        if(!(((a ^ b) < 0L) | ((a ^ result) >= 0L)))
            throw new MathArithmeticException(pattern, new Object[] {
                Long.valueOf(a), Long.valueOf(b)
            });
        else
            return result;
    }

    public static boolean isPowerOfTwo(long n)
    {
        return n > 0L && (n & n - 1L) == 0L;
    }
}
