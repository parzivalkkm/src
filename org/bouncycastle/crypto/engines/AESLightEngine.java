// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class AESLightEngine
    implements BlockCipher
{

    private int shift(int i, int j)
    {
        return i >>> j | i << -j;
    }

    private int FFmulX(int i)
    {
        return (i & 0x7f7f7f7f) << 1 ^ ((i & 0x80808080) >>> 7) * 27;
    }

    private int mcol(int i)
    {
        int j = FFmulX(i);
        return j ^ shift(i ^ j, 8) ^ shift(i, 16) ^ shift(i, 24);
    }

    private int inv_mcol(int i)
    {
        int j = FFmulX(i);
        int k = FFmulX(j);
        int l = FFmulX(k);
        int i1 = i ^ l;
        return j ^ k ^ l ^ shift(j ^ i1, 8) ^ shift(k ^ i1, 16) ^ shift(i1, 24);
    }

    private int subWord(int i)
    {
        return S[i & 0xff] & 0xff | (S[i >> 8 & 0xff] & 0xff) << 8 | (S[i >> 16 & 0xff] & 0xff) << 16 | S[i >> 24 & 0xff] << 24;
    }

    private int[][] generateWorkingKey(byte abyte0[], boolean flag)
    {
        int i = abyte0.length / 4;
        if(i != 4 && i != 6 && i != 8 || i * 4 != abyte0.length)
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        ROUNDS = i + 6;
        int ai[][] = new int[ROUNDS + 1][4];
        int j = 0;
        for(int k = 0; k < abyte0.length;)
        {
            ai[j >> 2][j & 3] = abyte0[k] & 0xff | (abyte0[k + 1] & 0xff) << 8 | (abyte0[k + 2] & 0xff) << 16 | abyte0[k + 3] << 24;
            k += 4;
            j++;
        }

        int j1 = ROUNDS + 1 << 2;
        for(int l = i; l < j1; l++)
        {
            int k1 = ai[l - 1 >> 2][l - 1 & 3];
            if(l % i == 0)
                k1 = subWord(shift(k1, 8)) ^ rcon[l / i - 1];
            else
            if(i > 6 && l % i == 4)
                k1 = subWord(k1);
            ai[l >> 2][l & 3] = ai[l - i >> 2][l - i & 3] ^ k1;
        }

        if(!flag)
        {
            for(int l1 = 1; l1 < ROUNDS; l1++)
            {
                for(int i1 = 0; i1 < 4; i1++)
                    ai[l1][i1] = inv_mcol(ai[l1][i1]);

            }

        }
        return ai;
    }

    public AESLightEngine()
    {
        WorkingKey = (int[][])null;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof KeyParameter)
        {
            WorkingKey = generateWorkingKey(((KeyParameter)cipherparameters).getKey(), flag);
            forEncryption = flag;
            return;
        } else
        {
            throw new IllegalArgumentException("invalid parameter passed to AES init - " + cipherparameters.getClass().getName());
        }
    }

    public String getAlgorithmName()
    {
        return "AES";
    }

    public int getBlockSize()
    {
        return 16;
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        if(WorkingKey == null)
            throw new IllegalStateException("AES engine not initialised");
        if(i + 16 > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + 16 > abyte1.length)
            throw new DataLengthException("output buffer too short");
        if(forEncryption)
        {
            unpackBlock(abyte0, i);
            encryptBlock(WorkingKey);
            packBlock(abyte1, j);
        } else
        {
            unpackBlock(abyte0, i);
            decryptBlock(WorkingKey);
            packBlock(abyte1, j);
        }
        return 16;
    }

    public void reset()
    {
    }

    private final void unpackBlock(byte abyte0[], int i)
    {
        int j = i;
        C0 = abyte0[j++] & 0xff;
        C0 |= (abyte0[j++] & 0xff) << 8;
        C0 |= (abyte0[j++] & 0xff) << 16;
        C0 |= abyte0[j++] << 24;
        C1 = abyte0[j++] & 0xff;
        C1 |= (abyte0[j++] & 0xff) << 8;
        C1 |= (abyte0[j++] & 0xff) << 16;
        C1 |= abyte0[j++] << 24;
        C2 = abyte0[j++] & 0xff;
        C2 |= (abyte0[j++] & 0xff) << 8;
        C2 |= (abyte0[j++] & 0xff) << 16;
        C2 |= abyte0[j++] << 24;
        C3 = abyte0[j++] & 0xff;
        C3 |= (abyte0[j++] & 0xff) << 8;
        C3 |= (abyte0[j++] & 0xff) << 16;
        C3 |= abyte0[j++] << 24;
    }

    private final void packBlock(byte abyte0[], int i)
    {
        int j = i;
        abyte0[j++] = (byte)C0;
        abyte0[j++] = (byte)(C0 >> 8);
        abyte0[j++] = (byte)(C0 >> 16);
        abyte0[j++] = (byte)(C0 >> 24);
        abyte0[j++] = (byte)C1;
        abyte0[j++] = (byte)(C1 >> 8);
        abyte0[j++] = (byte)(C1 >> 16);
        abyte0[j++] = (byte)(C1 >> 24);
        abyte0[j++] = (byte)C2;
        abyte0[j++] = (byte)(C2 >> 8);
        abyte0[j++] = (byte)(C2 >> 16);
        abyte0[j++] = (byte)(C2 >> 24);
        abyte0[j++] = (byte)C3;
        abyte0[j++] = (byte)(C3 >> 8);
        abyte0[j++] = (byte)(C3 >> 16);
        abyte0[j++] = (byte)(C3 >> 24);
    }

    private void encryptBlock(int ai[][])
    {
        C0 ^= ai[0][0];
        C1 ^= ai[0][1];
        C2 ^= ai[0][2];
        C3 ^= ai[0][3];
        int i;
        for(i = 1; i < ROUNDS - 1;)
        {
            int j = mcol(S[C0 & 0xff] & 0xff ^ (S[C1 >> 8 & 0xff] & 0xff) << 8 ^ (S[C2 >> 16 & 0xff] & 0xff) << 16 ^ S[C3 >> 24 & 0xff] << 24) ^ ai[i][0];
            int l = mcol(S[C1 & 0xff] & 0xff ^ (S[C2 >> 8 & 0xff] & 0xff) << 8 ^ (S[C3 >> 16 & 0xff] & 0xff) << 16 ^ S[C0 >> 24 & 0xff] << 24) ^ ai[i][1];
            int j1 = mcol(S[C2 & 0xff] & 0xff ^ (S[C3 >> 8 & 0xff] & 0xff) << 8 ^ (S[C0 >> 16 & 0xff] & 0xff) << 16 ^ S[C1 >> 24 & 0xff] << 24) ^ ai[i][2];
            int l1 = mcol(S[C3 & 0xff] & 0xff ^ (S[C0 >> 8 & 0xff] & 0xff) << 8 ^ (S[C1 >> 16 & 0xff] & 0xff) << 16 ^ S[C2 >> 24 & 0xff] << 24) ^ ai[i++][3];
            C0 = mcol(S[j & 0xff] & 0xff ^ (S[l >> 8 & 0xff] & 0xff) << 8 ^ (S[j1 >> 16 & 0xff] & 0xff) << 16 ^ S[l1 >> 24 & 0xff] << 24) ^ ai[i][0];
            C1 = mcol(S[l & 0xff] & 0xff ^ (S[j1 >> 8 & 0xff] & 0xff) << 8 ^ (S[l1 >> 16 & 0xff] & 0xff) << 16 ^ S[j >> 24 & 0xff] << 24) ^ ai[i][1];
            C2 = mcol(S[j1 & 0xff] & 0xff ^ (S[l1 >> 8 & 0xff] & 0xff) << 8 ^ (S[j >> 16 & 0xff] & 0xff) << 16 ^ S[l >> 24 & 0xff] << 24) ^ ai[i][2];
            C3 = mcol(S[l1 & 0xff] & 0xff ^ (S[j >> 8 & 0xff] & 0xff) << 8 ^ (S[l >> 16 & 0xff] & 0xff) << 16 ^ S[j1 >> 24 & 0xff] << 24) ^ ai[i++][3];
        }

        int k = mcol(S[C0 & 0xff] & 0xff ^ (S[C1 >> 8 & 0xff] & 0xff) << 8 ^ (S[C2 >> 16 & 0xff] & 0xff) << 16 ^ S[C3 >> 24 & 0xff] << 24) ^ ai[i][0];
        int i1 = mcol(S[C1 & 0xff] & 0xff ^ (S[C2 >> 8 & 0xff] & 0xff) << 8 ^ (S[C3 >> 16 & 0xff] & 0xff) << 16 ^ S[C0 >> 24 & 0xff] << 24) ^ ai[i][1];
        int k1 = mcol(S[C2 & 0xff] & 0xff ^ (S[C3 >> 8 & 0xff] & 0xff) << 8 ^ (S[C0 >> 16 & 0xff] & 0xff) << 16 ^ S[C1 >> 24 & 0xff] << 24) ^ ai[i][2];
        int i2 = mcol(S[C3 & 0xff] & 0xff ^ (S[C0 >> 8 & 0xff] & 0xff) << 8 ^ (S[C1 >> 16 & 0xff] & 0xff) << 16 ^ S[C2 >> 24 & 0xff] << 24) ^ ai[i++][3];
        C0 = S[k & 0xff] & 0xff ^ (S[i1 >> 8 & 0xff] & 0xff) << 8 ^ (S[k1 >> 16 & 0xff] & 0xff) << 16 ^ S[i2 >> 24 & 0xff] << 24 ^ ai[i][0];
        C1 = S[i1 & 0xff] & 0xff ^ (S[k1 >> 8 & 0xff] & 0xff) << 8 ^ (S[i2 >> 16 & 0xff] & 0xff) << 16 ^ S[k >> 24 & 0xff] << 24 ^ ai[i][1];
        C2 = S[k1 & 0xff] & 0xff ^ (S[i2 >> 8 & 0xff] & 0xff) << 8 ^ (S[k >> 16 & 0xff] & 0xff) << 16 ^ S[i1 >> 24 & 0xff] << 24 ^ ai[i][2];
        C3 = S[i2 & 0xff] & 0xff ^ (S[k >> 8 & 0xff] & 0xff) << 8 ^ (S[i1 >> 16 & 0xff] & 0xff) << 16 ^ S[k1 >> 24 & 0xff] << 24 ^ ai[i][3];
    }

    private final void decryptBlock(int ai[][])
    {
        C0 ^= ai[ROUNDS][0];
        C1 ^= ai[ROUNDS][1];
        C2 ^= ai[ROUNDS][2];
        C3 ^= ai[ROUNDS][3];
        int i;
        for(i = ROUNDS - 1; i > 1;)
        {
            int j = inv_mcol(Si[C0 & 0xff] & 0xff ^ (Si[C3 >> 8 & 0xff] & 0xff) << 8 ^ (Si[C2 >> 16 & 0xff] & 0xff) << 16 ^ Si[C1 >> 24 & 0xff] << 24) ^ ai[i][0];
            int l = inv_mcol(Si[C1 & 0xff] & 0xff ^ (Si[C0 >> 8 & 0xff] & 0xff) << 8 ^ (Si[C3 >> 16 & 0xff] & 0xff) << 16 ^ Si[C2 >> 24 & 0xff] << 24) ^ ai[i][1];
            int j1 = inv_mcol(Si[C2 & 0xff] & 0xff ^ (Si[C1 >> 8 & 0xff] & 0xff) << 8 ^ (Si[C0 >> 16 & 0xff] & 0xff) << 16 ^ Si[C3 >> 24 & 0xff] << 24) ^ ai[i][2];
            int l1 = inv_mcol(Si[C3 & 0xff] & 0xff ^ (Si[C2 >> 8 & 0xff] & 0xff) << 8 ^ (Si[C1 >> 16 & 0xff] & 0xff) << 16 ^ Si[C0 >> 24 & 0xff] << 24) ^ ai[i--][3];
            C0 = inv_mcol(Si[j & 0xff] & 0xff ^ (Si[l1 >> 8 & 0xff] & 0xff) << 8 ^ (Si[j1 >> 16 & 0xff] & 0xff) << 16 ^ Si[l >> 24 & 0xff] << 24) ^ ai[i][0];
            C1 = inv_mcol(Si[l & 0xff] & 0xff ^ (Si[j >> 8 & 0xff] & 0xff) << 8 ^ (Si[l1 >> 16 & 0xff] & 0xff) << 16 ^ Si[j1 >> 24 & 0xff] << 24) ^ ai[i][1];
            C2 = inv_mcol(Si[j1 & 0xff] & 0xff ^ (Si[l >> 8 & 0xff] & 0xff) << 8 ^ (Si[j >> 16 & 0xff] & 0xff) << 16 ^ Si[l1 >> 24 & 0xff] << 24) ^ ai[i][2];
            C3 = inv_mcol(Si[l1 & 0xff] & 0xff ^ (Si[j1 >> 8 & 0xff] & 0xff) << 8 ^ (Si[l >> 16 & 0xff] & 0xff) << 16 ^ Si[j >> 24 & 0xff] << 24) ^ ai[i--][3];
        }

        int k = inv_mcol(Si[C0 & 0xff] & 0xff ^ (Si[C3 >> 8 & 0xff] & 0xff) << 8 ^ (Si[C2 >> 16 & 0xff] & 0xff) << 16 ^ Si[C1 >> 24 & 0xff] << 24) ^ ai[i][0];
        int i1 = inv_mcol(Si[C1 & 0xff] & 0xff ^ (Si[C0 >> 8 & 0xff] & 0xff) << 8 ^ (Si[C3 >> 16 & 0xff] & 0xff) << 16 ^ Si[C2 >> 24 & 0xff] << 24) ^ ai[i][1];
        int k1 = inv_mcol(Si[C2 & 0xff] & 0xff ^ (Si[C1 >> 8 & 0xff] & 0xff) << 8 ^ (Si[C0 >> 16 & 0xff] & 0xff) << 16 ^ Si[C3 >> 24 & 0xff] << 24) ^ ai[i][2];
        int i2 = inv_mcol(Si[C3 & 0xff] & 0xff ^ (Si[C2 >> 8 & 0xff] & 0xff) << 8 ^ (Si[C1 >> 16 & 0xff] & 0xff) << 16 ^ Si[C0 >> 24 & 0xff] << 24) ^ ai[i][3];
        C0 = Si[k & 0xff] & 0xff ^ (Si[i2 >> 8 & 0xff] & 0xff) << 8 ^ (Si[k1 >> 16 & 0xff] & 0xff) << 16 ^ Si[i1 >> 24 & 0xff] << 24 ^ ai[0][0];
        C1 = Si[i1 & 0xff] & 0xff ^ (Si[k >> 8 & 0xff] & 0xff) << 8 ^ (Si[i2 >> 16 & 0xff] & 0xff) << 16 ^ Si[k1 >> 24 & 0xff] << 24 ^ ai[0][1];
        C2 = Si[k1 & 0xff] & 0xff ^ (Si[i1 >> 8 & 0xff] & 0xff) << 8 ^ (Si[k >> 16 & 0xff] & 0xff) << 16 ^ Si[i2 >> 24 & 0xff] << 24 ^ ai[0][2];
        C3 = Si[i2 & 0xff] & 0xff ^ (Si[k1 >> 8 & 0xff] & 0xff) << 8 ^ (Si[i1 >> 16 & 0xff] & 0xff) << 16 ^ Si[k >> 24 & 0xff] << 24 ^ ai[0][3];
    }

    private static final byte S[] = {
        99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 
        103, 43, -2, -41, -85, 118, -54, -126, -55, 125, 
        -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 
        114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 
        52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 
        35, -61, 24, -106, 5, -102, 7, 18, -128, -30, 
        -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 
        90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 
        83, -47, 0, -19, 32, -4, -79, 91, 106, -53, 
        -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 
        67, 77, 51, -123, 69, -7, 2, 127, 80, 60, 
        -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, 
        -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 
        19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 
        100, 93, 25, 115, 96, -127, 79, -36, 34, 42, 
        -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, 
        -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, 
        -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, 
        -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, 
        -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, 
        -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, 
        -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, 
        -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, 
        -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, 
        -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 
        45, 15, -80, 84, -69, 22
    };
    private static final byte Si[] = {
        82, 9, 106, -43, 48, 54, -91, 56, -65, 64, 
        -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, 
        -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, 
        -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, 
        -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, 
        -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 
        109, -117, -47, 37, 114, -8, -10, 100, -122, 104, 
        -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 
        108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 
        70, 87, -89, -115, -99, -124, -112, -40, -85, 0, 
        -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 
        69, 6, -48, 44, 30, -113, -54, 63, 15, 2, 
        -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 
        17, 65, 79, 103, -36, -22, -105, -14, -49, -50, 
        -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 
        53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 
        71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 
        98, 14, -86, 24, -66, 27, -4, 86, 62, 75, 
        -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 
        90, -12, 31, -35, -88, 51, -120, 7, -57, 49, 
        -79, 18, 16, 89, 39, -128, -20, 95, 96, 81, 
        127, -87, 25, -75, 74, 13, 45, -27, 122, -97, 
        -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, 
        -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 
        23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 
        20, 99, 85, 33, 12, 125
    };
    private static final int rcon[] = {
        1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 
        108, 216, 171, 77, 154, 47, 94, 188, 99, 198, 
        151, 53, 106, 212, 179, 125, 250, 239, 197, 145
    };
    private static final int m1 = 0x80808080;
    private static final int m2 = 0x7f7f7f7f;
    private static final int m3 = 27;
    private int ROUNDS;
    private int WorkingKey[][];
    private int C0;
    private int C1;
    private int C2;
    private int C3;
    private boolean forEncryption;
    private static final int BLOCK_SIZE = 16;

}
