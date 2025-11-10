// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithSBox;

public class GOST28147Mac
    implements Mac
{

    public GOST28147Mac()
    {
        blockSize = 8;
        macSize = 4;
        firstStep = true;
        workingKey = null;
        mac = new byte[blockSize];
        buf = new byte[blockSize];
        bufOff = 0;
    }

    private int[] generateWorkingKey(byte abyte0[])
    {
        if(abyte0.length != 32)
            throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
        int ai[] = new int[8];
        for(int i = 0; i != 8; i++)
            ai[i] = bytesToint(abyte0, i * 4);

        return ai;
    }

    public void init(CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        reset();
        buf = new byte[blockSize];
        if(cipherparameters instanceof ParametersWithSBox)
        {
            ParametersWithSBox parameterswithsbox = (ParametersWithSBox)cipherparameters;
            System.arraycopy(parameterswithsbox.getSBox(), 0, S, 0, parameterswithsbox.getSBox().length);
            if(parameterswithsbox.getParameters() != null)
                workingKey = generateWorkingKey(((KeyParameter)parameterswithsbox.getParameters()).getKey());
        } else
        if(cipherparameters instanceof KeyParameter)
            workingKey = generateWorkingKey(((KeyParameter)cipherparameters).getKey());
        else
            throw new IllegalArgumentException("invalid parameter passed to GOST28147 init - " + cipherparameters.getClass().getName());
    }

    public String getAlgorithmName()
    {
        return "GOST28147Mac";
    }

    public int getMacSize()
    {
        return macSize;
    }

    private int gost28147_mainStep(int i, int j)
    {
        int k = j + i;
        int l = S[0 + (k >> 0 & 0xf)] << 0;
        l += S[16 + (k >> 4 & 0xf)] << 4;
        l += S[32 + (k >> 8 & 0xf)] << 8;
        l += S[48 + (k >> 12 & 0xf)] << 12;
        l += S[64 + (k >> 16 & 0xf)] << 16;
        l += S[80 + (k >> 20 & 0xf)] << 20;
        l += S[96 + (k >> 24 & 0xf)] << 24;
        l += S[112 + (k >> 28 & 0xf)] << 28;
        return l << 11 | l >>> 21;
    }

    private void gost28147MacFunc(int ai[], byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = bytesToint(abyte0, i);
        int l = bytesToint(abyte0, i + 4);
        for(int j1 = 0; j1 < 2; j1++)
        {
            for(int k1 = 0; k1 < 8; k1++)
            {
                int i1 = k;
                k = l ^ gost28147_mainStep(k, ai[k1]);
                l = i1;
            }

        }

        intTobytes(k, abyte1, j);
        intTobytes(l, abyte1, j + 4);
    }

    private int bytesToint(byte abyte0[], int i)
    {
        return (abyte0[i + 3] << 24 & 0xff000000) + (abyte0[i + 2] << 16 & 0xff0000) + (abyte0[i + 1] << 8 & 0xff00) + (abyte0[i] & 0xff);
    }

    private void intTobytes(int i, byte abyte0[], int j)
    {
        abyte0[j + 3] = (byte)(i >>> 24);
        abyte0[j + 2] = (byte)(i >>> 16);
        abyte0[j + 1] = (byte)(i >>> 8);
        abyte0[j] = (byte)i;
    }

    private byte[] CM5func(byte abyte0[], int i, byte abyte1[])
    {
        byte abyte2[] = new byte[abyte0.length - i];
        System.arraycopy(abyte0, i, abyte2, 0, abyte1.length);
        for(int j = 0; j != abyte1.length; j++)
            abyte2[j] = (byte)(abyte2[j] ^ abyte1[j]);

        return abyte2;
    }

    public void update(byte byte0)
        throws IllegalStateException
    {
        if(bufOff == buf.length)
        {
            byte abyte0[] = new byte[buf.length];
            System.arraycopy(buf, 0, abyte0, 0, mac.length);
            if(firstStep)
                firstStep = false;
            else
                abyte0 = CM5func(buf, 0, mac);
            gost28147MacFunc(workingKey, abyte0, 0, mac, 0);
            bufOff = 0;
        }
        buf[bufOff++] = byte0;
    }

    public void update(byte abyte0[], int i, int j)
        throws DataLengthException, IllegalStateException
    {
        if(j < 0)
            throw new IllegalArgumentException("Can't have a negative input length!");
        int k = blockSize - bufOff;
        if(j > k)
        {
            System.arraycopy(abyte0, i, buf, bufOff, k);
            byte abyte1[] = new byte[buf.length];
            System.arraycopy(buf, 0, abyte1, 0, mac.length);
            if(firstStep)
                firstStep = false;
            else
                abyte1 = CM5func(buf, 0, mac);
            gost28147MacFunc(workingKey, abyte1, 0, mac, 0);
            bufOff = 0;
            j -= k;
            for(i += k; j > blockSize; i += blockSize)
            {
                byte abyte2[] = CM5func(abyte0, i, mac);
                gost28147MacFunc(workingKey, abyte2, 0, mac, 0);
                j -= blockSize;
            }

        }
        System.arraycopy(abyte0, i, buf, bufOff, j);
        bufOff += j;
    }

    public int doFinal(byte abyte0[], int i)
        throws DataLengthException, IllegalStateException
    {
        for(; bufOff < blockSize; bufOff++)
            buf[bufOff] = 0;

        byte abyte1[] = new byte[buf.length];
        System.arraycopy(buf, 0, abyte1, 0, mac.length);
        if(firstStep)
            firstStep = false;
        else
            abyte1 = CM5func(buf, 0, mac);
        gost28147MacFunc(workingKey, abyte1, 0, mac, 0);
        System.arraycopy(mac, mac.length / 2 - macSize, abyte0, i, macSize);
        reset();
        return macSize;
    }

    public void reset()
    {
        for(int i = 0; i < buf.length; i++)
            buf[i] = 0;

        bufOff = 0;
        firstStep = true;
    }

    private int blockSize;
    private int macSize;
    private int bufOff;
    private byte buf[];
    private byte mac[];
    private boolean firstStep;
    private int workingKey[];
    private byte S[] = {
        9, 6, 3, 2, 8, 11, 1, 7, 10, 4, 
        14, 15, 12, 0, 13, 5, 3, 7, 14, 9, 
        8, 10, 15, 0, 5, 2, 6, 12, 11, 4, 
        13, 1, 14, 4, 6, 2, 11, 3, 13, 8, 
        12, 15, 5, 10, 0, 7, 1, 9, 14, 7, 
        10, 12, 13, 1, 3, 9, 0, 2, 11, 4, 
        15, 8, 5, 6, 11, 5, 1, 9, 8, 13, 
        15, 0, 14, 4, 2, 3, 12, 7, 10, 6, 
        3, 10, 13, 12, 1, 2, 0, 11, 7, 5, 
        9, 4, 8, 15, 14, 6, 1, 13, 2, 9, 
        7, 10, 6, 0, 8, 12, 4, 5, 15, 3, 
        11, 14, 11, 10, 15, 5, 0, 12, 14, 8, 
        6, 2, 3, 9, 1, 7, 13, 4
    };
}
