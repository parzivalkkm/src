// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;

public abstract class LongDigest
    implements ExtendedDigest
{

    protected LongDigest()
    {
        W = new long[80];
        xBuf = new byte[8];
        xBufOff = 0;
        reset();
    }

    protected LongDigest(LongDigest longdigest)
    {
        W = new long[80];
        xBuf = new byte[longdigest.xBuf.length];
        System.arraycopy(longdigest.xBuf, 0, xBuf, 0, longdigest.xBuf.length);
        xBufOff = longdigest.xBufOff;
        byteCount1 = longdigest.byteCount1;
        byteCount2 = longdigest.byteCount2;
        H1 = longdigest.H1;
        H2 = longdigest.H2;
        H3 = longdigest.H3;
        H4 = longdigest.H4;
        H5 = longdigest.H5;
        H6 = longdigest.H6;
        H7 = longdigest.H7;
        H8 = longdigest.H8;
        System.arraycopy(longdigest.W, 0, W, 0, longdigest.W.length);
        wOff = longdigest.wOff;
    }

    public void update(byte byte0)
    {
        xBuf[xBufOff++] = byte0;
        if(xBufOff == xBuf.length)
        {
            processWord(xBuf, 0);
            xBufOff = 0;
        }
        byteCount1++;
    }

    public void update(byte abyte0[], int i, int j)
    {
        for(; xBufOff != 0 && j > 0; j--)
        {
            update(abyte0[i]);
            i++;
        }

        while(j > xBuf.length) 
        {
            processWord(abyte0, i);
            i += xBuf.length;
            j -= xBuf.length;
            byteCount1 += xBuf.length;
        }
        for(; j > 0; j--)
        {
            update(abyte0[i]);
            i++;
        }

    }

    public void finish()
    {
        adjustByteCounts();
        long l = byteCount1 << 3;
        long l1 = byteCount2;
        update((byte)-128);
        while(xBufOff != 0) 
            update((byte)0);
        processLength(l, l1);
        processBlock();
    }

    public void reset()
    {
        byteCount1 = 0L;
        byteCount2 = 0L;
        xBufOff = 0;
        for(int i = 0; i < xBuf.length; i++)
            xBuf[i] = 0;

        wOff = 0;
        for(int j = 0; j != W.length; j++)
            W[j] = 0L;

    }

    public int getByteLength()
    {
        return 128;
    }

    protected void processWord(byte abyte0[], int i)
    {
        W[wOff++] = (long)(abyte0[i] & 0xff) << 56 | (long)(abyte0[i + 1] & 0xff) << 48 | (long)(abyte0[i + 2] & 0xff) << 40 | (long)(abyte0[i + 3] & 0xff) << 32 | (long)(abyte0[i + 4] & 0xff) << 24 | (long)(abyte0[i + 5] & 0xff) << 16 | (long)(abyte0[i + 6] & 0xff) << 8 | (long)(abyte0[i + 7] & 0xff);
        if(wOff == 16)
            processBlock();
    }

    protected void unpackWord(long l, byte abyte0[], int i)
    {
        abyte0[i] = (byte)(int)(l >>> 56);
        abyte0[i + 1] = (byte)(int)(l >>> 48);
        abyte0[i + 2] = (byte)(int)(l >>> 40);
        abyte0[i + 3] = (byte)(int)(l >>> 32);
        abyte0[i + 4] = (byte)(int)(l >>> 24);
        abyte0[i + 5] = (byte)(int)(l >>> 16);
        abyte0[i + 6] = (byte)(int)(l >>> 8);
        abyte0[i + 7] = (byte)(int)l;
    }

    private void adjustByteCounts()
    {
        if(byteCount1 > 0x1fffffffffffffffL)
        {
            byteCount2 += byteCount1 >>> 61;
            byteCount1 &= 0x1fffffffffffffffL;
        }
    }

    protected void processLength(long l, long l1)
    {
        if(wOff > 14)
            processBlock();
        W[14] = l1;
        W[15] = l;
    }

    protected void processBlock()
    {
        adjustByteCounts();
        for(int i = 16; i <= 79; i++)
            W[i] = Sigma1(W[i - 2]) + W[i - 7] + Sigma0(W[i - 15]) + W[i - 16];

        long l = H1;
        long l1 = H2;
        long l2 = H3;
        long l3 = H4;
        long l4 = H5;
        long l5 = H6;
        long l6 = H7;
        long l7 = H8;
        int j = 0;
        for(int k = 0; k < 10; k++)
        {
            l7 += Sum1(l4) + Ch(l4, l5, l6) + K[j] + W[j++];
            l3 += l7;
            l7 += Sum0(l) + Maj(l, l1, l2);
            l6 += Sum1(l3) + Ch(l3, l4, l5) + K[j] + W[j++];
            l2 += l6;
            l6 += Sum0(l7) + Maj(l7, l, l1);
            l5 += Sum1(l2) + Ch(l2, l3, l4) + K[j] + W[j++];
            l1 += l5;
            l5 += Sum0(l6) + Maj(l6, l7, l);
            l4 += Sum1(l1) + Ch(l1, l2, l3) + K[j] + W[j++];
            l += l4;
            l4 += Sum0(l5) + Maj(l5, l6, l7);
            l3 += Sum1(l) + Ch(l, l1, l2) + K[j] + W[j++];
            l7 += l3;
            l3 += Sum0(l4) + Maj(l4, l5, l6);
            l2 += Sum1(l7) + Ch(l7, l, l1) + K[j] + W[j++];
            l6 += l2;
            l2 += Sum0(l3) + Maj(l3, l4, l5);
            l1 += Sum1(l6) + Ch(l6, l7, l) + K[j] + W[j++];
            l5 += l1;
            l1 += Sum0(l2) + Maj(l2, l3, l4);
            l += Sum1(l5) + Ch(l5, l6, l7) + K[j] + W[j++];
            l4 += l;
            l += Sum0(l1) + Maj(l1, l2, l3);
        }

        H1 += l;
        H2 += l1;
        H3 += l2;
        H4 += l3;
        H5 += l4;
        H6 += l5;
        H7 += l6;
        H8 += l7;
        wOff = 0;
        for(int i1 = 0; i1 < 16; i1++)
            W[i1] = 0L;

    }

    private long Ch(long l, long l1, long l2)
    {
        return l & l1 ^ ~l & l2;
    }

    private long Maj(long l, long l1, long l2)
    {
        return l & l1 ^ l & l2 ^ l1 & l2;
    }

    private long Sum0(long l)
    {
        return (l << 36 | l >>> 28) ^ (l << 30 | l >>> 34) ^ (l << 25 | l >>> 39);
    }

    private long Sum1(long l)
    {
        return (l << 50 | l >>> 14) ^ (l << 46 | l >>> 18) ^ (l << 23 | l >>> 41);
    }

    private long Sigma0(long l)
    {
        return (l << 63 | l >>> 1) ^ (l << 56 | l >>> 8) ^ l >>> 7;
    }

    private long Sigma1(long l)
    {
        return (l << 45 | l >>> 19) ^ (l << 3 | l >>> 61) ^ l >>> 6;
    }

    private static final int BYTE_LENGTH = 128;
    private byte xBuf[];
    private int xBufOff;
    private long byteCount1;
    private long byteCount2;
    protected long H1;
    protected long H2;
    protected long H3;
    protected long H4;
    protected long H5;
    protected long H6;
    protected long H7;
    protected long H8;
    private long W[];
    private int wOff;
    static final long K[] = {
        0x428a2f98d728ae22L, 0x7137449123ef65cdL, 0xb5c0fbcfec4d3b2fL, 0xe9b5dba58189dbbcL, 0x3956c25bf348b538L, 0x59f111f1b605d019L, 0x923f82a4af194f9bL, 0xab1c5ed5da6d8118L, 0xd807aa98a3030242L, 0x12835b0145706fbeL, 
        0x243185be4ee4b28cL, 0x550c7dc3d5ffb4e2L, 0x72be5d74f27b896fL, 0x80deb1fe3b1696b1L, 0x9bdc06a725c71235L, 0xc19bf174cf692694L, 0xe49b69c19ef14ad2L, 0xefbe4786384f25e3L, 0xfc19dc68b8cd5b5L, 0x240ca1cc77ac9c65L, 
        0x2de92c6f592b0275L, 0x4a7484aa6ea6e483L, 0x5cb0a9dcbd41fbd4L, 0x76f988da831153b5L, 0x983e5152ee66dfabL, 0xa831c66d2db43210L, 0xb00327c898fb213fL, 0xbf597fc7beef0ee4L, 0xc6e00bf33da88fc2L, 0xd5a79147930aa725L, 
        0x6ca6351e003826fL, 0x142929670a0e6e70L, 0x27b70a8546d22ffcL, 0x2e1b21385c26c926L, 0x4d2c6dfc5ac42aedL, 0x53380d139d95b3dfL, 0x650a73548baf63deL, 0x766a0abb3c77b2a8L, 0x81c2c92e47edaee6L, 0x92722c851482353bL, 
        0xa2bfe8a14cf10364L, 0xa81a664bbc423001L, 0xc24b8b70d0f89791L, 0xc76c51a30654be30L, 0xd192e819d6ef5218L, 0xd69906245565a910L, 0xf40e35855771202aL, 0x106aa07032bbd1b8L, 0x19a4c116b8d2d0c8L, 0x1e376c085141ab53L, 
        0x2748774cdf8eeb99L, 0x34b0bcb5e19b48a8L, 0x391c0cb3c5c95a63L, 0x4ed8aa4ae3418acbL, 0x5b9cca4f7763e373L, 0x682e6ff3d6b2b8a3L, 0x748f82ee5defb2fcL, 0x78a5636f43172f60L, 0x84c87814a1f0ab72L, 0x8cc702081a6439ecL, 
        0x90befffa23631e28L, 0xa4506cebde82bde9L, 0xbef9a3f7b2c67915L, 0xc67178f2e372532bL, 0xca273eceea26619cL, 0xd186b8c721c0c207L, 0xeada7dd6cde0eb1eL, 0xf57d4f7fee6ed178L, 0x6f067aa72176fbaL, 0xa637dc5a2c898a6L, 
        0x113f9804bef90daeL, 0x1b710b35131c471bL, 0x28db77f523047d84L, 0x32caab7b40c72493L, 0x3c9ebe0a15c9bebcL, 0x431d67c49c100d4cL, 0x4cc5d4becb3e42b6L, 0x597f299cfc657e2aL, 0x5fcb6fab3ad6faecL, 0x6c44198c4a475817L
    };

}
