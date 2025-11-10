// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class IDEAEngine
    implements BlockCipher
{

    public IDEAEngine()
    {
        workingKey = null;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof KeyParameter)
        {
            workingKey = generateWorkingKey(flag, ((KeyParameter)cipherparameters).getKey());
            return;
        } else
        {
            throw new IllegalArgumentException("invalid parameter passed to IDEA init - " + cipherparameters.getClass().getName());
        }
    }

    public String getAlgorithmName()
    {
        return "IDEA";
    }

    public int getBlockSize()
    {
        return 8;
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        if(workingKey == null)
            throw new IllegalStateException("IDEA engine not initialised");
        if(i + 8 > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + 8 > abyte1.length)
        {
            throw new DataLengthException("output buffer too short");
        } else
        {
            ideaFunc(workingKey, abyte0, i, abyte1, j);
            return 8;
        }
    }

    public void reset()
    {
    }

    private int bytesToWord(byte abyte0[], int i)
    {
        return (abyte0[i] << 8 & 0xff00) + (abyte0[i + 1] & 0xff);
    }

    private void wordToBytes(int i, byte abyte0[], int j)
    {
        abyte0[j] = (byte)(i >>> 8);
        abyte0[j + 1] = (byte)i;
    }

    private int mul(int i, int j)
    {
        if(i == 0)
            i = 0x10001 - j;
        else
        if(j == 0)
        {
            i = 0x10001 - i;
        } else
        {
            int k = i * j;
            j = k & 0xffff;
            i = k >>> 16;
            i = (j - i) + (j >= i ? 0 : 1);
        }
        return i & 0xffff;
    }

    private void ideaFunc(int ai[], byte abyte0[], int i, byte abyte1[], int j)
    {
        int i2 = 0;
        int k = bytesToWord(abyte0, i);
        int l = bytesToWord(abyte0, i + 2);
        int i1 = bytesToWord(abyte0, i + 4);
        int j1 = bytesToWord(abyte0, i + 6);
        for(int j2 = 0; j2 < 8; j2++)
        {
            k = mul(k, ai[i2++]);
            l += ai[i2++];
            l &= 0xffff;
            i1 += ai[i2++];
            i1 &= 0xffff;
            j1 = mul(j1, ai[i2++]);
            int k1 = l;
            int l1 = i1;
            i1 ^= k;
            l ^= j1;
            i1 = mul(i1, ai[i2++]);
            l += i1;
            l &= 0xffff;
            l = mul(l, ai[i2++]);
            i1 += l;
            i1 &= 0xffff;
            k ^= l;
            j1 ^= i1;
            l ^= l1;
            i1 ^= k1;
        }

        wordToBytes(mul(k, ai[i2++]), abyte1, j);
        wordToBytes(i1 + ai[i2++], abyte1, j + 2);
        wordToBytes(l + ai[i2++], abyte1, j + 4);
        wordToBytes(mul(j1, ai[i2]), abyte1, j + 6);
    }

    private int[] expandKey(byte abyte0[])
    {
        int ai[] = new int[52];
        if(abyte0.length < 16)
        {
            byte abyte1[] = new byte[16];
            System.arraycopy(abyte0, 0, abyte1, abyte1.length - abyte0.length, abyte0.length);
            abyte0 = abyte1;
        }
        for(int i = 0; i < 8; i++)
            ai[i] = bytesToWord(abyte0, i * 2);

        for(int j = 8; j < 52; j++)
        {
            if((j & 7) < 6)
            {
                ai[j] = ((ai[j - 7] & 0x7f) << 9 | ai[j - 6] >> 7) & 0xffff;
                continue;
            }
            if((j & 7) == 6)
                ai[j] = ((ai[j - 7] & 0x7f) << 9 | ai[j - 14] >> 7) & 0xffff;
            else
                ai[j] = ((ai[j - 15] & 0x7f) << 9 | ai[j - 14] >> 7) & 0xffff;
        }

        return ai;
    }

    private int mulInv(int i)
    {
        if(i < 2)
            return i;
        int j = 1;
        int k = 0x10001 / i;
        for(int i1 = 0x10001 % i; i1 != 1;)
        {
            int l = i / i1;
            i %= i1;
            j = j + k * l & 0xffff;
            if(i == 1)
                return j;
            l = i1 / i;
            i1 %= i;
            k = k + j * l & 0xffff;
        }

        return 1 - k & 0xffff;
    }

    int addInv(int i)
    {
        return 0 - i & 0xffff;
    }

    private int[] invertKey(int ai[])
    {
        int i1 = 52;
        int ai1[] = new int[52];
        int j1 = 0;
        int i = mulInv(ai[j1++]);
        int j = addInv(ai[j1++]);
        int k = addInv(ai[j1++]);
        int l = mulInv(ai[j1++]);
        ai1[--i1] = l;
        ai1[--i1] = k;
        ai1[--i1] = j;
        ai1[--i1] = i;
        for(int k1 = 1; k1 < 8; k1++)
        {
            i = ai[j1++];
            j = ai[j1++];
            ai1[--i1] = j;
            ai1[--i1] = i;
            i = mulInv(ai[j1++]);
            j = addInv(ai[j1++]);
            k = addInv(ai[j1++]);
            l = mulInv(ai[j1++]);
            ai1[--i1] = l;
            ai1[--i1] = j;
            ai1[--i1] = k;
            ai1[--i1] = i;
        }

        i = ai[j1++];
        j = ai[j1++];
        ai1[--i1] = j;
        ai1[--i1] = i;
        i = mulInv(ai[j1++]);
        j = addInv(ai[j1++]);
        k = addInv(ai[j1++]);
        l = mulInv(ai[j1]);
        ai1[--i1] = l;
        ai1[--i1] = k;
        ai1[--i1] = j;
        ai1[--i1] = i;
        return ai1;
    }

    private int[] generateWorkingKey(boolean flag, byte abyte0[])
    {
        if(flag)
            return expandKey(abyte0);
        else
            return invertKey(expandKey(abyte0));
    }

    protected static final int BLOCK_SIZE = 8;
    private int workingKey[];
    private static final int MASK = 65535;
    private static final int BASE = 0x10001;
}
