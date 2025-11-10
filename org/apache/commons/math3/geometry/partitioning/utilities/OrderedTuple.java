// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OrderedTuple.java

package org.apache.commons.math3.geometry.partitioning.utilities;

import java.util.Arrays;
import org.apache.commons.math3.util.FastMath;

/**
 * @deprecated Class OrderedTuple is deprecated
 */

public class OrderedTuple
    implements Comparable
{

    public transient OrderedTuple(double components[])
    {
        this.components = (double[])components.clone();
        int msb = 0x80000000;
        lsb = 0x7fffffff;
        posInf = false;
        negInf = false;
        nan = false;
        for(int i = 0; i < components.length; i++)
        {
            if(Double.isInfinite(components[i]))
            {
                if(components[i] < 0.0D)
                    negInf = true;
                else
                    posInf = true;
                continue;
            }
            if(Double.isNaN(components[i]))
            {
                nan = true;
                continue;
            }
            long b = Double.doubleToLongBits(components[i]);
            long m = mantissa(b);
            if(m != 0L)
            {
                int e = exponent(b);
                msb = FastMath.max(msb, e + computeMSB(m));
                lsb = FastMath.min(lsb, e + computeLSB(m));
            }
        }

        if(posInf && negInf)
        {
            posInf = false;
            negInf = false;
            nan = true;
        }
        if(lsb <= msb)
            encode(msb + 16);
        else
            encoding = (new long[] {
                0L
            });
    }

    private void encode(int minOffset)
    {
        offset = minOffset + 31;
        offset -= offset % 32;
        if(encoding != null && encoding.length == 1 && encoding[0] == 0L)
            return;
        int neededBits = (offset + 1) - lsb;
        int neededLongs = (neededBits + 62) / 63;
        encoding = new long[components.length * neededLongs];
        int eIndex = 0;
        int shift = 62;
        long word = 0L;
        for(int k = offset; eIndex < encoding.length; k--)
        {
            for(int vIndex = 0; vIndex < components.length; vIndex++)
            {
                if(getBit(vIndex, k) != 0)
                    word |= 1L << shift;
                if(shift-- == 0)
                {
                    encoding[eIndex++] = word;
                    word = 0L;
                    shift = 62;
                }
            }

        }

    }

    public int compareTo(OrderedTuple ot)
    {
        if(components.length == ot.components.length)
        {
            if(nan)
                return 1;
            if(ot.nan)
                return -1;
            if(negInf || ot.posInf)
                return -1;
            if(posInf || ot.negInf)
                return 1;
            if(offset < ot.offset)
                encode(ot.offset);
            else
            if(offset > ot.offset)
                ot.encode(offset);
            int limit = FastMath.min(encoding.length, ot.encoding.length);
            for(int i = 0; i < limit; i++)
            {
                if(encoding[i] < ot.encoding[i])
                    return -1;
                if(encoding[i] > ot.encoding[i])
                    return 1;
            }

            if(encoding.length < ot.encoding.length)
                return -1;
            return encoding.length <= ot.encoding.length ? 0 : 1;
        } else
        {
            return components.length - ot.components.length;
        }
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other instanceof OrderedTuple)
            return compareTo((OrderedTuple)other) == 0;
        else
            return false;
    }

    public int hashCode()
    {
        int multiplier = 37;
        int trueHash = 97;
        int falseHash = 71;
        int hash = Arrays.hashCode(components);
        hash = hash * 37 + offset;
        hash = hash * 37 + lsb;
        hash = hash * 37 + (posInf ? 97 : 71);
        hash = hash * 37 + (negInf ? 97 : 71);
        hash = hash * 37 + (nan ? 97 : 71);
        return hash;
    }

    public double[] getComponents()
    {
        return (double[])components.clone();
    }

    private static long sign(long bits)
    {
        return bits & 0x8000000000000000L;
    }

    private static int exponent(long bits)
    {
        return (int)((bits & 0x7ff0000000000000L) >> 52) - 1075;
    }

    private static long mantissa(long bits)
    {
        return (bits & 0x7ff0000000000000L) != 0L ? 0x10000000000000L | bits & 0xfffffffffffffL : (bits & 0xfffffffffffffL) << 1;
    }

    private static int computeMSB(long l)
    {
        long ll = l;
        long mask = 0xffffffffL;
        int scale = 32;
        int msb = 0;
        while(scale != 0) 
        {
            if((ll & mask) != ll)
            {
                msb |= scale;
                ll >>= scale;
            }
            scale >>= 1;
            mask >>= scale;
        }
        return msb;
    }

    private static int computeLSB(long l)
    {
        long ll = l;
        long mask = 0xffffffff00000000L;
        int scale = 32;
        int lsb = 0;
        while(scale != 0) 
        {
            if((ll & mask) == ll)
            {
                lsb |= scale;
                ll >>= scale;
            }
            scale >>= 1;
            mask >>= scale;
        }
        return lsb;
    }

    private int getBit(int i, int k)
    {
        long bits = Double.doubleToLongBits(components[i]);
        int e = exponent(bits);
        if(k < e || k > offset)
            return 0;
        if(k == offset)
            return sign(bits) != 0L ? 0 : 1;
        if(k > e + 52)
        {
            return sign(bits) != 0L ? 1 : 0;
        } else
        {
            long m = sign(bits) != 0L ? -mantissa(bits) : mantissa(bits);
            return (int)(m >> k - e & 1L);
        }
    }

    public volatile int compareTo(Object x0)
    {
        return compareTo((OrderedTuple)x0);
    }

    private static final long SIGN_MASK = 0x8000000000000000L;
    private static final long EXPONENT_MASK = 0x7ff0000000000000L;
    private static final long MANTISSA_MASK = 0xfffffffffffffL;
    private static final long IMPLICIT_ONE = 0x10000000000000L;
    private double components[];
    private int offset;
    private int lsb;
    private long encoding[];
    private boolean posInf;
    private boolean negInf;
    private boolean nan;
}
