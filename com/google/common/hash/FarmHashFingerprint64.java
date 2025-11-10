// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FarmHashFingerprint64.java

package com.google.common.hash;

import com.google.common.base.Preconditions;

// Referenced classes of package com.google.common.hash:
//            AbstractNonStreamingHashFunction, HashCode, LittleEndianByteArray, HashFunction

final class FarmHashFingerprint64 extends AbstractNonStreamingHashFunction
{

    FarmHashFingerprint64()
    {
    }

    public HashCode hashBytes(byte input[], int off, int len)
    {
        Preconditions.checkPositionIndexes(off, off + len, input.length);
        return HashCode.fromLong(fingerprint(input, off, len));
    }

    public int bits()
    {
        return 64;
    }

    public String toString()
    {
        return "Hashing.farmHashFingerprint64()";
    }

    static long fingerprint(byte bytes[], int offset, int length)
    {
        if(length <= 32)
            if(length <= 16)
                return hashLength0to16(bytes, offset, length);
            else
                return hashLength17to32(bytes, offset, length);
        if(length <= 64)
            return hashLength33To64(bytes, offset, length);
        else
            return hashLength65Plus(bytes, offset, length);
    }

    private static long shiftMix(long val)
    {
        return val ^ val >>> 47;
    }

    private static long hashLength16(long u, long v, long mul)
    {
        long a = (u ^ v) * mul;
        a ^= a >>> 47;
        long b = (v ^ a) * mul;
        b ^= b >>> 47;
        b *= mul;
        return b;
    }

    private static void weakHashLength32WithSeeds(byte bytes[], int offset, long seedA, long seedB, long output[])
    {
        long part1 = LittleEndianByteArray.load64(bytes, offset);
        long part2 = LittleEndianByteArray.load64(bytes, offset + 8);
        long part3 = LittleEndianByteArray.load64(bytes, offset + 16);
        long part4 = LittleEndianByteArray.load64(bytes, offset + 24);
        seedA += part1;
        seedB = Long.rotateRight(seedB + seedA + part4, 21);
        long c = seedA;
        seedA += part2;
        seedA += part3;
        seedB += Long.rotateRight(seedA, 44);
        output[0] = seedA + part4;
        output[1] = seedB + c;
    }

    private static long hashLength0to16(byte bytes[], int offset, int length)
    {
        if(length >= 8)
        {
            long mul = 0x9ae16a3b2f90404fL + (long)(length * 2);
            long a = LittleEndianByteArray.load64(bytes, offset) + 0x9ae16a3b2f90404fL;
            long b = LittleEndianByteArray.load64(bytes, (offset + length) - 8);
            long c = Long.rotateRight(b, 37) * mul + a;
            long d = (Long.rotateRight(a, 25) + b) * mul;
            return hashLength16(c, d, mul);
        }
        if(length >= 4)
        {
            long mul = 0x9ae16a3b2f90404fL + (long)(length * 2);
            long a = (long)LittleEndianByteArray.load32(bytes, offset) & 0xffffffffL;
            return hashLength16((long)length + (a << 3), (long)LittleEndianByteArray.load32(bytes, (offset + length) - 4) & 0xffffffffL, mul);
        }
        if(length > 0)
        {
            byte a = bytes[offset];
            byte b = bytes[offset + (length >> 1)];
            byte c = bytes[offset + (length - 1)];
            int y = (a & 0xff) + ((b & 0xff) << 8);
            int z = length + ((c & 0xff) << 2);
            return shiftMix((long)y * 0x9ae16a3b2f90404fL ^ (long)z * 0xc3a5c85c97cb3127L) * 0x9ae16a3b2f90404fL;
        } else
        {
            return 0x9ae16a3b2f90404fL;
        }
    }

    private static long hashLength17to32(byte bytes[], int offset, int length)
    {
        long mul = 0x9ae16a3b2f90404fL + (long)(length * 2);
        long a = LittleEndianByteArray.load64(bytes, offset) * 0xb492b66fbe98f273L;
        long b = LittleEndianByteArray.load64(bytes, offset + 8);
        long c = LittleEndianByteArray.load64(bytes, (offset + length) - 8) * mul;
        long d = LittleEndianByteArray.load64(bytes, (offset + length) - 16) * 0x9ae16a3b2f90404fL;
        return hashLength16(Long.rotateRight(a + b, 43) + Long.rotateRight(c, 30) + d, a + Long.rotateRight(b + 0x9ae16a3b2f90404fL, 18) + c, mul);
    }

