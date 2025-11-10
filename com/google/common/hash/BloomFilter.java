// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BloomFilter.java

package com.google.common.hash;

import com.google.common.base.*;
import com.google.common.math.DoubleMath;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import java.io.*;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicLongArray;

// Referenced classes of package com.google.common.hash:
//            Funnel, BloomFilterStrategies

public final class BloomFilter
    implements Predicate, Serializable
{
    private static class SerialForm
        implements Serializable
    {

        Object readResolve()
        {
            return new BloomFilter(new BloomFilterStrategies.LockFreeBitArray(data), numHashFunctions, funnel, strategy);
        }

        final long data[];
        final int numHashFunctions;
        final Funnel funnel;
        final Strategy strategy;
        private static final long serialVersionUID = 1L;

        SerialForm(BloomFilter bf)
        {
            data = BloomFilterStrategies.LockFreeBitArray.toPlainArray(bf.bits.data);
            numHashFunctions = bf.numHashFunctions;
            funnel = bf.funnel;
            strategy = bf.strategy;
        }
    }

    static interface Strategy
        extends Serializable
    {

        public abstract boolean put(Object obj, Funnel funnel1, int i, BloomFilterStrategies.LockFreeBitArray lockfreebitarray);

        public abstract boolean mightContain(Object obj, Funnel funnel1, int i, BloomFilterStrategies.LockFreeBitArray lockfreebitarray);

        public abstract int ordinal();
    }


    private BloomFilter(BloomFilterStrategies.LockFreeBitArray bits, int numHashFunctions, Funnel funnel, Strategy strategy)
    {
        Preconditions.checkArgument(numHashFunctions > 0, "numHashFunctions (%s) must be > 0", numHashFunctions);
        Preconditions.checkArgument(numHashFunctions <= 255, "numHashFunctions (%s) must be <= 255", numHashFunctions);
        this.bits = (BloomFilterStrategies.LockFreeBitArray)Preconditions.checkNotNull(bits);
        this.numHashFunctions = numHashFunctions;
        this.funnel = (Funnel)Preconditions.checkNotNull(funnel);
        this.strategy = (Strategy)Preconditions.checkNotNull(strategy);
    }

    public BloomFilter copy()
    {
        return new BloomFilter(bits.copy(), numHashFunctions, funnel, strategy);
    }

    public boolean mightContain(Object object)
    {
        return strategy.mightContain(object, funnel, numHashFunctions, bits);
    }

    /**
     * @deprecated Method apply is deprecated
     */

    public boolean apply(Object input)
    {
        return mightContain(input);
    }

    public boolean put(Object object)
    {
        return strategy.put(object, funnel, numHashFunctions, bits);
    }

    public double expectedFpp()
    {
        return Math.pow((double)bits.bitCount() / (double)bitSize(), numHashFunctions);
    }

    public long approximateElementCount()
    {
        long bitSize = bits.bitSize();
        long bitCount = bits.bitCount();
        double fractionOfBitsSet = (double)bitCount / (double)bitSize;
        return DoubleMath.roundToLong((-Math.log1p(-fractionOfBitsSet) * (double)bitSize) / (double)numHashFunctions, RoundingMode.HALF_UP);
    }

    long bitSize()
    {
        return bits.bitSize();
    }

    public boolean isCompatible(BloomFilter that)
    {
        Preconditions.checkNotNull(that);
        return this != that && numHashFunctions == that.numHashFunctions && bitSize() == that.bitSize() && strategy.equals(that.strategy) && funnel.equals(that.funnel);
    }

    public void putAll(BloomFilter that)
    {
        Preconditions.checkNotNull(that);
        Preconditions.checkArgument(this != that, "Cannot combine a BloomFilter with itself.");
        Preconditions.checkArgument(numHashFunctions == that.numHashFunctions, "BloomFilters must have the same number of hash functions (%s != %s)", numHashFunctions, that.numHashFunctions);
        Preconditions.checkArgument(bitSize() == that.bitSize(), "BloomFilters must have the same size underlying bit arrays (%s != %s)", bitSize(), that.bitSize());
        Preconditions.checkArgument(strategy.equals(that.strategy), "BloomFilters must have equal strategies (%s != %s)", strategy, that.strategy);
        Preconditions.checkArgument(funnel.equals(that.funnel), "BloomFilters must have equal funnels (%s != %s)", funnel, that.funnel);
        bits.putAll(that.bits);
    }

    public boolean equals(Object object)
    {
        if(object == this)
            return true;
        if(object instanceof BloomFilter)
        {
            BloomFilter that = (BloomFilter)object;
            return numHashFunctions == that.numHashFunctions && funnel.equals(that.funnel) && bits.equals(that.bits) && strategy.equals(that.strategy);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return Objects.hashCode(new Object[] {
            Integer.valueOf(numHashFunctions), funnel, strategy, bits
        });
    }

    public static BloomFilter create(Funnel funnel, int expectedInsertions, double fpp)
    {
        return create(funnel, expectedInsertions, fpp);
    }

    public static BloomFilter create(Funnel funnel, long expectedInsertions, double fpp)
    {
        return create(funnel, expectedInsertions, fpp, ((Strategy) (BloomFilterStrategies.MURMUR128_MITZ_64)));
    }

    static BloomFilter create(Funnel funnel, long expectedInsertions, double fpp, Strategy strategy)
    {
        Preconditions.checkNotNull(funnel);
        Preconditions.checkArgument(expectedInsertions >= 0L, "Expected insertions (%s) must be >= 0", expectedInsertions);
        Preconditions.checkArgument(fpp > 0.0D, "False positive probability (%s) must be > 0.0", Double.valueOf(fpp));
        Preconditions.checkArgument(fpp < 1.0D, "False positive probability (%s) must be < 1.0", Double.valueOf(fpp));
        Preconditions.checkNotNull(strategy);
        if(expectedInsertions == 0L)
            expectedInsertions = 1L;
        long numBits = optimalNumOfBits(expectedInsertions, fpp);
        int numHashFunctions = optimalNumOfHashFunctions(expectedInsertions, numBits);
        try
        {
            return new BloomFilter(new BloomFilterStrategies.LockFreeBitArray(numBits), numHashFunctions, funnel, strategy);
        }
        catch(IllegalArgumentException e)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Could not create BloomFilter of ").append(numBits).append(" bits").toString(), e);
        }
    }

    public static BloomFilter create(Funnel funnel, int expectedInsertions)
    {
        return create(funnel, expectedInsertions);
    }

    public static BloomFilter create(Funnel funnel, long expectedInsertions)
    {
        return create(funnel, expectedInsertions, 0.029999999999999999D);
    }

    static int optimalNumOfHashFunctions(long n, long m)
    {
        return Math.max(1, (int)Math.round(((double)m / (double)n) * Math.log(2D)));
    }

    static long optimalNumOfBits(long n, double p)
    {
        if(p == 0.0D)
            p = 4.9406564584124654E-324D;
        return (long)(((double)(-n) * Math.log(p)) / (Math.log(2D) * Math.log(2D)));
    }

    private Object writeReplace()
    {
        return new SerialForm(this);
    }

    public void writeTo(OutputStream out)
        throws IOException
    {
        DataOutputStream dout = new DataOutputStream(out);
        dout.writeByte(SignedBytes.checkedCast(strategy.ordinal()));
        dout.writeByte(UnsignedBytes.checkedCast(numHashFunctions));
        dout.writeInt(bits.data.length());
        for(int i = 0; i < bits.data.length(); i++)
            dout.writeLong(bits.data.get(i));

    }

    public static BloomFilter readFrom(InputStream in, Funnel funnel)
        throws IOException
    {
        Preconditions.checkNotNull(in, "InputStream");
        Preconditions.checkNotNull(funnel, "Funnel");
        int strategyOrdinal = -1;
        int numHashFunctions = -1;
        int dataLength = -1;
        try
        {
            DataInputStream din = new DataInputStream(in);
            strategyOrdinal = din.readByte();
            numHashFunctions = UnsignedBytes.toInt(din.readByte());
            dataLength = din.readInt();
            Strategy strategy = BloomFilterStrategies.values()[strategyOrdinal];
            long data[] = new long[dataLength];
            for(int i = 0; i < data.length; i++)
                data[i] = din.readLong();

            return new BloomFilter(new BloomFilterStrategies.LockFreeBitArray(data), numHashFunctions, funnel, strategy);
        }
        catch(RuntimeException e)
        {
            String message = (new StringBuilder()).append("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ").append(strategyOrdinal).append(" numHashFunctions: ").append(numHashFunctions).append(" dataLength: ").append(dataLength).toString();
            throw new IOException(message, e);
        }
    }


    private final BloomFilterStrategies.LockFreeBitArray bits;
    private final int numHashFunctions;
    private final Funnel funnel;
    private final Strategy strategy;




}
