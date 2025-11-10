// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;


// Referenced classes of package org.bouncycastle.crypto.digests:
//            GeneralDigest

public class SHA1Digest extends GeneralDigest
{

    public SHA1Digest()
    {
        X = new int[80];
        reset();
    }

    public SHA1Digest(SHA1Digest sha1digest)
    {
        super(sha1digest);
        X = new int[80];
        H1 = sha1digest.H1;
        H2 = sha1digest.H2;
        H3 = sha1digest.H3;
        H4 = sha1digest.H4;
        H5 = sha1digest.H5;
        System.arraycopy(sha1digest.X, 0, X, 0, sha1digest.X.length);
        xOff = sha1digest.xOff;
    }

    public String getAlgorithmName()
    {
        return "SHA-1";
    }

    public int getDigestSize()
    {
        return 20;
    }

    protected void processWord(byte abyte0[], int i)
    {
        X[xOff++] = (abyte0[i] & 0xff) << 24 | (abyte0[i + 1] & 0xff) << 16 | (abyte0[i + 2] & 0xff) << 8 | abyte0[i + 3] & 0xff;
        if(xOff == 16)
            processBlock();
    }

    private void unpackWord(int i, byte abyte0[], int j)
    {
        abyte0[j++] = (byte)(i >>> 24);
        abyte0[j++] = (byte)(i >>> 16);
        abyte0[j++] = (byte)(i >>> 8);
        abyte0[j++] = (byte)i;
    }

    protected void processLength(long l)
    {
        if(xOff > 14)
            processBlock();
        X[14] = (int)(l >>> 32);
        X[15] = (int)(l & -1L);
    }

    public int doFinal(byte abyte0[], int i)
    {
        finish();
        unpackWord(H1, abyte0, i);
        unpackWord(H2, abyte0, i + 4);
        unpackWord(H3, abyte0, i + 8);
        unpackWord(H4, abyte0, i + 12);
        unpackWord(H5, abyte0, i + 16);
        reset();
        return 20;
    }

    public void reset()
    {
        super.reset();
        H1 = 0x67452301;
        H2 = 0xefcdab89;
        H3 = 0x98badcfe;
        H4 = 0x10325476;
        H5 = 0xc3d2e1f0;
        xOff = 0;
        for(int i = 0; i != X.length; i++)
            X[i] = 0;

    }

    private int f(int i, int j, int k)
    {
        return i & j | ~i & k;
    }

    private int h(int i, int j, int k)
    {
        return i ^ j ^ k;
    }

    private int g(int i, int j, int k)
    {
        return i & j | i & k | j & k;
    }

    protected void processBlock()
    {
        for(int i = 16; i < 80; i++)
        {
            int k = X[i - 3] ^ X[i - 8] ^ X[i - 14] ^ X[i - 16];
            X[i] = k << 1 | k >>> 31;
        }

        int j = H1;
        int l = H2;
        int i1 = H3;
        int j1 = H4;
        int k1 = H5;
        int l1 = 0;
        for(int i2 = 0; i2 < 4; i2++)
        {
            k1 += (j << 5 | j >>> 27) + f(l, i1, j1) + X[l1++] + 0x5a827999;
            l = l << 30 | l >>> 2;
            j1 += (k1 << 5 | k1 >>> 27) + f(j, l, i1) + X[l1++] + 0x5a827999;
            j = j << 30 | j >>> 2;
            i1 += (j1 << 5 | j1 >>> 27) + f(k1, j, l) + X[l1++] + 0x5a827999;
            k1 = k1 << 30 | k1 >>> 2;
            l += (i1 << 5 | i1 >>> 27) + f(j1, k1, j) + X[l1++] + 0x5a827999;
            j1 = j1 << 30 | j1 >>> 2;
            j += (l << 5 | l >>> 27) + f(i1, j1, k1) + X[l1++] + 0x5a827999;
            i1 = i1 << 30 | i1 >>> 2;
        }

        for(int j2 = 0; j2 < 4; j2++)
        {
            k1 += (j << 5 | j >>> 27) + h(l, i1, j1) + X[l1++] + 0x6ed9eba1;
            l = l << 30 | l >>> 2;
            j1 += (k1 << 5 | k1 >>> 27) + h(j, l, i1) + X[l1++] + 0x6ed9eba1;
            j = j << 30 | j >>> 2;
            i1 += (j1 << 5 | j1 >>> 27) + h(k1, j, l) + X[l1++] + 0x6ed9eba1;
            k1 = k1 << 30 | k1 >>> 2;
            l += (i1 << 5 | i1 >>> 27) + h(j1, k1, j) + X[l1++] + 0x6ed9eba1;
            j1 = j1 << 30 | j1 >>> 2;
            j += (l << 5 | l >>> 27) + h(i1, j1, k1) + X[l1++] + 0x6ed9eba1;
            i1 = i1 << 30 | i1 >>> 2;
        }

        for(int k2 = 0; k2 < 4; k2++)
        {
            k1 += (j << 5 | j >>> 27) + g(l, i1, j1) + X[l1++] + 0x8f1bbcdc;
            l = l << 30 | l >>> 2;
            j1 += (k1 << 5 | k1 >>> 27) + g(j, l, i1) + X[l1++] + 0x8f1bbcdc;
            j = j << 30 | j >>> 2;
            i1 += (j1 << 5 | j1 >>> 27) + g(k1, j, l) + X[l1++] + 0x8f1bbcdc;
            k1 = k1 << 30 | k1 >>> 2;
            l += (i1 << 5 | i1 >>> 27) + g(j1, k1, j) + X[l1++] + 0x8f1bbcdc;
            j1 = j1 << 30 | j1 >>> 2;
            j += (l << 5 | l >>> 27) + g(i1, j1, k1) + X[l1++] + 0x8f1bbcdc;
            i1 = i1 << 30 | i1 >>> 2;
        }

        for(int l2 = 0; l2 <= 3; l2++)
        {
            k1 += (j << 5 | j >>> 27) + h(l, i1, j1) + X[l1++] + 0xca62c1d6;
            l = l << 30 | l >>> 2;
            j1 += (k1 << 5 | k1 >>> 27) + h(j, l, i1) + X[l1++] + 0xca62c1d6;
            j = j << 30 | j >>> 2;
            i1 += (j1 << 5 | j1 >>> 27) + h(k1, j, l) + X[l1++] + 0xca62c1d6;
            k1 = k1 << 30 | k1 >>> 2;
            l += (i1 << 5 | i1 >>> 27) + h(j1, k1, j) + X[l1++] + 0xca62c1d6;
            j1 = j1 << 30 | j1 >>> 2;
            j += (l << 5 | l >>> 27) + h(i1, j1, k1) + X[l1++] + 0xca62c1d6;
            i1 = i1 << 30 | i1 >>> 2;
        }

        H1 += j;
        H2 += l;
        H3 += i1;
        H4 += j1;
        H5 += k1;
        xOff = 0;
        for(int i3 = 0; i3 < 16; i3++)
            X[i3] = 0;

    }

    private static final int DIGEST_LENGTH = 20;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int X[];
    private int xOff;
    private static final int Y1 = 0x5a827999;
    private static final int Y2 = 0x6ed9eba1;
    private static final int Y3 = 0x8f1bbcdc;
    private static final int Y4 = 0xca62c1d6;
}
