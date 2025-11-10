// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;


// Referenced classes of package org.bouncycastle.crypto.digests:
//            GeneralDigest

public class MD5Digest extends GeneralDigest
{

    public MD5Digest()
    {
        X = new int[16];
        reset();
    }

    public MD5Digest(MD5Digest md5digest)
    {
        super(md5digest);
        X = new int[16];
        H1 = md5digest.H1;
        H2 = md5digest.H2;
        H3 = md5digest.H3;
        H4 = md5digest.H4;
        System.arraycopy(md5digest.X, 0, X, 0, md5digest.X.length);
        xOff = md5digest.xOff;
    }

    public String getAlgorithmName()
    {
        return "MD5";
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
        unpackWord(H1, abyte0, i);
        unpackWord(H2, abyte0, i + 4);
        unpackWord(H3, abyte0, i + 8);
        unpackWord(H4, abyte0, i + 12);
        reset();
        return 16;
    }

    public void reset()
    {
        super.reset();
        H1 = 0x67452301;
        H2 = 0xefcdab89;
        H3 = 0x98badcfe;
        H4 = 0x10325476;
        xOff = 0;
        for(int i = 0; i != X.length; i++)
            X[i] = 0;

    }

    private int rotateLeft(int i, int j)
    {
        return i << j | i >>> 32 - j;
    }

    private int F(int i, int j, int k)
    {
        return i & j | ~i & k;
    }

    private int G(int i, int j, int k)
    {
        return i & k | j & ~k;
    }

    private int H(int i, int j, int k)
    {
        return i ^ j ^ k;
    }

    private int K(int i, int j, int k)
    {
        return j ^ (i | ~k);
    }

