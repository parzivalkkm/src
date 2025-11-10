// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;


// Referenced classes of package org.bouncycastle.crypto.digests:
//            GeneralDigest

public class MD4Digest extends GeneralDigest
{

    public MD4Digest()
    {
        X = new int[16];
        reset();
    }

    public MD4Digest(MD4Digest md4digest)
    {
        super(md4digest);
        X = new int[16];
        H1 = md4digest.H1;
        H2 = md4digest.H2;
        H3 = md4digest.H3;
        H4 = md4digest.H4;
        System.arraycopy(md4digest.X, 0, X, 0, md4digest.X.length);
        xOff = md4digest.xOff;
    }

    public String getAlgorithmName()
    {
        return "MD4";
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
        return i & j | i & k | j & k;
    }

    private int H(int i, int j, int k)
    {
        return i ^ j ^ k;
    }

    protected void processBlock()
    {
        int i = H1;
        int j = H2;
        int k = H3;
        int l = H4;
        i = rotateLeft(i + F(j, k, l) + X[0], 3);
        l = rotateLeft(l + F(i, j, k) + X[1], 7);
        k = rotateLeft(k + F(l, i, j) + X[2], 11);
        j = rotateLeft(j + F(k, l, i) + X[3], 19);
        i = rotateLeft(i + F(j, k, l) + X[4], 3);
        l = rotateLeft(l + F(i, j, k) + X[5], 7);
        k = rotateLeft(k + F(l, i, j) + X[6], 11);
        j = rotateLeft(j + F(k, l, i) + X[7], 19);
        i = rotateLeft(i + F(j, k, l) + X[8], 3);
        l = rotateLeft(l + F(i, j, k) + X[9], 7);
        k = rotateLeft(k + F(l, i, j) + X[10], 11);
        j = rotateLeft(j + F(k, l, i) + X[11], 19);
        i = rotateLeft(i + F(j, k, l) + X[12], 3);
        l = rotateLeft(l + F(i, j, k) + X[13], 7);
        k = rotateLeft(k + F(l, i, j) + X[14], 11);
        j = rotateLeft(j + F(k, l, i) + X[15], 19);
        i = rotateLeft(i + G(j, k, l) + X[0] + 0x5a827999, 3);
        l = rotateLeft(l + G(i, j, k) + X[4] + 0x5a827999, 5);
        k = rotateLeft(k + G(l, i, j) + X[8] + 0x5a827999, 9);
        j = rotateLeft(j + G(k, l, i) + X[12] + 0x5a827999, 13);
        i = rotateLeft(i + G(j, k, l) + X[1] + 0x5a827999, 3);
        l = rotateLeft(l + G(i, j, k) + X[5] + 0x5a827999, 5);
        k = rotateLeft(k + G(l, i, j) + X[9] + 0x5a827999, 9);
        j = rotateLeft(j + G(k, l, i) + X[13] + 0x5a827999, 13);
        i = rotateLeft(i + G(j, k, l) + X[2] + 0x5a827999, 3);
        l = rotateLeft(l + G(i, j, k) + X[6] + 0x5a827999, 5);
        k = rotateLeft(k + G(l, i, j) + X[10] + 0x5a827999, 9);
        j = rotateLeft(j + G(k, l, i) + X[14] + 0x5a827999, 13);
        i = rotateLeft(i + G(j, k, l) + X[3] + 0x5a827999, 3);
        l = rotateLeft(l + G(i, j, k) + X[7] + 0x5a827999, 5);
        k = rotateLeft(k + G(l, i, j) + X[11] + 0x5a827999, 9);
        j = rotateLeft(j + G(k, l, i) + X[15] + 0x5a827999, 13);
        i = rotateLeft(i + H(j, k, l) + X[0] + 0x6ed9eba1, 3);
        l = rotateLeft(l + H(i, j, k) + X[8] + 0x6ed9eba1, 9);
        k = rotateLeft(k + H(l, i, j) + X[4] + 0x6ed9eba1, 11);
        j = rotateLeft(j + H(k, l, i) + X[12] + 0x6ed9eba1, 15);
        i = rotateLeft(i + H(j, k, l) + X[2] + 0x6ed9eba1, 3);
        l = rotateLeft(l + H(i, j, k) + X[10] + 0x6ed9eba1, 9);
        k = rotateLeft(k + H(l, i, j) + X[6] + 0x6ed9eba1, 11);
        j = rotateLeft(j + H(k, l, i) + X[14] + 0x6ed9eba1, 15);
        i = rotateLeft(i + H(j, k, l) + X[1] + 0x6ed9eba1, 3);
        l = rotateLeft(l + H(i, j, k) + X[9] + 0x6ed9eba1, 9);
        k = rotateLeft(k + H(l, i, j) + X[5] + 0x6ed9eba1, 11);
        j = rotateLeft(j + H(k, l, i) + X[13] + 0x6ed9eba1, 15);
        i = rotateLeft(i + H(j, k, l) + X[3] + 0x6ed9eba1, 3);
        l = rotateLeft(l + H(i, j, k) + X[11] + 0x6ed9eba1, 9);
        k = rotateLeft(k + H(l, i, j) + X[7] + 0x6ed9eba1, 11);
        j = rotateLeft(j + H(k, l, i) + X[15] + 0x6ed9eba1, 15);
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
    private static final int S11 = 3;
    private static final int S12 = 7;
    private static final int S13 = 11;
    private static final int S14 = 19;
    private static final int S21 = 3;
    private static final int S22 = 5;
    private static final int S23 = 9;
    private static final int S24 = 13;
    private static final int S31 = 3;
    private static final int S32 = 9;
    private static final int S33 = 11;
    private static final int S34 = 15;
}
