// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Murmur3_32HashFunction.java

package com.google.common.hash;

import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.primitives.*;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

// Referenced classes of package com.google.common.hash:
//            AbstractHashFunction, HashCode, Hashing, HashFunction, 
//            Hasher, AbstractHasher, PrimitiveSink

final class Murmur3_32HashFunction extends AbstractHashFunction
    implements Serializable
{
    private static final class Murmur3_32Hasher extends AbstractHasher
    {

        private void update(int nBytes, long update)
        {
            buffer |= (update & 0xffffffffL) << shift;
            shift += nBytes * 8;
            length += nBytes;
            if(shift >= 32)
            {
                h1 = Murmur3_32HashFunction.mixH1(h1, Murmur3_32HashFunction.mixK1((int)buffer));
                buffer >>>= 32;
                shift -= 32;
            }
        }

        public Hasher putByte(byte b)
        {
            update(1, b & 0xff);
            return this;
        }

        public Hasher putBytes(byte bytes[], int off, int len)
        {
            Preconditions.checkPositionIndexes(off, off + len, bytes.length);
            int i;
            for(i = 0; i + 4 <= len; i += 4)
                update(4, Murmur3_32HashFunction.getIntLittleEndian(bytes, off + i));

            for(; i < len; i++)
                putByte(bytes[off + i]);

            return this;
        }

        public Hasher putBytes(ByteBuffer buffer)
        {
            ByteOrder bo = buffer.order();
            buffer.order(ByteOrder.LITTLE_ENDIAN);
            for(; buffer.remaining() >= 4; putInt(buffer.getInt()));
            for(; buffer.hasRemaining(); putByte(buffer.get()));
            buffer.order(bo);
            return this;
        }

        public Hasher putInt(int i)
        {
            update(4, i);
            return this;
        }

        public Hasher putLong(long l)
        {
            update(4, (int)l);
            update(4, l >>> 32);
            return this;
        }

        public Hasher putChar(char c)
        {
            update(2, c);
            return this;
        }

        public Hasher putString(CharSequence input, Charset charset)
        {
            if(Charsets.UTF_8.equals(charset))
            {
                int utf16Length = input.length();
                int i = 0;
                do
                {
                    if(i + 4 > utf16Length)
                        break;
                    char c0 = input.charAt(i);
                    char c1 = input.charAt(i + 1);
                    char c2 = input.charAt(i + 2);
                    char c3 = input.charAt(i + 3);
                    if(c0 >= '\200' || c1 >= '\200' || c2 >= '\200' || c3 >= '\200')
                        break;
                    update(4, c0 | c1 << 8 | c2 << 16 | c3 << 24);
                    i += 4;
                } while(true);
                for(; i < utf16Length; i++)
                {
                    char c = input.charAt(i);
                    if(c < '\200')
                    {
                        update(1, c);
                        continue;
                    }
                    if(c < '\u0800')
                    {
                        update(2, Murmur3_32HashFunction.charToTwoUtf8Bytes(c));
                        continue;
                    }
                    if(c < '\uD800' || c > '\uDFFF')
                    {
                        update(3, Murmur3_32HashFunction.charToThreeUtf8Bytes(c));
                        continue;
                    }
                    int codePoint = Character.codePointAt(input, i);
                    if(codePoint == c)
                    {
                        putBytes(input.subSequence(i, utf16Length).toString().getBytes(charset));
                        return this;
                    }
                    i++;
                    update(4, Murmur3_32HashFunction.codePointToFourUtf8Bytes(codePoint));
                }

                return this;
            } else
            {
                return super.putString(input, charset);
            }
        }

        public HashCode hash()
        {
            Preconditions.checkState(!isDone);
            isDone = true;
            h1 ^= Murmur3_32HashFunction.mixK1((int)buffer);
            return Murmur3_32HashFunction.fmix(h1, length);
        }

        public volatile PrimitiveSink putString(CharSequence charsequence, Charset charset)
        {
            return putString(charsequence, charset);
        }

        public volatile PrimitiveSink putChar(char c)
        {
            return putChar(c);
        }

        public volatile PrimitiveSink putLong(long l)
        {
            return putLong(l);
        }

        public volatile PrimitiveSink putInt(int i)
        {
            return putInt(i);
        }

        public volatile PrimitiveSink putBytes(ByteBuffer bytebuffer)
        {
            return putBytes(bytebuffer);
        }

        public volatile PrimitiveSink putBytes(byte abyte0[], int i, int j)
        {
            return putBytes(abyte0, i, j);
        }

        public volatile PrimitiveSink putByte(byte byte0)
        {
            return putByte(byte0);
        }

        private int h1;
        private long buffer;
        private int shift;
        private int length;
        private boolean isDone;

        Murmur3_32Hasher(int seed)
        {
            h1 = seed;
            length = 0;
            isDone = false;
        }
    }


    Murmur3_32HashFunction(int seed)
    {
        this.seed = seed;
    }

    public int bits()
    {
        return 32;
    }

    public Hasher newHasher()
    {
        return new Murmur3_32Hasher(seed);
    }

    public String toString()
    {
        return (new StringBuilder()).append("Hashing.murmur3_32(").append(seed).append(")").toString();
    }

    public boolean equals(Object object)
    {
        if(object instanceof Murmur3_32HashFunction)
        {
            Murmur3_32HashFunction other = (Murmur3_32HashFunction)object;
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

    public HashCode hashInt(int input)
    {
        int k1 = mixK1(input);
        int h1 = mixH1(seed, k1);
        return fmix(h1, 4);
    }

    public HashCode hashLong(long input)
    {
        int low = (int)input;
        int high = (int)(input >>> 32);
        int k1 = mixK1(low);
        int h1 = mixH1(seed, k1);
        k1 = mixK1(high);
        h1 = mixH1(h1, k1);
        return fmix(h1, 8);
    }

    public HashCode hashUnencodedChars(CharSequence input)
    {
        int h1 = seed;
        for(int i = 1; i < input.length(); i += 2)
        {
            int k1 = input.charAt(i - 1) | input.charAt(i) << 16;
            k1 = mixK1(k1);
            h1 = mixH1(h1, k1);
        }

        if((input.length() & 1) == 1)
        {
            int k1 = input.charAt(input.length() - 1);
            k1 = mixK1(k1);
            h1 ^= k1;
        }
        return fmix(h1, 2 * input.length());
    }

    public HashCode hashString(CharSequence input, Charset charset)
    {
        if(Charsets.UTF_8.equals(charset))
        {
            int utf16Length = input.length();
            int h1 = seed;
            int i = 0;
            int len = 0;
            do
            {
                if(i + 4 > utf16Length)
                    break;
                char c0 = input.charAt(i);
                char c1 = input.charAt(i + 1);
                char c2 = input.charAt(i + 2);
                char c3 = input.charAt(i + 3);
                if(c0 >= '\200' || c1 >= '\200' || c2 >= '\200' || c3 >= '\200')
                    break;
                int k1 = c0 | c1 << 8 | c2 << 16 | c3 << 24;
                k1 = mixK1(k1);
                h1 = mixH1(h1, k1);
                i += 4;
                len += 4;
            } while(true);
            long buffer = 0L;
            int shift = 0;
            for(; i < utf16Length; i++)
            {
                char c = input.charAt(i);
                if(c < '\200')
                {
                    buffer |= (long)c << shift;
                    shift += 8;
                    len++;
                } else
                if(c < '\u0800')
                {
                    buffer |= charToTwoUtf8Bytes(c) << shift;
                    shift += 16;
                    len += 2;
                } else
                if(c < '\uD800' || c > '\uDFFF')
                {
                    buffer |= charToThreeUtf8Bytes(c) << shift;
                    shift += 24;
                    len += 3;
                } else
                {
                    int codePoint = Character.codePointAt(input, i);
                    if(codePoint == c)
                        return hashBytes(input.toString().getBytes(charset));
                    i++;
                    buffer |= codePointToFourUtf8Bytes(codePoint) << shift;
                    len += 4;
                }
                if(shift >= 32)
                {
                    int k1 = mixK1((int)buffer);
                    h1 = mixH1(h1, k1);
                    buffer >>>= 32;
                    shift -= 32;
                }
            }

            int k1 = mixK1((int)buffer);
            h1 ^= k1;
            return fmix(h1, len);
        } else
        {
            return hashBytes(input.toString().getBytes(charset));
        }
    }

    public HashCode hashBytes(byte input[], int off, int len)
    {
        Preconditions.checkPositionIndexes(off, off + len, input.length);
        int h1 = seed;
        int i;
        int k1;
        for(i = 0; i + 4 <= len; i += 4)
        {
            k1 = mixK1(getIntLittleEndian(input, off + i));
            h1 = mixH1(h1, k1);
        }

        k1 = 0;
        for(int shift = 0; i < len; shift += 8)
        {
            k1 ^= UnsignedBytes.toInt(input[off + i]) << shift;
            i++;
        }

        h1 ^= mixK1(k1);
        return fmix(h1, len);
    }

    private static int getIntLittleEndian(byte input[], int offset)
    {
        return Ints.fromBytes(input[offset + 3], input[offset + 2], input[offset + 1], input[offset]);
    }

    private static int mixK1(int k1)
    {
        k1 *= 0xcc9e2d51;
        k1 = Integer.rotateLeft(k1, 15);
        k1 *= 0x1b873593;
        return k1;
    }

    private static int mixH1(int h1, int k1)
    {
        h1 ^= k1;
        h1 = Integer.rotateLeft(h1, 13);
        h1 = h1 * 5 + 0xe6546b64;
        return h1;
    }

    private static HashCode fmix(int h1, int length)
    {
        h1 ^= length;
        h1 ^= h1 >>> 16;
        h1 *= 0x85ebca6b;
        h1 ^= h1 >>> 13;
        h1 *= 0xc2b2ae35;
        h1 ^= h1 >>> 16;
        return HashCode.fromInt(h1);
    }

    private static long codePointToFourUtf8Bytes(int codePoint)
    {
        return (240L | (long)(codePoint >>> 18)) & 255L | (128L | (long)(0x3f & codePoint >>> 12)) << 8 | (128L | (long)(0x3f & codePoint >>> 6)) << 16 | (128L | (long)(0x3f & codePoint)) << 24;
    }

    private static long charToThreeUtf8Bytes(char c)
    {
        return (long)((0x1e0 | c >>> 12) & 0xff | (0x80 | 0x3f & c >>> 6) << 8 | (0x80 | 0x3f & c) << 16);
    }

    private static long charToTwoUtf8Bytes(char c)
    {
        return (long)((0x3c0 | c >>> 6) & 0xff | (0x80 | 0x3f & c) << 8);
    }

    static final HashFunction MURMUR3_32 = new Murmur3_32HashFunction(0);
    static final HashFunction GOOD_FAST_HASH_32;
    private static final int CHUNK_SIZE = 4;
    private static final int C1 = 0xcc9e2d51;
    private static final int C2 = 0x1b873593;
    private final int seed;
    private static final long serialVersionUID = 0L;

    static 
    {
        GOOD_FAST_HASH_32 = new Murmur3_32HashFunction(Hashing.GOOD_FAST_HASH_SEED);
    }







}
