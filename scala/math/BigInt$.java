// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BigInt.scala

package scala.math;

import java.math.BigInteger;
import scala.Serializable;
import scala.util.Random;

// Referenced classes of package scala.math:
//            BigInt

public final class BigInt$
    implements Serializable
{

    private int minCached()
    {
        return minCached;
    }

    private int maxCached()
    {
        return maxCached;
    }

    private BigInt[] cache()
    {
        return cache;
    }

    public BigInteger scala$math$BigInt$$minusOne()
    {
        return scala$math$BigInt$$minusOne;
    }

    /**
     * @deprecated Method MinLong is deprecated
     */

    public BigInt MinLong()
    {
        return MinLong;
    }

    /**
     * @deprecated Method MaxLong is deprecated
     */

    public BigInt MaxLong()
    {
        return MaxLong;
    }

    public BigInt apply(int i)
    {
        if(minCached() > i || i > maxCached()) goto _L2; else goto _L1
_L1:
        BigInt n;
        int offset = i - minCached();
        n = cache()[offset];
        if(n == null)
        {
            n = new BigInt(BigInteger.valueOf(i));
            cache()[offset] = n;
        }
        n;
          goto _L3
_L2:
        new BigInt(BigInteger.valueOf(i));
_L3:
        return;
    }

    public BigInt apply(long l)
    {
        return (long)minCached() > l || l > (long)maxCached() ? new BigInt(BigInteger.valueOf(l)) : apply((int)l);
    }

    public BigInt apply(byte x[])
    {
        return new BigInt(new BigInteger(x));
    }

    public BigInt apply(int signum, byte magnitude[])
    {
        return new BigInt(new BigInteger(signum, magnitude));
    }

    public BigInt apply(int bitlength, int certainty, Random rnd)
    {
        return new BigInt(new BigInteger(bitlength, certainty, rnd.self()));
    }

    public BigInt apply(int numbits, Random rnd)
    {
        return new BigInt(new BigInteger(numbits, rnd.self()));
    }

    public BigInt apply(String x)
    {
        return new BigInt(new BigInteger(x));
    }

    public BigInt apply(String x, int radix)
    {
        return new BigInt(new BigInteger(x, radix));
    }

    public BigInt apply(BigInteger x)
    {
        return new BigInt(x);
    }

    public BigInt probablePrime(int bitLength, Random rnd)
    {
        return new BigInt(BigInteger.probablePrime(bitLength, rnd.self()));
    }

    public BigInt int2bigInt(int i)
    {
        return apply(i);
    }

    public BigInt long2bigInt(long l)
    {
        return apply(l);
    }

    public BigInt javaBigInteger2bigInt(BigInteger x)
    {
        return apply(x);
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private BigInt$()
    {
    }

    public static final BigInt$ MODULE$ = this;
    private final int minCached = -1024;
    private final int maxCached = 1024;
    private final BigInt cache[] = new BigInt[(maxCached() - minCached()) + 1];
    private final BigInteger scala$math$BigInt$$minusOne = BigInteger.valueOf(-1L);
    private final BigInt MinLong = apply(0x8000000000000000L);
    private final BigInt MaxLong = apply(0x7fffffffffffffffL);

    static 
    {
        new BigInt$();
    }
}
