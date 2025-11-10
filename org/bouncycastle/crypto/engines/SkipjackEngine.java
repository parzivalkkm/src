// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class SkipjackEngine
    implements BlockCipher
{

    public SkipjackEngine()
    {
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(!(cipherparameters instanceof KeyParameter))
            throw new IllegalArgumentException("invalid parameter passed to SKIPJACK init - " + cipherparameters.getClass().getName());
        byte abyte0[] = ((KeyParameter)cipherparameters).getKey();
        encrypting = flag;
        key0 = new int[32];
        key1 = new int[32];
        key2 = new int[32];
        key3 = new int[32];
        for(int i = 0; i < 32; i++)
        {
            key0[i] = abyte0[(i * 4) % 10] & 0xff;
            key1[i] = abyte0[(i * 4 + 1) % 10] & 0xff;
            key2[i] = abyte0[(i * 4 + 2) % 10] & 0xff;
            key3[i] = abyte0[(i * 4 + 3) % 10] & 0xff;
        }

    }

    public String getAlgorithmName()
    {
        return "SKIPJACK";
    }

    public int getBlockSize()
    {
        return 8;
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        if(key1 == null)
            throw new IllegalStateException("SKIPJACK engine not initialised");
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

    public void reset()
    {
    }

    private int g(int i, int j)
    {
        int k = j >> 8 & 0xff;
        int l = j & 0xff;
        int i1 = ftable[l ^ key0[i]] ^ k;
        int j1 = ftable[i1 ^ key1[i]] ^ l;
        int k1 = ftable[j1 ^ key2[i]] ^ i1;
        int l1 = ftable[k1 ^ key3[i]] ^ j1;
        return (k1 << 8) + l1;
    }

    public int encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = (abyte0[i + 0] << 8) + (abyte0[i + 1] & 0xff);
        int l = (abyte0[i + 2] << 8) + (abyte0[i + 3] & 0xff);
        int i1 = (abyte0[i + 4] << 8) + (abyte0[i + 5] & 0xff);
        int j1 = (abyte0[i + 6] << 8) + (abyte0[i + 7] & 0xff);
        int k1 = 0;
        for(int l1 = 0; l1 < 2; l1++)
        {
            for(int i2 = 0; i2 < 8; i2++)
            {
                int k2 = j1;
                j1 = i1;
                i1 = l;
                l = g(k1, k);
                k = l ^ k2 ^ k1 + 1;
                k1++;
            }

            for(int j2 = 0; j2 < 8; j2++)
            {
                int l2 = j1;
                j1 = i1;
                i1 = k ^ l ^ k1 + 1;
                l = g(k1, k);
                k = l2;
                k1++;
            }

        }

        abyte1[j + 0] = (byte)(k >> 8);
        abyte1[j + 1] = (byte)k;
        abyte1[j + 2] = (byte)(l >> 8);
        abyte1[j + 3] = (byte)l;
        abyte1[j + 4] = (byte)(i1 >> 8);
        abyte1[j + 5] = (byte)i1;
        abyte1[j + 6] = (byte)(j1 >> 8);
        abyte1[j + 7] = (byte)j1;
        return 8;
    }

    private int h(int i, int j)
    {
        int k = j & 0xff;
        int l = j >> 8 & 0xff;
        int i1 = ftable[l ^ key3[i]] ^ k;
        int j1 = ftable[i1 ^ key2[i]] ^ l;
        int k1 = ftable[j1 ^ key1[i]] ^ i1;
        int l1 = ftable[k1 ^ key0[i]] ^ j1;
        return (l1 << 8) + k1;
    }

    public int decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = (abyte0[i + 0] << 8) + (abyte0[i + 1] & 0xff);
        int l = (abyte0[i + 2] << 8) + (abyte0[i + 3] & 0xff);
        int i1 = (abyte0[i + 4] << 8) + (abyte0[i + 5] & 0xff);
        int j1 = (abyte0[i + 6] << 8) + (abyte0[i + 7] & 0xff);
        int k1 = 31;
        for(int l1 = 0; l1 < 2; l1++)
        {
            for(int i2 = 0; i2 < 8; i2++)
            {
                int k2 = i1;
                i1 = j1;
                j1 = k;
                k = h(k1, l);
                l = k ^ k2 ^ k1 + 1;
                k1--;
            }

            for(int j2 = 0; j2 < 8; j2++)
            {
                int l2 = i1;
                i1 = j1;
                j1 = l ^ k ^ k1 + 1;
                k = h(k1, l);
                l = l2;
                k1--;
            }

        }

        abyte1[j + 0] = (byte)(k >> 8);
        abyte1[j + 1] = (byte)k;
        abyte1[j + 2] = (byte)(l >> 8);
        abyte1[j + 3] = (byte)l;
        abyte1[j + 4] = (byte)(i1 >> 8);
        abyte1[j + 5] = (byte)i1;
        abyte1[j + 6] = (byte)(j1 >> 8);
        abyte1[j + 7] = (byte)j1;
        return 8;
    }

    static final int BLOCK_SIZE = 8;
    static short ftable[] = {
        163, 215, 9, 131, 248, 72, 246, 244, 179, 33, 
        21, 120, 153, 177, 175, 249, 231, 45, 77, 138, 
        206, 76, 202, 46, 82, 149, 217, 30, 78, 56, 
        68, 40, 10, 223, 2, 160, 23, 241, 96, 104, 
        18, 183, 122, 195, 233, 250, 61, 83, 150, 132, 
        107, 186, 242, 99, 154, 25, 124, 174, 229, 245, 
        247, 22, 106, 162, 57, 182, 123, 15, 193, 147, 
        129, 27, 238, 180, 26, 234, 208, 145, 47, 184, 
        85, 185, 218, 133, 63, 65, 191, 224, 90, 88, 
        128, 95, 102, 11, 216, 144, 53, 213, 192, 167, 
        51, 6, 101, 105, 69, 0, 148, 86, 109, 152, 
        155, 118, 151, 252, 178, 194, 176, 254, 219, 32, 
        225, 235, 214, 228, 221, 71, 74, 29, 66, 237, 
        158, 110, 73, 60, 205, 67, 39, 210, 7, 212, 
        222, 199, 103, 24, 137, 203, 48, 31, 141, 198, 
        143, 170, 200, 116, 220, 201, 93, 92, 49, 164, 
        112, 136, 97, 44, 159, 13, 43, 135, 80, 130, 
        84, 100, 38, 125, 3, 64, 52, 75, 28, 115, 
        209, 196, 253, 59, 204, 251, 127, 171, 230, 62, 
        91, 165, 173, 4, 35, 156, 20, 81, 34, 240, 
        41, 121, 113, 126, 255, 140, 14, 226, 12, 239, 
        188, 114, 117, 111, 55, 161, 236, 211, 142, 98, 
        139, 134, 16, 232, 8, 119, 17, 190, 146, 79, 
        36, 197, 50, 54, 157, 207, 243, 166, 187, 172, 
        94, 108, 169, 19, 87, 37, 181, 227, 189, 168, 
        58, 1, 5, 89, 42, 70
    };
    private int key0[];
    private int key1[];
    private int key2[];
    private int key3[];
    private boolean encrypting;

}
