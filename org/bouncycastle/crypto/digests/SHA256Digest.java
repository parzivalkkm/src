// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;


// Referenced classes of package org.bouncycastle.crypto.digests:
//            GeneralDigest

public class SHA256Digest extends GeneralDigest
{

    public SHA256Digest()
    {
        X = new int[64];
        reset();
    }

    public SHA256Digest(SHA256Digest sha256digest)
    {
        super(sha256digest);
        X = new int[64];
        H1 = sha256digest.H1;
        H2 = sha256digest.H2;
        H3 = sha256digest.H3;
        H4 = sha256digest.H4;
        H5 = sha256digest.H5;
        H6 = sha256digest.H6;
        H7 = sha256digest.H7;
        H8 = sha256digest.H8;
        System.arraycopy(sha256digest.X, 0, X, 0, sha256digest.X.length);
        xOff = sha256digest.xOff;
    }

    public String getAlgorithmName()
    {
        return "SHA-256";
    }

    public int getDigestSize()
    {
        return 32;
    }

    protected void processWord(byte abyte0[], int i)
    {
        X[xOff++] = (abyte0[i] & 0xff) << 24 | (abyte0[i + 1] & 0xff) << 16 | (abyte0[i + 2] & 0xff) << 8 | abyte0[i + 3] & 0xff;
        if(xOff == 16)
            processBlock();
    }

    private void unpackWord(int i, byte abyte0[], int j)
    {
        abyte0[j] = (byte)(i >>> 24);
        abyte0[j + 1] = (byte)(i >>> 16);
        abyte0[j + 2] = (byte)(i >>> 8);
        abyte0[j + 3] = (byte)i;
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
        unpackWord(H6, abyte0, i + 20);
        unpackWord(H7, abyte0, i + 24);
        unpackWord(H8, abyte0, i + 28);
        reset();
        return 32;
    }

    public void reset()
    {
        super.reset();
        H1 = 0x6a09e667;
        H2 = 0xbb67ae85;
        H3 = 0x3c6ef372;
        H4 = 0xa54ff53a;
        H5 = 0x510e527f;
        H6 = 0x9b05688c;
        H7 = 0x1f83d9ab;
        H8 = 0x5be0cd19;
        xOff = 0;
        for(int i = 0; i != X.length; i++)
            X[i] = 0;

    }

    protected void processBlock()
    {
        for(int i = 16; i <= 63; i++)
            X[i] = Theta1(X[i - 2]) + X[i - 7] + Theta0(X[i - 15]) + X[i - 16];

        int j = H1;
        int k = H2;
        int l = H3;
        int i1 = H4;
        int j1 = H5;
        int k1 = H6;
        int l1 = H7;
        int i2 = H8;
        int j2 = 0;
        for(int k2 = 0; k2 < 8; k2++)
        {
            i2 += Sum1(j1) + Ch(j1, k1, l1) + K[j2] + X[j2++];
            i1 += i2;
            i2 += Sum0(j) + Maj(j, k, l);
            l1 += Sum1(i1) + Ch(i1, j1, k1) + K[j2] + X[j2++];
            l += l1;
            l1 += Sum0(i2) + Maj(i2, j, k);
            k1 += Sum1(l) + Ch(l, i1, j1) + K[j2] + X[j2++];
            k += k1;
            k1 += Sum0(l1) + Maj(l1, i2, j);
            j1 += Sum1(k) + Ch(k, l, i1) + K[j2] + X[j2++];
            j += j1;
            j1 += Sum0(k1) + Maj(k1, l1, i2);
            i1 += Sum1(j) + Ch(j, k, l) + K[j2] + X[j2++];
            i2 += i1;
            i1 += Sum0(j1) + Maj(j1, k1, l1);
            l += Sum1(i2) + Ch(i2, j, k) + K[j2] + X[j2++];
            l1 += l;
            l += Sum0(i1) + Maj(i1, j1, k1);
            k += Sum1(l1) + Ch(l1, i2, j) + K[j2] + X[j2++];
            k1 += k;
            k += Sum0(l) + Maj(l, i1, j1);
            j += Sum1(k1) + Ch(k1, l1, i2) + K[j2] + X[j2++];
            j1 += j;
            j += Sum0(k) + Maj(k, l, i1);
        }

        H1 += j;
        H2 += k;
        H3 += l;
        H4 += i1;
        H5 += j1;
        H6 += k1;
        H7 += l1;
        H8 += i2;
        xOff = 0;
        for(int l2 = 0; l2 < 16; l2++)
            X[l2] = 0;

    }

    private int Ch(int i, int j, int k)
    {
        return i & j ^ ~i & k;
    }

    private int Maj(int i, int j, int k)
    {
        return i & j ^ i & k ^ j & k;
    }

    private int Sum0(int i)
    {
        return (i >>> 2 | i << 30) ^ (i >>> 13 | i << 19) ^ (i >>> 22 | i << 10);
    }

    private int Sum1(int i)
    {
        return (i >>> 6 | i << 26) ^ (i >>> 11 | i << 21) ^ (i >>> 25 | i << 7);
    }

    private int Theta0(int i)
    {
        return (i >>> 7 | i << 25) ^ (i >>> 18 | i << 14) ^ i >>> 3;
    }

    private int Theta1(int i)
    {
        return (i >>> 17 | i << 15) ^ (i >>> 19 | i << 13) ^ i >>> 10;
    }

    private static final int DIGEST_LENGTH = 32;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int H6;
    private int H7;
    private int H8;
    private int X[];
    private int xOff;
    static final int K[] = {
        0x428a2f98, 0x71374491, 0xb5c0fbcf, 0xe9b5dba5, 0x3956c25b, 0x59f111f1, 0x923f82a4, 0xab1c5ed5, 0xd807aa98, 0x12835b01, 
        0x243185be, 0x550c7dc3, 0x72be5d74, 0x80deb1fe, 0x9bdc06a7, 0xc19bf174, 0xe49b69c1, 0xefbe4786, 0xfc19dc6, 0x240ca1cc, 
        0x2de92c6f, 0x4a7484aa, 0x5cb0a9dc, 0x76f988da, 0x983e5152, 0xa831c66d, 0xb00327c8, 0xbf597fc7, 0xc6e00bf3, 0xd5a79147, 
        0x6ca6351, 0x14292967, 0x27b70a85, 0x2e1b2138, 0x4d2c6dfc, 0x53380d13, 0x650a7354, 0x766a0abb, 0x81c2c92e, 0x92722c85, 
        0xa2bfe8a1, 0xa81a664b, 0xc24b8b70, 0xc76c51a3, 0xd192e819, 0xd6990624, 0xf40e3585, 0x106aa070, 0x19a4c116, 0x1e376c08, 
        0x2748774c, 0x34b0bcb5, 0x391c0cb3, 0x4ed8aa4a, 0x5b9cca4f, 0x682e6ff3, 0x748f82ee, 0x78a5636f, 0x84c87814, 0x8cc70208, 
        0x90befffa, 0xa4506ceb, 0xbef9a3f7, 0xc67178f2
    };

}
