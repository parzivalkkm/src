// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;


// Referenced classes of package org.bouncycastle.crypto.digests:
//            GeneralDigest

public class RIPEMD320Digest extends GeneralDigest
{

    public RIPEMD320Digest()
    {
        X = new int[16];
        reset();
    }

    public RIPEMD320Digest(RIPEMD320Digest ripemd320digest)
    {
        super(ripemd320digest);
        X = new int[16];
        H0 = ripemd320digest.H0;
        H1 = ripemd320digest.H1;
        H2 = ripemd320digest.H2;
        H3 = ripemd320digest.H3;
        H4 = ripemd320digest.H4;
        H5 = ripemd320digest.H5;
        H6 = ripemd320digest.H6;
        H7 = ripemd320digest.H7;
        H8 = ripemd320digest.H8;
        H9 = ripemd320digest.H9;
        System.arraycopy(ripemd320digest.X, 0, X, 0, ripemd320digest.X.length);
        xOff = ripemd320digest.xOff;
    }

    public String getAlgorithmName()
    {
        return "RIPEMD320";
    }

    public int getDigestSize()
    {
        return 40;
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
        unpackWord(H4, abyte0, i + 16);
        unpackWord(H5, abyte0, i + 20);
        unpackWord(H6, abyte0, i + 24);
        unpackWord(H7, abyte0, i + 28);
        unpackWord(H8, abyte0, i + 32);
        unpackWord(H9, abyte0, i + 36);
        reset();
        return 40;
    }

