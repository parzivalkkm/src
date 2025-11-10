// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;


// Referenced classes of package org.bouncycastle.crypto.digests:
//            GeneralDigest

public class RIPEMD128Digest extends GeneralDigest
{

    public RIPEMD128Digest()
    {
        X = new int[16];
        reset();
    }

    public RIPEMD128Digest(RIPEMD128Digest ripemd128digest)
    {
        super(ripemd128digest);
        X = new int[16];
        H0 = ripemd128digest.H0;
        H1 = ripemd128digest.H1;
        H2 = ripemd128digest.H2;
        H3 = ripemd128digest.H3;
        System.arraycopy(ripemd128digest.X, 0, X, 0, ripemd128digest.X.length);
        xOff = ripemd128digest.xOff;
    }

    public String getAlgorithmName()
    {
        return "RIPEMD128";
    }

    public int getDigestSize()
    {
        return 16;
    }

    protected void processWord(byte abyte0[], int i)
    {
        X[xOff++] = abyte0[i] & 0xff | (abyte0[i + 1] & 0xff) << 8 | (abyte0[i + 2] & 0xff) << 16 | (abyte0[i + 3] & 0xff) << 24;
        if(xOff == 16)
            processBlock();
    }

    protected void processLength(long l)
    {
        if(xOff > 14)
            processBlock();
        X[14] = (int)(l & -1L);
        X[15] = (int)(l >>> 32);
    }

    private void unpackWord(int i, byte abyte0[], int j)
    {
        abyte0[j] = (byte)i;
        abyte0[j + 1] = (byte)(i >>> 8);
        abyte0[j + 2] = (byte)(i >>> 16);
        abyte0[j + 3] = (byte)(i >>> 24);
    }

    public int doFinal(byte abyte0[], int i)
    {
        finish();
        unpackWord(H0, abyte0, i);
        unpackWord(H1, abyte0, i + 4);
        unpackWord(H2, abyte0, i + 8);
        unpackWord(H3, abyte0, i + 12);
        reset();
        return 16;
    }

    public void reset()
    {
        super.reset();
        H0 = 0x67452301;
        H1 = 0xefcdab89;
        H2 = 0x98badcfe;
        H3 = 0x10325476;
        xOff = 0;
        for(int i = 0; i != X.length; i++)
            X[i] = 0;

    }

    private final int RL(int i, int j)
    {
        return i << j | i >>> 32 - j;
    }

    private final int f1(int i, int j, int k)
    {
        return i ^ j ^ k;
    }

    private final int f2(int i, int j, int k)
    {
        return i & j | ~i & k;
    }

    private final int f3(int i, int j, int k)
    {
        return (i | ~j) ^ k;
    }

    private final int f4(int i, int j, int k)
    {
        return i & k | j & ~k;
    }

    private final int F1(int i, int j, int k, int l, int i1, int j1)
    {
        return RL(i + f1(j, k, l) + i1, j1);
    }

    private final int F2(int i, int j, int k, int l, int i1, int j1)
    {
        return RL(i + f2(j, k, l) + i1 + 0x5a827999, j1);
    }

    private final int F3(int i, int j, int k, int l, int i1, int j1)
    {
        return RL(i + f3(j, k, l) + i1 + 0x6ed9eba1, j1);
    }

    private final int F4(int i, int j, int k, int l, int i1, int j1)
    {
        return RL(i + f4(j, k, l) + i1 + 0x8f1bbcdc, j1);
    }

    private final int FF1(int i, int j, int k, int l, int i1, int j1)
    {
        return RL(i + f1(j, k, l) + i1, j1);
    }

    private final int FF2(int i, int j, int k, int l, int i1, int j1)
    {
        return RL(i + f2(j, k, l) + i1 + 0x6d703ef3, j1);
    }

    private final int FF3(int i, int j, int k, int l, int i1, int j1)
    {
        return RL(i + f3(j, k, l) + i1 + 0x5c4dd124, j1);
    }

    private final int FF4(int i, int j, int k, int l, int i1, int j1)
    {
        return RL(i + f4(j, k, l) + i1 + 0x50a28be6, j1);
    }

