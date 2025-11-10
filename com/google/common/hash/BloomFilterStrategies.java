// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BloomFilterStrategies.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.common.math.LongMath;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

// Referenced classes of package com.google.common.hash:
//            BloomFilter, LongAddables, LongAddable, Funnel, 
//            Hashing, HashFunction, HashCode

abstract class BloomFilterStrategies extends Enum
    implements BloomFilter.Strategy
{
    static final class LockFreeBitArray
    {

        boolean set(long bitIndex)
        {
            if(get(bitIndex))
                return false;
            int longIndex = (int)(bitIndex >>> 6);
            long mask = 1L << (int)bitIndex;
            long oldValue;
            long newValue;
            do
            {
                oldValue = data.get(longIndex);
                newValue = oldValue | mask;
                if(oldValue == newValue)
                    return false;
            } while(!data.compareAndSet(longIndex, oldValue, newValue));
            bitCount.increment();
            return true;
        }

        boolean get(long bitIndex)
        {
            return (data.get((int)(bitIndex >>> 6)) & 1L << (int)bitIndex) != 0L;
        }

        public static long[] toPlainArray(AtomicLongArray atomicLongArray)
        {
            long array[] = new long[atomicLongArray.length()];
            for(int i = 0; i < array.length; i++)
                array[i] = atomicLongArray.get(i);

            return array;
        }

        long bitSize()
        {
            return (long)data.length() * 64L;
        }

        long bitCount()
        {
            return bitCount.sum();
        }

        LockFreeBitArray copy()
        {
            return new LockFreeBitArray(toPlainArray(data));
        }

        void putAll(LockFreeBitArray other)
        {
            Preconditions.checkArgument(data.length() == other.data.length(), "BitArrays must be of equal length (%s != %s)", data.length(), other.data.length());
            for(int i = 0; i < data.length(); i++)
            {
                long otherLong = other.data.get(i);
                boolean changedAnyBits = true;
                long ourLongOld;
                long ourLongNew;
                do
                {
                    ourLongOld = data.get(i);
                    ourLongNew = ourLongOld | otherLong;
                    if(ourLongOld != ourLongNew)
                        continue;
                    changedAnyBits = false;
                    break;
                } while(!data.compareAndSet(i, ourLongOld, ourLongNew));
                if(changedAnyBits)
                {
                    int bitsAdded = Long.bitCount(ourLongNew) - Long.bitCount(ourLongOld);
                    bitCount.add(bitsAdded);
                }
            }

        }

        public boolean equals(Object o)
        {
            if(o instanceof LockFreeBitArray)
            {
                LockFreeBitArray lockFreeBitArray = (LockFreeBitArray)o;
                return Arrays.equals(toPlainArray(data), toPlainArray(lockFreeBitArray.data));
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Arrays.hashCode(toPlainArray(data));
        }

        private static final int LONG_ADDRESSABLE_BITS = 6;
        final AtomicLongArray data;
        private final LongAddable bitCount;

        LockFreeBitArray(long bits)
        {
            this(new long[Ints.checkedCast(LongMath.divide(bits, 64L, RoundingMode.CEILING))]);
        }

        LockFreeBitArray(long data[])
        {
            Preconditions.checkArgument(data.length > 0, "data length is zero!");
            this.data = new AtomicLongArray(data);
            this.bitCount = LongAddables.create();
            long bitCount = 0L;
            long al[] = data;
            int i = al.length;
            for(int j = 0; j < i; j++)
            {
                long value = al[j];
                bitCount += Long.bitCount(value);
            }

            this.bitCount.add(bitCount);
        }
    }


    public static BloomFilterStrategies[] values()
    {
        return (BloomFilterStrategies[])$VALUES.clone();
    }

    public static BloomFilterStrategies valueOf(String name)
    {
        return (BloomFilterStrategies)Enum.valueOf(com/google/common/hash/BloomFilterStrategies, name);
    }

    private BloomFilterStrategies(String s, int i)
    {
        super(s, i);
    }


    public static final BloomFilterStrategies MURMUR128_MITZ_32;
    public static final BloomFilterStrategies MURMUR128_MITZ_64;
    private static final BloomFilterStrategies $VALUES[];

    static 
    {
        MURMUR128_MITZ_32 = new BloomFilterStrategies("MURMUR128_MITZ_32", 0) {

            public boolean put(Object object, Funnel funnel, int numHashFunctions, LockFreeBitArray bits)
            {
                long bitSize = bits.bitSize();
                long hash64 = Hashing.murmur3_128().hashObject(object, funnel).asLong();
                int hash1 = (int)hash64;
                int hash2 = (int)(hash64 >>> 32);
                boolean bitsChanged = false;
                for(int i = 1; i <= numHashFunctions; i++)
                {
                    int combinedHash = hash1 + i * hash2;
                    if(combinedHash < 0)
                        combinedHash = ~combinedHash;
                    bitsChanged |= bits.set((long)combinedHash % bitSize);
                }

                return bitsChanged;
            }

            public boolean mightContain(Object object, Funnel funnel, int numHashFunctions, LockFreeBitArray bits)
            {
                long bitSize = bits.bitSize();
                long hash64 = Hashing.murmur3_128().hashObject(object, funnel).asLong();
                int hash1 = (int)hash64;
                int hash2 = (int)(hash64 >>> 32);
                for(int i = 1; i <= numHashFunctions; i++)
                {
                    int combinedHash = hash1 + i * hash2;
                    if(combinedHash < 0)
                        combinedHash = ~combinedHash;
                    if(!bits.get((long)combinedHash % bitSize))
                        return false;
                }

                return true;
            }

        }
;
        MURMUR128_MITZ_64 = new BloomFilterStrategies("MURMUR128_MITZ_64", 1) {

            public boolean put(Object object, Funnel funnel, int numHashFunctions, LockFreeBitArray bits)
            {
                long bitSize = bits.bitSize();
                byte bytes[] = Hashing.murmur3_128().hashObject(object, funnel).getBytesInternal();
                long hash1 = lowerEight(bytes);
                long hash2 = upperEight(bytes);
                boolean bitsChanged = false;
                long combinedHash = hash1;
                for(int i = 0; i < numHashFunctions; i++)
                {
                    bitsChanged |= bits.set((combinedHash & 0x7fffffffffffffffL) % bitSize);
                    combinedHash += hash2;
                }

                return bitsChanged;
            }

            public boolean mightContain(Object object, Funnel funnel, int numHashFunctions, LockFreeBitArray bits)
            {
                long bitSize = bits.bitSize();
                byte bytes[] = Hashing.murmur3_128().hashObject(object, funnel).getBytesInternal();
                long hash1 = lowerEight(bytes);
                long hash2 = upperEight(bytes);
                long combinedHash = hash1;
                for(int i = 0; i < numHashFunctions; i++)
                {
                    if(!bits.get((combinedHash & 0x7fffffffffffffffL) % bitSize))
                        return false;
                    combinedHash += hash2;
                }

                return true;
            }

            private long lowerEight(byte bytes[])
            {
                return Longs.fromBytes(bytes[7], bytes[6], bytes[5], bytes[4], bytes[3], bytes[2], bytes[1], bytes[0]);
            }

            private long upperEight(byte bytes[])
            {
                return Longs.fromBytes(bytes[15], bytes[14], bytes[13], bytes[12], bytes[11], bytes[10], bytes[9], bytes[8]);
            }

        }
;
        $VALUES = (new BloomFilterStrategies[] {
            MURMUR128_MITZ_32, MURMUR128_MITZ_64
        });
    }
}