    public void reset()
    {
        super.reset();
        H0 = 0x67452301;
        H1 = 0xefcdab89;
        H2 = 0x98badcfe;
        H3 = 0x10325476;
        H4 = 0xc3d2e1f0;
        H5 = 0x76543210;
        H6 = 0xfedcba98;
        H7 = 0x89abcdef;
        H8 = 0x1234567;
        H9 = 0x3c2d1e0f;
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

    private final int f5(int i, int j, int k)
    {
        return i ^ (j | ~k);
    }

    protected void processBlock()
    {
        int i = H0;
        int k = H1;
        int i1 = H2;
        int k1 = H3;
        int i2 = H4;
        int j = H5;
        int l = H6;
        int j1 = H7;
        int l1 = H8;
        int j2 = H9;
        i = RL(i + f1(k, i1, k1) + X[0], 11) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f1(i, k, i1) + X[1], 14) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f1(i2, i, k) + X[2], 15) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f1(k1, i2, i) + X[3], 12) + k;
        i2 = RL(i2, 10);
        k = RL(k + f1(i1, k1, i2) + X[4], 5) + i;
        k1 = RL(k1, 10);
        i = RL(i + f1(k, i1, k1) + X[5], 8) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f1(i, k, i1) + X[6], 7) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f1(i2, i, k) + X[7], 9) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f1(k1, i2, i) + X[8], 11) + k;
        i2 = RL(i2, 10);
        k = RL(k + f1(i1, k1, i2) + X[9], 13) + i;
        k1 = RL(k1, 10);
        i = RL(i + f1(k, i1, k1) + X[10], 14) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f1(i, k, i1) + X[11], 15) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f1(i2, i, k) + X[12], 6) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f1(k1, i2, i) + X[13], 7) + k;
        i2 = RL(i2, 10);
        k = RL(k + f1(i1, k1, i2) + X[14], 9) + i;
        k1 = RL(k1, 10);
        i = RL(i + f1(k, i1, k1) + X[15], 8) + i2;
        i1 = RL(i1, 10);
        j = RL(j + f5(l, j1, l1) + X[5] + 0x50a28be6, 8) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f5(j, l, j1) + X[14] + 0x50a28be6, 9) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f5(j2, j, l) + X[7] + 0x50a28be6, 9) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f5(l1, j2, j) + X[0] + 0x50a28be6, 11) + l;
        j2 = RL(j2, 10);
        l = RL(l + f5(j1, l1, j2) + X[9] + 0x50a28be6, 13) + j;
        l1 = RL(l1, 10);
        j = RL(j + f5(l, j1, l1) + X[2] + 0x50a28be6, 15) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f5(j, l, j1) + X[11] + 0x50a28be6, 15) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f5(j2, j, l) + X[4] + 0x50a28be6, 5) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f5(l1, j2, j) + X[13] + 0x50a28be6, 7) + l;
        j2 = RL(j2, 10);
        l = RL(l + f5(j1, l1, j2) + X[6] + 0x50a28be6, 7) + j;
        l1 = RL(l1, 10);
        j = RL(j + f5(l, j1, l1) + X[15] + 0x50a28be6, 8) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f5(j, l, j1) + X[8] + 0x50a28be6, 11) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f5(j2, j, l) + X[1] + 0x50a28be6, 14) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f5(l1, j2, j) + X[10] + 0x50a28be6, 14) + l;
        j2 = RL(j2, 10);
        l = RL(l + f5(j1, l1, j2) + X[3] + 0x50a28be6, 12) + j;
        l1 = RL(l1, 10);
        j = RL(j + f5(l, j1, l1) + X[12] + 0x50a28be6, 6) + j2;
        j1 = RL(j1, 10);
        int k2 = i;
        i = j;
        j = k2;
        i2 = RL(i2 + f2(i, k, i1) + X[7] + 0x5a827999, 7) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f2(i2, i, k) + X[4] + 0x5a827999, 6) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f2(k1, i2, i) + X[13] + 0x5a827999, 8) + k;
        i2 = RL(i2, 10);
        k = RL(k + f2(i1, k1, i2) + X[1] + 0x5a827999, 13) + i;
        k1 = RL(k1, 10);
        i = RL(i + f2(k, i1, k1) + X[10] + 0x5a827999, 11) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f2(i, k, i1) + X[6] + 0x5a827999, 9) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f2(i2, i, k) + X[15] + 0x5a827999, 7) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f2(k1, i2, i) + X[3] + 0x5a827999, 15) + k;
        i2 = RL(i2, 10);
        k = RL(k + f2(i1, k1, i2) + X[12] + 0x5a827999, 7) + i;
        k1 = RL(k1, 10);
        i = RL(i + f2(k, i1, k1) + X[0] + 0x5a827999, 12) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f2(i, k, i1) + X[9] + 0x5a827999, 15) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f2(i2, i, k) + X[5] + 0x5a827999, 9) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f2(k1, i2, i) + X[2] + 0x5a827999, 11) + k;
        i2 = RL(i2, 10);
        k = RL(k + f2(i1, k1, i2) + X[14] + 0x5a827999, 7) + i;
        k1 = RL(k1, 10);
        i = RL(i + f2(k, i1, k1) + X[11] + 0x5a827999, 13) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f2(i, k, i1) + X[8] + 0x5a827999, 12) + k1;
        k = RL(k, 10);
        j2 = RL(j2 + f4(j, l, j1) + X[6] + 0x5c4dd124, 9) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f4(j2, j, l) + X[11] + 0x5c4dd124, 13) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f4(l1, j2, j) + X[3] + 0x5c4dd124, 15) + l;
        j2 = RL(j2, 10);
        l = RL(l + f4(j1, l1, j2) + X[7] + 0x5c4dd124, 7) + j;
        l1 = RL(l1, 10);
        j = RL(j + f4(l, j1, l1) + X[0] + 0x5c4dd124, 12) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f4(j, l, j1) + X[13] + 0x5c4dd124, 8) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f4(j2, j, l) + X[5] + 0x5c4dd124, 9) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f4(l1, j2, j) + X[10] + 0x5c4dd124, 11) + l;
        j2 = RL(j2, 10);
        l = RL(l + f4(j1, l1, j2) + X[14] + 0x5c4dd124, 7) + j;
        l1 = RL(l1, 10);
        j = RL(j + f4(l, j1, l1) + X[15] + 0x5c4dd124, 7) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f4(j, l, j1) + X[8] + 0x5c4dd124, 12) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f4(j2, j, l) + X[12] + 0x5c4dd124, 7) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f4(l1, j2, j) + X[4] + 0x5c4dd124, 6) + l;
        j2 = RL(j2, 10);
        l = RL(l + f4(j1, l1, j2) + X[9] + 0x5c4dd124, 15) + j;
        l1 = RL(l1, 10);
        j = RL(j + f4(l, j1, l1) + X[1] + 0x5c4dd124, 13) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f4(j, l, j1) + X[2] + 0x5c4dd124, 11) + l1;
        l = RL(l, 10);
        k2 = k;
        k = l;
        l = k2;
        k1 = RL(k1 + f3(i2, i, k) + X[3] + 0x6ed9eba1, 11) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f3(k1, i2, i) + X[10] + 0x6ed9eba1, 13) + k;
        i2 = RL(i2, 10);
        k = RL(k + f3(i1, k1, i2) + X[14] + 0x6ed9eba1, 6) + i;
        k1 = RL(k1, 10);
        i = RL(i + f3(k, i1, k1) + X[4] + 0x6ed9eba1, 7) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f3(i, k, i1) + X[9] + 0x6ed9eba1, 14) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f3(i2, i, k) + X[15] + 0x6ed9eba1, 9) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f3(k1, i2, i) + X[8] + 0x6ed9eba1, 13) + k;
        i2 = RL(i2, 10);
        k = RL(k + f3(i1, k1, i2) + X[1] + 0x6ed9eba1, 15) + i;
        k1 = RL(k1, 10);
        i = RL(i + f3(k, i1, k1) + X[2] + 0x6ed9eba1, 14) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f3(i, k, i1) + X[7] + 0x6ed9eba1, 8) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f3(i2, i, k) + X[0] + 0x6ed9eba1, 13) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f3(k1, i2, i) + X[6] + 0x6ed9eba1, 6) + k;
        i2 = RL(i2, 10);
        k = RL(k + f3(i1, k1, i2) + X[13] + 0x6ed9eba1, 5) + i;
        k1 = RL(k1, 10);
        i = RL(i + f3(k, i1, k1) + X[11] + 0x6ed9eba1, 12) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f3(i, k, i1) + X[5] + 0x6ed9eba1, 7) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f3(i2, i, k) + X[12] + 0x6ed9eba1, 5) + i1;
        i = RL(i, 10);
        l1 = RL(l1 + f3(j2, j, l) + X[15] + 0x6d703ef3, 9) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f3(l1, j2, j) + X[5] + 0x6d703ef3, 7) + l;
        j2 = RL(j2, 10);
        l = RL(l + f3(j1, l1, j2) + X[1] + 0x6d703ef3, 15) + j;
        l1 = RL(l1, 10);
        j = RL(j + f3(l, j1, l1) + X[3] + 0x6d703ef3, 11) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f3(j, l, j1) + X[7] + 0x6d703ef3, 8) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f3(j2, j, l) + X[14] + 0x6d703ef3, 6) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f3(l1, j2, j) + X[6] + 0x6d703ef3, 6) + l;
        j2 = RL(j2, 10);
        l = RL(l + f3(j1, l1, j2) + X[9] + 0x6d703ef3, 14) + j;
        l1 = RL(l1, 10);
        j = RL(j + f3(l, j1, l1) + X[11] + 0x6d703ef3, 12) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f3(j, l, j1) + X[8] + 0x6d703ef3, 13) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f3(j2, j, l) + X[12] + 0x6d703ef3, 5) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f3(l1, j2, j) + X[2] + 0x6d703ef3, 14) + l;
        j2 = RL(j2, 10);
        l = RL(l + f3(j1, l1, j2) + X[10] + 0x6d703ef3, 13) + j;
        l1 = RL(l1, 10);
        j = RL(j + f3(l, j1, l1) + X[0] + 0x6d703ef3, 13) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f3(j, l, j1) + X[4] + 0x6d703ef3, 7) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f3(j2, j, l) + X[13] + 0x6d703ef3, 5) + j1;
        j = RL(j, 10);
        k2 = i1;
        i1 = j1;
        j1 = k2;
        i1 = RL(i1 + f4(k1, i2, i) + X[1] + 0x8f1bbcdc, 11) + k;
        i2 = RL(i2, 10);
        k = RL(k + f4(i1, k1, i2) + X[9] + 0x8f1bbcdc, 12) + i;
        k1 = RL(k1, 10);
        i = RL(i + f4(k, i1, k1) + X[11] + 0x8f1bbcdc, 14) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f4(i, k, i1) + X[10] + 0x8f1bbcdc, 15) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f4(i2, i, k) + X[0] + 0x8f1bbcdc, 14) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f4(k1, i2, i) + X[8] + 0x8f1bbcdc, 15) + k;
        i2 = RL(i2, 10);
        k = RL(k + f4(i1, k1, i2) + X[12] + 0x8f1bbcdc, 9) + i;
        k1 = RL(k1, 10);
        i = RL(i + f4(k, i1, k1) + X[4] + 0x8f1bbcdc, 8) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f4(i, k, i1) + X[13] + 0x8f1bbcdc, 9) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f4(i2, i, k) + X[3] + 0x8f1bbcdc, 14) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f4(k1, i2, i) + X[7] + 0x8f1bbcdc, 5) + k;
        i2 = RL(i2, 10);
        k = RL(k + f4(i1, k1, i2) + X[15] + 0x8f1bbcdc, 6) + i;
        k1 = RL(k1, 10);
        i = RL(i + f4(k, i1, k1) + X[14] + 0x8f1bbcdc, 8) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f4(i, k, i1) + X[5] + 0x8f1bbcdc, 6) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f4(i2, i, k) + X[6] + 0x8f1bbcdc, 5) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f4(k1, i2, i) + X[2] + 0x8f1bbcdc, 12) + k;
        i2 = RL(i2, 10);
        j1 = RL(j1 + f2(l1, j2, j) + X[8] + 0x7a6d76e9, 15) + l;
        j2 = RL(j2, 10);
        l = RL(l + f2(j1, l1, j2) + X[6] + 0x7a6d76e9, 5) + j;
        l1 = RL(l1, 10);
        j = RL(j + f2(l, j1, l1) + X[4] + 0x7a6d76e9, 8) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f2(j, l, j1) + X[1] + 0x7a6d76e9, 11) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f2(j2, j, l) + X[3] + 0x7a6d76e9, 14) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f2(l1, j2, j) + X[11] + 0x7a6d76e9, 14) + l;
        j2 = RL(j2, 10);
        l = RL(l + f2(j1, l1, j2) + X[15] + 0x7a6d76e9, 6) + j;
        l1 = RL(l1, 10);
        j = RL(j + f2(l, j1, l1) + X[0] + 0x7a6d76e9, 14) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f2(j, l, j1) + X[5] + 0x7a6d76e9, 6) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f2(j2, j, l) + X[12] + 0x7a6d76e9, 9) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f2(l1, j2, j) + X[2] + 0x7a6d76e9, 12) + l;
        j2 = RL(j2, 10);
        l = RL(l + f2(j1, l1, j2) + X[13] + 0x7a6d76e9, 9) + j;
        l1 = RL(l1, 10);
        j = RL(j + f2(l, j1, l1) + X[9] + 0x7a6d76e9, 12) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f2(j, l, j1) + X[7] + 0x7a6d76e9, 5) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f2(j2, j, l) + X[10] + 0x7a6d76e9, 15) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f2(l1, j2, j) + X[14] + 0x7a6d76e9, 8) + l;
        j2 = RL(j2, 10);
        k2 = k1;
        k1 = l1;
        l1 = k2;
        k = RL(k + f5(i1, k1, i2) + X[4] + 0xa953fd4e, 9) + i;
        k1 = RL(k1, 10);
        i = RL(i + f5(k, i1, k1) + X[0] + 0xa953fd4e, 15) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f5(i, k, i1) + X[5] + 0xa953fd4e, 5) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f5(i2, i, k) + X[9] + 0xa953fd4e, 11) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f5(k1, i2, i) + X[7] + 0xa953fd4e, 6) + k;
        i2 = RL(i2, 10);
        k = RL(k + f5(i1, k1, i2) + X[12] + 0xa953fd4e, 8) + i;
        k1 = RL(k1, 10);
        i = RL(i + f5(k, i1, k1) + X[2] + 0xa953fd4e, 13) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f5(i, k, i1) + X[10] + 0xa953fd4e, 12) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f5(i2, i, k) + X[14] + 0xa953fd4e, 5) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f5(k1, i2, i) + X[1] + 0xa953fd4e, 12) + k;
        i2 = RL(i2, 10);
        k = RL(k + f5(i1, k1, i2) + X[3] + 0xa953fd4e, 13) + i;
        k1 = RL(k1, 10);
        i = RL(i + f5(k, i1, k1) + X[8] + 0xa953fd4e, 14) + i2;
        i1 = RL(i1, 10);
        i2 = RL(i2 + f5(i, k, i1) + X[11] + 0xa953fd4e, 11) + k1;
        k = RL(k, 10);
        k1 = RL(k1 + f5(i2, i, k) + X[6] + 0xa953fd4e, 8) + i1;
        i = RL(i, 10);
        i1 = RL(i1 + f5(k1, i2, i) + X[15] + 0xa953fd4e, 5) + k;
        i2 = RL(i2, 10);
        k = RL(k + f5(i1, k1, i2) + X[13] + 0xa953fd4e, 6) + i;
        k1 = RL(k1, 10);
        l = RL(l + f1(j1, l1, j2) + X[12], 8) + j;
        l1 = RL(l1, 10);
        j = RL(j + f1(l, j1, l1) + X[15], 5) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f1(j, l, j1) + X[10], 12) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f1(j2, j, l) + X[4], 9) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f1(l1, j2, j) + X[1], 12) + l;
        j2 = RL(j2, 10);
        l = RL(l + f1(j1, l1, j2) + X[5], 5) + j;
        l1 = RL(l1, 10);
        j = RL(j + f1(l, j1, l1) + X[8], 14) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f1(j, l, j1) + X[7], 6) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f1(j2, j, l) + X[6], 8) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f1(l1, j2, j) + X[2], 13) + l;
        j2 = RL(j2, 10);
        l = RL(l + f1(j1, l1, j2) + X[13], 6) + j;
        l1 = RL(l1, 10);
        j = RL(j + f1(l, j1, l1) + X[14], 5) + j2;
        j1 = RL(j1, 10);
        j2 = RL(j2 + f1(j, l, j1) + X[0], 15) + l1;
        l = RL(l, 10);
        l1 = RL(l1 + f1(j2, j, l) + X[3], 13) + j1;
        j = RL(j, 10);
        j1 = RL(j1 + f1(l1, j2, j) + X[9], 11) + l;
        j2 = RL(j2, 10);
        l = RL(l + f1(j1, l1, j2) + X[11], 11) + j;
        l1 = RL(l1, 10);
        H0 += i;
        H1 += k;
        H2 += i1;
        H3 += k1;
        H4 += j2;
        H5 += j;
        H6 += l;
        H7 += j1;
        H8 += l1;
        H9 += i2;
        xOff = 0;
        for(int l2 = 0; l2 != X.length; l2++)
            X[l2] = 0;

    }

    private static final int DIGEST_LENGTH = 40;
    private int H0;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int H6;
    private int H7;
    private int H8;
    private int H9;
    private int X[];
    private int xOff;
}