    protected void processBlock()
    {
        int j;
        int i = j = H0;
        int l;
        int k = l = H1;
        int j1;
        int i1 = j1 = H2;
        int l1;
        int k1 = l1 = H3;
        i = F1(i, k, i1, k1, X[0], 11);
        k1 = F1(k1, i, k, i1, X[1], 14);
        i1 = F1(i1, k1, i, k, X[2], 15);
        k = F1(k, i1, k1, i, X[3], 12);
        i = F1(i, k, i1, k1, X[4], 5);
        k1 = F1(k1, i, k, i1, X[5], 8);
        i1 = F1(i1, k1, i, k, X[6], 7);
        k = F1(k, i1, k1, i, X[7], 9);
        i = F1(i, k, i1, k1, X[8], 11);
        k1 = F1(k1, i, k, i1, X[9], 13);
        i1 = F1(i1, k1, i, k, X[10], 14);
        k = F1(k, i1, k1, i, X[11], 15);
        i = F1(i, k, i1, k1, X[12], 6);
        k1 = F1(k1, i, k, i1, X[13], 7);
        i1 = F1(i1, k1, i, k, X[14], 9);
        k = F1(k, i1, k1, i, X[15], 8);
        i = F2(i, k, i1, k1, X[7], 7);
        k1 = F2(k1, i, k, i1, X[4], 6);
        i1 = F2(i1, k1, i, k, X[13], 8);
        k = F2(k, i1, k1, i, X[1], 13);
        i = F2(i, k, i1, k1, X[10], 11);
        k1 = F2(k1, i, k, i1, X[6], 9);
        i1 = F2(i1, k1, i, k, X[15], 7);
        k = F2(k, i1, k1, i, X[3], 15);
        i = F2(i, k, i1, k1, X[12], 7);
        k1 = F2(k1, i, k, i1, X[0], 12);
        i1 = F2(i1, k1, i, k, X[9], 15);
        k = F2(k, i1, k1, i, X[5], 9);
        i = F2(i, k, i1, k1, X[2], 11);
        k1 = F2(k1, i, k, i1, X[14], 7);
        i1 = F2(i1, k1, i, k, X[11], 13);
        k = F2(k, i1, k1, i, X[8], 12);
        i = F3(i, k, i1, k1, X[3], 11);
        k1 = F3(k1, i, k, i1, X[10], 13);
        i1 = F3(i1, k1, i, k, X[14], 6);
        k = F3(k, i1, k1, i, X[4], 7);
        i = F3(i, k, i1, k1, X[9], 14);
        k1 = F3(k1, i, k, i1, X[15], 9);
        i1 = F3(i1, k1, i, k, X[8], 13);
        k = F3(k, i1, k1, i, X[1], 15);
        i = F3(i, k, i1, k1, X[2], 14);
        k1 = F3(k1, i, k, i1, X[7], 8);
        i1 = F3(i1, k1, i, k, X[0], 13);
        k = F3(k, i1, k1, i, X[6], 6);
        i = F3(i, k, i1, k1, X[13], 5);
        k1 = F3(k1, i, k, i1, X[11], 12);
        i1 = F3(i1, k1, i, k, X[5], 7);
        k = F3(k, i1, k1, i, X[12], 5);
        i = F4(i, k, i1, k1, X[1], 11);
        k1 = F4(k1, i, k, i1, X[9], 12);
        i1 = F4(i1, k1, i, k, X[11], 14);
        k = F4(k, i1, k1, i, X[10], 15);
        i = F4(i, k, i1, k1, X[0], 14);
        k1 = F4(k1, i, k, i1, X[8], 15);
        i1 = F4(i1, k1, i, k, X[12], 9);
        k = F4(k, i1, k1, i, X[4], 8);
        i = F4(i, k, i1, k1, X[13], 9);
        k1 = F4(k1, i, k, i1, X[3], 14);
        i1 = F4(i1, k1, i, k, X[7], 5);
        k = F4(k, i1, k1, i, X[15], 6);
        i = F4(i, k, i1, k1, X[14], 8);
        k1 = F4(k1, i, k, i1, X[5], 6);
        i1 = F4(i1, k1, i, k, X[6], 5);
        k = F4(k, i1, k1, i, X[2], 12);
        j = FF4(j, l, j1, l1, X[5], 8);
        l1 = FF4(l1, j, l, j1, X[14], 9);
        j1 = FF4(j1, l1, j, l, X[7], 9);
        l = FF4(l, j1, l1, j, X[0], 11);
        j = FF4(j, l, j1, l1, X[9], 13);
        l1 = FF4(l1, j, l, j1, X[2], 15);
        j1 = FF4(j1, l1, j, l, X[11], 15);
        l = FF4(l, j1, l1, j, X[4], 5);
        j = FF4(j, l, j1, l1, X[13], 7);
        l1 = FF4(l1, j, l, j1, X[6], 7);
        j1 = FF4(j1, l1, j, l, X[15], 8);
        l = FF4(l, j1, l1, j, X[8], 11);
        j = FF4(j, l, j1, l1, X[1], 14);
        l1 = FF4(l1, j, l, j1, X[10], 14);
        j1 = FF4(j1, l1, j, l, X[3], 12);
        l = FF4(l, j1, l1, j, X[12], 6);
        j = FF3(j, l, j1, l1, X[6], 9);
        l1 = FF3(l1, j, l, j1, X[11], 13);
        j1 = FF3(j1, l1, j, l, X[3], 15);
        l = FF3(l, j1, l1, j, X[7], 7);
        j = FF3(j, l, j1, l1, X[0], 12);
        l1 = FF3(l1, j, l, j1, X[13], 8);
        j1 = FF3(j1, l1, j, l, X[5], 9);
        l = FF3(l, j1, l1, j, X[10], 11);
        j = FF3(j, l, j1, l1, X[14], 7);
        l1 = FF3(l1, j, l, j1, X[15], 7);
        j1 = FF3(j1, l1, j, l, X[8], 12);
        l = FF3(l, j1, l1, j, X[12], 7);
        j = FF3(j, l, j1, l1, X[4], 6);
        l1 = FF3(l1, j, l, j1, X[9], 15);
        j1 = FF3(j1, l1, j, l, X[1], 13);
        l = FF3(l, j1, l1, j, X[2], 11);
        j = FF2(j, l, j1, l1, X[15], 9);
        l1 = FF2(l1, j, l, j1, X[5], 7);
        j1 = FF2(j1, l1, j, l, X[1], 15);
        l = FF2(l, j1, l1, j, X[3], 11);
        j = FF2(j, l, j1, l1, X[7], 8);
        l1 = FF2(l1, j, l, j1, X[14], 6);
        j1 = FF2(j1, l1, j, l, X[6], 6);
        l = FF2(l, j1, l1, j, X[9], 14);
        j = FF2(j, l, j1, l1, X[11], 12);
        l1 = FF2(l1, j, l, j1, X[8], 13);
        j1 = FF2(j1, l1, j, l, X[12], 5);
        l = FF2(l, j1, l1, j, X[2], 14);
        j = FF2(j, l, j1, l1, X[10], 13);
        l1 = FF2(l1, j, l, j1, X[0], 13);
        j1 = FF2(j1, l1, j, l, X[4], 7);
        l = FF2(l, j1, l1, j, X[13], 5);
        j = FF1(j, l, j1, l1, X[8], 15);
        l1 = FF1(l1, j, l, j1, X[6], 5);
        j1 = FF1(j1, l1, j, l, X[4], 8);
        l = FF1(l, j1, l1, j, X[1], 11);
        j = FF1(j, l, j1, l1, X[3], 14);
        l1 = FF1(l1, j, l, j1, X[11], 14);
        j1 = FF1(j1, l1, j, l, X[15], 6);
        l = FF1(l, j1, l1, j, X[0], 14);
        j = FF1(j, l, j1, l1, X[5], 6);
        l1 = FF1(l1, j, l, j1, X[12], 9);
        j1 = FF1(j1, l1, j, l, X[2], 12);
        l = FF1(l, j1, l1, j, X[13], 9);
        j = FF1(j, l, j1, l1, X[9], 12);
        l1 = FF1(l1, j, l, j1, X[7], 5);
        j1 = FF1(j1, l1, j, l, X[10], 15);
        l = FF1(l, j1, l1, j, X[14], 8);
        l1 += i1 + H1;
        H1 = H2 + k1 + j;
        H2 = H3 + i + l;
        H3 = H0 + k + j1;
        H0 = l1;
        xOff = 0;
        for(int i2 = 0; i2 != X.length; i2++)
            X[i2] = 0;

    }

    private static final int DIGEST_LENGTH = 16;
    private int H0;
    private int H1;
    private int H2;
    private int H3;
    private int X[];
    private int xOff;
}
