// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SipHashFunction.java

package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.nio.ByteBuffer;

// Referenced classes of package com.google.common.hash:
//            AbstractHashFunction, HashFunction, Hasher, AbstractStreamingHasher, 
//            HashCode

final class SipHashFunction extends AbstractHashFunction
    implements Serializable
{
    private static final class SipHasher extends AbstractStreamingHasher
    {

        protected void process(ByteBuffer buffer)
        {
            b += 8L;
            processM(buffer.getLong());
        }

        protected void processRemaining(ByteBuffer buffer)
        {
            b += buffer.remaining();
            for(int i = 0; buffer.hasRemaining(); i += 8)
                finalM ^= ((long)buffer.get() & 255L) << i;

        }

        public HashCode makeHash()
        {
            finalM ^= b << 56;
            processM(finalM);
            v2 ^= 255L;
            sipRound(d);
            return HashCode.fromLong(v0 ^ v1 ^ v2 ^ v3);
        }

        private void processM(long m)
        {
            v3 ^= m;
            sipRound(c);
            v0 ^= m;
        }

        private void sipRound(int iterations)
        {
            for(int i = 0; i < iterations; i++)
            {
                v0 += v1;
                v2 += v3;
                v1 = Long.rotateLeft(v1, 13);
                v3 = Long.rotateLeft(v3, 16);
                v1 ^= v0;
                v3 ^= v2;
                v0 = Long.rotateLeft(v0, 32);
                v2 += v1;
                v0 += v3;
                v1 = Long.rotateLeft(v1, 17);
                v3 = Long.rotateLeft(v3, 21);
                v1 ^= v2;
                v3 ^= v0;
                v2 = Long.rotateLeft(v2, 32);
            }

        }

        private static final int CHUNK_SIZE = 8;
        private final int c;
        private final int d;
        private long v0;
        private long v1;
        private long v2;
        private long v3;
        private long b;
        private long finalM;

        SipHasher(int c, int d, long k0, long k1)
        {
            super(8);
            v0 = 0x736f6d6570736575L;
            v1 = 0x646f72616e646f6dL;
            v2 = 0x6c7967656e657261L;
            v3 = 0x7465646279746573L;
            b = 0L;
            finalM = 0L;
            this.c = c;
            this.d = d;
            v0 ^= k0;
            v1 ^= k1;
            v2 ^= k0;
            v3 ^= k1;
        }
    }


    SipHashFunction(int c, int d, long k0, long k1)
    {
        Preconditions.checkArgument(c > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", c);
        Preconditions.checkArgument(d > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", d);
        this.c = c;
        this.d = d;
        this.k0 = k0;
        this.k1 = k1;
    }

    public int bits()
    {
        return 64;
    }

    public Hasher newHasher()
    {
        return new SipHasher(c, d, k0, k1);
    }

    public String toString()
    {
        return (new StringBuilder()).append("Hashing.sipHash").append(c).append("").append(d).append("(").append(k0).append(", ").append(k1).append(")").toString();
    }

    public boolean equals(Object object)
    {
        if(object instanceof SipHashFunction)
        {
            SipHashFunction other = (SipHashFunction)object;
            return c == other.c && d == other.d && k0 == other.k0 && k1 == other.k1;
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return (int)((long)(getClass().hashCode() ^ c ^ d) ^ k0 ^ k1);
    }

    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 0x706050403020100L, 0xf0e0d0c0b0a0908L);
    private final int c;
    private final int d;
    private final long k0;
    private final long k1;
    private static final long serialVersionUID = 0L;

}