    protected void processBlock()
    {
        int i = H1;
        int j = H2;
        int k = H3;
        int l = H4;
        i = rotateLeft(i + F(j, k, l) + X[0] + 0xd76aa478, 7) + j;
        l = rotateLeft(l + F(i, j, k) + X[1] + 0xe8c7b756, 12) + i;
        k = rotateLeft(k + F(l, i, j) + X[2] + 0x242070db, 17) + l;
        j = rotateLeft(j + F(k, l, i) + X[3] + 0xc1bdceee, 22) + k;
        i = rotateLeft(i + F(j, k, l) + X[4] + 0xf57c0faf, 7) + j;
        l = rotateLeft(l + F(i, j, k) + X[5] + 0x4787c62a, 12) + i;
        k = rotateLeft(k + F(l, i, j) + X[6] + 0xa8304613, 17) + l;
        j = rotateLeft(j + F(k, l, i) + X[7] + 0xfd469501, 22) + k;
        i = rotateLeft(i + F(j, k, l) + X[8] + 0x698098d8, 7) + j;
        l = rotateLeft(l + F(i, j, k) + X[9] + 0x8b44f7af, 12) + i;
        k = rotateLeft(k + F(l, i, j) + X[10] + -42063, 17) + l;
        j = rotateLeft(j + F(k, l, i) + X[11] + 0x895cd7be, 22) + k;
        i = rotateLeft(i + F(j, k, l) + X[12] + 0x6b901122, 7) + j;
        l = rotateLeft(l + F(i, j, k) + X[13] + 0xfd987193, 12) + i;
        k = rotateLeft(k + F(l, i, j) + X[14] + 0xa679438e, 17) + l;
        j = rotateLeft(j + F(k, l, i) + X[15] + 0x49b40821, 22) + k;
        i = rotateLeft(i + G(j, k, l) + X[1] + 0xf61e2562, 5) + j;
        l = rotateLeft(l + G(i, j, k) + X[6] + 0xc040b340, 9) + i;
        k = rotateLeft(k + G(l, i, j) + X[11] + 0x265e5a51, 14) + l;
        j = rotateLeft(j + G(k, l, i) + X[0] + 0xe9b6c7aa, 20) + k;
        i = rotateLeft(i + G(j, k, l) + X[5] + 0xd62f105d, 5) + j;
        l = rotateLeft(l + G(i, j, k) + X[10] + 0x2441453, 9) + i;
        k = rotateLeft(k + G(l, i, j) + X[15] + 0xd8a1e681, 14) + l;
        j = rotateLeft(j + G(k, l, i) + X[4] + 0xe7d3fbc8, 20) + k;
        i = rotateLeft(i + G(j, k, l) + X[9] + 0x21e1cde6, 5) + j;
        l = rotateLeft(l + G(i, j, k) + X[14] + 0xc33707d6, 9) + i;
        k = rotateLeft(k + G(l, i, j) + X[3] + 0xf4d50d87, 14) + l;
        j = rotateLeft(j + G(k, l, i) + X[8] + 0x455a14ed, 20) + k;
        i = rotateLeft(i + G(j, k, l) + X[13] + 0xa9e3e905, 5) + j;
        l = rotateLeft(l + G(i, j, k) + X[2] + 0xfcefa3f8, 9) + i;
        k = rotateLeft(k + G(l, i, j) + X[7] + 0x676f02d9, 14) + l;
        j = rotateLeft(j + G(k, l, i) + X[12] + 0x8d2a4c8a, 20) + k;
        i = rotateLeft(i + H(j, k, l) + X[5] + 0xfffa3942, 4) + j;
        l = rotateLeft(l + H(i, j, k) + X[8] + 0x8771f681, 11) + i;
        k = rotateLeft(k + H(l, i, j) + X[11] + 0x6d9d6122, 16) + l;
        j = rotateLeft(j + H(k, l, i) + X[14] + 0xfde5380c, 23) + k;
        i = rotateLeft(i + H(j, k, l) + X[1] + 0xa4beea44, 4) + j;
        l = rotateLeft(l + H(i, j, k) + X[4] + 0x4bdecfa9, 11) + i;
        k = rotateLeft(k + H(l, i, j) + X[7] + 0xf6bb4b60, 16) + l;
        j = rotateLeft(j + H(k, l, i) + X[10] + 0xbebfbc70, 23) + k;
        i = rotateLeft(i + H(j, k, l) + X[13] + 0x289b7ec6, 4) + j;
        l = rotateLeft(l + H(i, j, k) + X[0] + 0xeaa127fa, 11) + i;
        k = rotateLeft(k + H(l, i, j) + X[3] + 0xd4ef3085, 16) + l;
        j = rotateLeft(j + H(k, l, i) + X[6] + 0x4881d05, 23) + k;
        i = rotateLeft(i + H(j, k, l) + X[9] + 0xd9d4d039, 4) + j;
        l = rotateLeft(l + H(i, j, k) + X[12] + 0xe6db99e5, 11) + i;
        k = rotateLeft(k + H(l, i, j) + X[15] + 0x1fa27cf8, 16) + l;
        j = rotateLeft(j + H(k, l, i) + X[2] + 0xc4ac5665, 23) + k;
        i = rotateLeft(i + K(j, k, l) + X[0] + 0xf4292244, 6) + j;
        l = rotateLeft(l + K(i, j, k) + X[7] + 0x432aff97, 10) + i;
        k = rotateLeft(k + K(l, i, j) + X[14] + 0xab9423a7, 15) + l;
        j = rotateLeft(j + K(k, l, i) + X[5] + 0xfc93a039, 21) + k;
        i = rotateLeft(i + K(j, k, l) + X[12] + 0x655b59c3, 6) + j;
        l = rotateLeft(l + K(i, j, k) + X[3] + 0x8f0ccc92, 10) + i;
        k = rotateLeft(k + K(l, i, j) + X[10] + 0xffeff47d, 15) + l;
        j = rotateLeft(j + K(k, l, i) + X[1] + 0x85845dd1, 21) + k;
        i = rotateLeft(i + K(j, k, l) + X[8] + 0x6fa87e4f, 6) + j;
        l = rotateLeft(l + K(i, j, k) + X[15] + 0xfe2ce6e0, 10) + i;
        k = rotateLeft(k + K(l, i, j) + X[6] + 0xa3014314, 15) + l;
        j = rotateLeft(j + K(k, l, i) + X[13] + 0x4e0811a1, 21) + k;
        i = rotateLeft(i + K(j, k, l) + X[4] + 0xf7537e82, 6) + j;
        l = rotateLeft(l + K(i, j, k) + X[11] + 0xbd3af235, 10) + i;
        k = rotateLeft(k + K(l, i, j) + X[2] + 0x2ad7d2bb, 15) + l;
        j = rotateLeft(j + K(k, l, i) + X[9] + 0xeb86d391, 21) + k;
        H1 += i;
        H2 += j;
        H3 += k;
        H4 += l;
        xOff = 0;
        for(int i1 = 0; i1 != X.length; i1++)
            X[i1] = 0;

    }

    private static final int DIGEST_LENGTH = 16;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int X[];
    private int xOff;
    private static final int S11 = 7;
    private static final int S12 = 12;
    private static final int S13 = 17;
    private static final int S14 = 22;
    private static final int S21 = 5;
    private static final int S22 = 9;
    private static final int S23 = 14;
    private static final int S24 = 20;
    private static final int S31 = 4;
    private static final int S32 = 11;
    private static final int S33 = 16;
    private static final int S34 = 23;
    private static final int S41 = 6;
    private static final int S42 = 10;
    private static final int S43 = 15;
    private static final int S44 = 21;
}
