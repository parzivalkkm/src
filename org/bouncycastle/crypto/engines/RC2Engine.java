// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.RC2Parameters;

public class RC2Engine
    implements BlockCipher
{

    public RC2Engine()
    {
    }

    private int[] generateWorkingKey(byte abyte0[], int i)
    {
        int ai[] = new int[128];
        for(int l = 0; l != abyte0.length; l++)
            ai[l] = abyte0[l] & 0xff;

        int i1 = abyte0.length;
        if(i1 < 128)
        {
            int j1 = 0;
            int j = ai[i1 - 1];
            do
            {
                j = piTable[j + ai[j1++] & 0xff] & 0xff;
                ai[i1++] = j;
            } while(i1 < 128);
        }
        i1 = i + 7 >> 3;
        int k = piTable[ai[128 - i1] & 255 >> (7 & -i)] & 0xff;
        ai[128 - i1] = k;
        for(int k1 = 128 - i1 - 1; k1 >= 0; k1--)
        {
            k = piTable[k ^ ai[k1 + i1]] & 0xff;
            ai[k1] = k;
        }

        int ai1[] = new int[64];
        for(int l1 = 0; l1 != ai1.length; l1++)
            ai1[l1] = ai[2 * l1] + (ai[2 * l1 + 1] << 8);

        return ai1;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        encrypting = flag;
        if(cipherparameters instanceof RC2Parameters)
        {
            RC2Parameters rc2parameters = (RC2Parameters)cipherparameters;
            workingKey = generateWorkingKey(rc2parameters.getKey(), rc2parameters.getEffectiveKeyBits());
        } else
        if(cipherparameters instanceof KeyParameter)
        {
            byte abyte0[] = ((KeyParameter)cipherparameters).getKey();
            workingKey = generateWorkingKey(abyte0, abyte0.length * 8);
        } else
        {
            throw new IllegalArgumentException("invalid parameter passed to RC2 init - " + cipherparameters.getClass().getName());
        }
    }

    public void reset()
    {
    }

    public String getAlgorithmName()
    {
        return "RC2";
    }

    public int getBlockSize()
    {
        return 8;
    }

    public final int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        if(workingKey == null)
            throw new IllegalStateException("RC2 engine not initialised");
        if(i + 8 > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + 8 > abyte1.length)
            throw new DataLengthException("output buffer too short");
        if(encrypting)
            encryptBlock(abyte0, i, abyte1, j);
        else
            decryptBlock(abyte0, i, abyte1, j);
        return 8;
    }

    private int rotateWordLeft(int i, int j)
    {
        i &= 0xffff;
        return i << j | i >> 16 - j;
    }

    private void encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = ((abyte0[i + 7] & 0xff) << 8) + (abyte0[i + 6] & 0xff);
        int l = ((abyte0[i + 5] & 0xff) << 8) + (abyte0[i + 4] & 0xff);
        int i1 = ((abyte0[i + 3] & 0xff) << 8) + (abyte0[i + 2] & 0xff);
        int j1 = ((abyte0[i + 1] & 0xff) << 8) + (abyte0[i + 0] & 0xff);
        for(int k1 = 0; k1 <= 16; k1 += 4)
        {
            j1 = rotateWordLeft(j1 + (i1 & ~k) + (l & k) + workingKey[k1], 1);
            i1 = rotateWordLeft(i1 + (l & ~j1) + (k & j1) + workingKey[k1 + 1], 2);
            l = rotateWordLeft(l + (k & ~i1) + (j1 & i1) + workingKey[k1 + 2], 3);
            k = rotateWordLeft(k + (j1 & ~l) + (i1 & l) + workingKey[k1 + 3], 5);
        }

        j1 += workingKey[k & 0x3f];
        i1 += workingKey[j1 & 0x3f];
        l += workingKey[i1 & 0x3f];
        k += workingKey[l & 0x3f];
        for(int l1 = 20; l1 <= 40; l1 += 4)
        {
            j1 = rotateWordLeft(j1 + (i1 & ~k) + (l & k) + workingKey[l1], 1);
            i1 = rotateWordLeft(i1 + (l & ~j1) + (k & j1) + workingKey[l1 + 1], 2);
            l = rotateWordLeft(l + (k & ~i1) + (j1 & i1) + workingKey[l1 + 2], 3);
            k = rotateWordLeft(k + (j1 & ~l) + (i1 & l) + workingKey[l1 + 3], 5);
        }

        j1 += workingKey[k & 0x3f];
        i1 += workingKey[j1 & 0x3f];
        l += workingKey[i1 & 0x3f];
        k += workingKey[l & 0x3f];
        for(int i2 = 44; i2 < 64; i2 += 4)
        {
            j1 = rotateWordLeft(j1 + (i1 & ~k) + (l & k) + workingKey[i2], 1);
            i1 = rotateWordLeft(i1 + (l & ~j1) + (k & j1) + workingKey[i2 + 1], 2);
            l = rotateWordLeft(l + (k & ~i1) + (j1 & i1) + workingKey[i2 + 2], 3);
            k = rotateWordLeft(k + (j1 & ~l) + (i1 & l) + workingKey[i2 + 3], 5);
        }

        abyte1[j + 0] = (byte)j1;
        abyte1[j + 1] = (byte)(j1 >> 8);
        abyte1[j + 2] = (byte)i1;
        abyte1[j + 3] = (byte)(i1 >> 8);
        abyte1[j + 4] = (byte)l;
        abyte1[j + 5] = (byte)(l >> 8);
        abyte1[j + 6] = (byte)k;
        abyte1[j + 7] = (byte)(k >> 8);
    }

    private void decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = ((abyte0[i + 7] & 0xff) << 8) + (abyte0[i + 6] & 0xff);
        int l = ((abyte0[i + 5] & 0xff) << 8) + (abyte0[i + 4] & 0xff);
        int i1 = ((abyte0[i + 3] & 0xff) << 8) + (abyte0[i + 2] & 0xff);
        int j1 = ((abyte0[i + 1] & 0xff) << 8) + (abyte0[i + 0] & 0xff);
        for(int k1 = 60; k1 >= 44; k1 -= 4)
        {
            k = rotateWordLeft(k, 11) - ((j1 & ~l) + (i1 & l) + workingKey[k1 + 3]);
            l = rotateWordLeft(l, 13) - ((k & ~i1) + (j1 & i1) + workingKey[k1 + 2]);
            i1 = rotateWordLeft(i1, 14) - ((l & ~j1) + (k & j1) + workingKey[k1 + 1]);
            j1 = rotateWordLeft(j1, 15) - ((i1 & ~k) + (l & k) + workingKey[k1]);
        }

        k -= workingKey[l & 0x3f];
        l -= workingKey[i1 & 0x3f];
        i1 -= workingKey[j1 & 0x3f];
        j1 -= workingKey[k & 0x3f];
        for(int l1 = 40; l1 >= 20; l1 -= 4)
        {
            k = rotateWordLeft(k, 11) - ((j1 & ~l) + (i1 & l) + workingKey[l1 + 3]);
            l = rotateWordLeft(l, 13) - ((k & ~i1) + (j1 & i1) + workingKey[l1 + 2]);
            i1 = rotateWordLeft(i1, 14) - ((l & ~j1) + (k & j1) + workingKey[l1 + 1]);
            j1 = rotateWordLeft(j1, 15) - ((i1 & ~k) + (l & k) + workingKey[l1]);
        }

        k -= workingKey[l & 0x3f];
        l -= workingKey[i1 & 0x3f];
        i1 -= workingKey[j1 & 0x3f];
        j1 -= workingKey[k & 0x3f];
        for(int i2 = 16; i2 >= 0; i2 -= 4)
        {
            k = rotateWordLeft(k, 11) - ((j1 & ~l) + (i1 & l) + workingKey[i2 + 3]);
            l = rotateWordLeft(l, 13) - ((k & ~i1) + (j1 & i1) + workingKey[i2 + 2]);
            i1 = rotateWordLeft(i1, 14) - ((l & ~j1) + (k & j1) + workingKey[i2 + 1]);
            j1 = rotateWordLeft(j1, 15) - ((i1 & ~k) + (l & k) + workingKey[i2]);
        }

        abyte1[j + 0] = (byte)j1;
        abyte1[j + 1] = (byte)(j1 >> 8);
        abyte1[j + 2] = (byte)i1;
        abyte1[j + 3] = (byte)(i1 >> 8);
        abyte1[j + 4] = (byte)l;
        abyte1[j + 5] = (byte)(l >> 8);
        abyte1[j + 6] = (byte)k;
        abyte1[j + 7] = (byte)(k >> 8);
    }

    private static byte piTable[] = {
        -39, 120, -7, -60, 25, -35, -75, -19, 40, -23, 
        -3, 121, 74, -96, -40, -99, -58, 126, 55, -125, 
        43, 118, 83, -114, 98, 76, 100, -120, 68, -117, 
        -5, -94, 23, -102, 89, -11, -121, -77, 79, 19, 
        97, 69, 109, -115, 9, -127, 125, 50, -67, -113, 
        64, -21, -122, -73, 123, 11, -16, -107, 33, 34, 
        92, 107, 78, -126, 84, -42, 101, -109, -50, 96, 
        -78, 28, 115, 86, -64, 20, -89, -116, -15, -36, 
        18, 117, -54, 31, 59, -66, -28, -47, 66, 61, 
        -44, 48, -93, 60, -74, 38, 111, -65, 14, -38, 
        70, 105, 7, 87, 39, -14, 29, -101, -68, -108, 
        67, 3, -8, 17, -57, -10, -112, -17, 62, -25, 
        6, -61, -43, 47, -56, 102, 30, -41, 8, -24, 
        -22, -34, -128, 82, -18, -9, -124, -86, 114, -84, 
        53, 77, 106, 42, -106, 26, -46, 113, 90, 21, 
        73, 116, 75, -97, -48, 94, 4, 24, -92, -20, 
        -62, -32, 65, 110, 15, 81, -53, -52, 36, -111, 
        -81, 80, -95, -12, 112, 57, -103, 124, 58, -123, 
        35, -72, -76, 122, -4, 2, 54, 91, 37, 85, 
        -105, 49, 45, 93, -6, -104, -29, -118, -110, -82, 
        5, -33, 41, 16, 103, 108, -70, -55, -45, 0, 
        -26, -49, -31, -98, -88, 44, 99, 22, 1, 63, 
        88, -30, -119, -87, 13, 56, 52, 27, -85, 51, 
        -1, -80, -69, 72, 12, 95, -71, -79, -51, 46, 
        -59, -13, -37, 71, -27, -91, -100, 119, 10, -90, 
        32, 104, -2, 127, -63, -83
    };
    private static final int BLOCK_SIZE = 8;
    private int workingKey[];
    private boolean encrypting;

}
