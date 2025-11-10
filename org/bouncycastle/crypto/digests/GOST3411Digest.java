// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.engines.GOST28147Engine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithSBox;

public class GOST3411Digest
    implements ExtendedDigest
{

    public GOST3411Digest()
    {
        H = new byte[32];
        L = new byte[32];
        M = new byte[32];
        Sum = new byte[32];
        C = new byte[4][32];
        xBuf = new byte[32];
        cipher = new GOST28147Engine();
        K = new byte[32];
        a = new byte[8];
        wS = new short[16];
        w_S = new short[16];
        S = new byte[32];
        U = new byte[32];
        V = new byte[32];
        W = new byte[32];
        cipher.init(true, new ParametersWithSBox(null, GOST28147Engine.getSBox("D-A")));
        reset();
    }

    public GOST3411Digest(GOST3411Digest gost3411digest)
    {
        H = new byte[32];
        L = new byte[32];
        M = new byte[32];
        Sum = new byte[32];
        C = new byte[4][32];
        xBuf = new byte[32];
        cipher = new GOST28147Engine();
        K = new byte[32];
        a = new byte[8];
        wS = new short[16];
        w_S = new short[16];
        S = new byte[32];
        U = new byte[32];
        V = new byte[32];
        W = new byte[32];
        cipher.init(true, new ParametersWithSBox(null, GOST28147Engine.getSBox("D-A")));
        reset();
        System.arraycopy(gost3411digest.H, 0, H, 0, gost3411digest.H.length);
        System.arraycopy(gost3411digest.L, 0, L, 0, gost3411digest.L.length);
        System.arraycopy(gost3411digest.M, 0, M, 0, gost3411digest.M.length);
        System.arraycopy(gost3411digest.Sum, 0, Sum, 0, gost3411digest.Sum.length);
        System.arraycopy(gost3411digest.C[1], 0, C[1], 0, gost3411digest.C[1].length);
        System.arraycopy(gost3411digest.C[2], 0, C[2], 0, gost3411digest.C[2].length);
        System.arraycopy(gost3411digest.C[3], 0, C[3], 0, gost3411digest.C[3].length);
        System.arraycopy(gost3411digest.xBuf, 0, xBuf, 0, gost3411digest.xBuf.length);
        xBufOff = gost3411digest.xBufOff;
        byteCount = gost3411digest.byteCount;
    }

    public String getAlgorithmName()
    {
        return "GOST3411";
    }

    public int getDigestSize()
    {
        return 32;
    }

    public void update(byte byte0)
    {
        xBuf[xBufOff++] = byte0;
        if(xBufOff == xBuf.length)
        {
            sumByteArray(xBuf);
            processBlock(xBuf, 0);
            xBufOff = 0;
        }
        byteCount++;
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
            System.arraycopy(abyte0, i, xBuf, 0, xBuf.length);
            sumByteArray(xBuf);
            processBlock(xBuf, 0);
            i += xBuf.length;
            j -= xBuf.length;
            byteCount += xBuf.length;
        }
        for(; j > 0; j--)
        {
            update(abyte0[i]);
            i++;
        }

    }

    private byte[] P(byte abyte0[])
    {
        for(int i = 0; i < 8; i++)
        {
            K[4 * i] = abyte0[i];
            K[1 + 4 * i] = abyte0[8 + i];
            K[2 + 4 * i] = abyte0[16 + i];
            K[3 + 4 * i] = abyte0[24 + i];
        }

        return K;
    }

    private byte[] A(byte abyte0[])
    {
        for(int i = 0; i < 8; i++)
            a[i] = (byte)(abyte0[i] ^ abyte0[i + 8]);

        System.arraycopy(abyte0, 8, abyte0, 0, 24);
        System.arraycopy(a, 0, abyte0, 24, 8);
        return abyte0;
    }

    private void E(byte abyte0[], byte abyte1[], int i, byte abyte2[], int j)
    {
        cipher.init(true, new KeyParameter(abyte0));
        cipher.processBlock(abyte2, j, abyte1, i);
    }

    private void fw(byte abyte0[])
    {
        cpyBytesToShort(abyte0, wS);
        w_S[15] = (short)(wS[0] ^ wS[1] ^ wS[2] ^ wS[3] ^ wS[12] ^ wS[15]);
        System.arraycopy(wS, 1, w_S, 0, 15);
        cpyShortToBytes(w_S, abyte0);
    }

    protected void processBlock(byte abyte0[], int i)
    {
        System.arraycopy(abyte0, i, M, 0, 32);
        System.arraycopy(H, 0, U, 0, 32);
        System.arraycopy(M, 0, V, 0, 32);
        for(int j = 0; j < 32; j++)
            W[j] = (byte)(U[j] ^ V[j]);

        E(P(W), S, 0, H, 0);
        for(int k = 1; k < 4; k++)
        {
            byte abyte1[] = A(U);
            for(int l1 = 0; l1 < 32; l1++)
                U[l1] = (byte)(abyte1[l1] ^ C[k][l1]);

            V = A(A(V));
            for(int i2 = 0; i2 < 32; i2++)
                W[i2] = (byte)(U[i2] ^ V[i2]);

            E(P(W), S, k * 8, H, k * 8);
        }

        for(int l = 0; l < 12; l++)
            fw(S);

        for(int i1 = 0; i1 < 32; i1++)
            S[i1] = (byte)(S[i1] ^ M[i1]);

        fw(S);
        for(int j1 = 0; j1 < 32; j1++)
            S[j1] = (byte)(H[j1] ^ S[j1]);

        for(int k1 = 0; k1 < 61; k1++)
            fw(S);

        System.arraycopy(S, 0, H, 0, H.length);
    }

    private void finish()
    {
        LongToBytes(byteCount * 8L, L, 0);
        while(xBufOff != 0) 
            update((byte)0);
        processBlock(L, 0);
        processBlock(Sum, 0);
    }

    public int doFinal(byte abyte0[], int i)
    {
        finish();
        System.arraycopy(H, 0, abyte0, i, H.length);
        reset();
        return 32;
    }

    public void reset()
    {
        byteCount = 0L;
        xBufOff = 0;
        for(int i = 0; i < H.length; i++)
            H[i] = 0;

        for(int j = 0; j < L.length; j++)
            L[j] = 0;

        for(int k = 0; k < M.length; k++)
            M[k] = 0;

        for(int l = 0; l < C[1].length; l++)
            C[1][l] = 0;

        for(int i1 = 0; i1 < C[3].length; i1++)
            C[3][i1] = 0;

        for(int j1 = 0; j1 < Sum.length; j1++)
            Sum[j1] = 0;

        for(int k1 = 0; k1 < xBuf.length; k1++)
            xBuf[k1] = 0;

        System.arraycopy(C2, 0, C[2], 0, C2.length);
    }

    private void sumByteArray(byte abyte0[])
    {
        int i = 0;
        for(int j = 0; j != Sum.length; j++)
        {
            int k = (Sum[j] & 0xff) + (abyte0[j] & 0xff) + i;
            Sum[j] = (byte)k;
            i = k >>> 8;
        }

    }

    private void LongToBytes(long l, byte abyte0[], int i)
    {
        abyte0[i + 7] = (byte)(int)(l >> 56);
        abyte0[i + 6] = (byte)(int)(l >> 48);
        abyte0[i + 5] = (byte)(int)(l >> 40);
        abyte0[i + 4] = (byte)(int)(l >> 32);
        abyte0[i + 3] = (byte)(int)(l >> 24);
        abyte0[i + 2] = (byte)(int)(l >> 16);
        abyte0[i + 1] = (byte)(int)(l >> 8);
        abyte0[i] = (byte)(int)l;
    }

    private void cpyBytesToShort(byte abyte0[], short aword0[])
    {
        for(int i = 0; i < abyte0.length / 2; i++)
            aword0[i] = (short)(abyte0[i * 2 + 1] << 8 & 0xff00 | abyte0[i * 2] & 0xff);

    }

    private void cpyShortToBytes(short aword0[], byte abyte0[])
    {
        for(int i = 0; i < abyte0.length / 2; i++)
        {
            abyte0[i * 2 + 1] = (byte)(aword0[i] >> 8);
            abyte0[i * 2] = (byte)aword0[i];
        }

    }

    public int getByteLength()
    {
        return 32;
    }

    private static final int DIGEST_LENGTH = 32;
    private byte H[];
    private byte L[];
    private byte M[];
    private byte Sum[];
    private byte C[][];
    private byte xBuf[];
    private int xBufOff;
    private long byteCount;
    private BlockCipher cipher;
    private byte K[];
    byte a[];
    short wS[];
    short w_S[];
    byte S[];
    byte U[];
    byte V[];
    byte W[];
    private static final byte C2[] = {
        0, -1, 0, -1, 0, -1, 0, -1, -1, 0, 
        -1, 0, -1, 0, -1, 0, 0, -1, -1, 0, 
        -1, 0, 0, -1, -1, 0, 0, 0, -1, -1, 
        0, -1
    };

}
