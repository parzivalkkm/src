// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class DESEngine
    implements BlockCipher
{

    public DESEngine()
    {
        workingKey = null;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof KeyParameter)
        {
            if(((KeyParameter)cipherparameters).getKey().length > 8)
            {
                throw new IllegalArgumentException("DES key too long - should be 8 bytes");
            } else
            {
                workingKey = generateWorkingKey(flag, ((KeyParameter)cipherparameters).getKey());
                return;
            }
        } else
        {
            throw new IllegalArgumentException("invalid parameter passed to DES init - " + cipherparameters.getClass().getName());
        }
    }

    public String getAlgorithmName()
    {
        return "DES";
    }

    public int getBlockSize()
    {
        return 8;
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        if(workingKey == null)
            throw new IllegalStateException("DES engine not initialised");
        if(i + 8 > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + 8 > abyte1.length)
        {
            throw new DataLengthException("output buffer too short");
        } else
        {
            desFunc(workingKey, abyte0, i, abyte1, j);
            return 8;
        }
    }

    public void reset()
    {
    }

    protected int[] generateWorkingKey(boolean flag, byte abyte0[])
    {
        int ai[] = new int[32];
        boolean aflag[] = new boolean[56];
        boolean aflag1[] = new boolean[56];
        for(int i = 0; i < 56; i++)
        {
            byte byte0 = pc1[i];
            aflag[i] = (abyte0[byte0 >>> 3] & bytebit[byte0 & 7]) != 0;
        }

        for(int j = 0; j < 16; j++)
        {
            int k1;
            if(flag)
                k1 = j << 1;
            else
                k1 = 15 - j << 1;
            int i2 = k1 + 1;
            ai[k1] = ai[i2] = 0;
            for(int j2 = 0; j2 < 28; j2++)
            {
                int l = j2 + totrot[j];
                if(l < 28)
                    aflag1[j2] = aflag[l];
                else
                    aflag1[j2] = aflag[l - 28];
            }

            for(int k2 = 28; k2 < 56; k2++)
            {
                int i1 = k2 + totrot[j];
                if(i1 < 56)
                    aflag1[k2] = aflag[i1];
                else
                    aflag1[k2] = aflag[i1 - 28];
            }

            for(int l2 = 0; l2 < 24; l2++)
            {
                if(aflag1[pc2[l2]])
                    ai[k1] |= bigbyte[l2];
                if(aflag1[pc2[l2 + 24]])
                    ai[i2] |= bigbyte[l2];
            }

        }

        for(int k = 0; k != 32; k += 2)
        {
            int j1 = ai[k];
            int l1 = ai[k + 1];
            ai[k] = (j1 & 0xfc0000) << 6 | (j1 & 0xfc0) << 10 | (l1 & 0xfc0000) >>> 10 | (l1 & 0xfc0) >>> 6;
            ai[k + 1] = (j1 & 0x3f000) << 12 | (j1 & 0x3f) << 16 | (l1 & 0x3f000) >>> 4 | l1 & 0x3f;
        }

        return ai;
    }

    protected void desFunc(int ai[], byte abyte0[], int i, byte abyte1[], int j)
    {
        int i1 = (abyte0[i + 0] & 0xff) << 24;
        i1 |= (abyte0[i + 1] & 0xff) << 16;
        i1 |= (abyte0[i + 2] & 0xff) << 8;
        i1 |= abyte0[i + 3] & 0xff;
        int l = (abyte0[i + 4] & 0xff) << 24;
        l |= (abyte0[i + 5] & 0xff) << 16;
        l |= (abyte0[i + 6] & 0xff) << 8;
        l |= abyte0[i + 7] & 0xff;
        int k = (i1 >>> 4 ^ l) & 0xf0f0f0f;
        l ^= k;
        i1 ^= k << 4;
        k = (i1 >>> 16 ^ l) & 0xffff;
        l ^= k;
        i1 ^= k << 16;
        k = (l >>> 2 ^ i1) & 0x33333333;
        i1 ^= k;
        l ^= k << 2;
        k = (l >>> 8 ^ i1) & 0xff00ff;
        i1 ^= k;
        l ^= k << 8;
        l = (l << 1 | l >>> 31 & 1) & -1;
        k = (i1 ^ l) & 0xaaaaaaaa;
        i1 ^= k;
        l ^= k;
        i1 = (i1 << 1 | i1 >>> 31 & 1) & -1;
        for(int j1 = 0; j1 < 8; j1++)
        {
            k = l << 28 | l >>> 4;
            k ^= ai[j1 * 4 + 0];
            int k1 = SP7[k & 0x3f];
            k1 |= SP5[k >>> 8 & 0x3f];
            k1 |= SP3[k >>> 16 & 0x3f];
            k1 |= SP1[k >>> 24 & 0x3f];
            k = l ^ ai[j1 * 4 + 1];
            k1 |= SP8[k & 0x3f];
            k1 |= SP6[k >>> 8 & 0x3f];
            k1 |= SP4[k >>> 16 & 0x3f];
            k1 |= SP2[k >>> 24 & 0x3f];
            i1 ^= k1;
            k = i1 << 28 | i1 >>> 4;
            k ^= ai[j1 * 4 + 2];
            k1 = SP7[k & 0x3f];
            k1 |= SP5[k >>> 8 & 0x3f];
            k1 |= SP3[k >>> 16 & 0x3f];
            k1 |= SP1[k >>> 24 & 0x3f];
            k = i1 ^ ai[j1 * 4 + 3];
            k1 |= SP8[k & 0x3f];
            k1 |= SP6[k >>> 8 & 0x3f];
            k1 |= SP4[k >>> 16 & 0x3f];
            k1 |= SP2[k >>> 24 & 0x3f];
            l ^= k1;
        }

        l = l << 31 | l >>> 1;
        k = (i1 ^ l) & 0xaaaaaaaa;
        i1 ^= k;
        l ^= k;
        i1 = i1 << 31 | i1 >>> 1;
        k = (i1 >>> 8 ^ l) & 0xff00ff;
        l ^= k;
        i1 ^= k << 8;
        k = (i1 >>> 2 ^ l) & 0x33333333;
        l ^= k;
        i1 ^= k << 2;
        k = (l >>> 16 ^ i1) & 0xffff;
        i1 ^= k;
        l ^= k << 16;
        k = (l >>> 4 ^ i1) & 0xf0f0f0f;
        i1 ^= k;
        l ^= k << 4;
        abyte1[j + 0] = (byte)(l >>> 24 & 0xff);
        abyte1[j + 1] = (byte)(l >>> 16 & 0xff);
        abyte1[j + 2] = (byte)(l >>> 8 & 0xff);
        abyte1[j + 3] = (byte)(l & 0xff);
        abyte1[j + 4] = (byte)(i1 >>> 24 & 0xff);
        abyte1[j + 5] = (byte)(i1 >>> 16 & 0xff);
        abyte1[j + 6] = (byte)(i1 >>> 8 & 0xff);
        abyte1[j + 7] = (byte)(i1 & 0xff);
    }

    protected static final int BLOCK_SIZE = 8;
    private int workingKey[];
    private static final short Df_Key[] = {
        1, 35, 69, 103, 137, 171, 205, 239, 254, 220, 
        186, 152, 118, 84, 50, 16, 137, 171, 205, 239, 
        1, 35, 69, 103
    };
    private static final short bytebit[] = {
        128, 64, 32, 16, 8, 4, 2, 1
    };
    private static final int bigbyte[] = {
        0x800000, 0x400000, 0x200000, 0x100000, 0x80000, 0x40000, 0x20000, 0x10000, 32768, 16384, 
        8192, 4096, 2048, 1024, 512, 256, 128, 64, 32, 16, 
        8, 4, 2, 1
    };
    private static final byte pc1[] = {
        56, 48, 40, 32, 24, 16, 8, 0, 57, 49, 
        41, 33, 25, 17, 9, 1, 58, 50, 42, 34, 
        26, 18, 10, 2, 59, 51, 43, 35, 62, 54, 
        46, 38, 30, 22, 14, 6, 61, 53, 45, 37, 
        29, 21, 13, 5, 60, 52, 44, 36, 28, 20, 
        12, 4, 27, 19, 11, 3
    };
    private static final byte totrot[] = {
        1, 2, 4, 6, 8, 10, 12, 14, 15, 17, 
        19, 21, 23, 25, 27, 28
    };
    private static final byte pc2[] = {
        13, 16, 10, 23, 0, 4, 2, 27, 14, 5, 
        20, 9, 22, 18, 11, 3, 25, 7, 15, 6, 
        26, 19, 12, 1, 40, 51, 30, 36, 46, 54, 
        29, 39, 50, 44, 32, 47, 43, 48, 38, 55, 
        33, 52, 45, 41, 49, 35, 28, 31
    };
    private static final int SP1[] = {
        0x1010400, 0, 0x10000, 0x1010404, 0x1010004, 0x10404, 4, 0x10000, 1024, 0x1010400, 
        0x1010404, 1024, 0x1000404, 0x1010004, 0x1000000, 4, 1028, 0x1000400, 0x1000400, 0x10400, 
        0x10400, 0x1010000, 0x1010000, 0x1000404, 0x10004, 0x1000004, 0x1000004, 0x10004, 0, 1028, 
        0x10404, 0x1000000, 0x10000, 0x1010404, 4, 0x1010000, 0x1010400, 0x1000000, 0x1000000, 1024, 
        0x1010004, 0x10000, 0x10400, 0x1000004, 1024, 4, 0x1000404, 0x10404, 0x1010404, 0x10004, 
        0x1010000, 0x1000404, 0x1000004, 1028, 0x10404, 0x1010400, 1028, 0x1000400, 0x1000400, 0, 
        0x10004, 0x10400, 0, 0x1010004
    };
    private static final int SP2[] = {
        0x80108020, 0x80008000, 32768, 0x108020, 0x100000, 32, 0x80100020, 0x80008020, 0x80000020, 0x80108020, 
        0x80108000, 0x80000000, 0x80008000, 0x100000, 32, 0x80100020, 0x108000, 0x100020, 0x80008020, 0, 
        0x80000000, 32768, 0x108020, 0x80100000, 0x100020, 0x80000020, 0, 0x108000, 32800, 0x80108000, 
        0x80100000, 32800, 0, 0x108020, 0x80100020, 0x100000, 0x80008020, 0x80100000, 0x80108000, 32768, 
        0x80100000, 0x80008000, 32, 0x80108020, 0x108020, 32, 32768, 0x80000000, 32800, 0x80108000, 
        0x100000, 0x80000020, 0x100020, 0x80008020, 0x80000020, 0x100020, 0x108000, 0, 0x80008000, 32800, 
        0x80000000, 0x80100020, 0x80108020, 0x108000
    };
    private static final int SP3[] = {
        520, 0x8020200, 0, 0x8020008, 0x8000200, 0, 0x20208, 0x8000200, 0x20008, 0x8000008, 
        0x8000008, 0x20000, 0x8020208, 0x20008, 0x8020000, 520, 0x8000000, 8, 0x8020200, 512, 
        0x20200, 0x8020000, 0x8020008, 0x20208, 0x8000208, 0x20200, 0x20000, 0x8000208, 8, 0x8020208, 
        512, 0x8000000, 0x8020200, 0x8000000, 0x20008, 520, 0x20000, 0x8020200, 0x8000200, 0, 
        512, 0x20008, 0x8020208, 0x8000200, 0x8000008, 512, 0, 0x8020008, 0x8000208, 0x20000, 
        0x8000000, 0x8020208, 8, 0x20208, 0x20200, 0x8000008, 0x8020000, 0x8000208, 520, 0x8020000, 
        0x20208, 8, 0x8020008, 0x20200
    };
    private static final int SP4[] = {
        0x802001, 8321, 8321, 128, 0x802080, 0x800081, 0x800001, 8193, 0, 0x802000, 
        0x802000, 0x802081, 129, 0, 0x800080, 0x800001, 1, 8192, 0x800000, 0x802001, 
        128, 0x800000, 8193, 8320, 0x800081, 1, 8320, 0x800080, 8192, 0x802080, 
        0x802081, 129, 0x800080, 0x800001, 0x802000, 0x802081, 129, 0, 0, 0x802000, 
        8320, 0x800080, 0x800081, 1, 0x802001, 8321, 8321, 128, 0x802081, 129, 
        1, 8192, 0x800001, 8193, 0x802080, 0x800081, 8193, 8320, 0x800000, 0x802001, 
        128, 0x800000, 8192, 0x802080
    };
    private static final int SP5[] = {
        256, 0x2080100, 0x2080000, 0x42000100, 0x80000, 256, 0x40000000, 0x2080000, 0x40080100, 0x80000, 
        0x2000100, 0x40080100, 0x42000100, 0x42080000, 0x80100, 0x40000000, 0x2000000, 0x40080000, 0x40080000, 0, 
        0x40000100, 0x42080100, 0x42080100, 0x2000100, 0x42080000, 0x40000100, 0, 0x42000000, 0x2080100, 0x2000000, 
        0x42000000, 0x80100, 0x80000, 0x42000100, 256, 0x2000000, 0x40000000, 0x2080000, 0x42000100, 0x40080100, 
        0x2000100, 0x40000000, 0x42080000, 0x2080100, 0x40080100, 256, 0x2000000, 0x42080000, 0x42080100, 0x80100, 
        0x42000000, 0x42080100, 0x2080000, 0, 0x40080000, 0x42000000, 0x80100, 0x2000100, 0x40000100, 0x80000, 
        0, 0x40080000, 0x2080100, 0x40000100
    };
    private static final int SP6[] = {
        0x20000010, 0x20400000, 16384, 0x20404010, 0x20400000, 16, 0x20404010, 0x400000, 0x20004000, 0x404010, 
        0x400000, 0x20000010, 0x400010, 0x20004000, 0x20000000, 16400, 0, 0x400010, 0x20004010, 16384, 
        0x404000, 0x20004010, 16, 0x20400010, 0x20400010, 0, 0x404010, 0x20404000, 16400, 0x404000, 
        0x20404000, 0x20000000, 0x20004000, 16, 0x20400010, 0x404000, 0x20404010, 0x400000, 16400, 0x20000010, 
        0x400000, 0x20004000, 0x20000000, 16400, 0x20000010, 0x20404010, 0x404000, 0x20400000, 0x404010, 0x20404000, 
        0, 0x20400010, 16, 16384, 0x20400000, 0x404010, 16384, 0x400010, 0x20004010, 0, 
        0x20404000, 0x20000000, 0x400010, 0x20004010
    };
    private static final int SP7[] = {
        0x200000, 0x4200002, 0x4000802, 0, 2048, 0x4000802, 0x200802, 0x4200800, 0x4200802, 0x200000, 
        0, 0x4000002, 2, 0x4000000, 0x4200002, 2050, 0x4000800, 0x200802, 0x200002, 0x4000800, 
        0x4000002, 0x4200000, 0x4200800, 0x200002, 0x4200000, 2048, 2050, 0x4200802, 0x200800, 2, 
        0x4000000, 0x200800, 0x4000000, 0x200800, 0x200000, 0x4000802, 0x4000802, 0x4200002, 0x4200002, 2, 
        0x200002, 0x4000000, 0x4000800, 0x200000, 0x4200800, 2050, 0x200802, 0x4200800, 2050, 0x4000002, 
        0x4200802, 0x4200000, 0x200800, 0, 2, 0x4200802, 0, 0x200802, 0x4200000, 2048, 
        0x4000002, 0x4000800, 2048, 0x200002
    };
    private static final int SP8[] = {
        0x10001040, 4096, 0x40000, 0x10041040, 0x10000000, 0x10001040, 64, 0x10000000, 0x40040, 0x10040000, 
        0x10041040, 0x41000, 0x10041000, 0x41040, 4096, 64, 0x10040000, 0x10000040, 0x10001000, 4160, 
        0x41000, 0x40040, 0x10040040, 0x10041000, 4160, 0, 0, 0x10040040, 0x10000040, 0x10001000, 
        0x41040, 0x40000, 0x41040, 0x40000, 0x10041000, 4096, 64, 0x10040040, 4096, 0x41040, 
        0x10001000, 64, 0x10000040, 0x10040000, 0x10040040, 0x10000000, 0x40000, 0x10001040, 0, 0x10041040, 
        0x40040, 0x10000040, 0x10040000, 0x10001000, 0x10001040, 0, 0x10041040, 0x41000, 0x41000, 4160, 
        4160, 0x40040, 0x10000000, 0x10041000
    };

}