    private static long hashLength33To64(byte bytes[], int offset, int length)
    {
        long mul = 0x9ae16a3b2f90404fL + (long)(length * 2);
        long a = LittleEndianByteArray.load64(bytes, offset) * 0x9ae16a3b2f90404fL;
        long b = LittleEndianByteArray.load64(bytes, offset + 8);
        long c = LittleEndianByteArray.load64(bytes, (offset + length) - 8) * mul;
        long d = LittleEndianByteArray.load64(bytes, (offset + length) - 16) * 0x9ae16a3b2f90404fL;
        long y = Long.rotateRight(a + b, 43) + Long.rotateRight(c, 30) + d;
        long z = hashLength16(y, a + Long.rotateRight(b + 0x9ae16a3b2f90404fL, 18) + c, mul);
        long e = LittleEndianByteArray.load64(bytes, offset + 16) * mul;
        long f = LittleEndianByteArray.load64(bytes, offset + 24);
        long g = (y + LittleEndianByteArray.load64(bytes, (offset + length) - 32)) * mul;
        long h = (z + LittleEndianByteArray.load64(bytes, (offset + length) - 24)) * mul;
        return hashLength16(Long.rotateRight(e + f, 43) + Long.rotateRight(g, 30) + h, e + Long.rotateRight(f + a, 18) + g, mul);
    }

    private static long hashLength65Plus(byte bytes[], int offset, int length)
    {
        int seed = 81;
        long x = 81L;
        long y = 0x226bb95b4e64b6d4L;
        long z = shiftMix(y * 0x9ae16a3b2f90404fL + 113L) * 0x9ae16a3b2f90404fL;
        long v[] = new long[2];
        long w[] = new long[2];
        x = x * 0x9ae16a3b2f90404fL + LittleEndianByteArray.load64(bytes, offset);
        int end = offset + ((length - 1) / 64) * 64;
        int last64offset = (end + (length - 1 & 0x3f)) - 63;
        do
        {
            x = Long.rotateRight(x + y + v[0] + LittleEndianByteArray.load64(bytes, offset + 8), 37) * 0xb492b66fbe98f273L;
            y = Long.rotateRight(y + v[1] + LittleEndianByteArray.load64(bytes, offset + 48), 42) * 0xb492b66fbe98f273L;
            x ^= w[1];
            y += v[0] + LittleEndianByteArray.load64(bytes, offset + 40);
            z = Long.rotateRight(z + w[0], 33) * 0xb492b66fbe98f273L;
            weakHashLength32WithSeeds(bytes, offset, v[1] * 0xb492b66fbe98f273L, x + w[0], v);
            weakHashLength32WithSeeds(bytes, offset + 32, z + w[1], y + LittleEndianByteArray.load64(bytes, offset + 16), w);
            long tmp = x;
            x = z;
            z = tmp;
        } while((offset += 64) != end);
        long mul = 0xb492b66fbe98f273L + ((z & 255L) << 1);
        offset = last64offset;
        w[0] += length - 1 & 0x3f;
        v[0] += w[0];
        w[0] += v[0];
        x = Long.rotateRight(x + y + v[0] + LittleEndianByteArray.load64(bytes, offset + 8), 37) * mul;
        y = Long.rotateRight(y + v[1] + LittleEndianByteArray.load64(bytes, offset + 48), 42) * mul;
        x ^= w[1] * 9L;
        y += v[0] * 9L + LittleEndianByteArray.load64(bytes, offset + 40);
        z = Long.rotateRight(z + w[0], 33) * mul;
        weakHashLength32WithSeeds(bytes, offset, v[1] * mul, x + w[0], v);
        weakHashLength32WithSeeds(bytes, offset + 32, z + w[1], y + LittleEndianByteArray.load64(bytes, offset + 16), w);
        return hashLength16(hashLength16(v[0], w[0], mul) + shiftMix(y) * 0xc3a5c85c97cb3127L + x, hashLength16(v[1], w[1], mul) + z, mul);
    }

    static final HashFunction FARMHASH_FINGERPRINT_64 = new FarmHashFingerprint64();
    private static final long K0 = 0xc3a5c85c97cb3127L;
    private static final long K1 = 0xb492b66fbe98f273L;
    private static final long K2 = 0x9ae16a3b2f90404fL;

}
