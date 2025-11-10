// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Murmur3_128HashFunction.java

package com.google.common.hash;

import com.google.common.primitives.UnsignedBytes;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

// Referenced classes of package com.google.common.hash:
//            AbstractHashFunction, Hashing, HashFunction, Hasher, 
//            AbstractStreamingHasher, HashCode

final class Murmur3_128HashFunction extends AbstractHashFunction
    implements Serializable
{
    private static final class Murmur3_128Hasher extends AbstractStreamingHasher
    {

        protected void process(ByteBuffer bb)
        {
            long k1 = bb.getLong();
            long k2 = bb.getLong();
            bmix64(k1, k2);
            length += 16;
        }

        private void bmix64(long k1, long k2)
        {
            h1 ^= mixK1(k1);
            h1 = Long.rotateLeft(h1, 27);
            h1 += h2;
            h1 = h1 * 5L + 0x52dce729L;
            h2 ^= mixK2(k2);
            h2 = Long.rotateLeft(h2, 31);
            h2 += h1;
            h2 = h2 * 5L + 0x38495ab5L;
        }

        protected void processRemaining(ByteBuffer bb)
        {
            long k1 = 0L;
            long k2 = 0L;
            length += bb.remaining();
            switch(bb.remaining())
            {
            case 15: // '\017'
                k2 ^= (long)UnsignedBytes.toInt(bb.get(14)) << 48;
                // fall through

            case 14: // '\016'
                k2 ^= (long)UnsignedBytes.toInt(bb.get(13)) << 40;
                // fall through

            case 13: // '\r'
                k2 ^= (long)UnsignedBytes.toInt(bb.get(12)) << 32;
                // fall through

            case 12: // '\f'
                k2 ^= (long)UnsignedBytes.toInt(bb.get(11)) << 24;
                // fall through

            case 11: // '\013'
                k2 ^= (long)UnsignedBytes.toInt(bb.get(10)) << 16;
                // fall through

            case 10: // '\n'
                k2 ^= (long)UnsignedBytes.toInt(bb.get(9)) << 8;
                // fall through

            case 9: // '\t'
                k2 ^= UnsignedBytes.toInt(bb.get(8));
                // fall through

            case 8: // '\b'
                k1 ^= bb.getLong();
                break;

            case 7: // '\007'
                k1 ^= (long)UnsignedBytes.toInt(bb.get(6)) << 48;
                // fall through

            case 6: // '\006'
                k1 ^= (long)UnsignedBytes.toInt(bb.get(5)) << 40;
                // fall through

            case 5: // '\005'
                k1 ^= (long)UnsignedBytes.toInt(bb.get(4)) << 32;
                // fall through

            case 4: // '\004'
                k1 ^= (long)UnsignedBytes.toInt(bb.get(3)) << 24;
                // fall through

            case 3: // '\003'
                k1 ^= (long)UnsignedBytes.toInt(bb.get(2)) << 16;
                // fall through

            case 2: // '\002'
                k1 ^= (long)UnsignedBytes.toInt(bb.get(1)) << 8;
                // fall through

            case 1: // '\001'
                k1 ^= UnsignedBytes.toInt(bb.get(0));
                break;

            default:
                throw new AssertionError("Should never get here.");
            }
            h1 ^= mixK1(k1);
            h2 ^= mixK2(k2);
        }

        public HashCode makeHash()
        {
            h1 ^= length;
            h2 ^= length;
            h1 += h2;
            h2 += h1;
            h1 = fmix64(h1);
            h2 = fmix64(h2);
            h1 += h2;
            h2 += h1;
            return HashCode.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(h1).putLong(h2).array());
        }

        private static long fmix64(long k)
        {
            k ^= k >>> 33;
            k *= 0xff51afd7ed558ccdL;
            k ^= k >>> 33;
            k *= 0xc4ceb9fe1a85ec53L;
            k ^= k >>> 33;
            return k;
        }

        private static long mixK1(long k1)
        {
            k1 *= 0x87c37b91114253d5L;
            k1 = Long.rotateLeft(k1, 31);
            k1 *= 0x4cf5ad432745937fL;
            return k1;
        }

        private static long mixK2(long k2)
        {
            k2 *= 0x4cf5ad432745937fL;
            k2 = Long.rotateLeft(k2, 33);
            k2 *= 0x87c37b91114253d5L;
            return k2;
        }

        private static final int CHUNK_SIZE = 16;
        private static final long C1 = 0x87c37b91114253d5L;
        private static final long C2 = 0x4cf5ad432745937fL;
        private long h1;
        private long h2;
        private int length;

        Murmur3_128Hasher(int seed)
        {
            super(16);
            h1 = seed;
            h2 = seed;
            length = 0;
        }
    }


    Murmur3_128HashFunction(int seed)
    {
        this.seed = seed;
    }

    public int bits()
    {
        return 128;
    }

    public Hasher newHasher()
    {
        return new Murmur3_128Hasher(seed);
    }

    public String toString()
    {
        return (new StringBuilder()).append("Hashing.murmur3_128(").append(seed).append(")").toString();
    }

    public boolean equals(Object object)
    {
        if(object instanceof Murmur3_128HashFunction)
        {
            Murmur3_128HashFunction other = (Murmur3_128HashFunction)object;
            return seed == other.seed;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return getClass().hashCode() ^ seed;
    }

    static final HashFunction MURMUR3_128 = new Murmur3_128HashFunction(0);
    static final HashFunction GOOD_FAST_HASH_128;
    private final int seed;
    private static final long serialVersionUID = 0L;

    static 
    {
        GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(Hashing.GOOD_FAST_HASH_SEED);
    }
}
