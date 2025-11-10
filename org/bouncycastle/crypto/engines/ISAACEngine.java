// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class ISAACEngine
    implements StreamCipher
{

    public ISAACEngine()
    {
        engineState = null;
        results = null;
        a = 0;
        b = 0;
        c = 0;
        index = 0;
        keyStream = new byte[1024];
        workingKey = null;
        initialised = false;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(!(cipherparameters instanceof KeyParameter))
        {
            throw new IllegalArgumentException("invalid parameter passed to ISAAC init - " + cipherparameters.getClass().getName());
        } else
        {
            KeyParameter keyparameter = (KeyParameter)cipherparameters;
            setKey(keyparameter.getKey());
            return;
        }
    }

    public byte returnByte(byte byte0)
    {
        if(index == 0)
        {
            isaac();
            keyStream = intToByteLittle(results);
        }
        byte byte1 = (byte)(keyStream[index] ^ byte0);
        index = index + 1 & 0x3ff;
        return byte1;
    }

    public void processBytes(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        if(!initialised)
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        if(i + j > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(k + j > abyte1.length)
            throw new DataLengthException("output buffer too short");
        for(int l = 0; l < j; l++)
        {
            if(index == 0)
            {
                isaac();
                keyStream = intToByteLittle(results);
            }
            abyte1[l + k] = (byte)(keyStream[index] ^ abyte0[l + i]);
            index = index + 1 & 0x3ff;
        }

    }

    public String getAlgorithmName()
    {
        return "ISAAC";
    }

    public void reset()
    {
        setKey(workingKey);
    }

    private void setKey(byte abyte0[])
    {
        workingKey = abyte0;
        if(engineState == null)
            engineState = new int[256];
        if(results == null)
            results = new int[256];
        for(int i = 0; i < 256; i++)
            engineState[i] = results[i] = 0;

        a = b = c = 0;
        index = 0;
        byte abyte1[] = new byte[abyte0.length + (abyte0.length & 3)];
        System.arraycopy(abyte0, 0, abyte1, 0, abyte0.length);
        for(int j = 0; j < abyte1.length; j += 4)
            results[j >> 2] = byteToIntLittle(abyte1, j);

        int ai[] = new int[8];
        for(int k = 0; k < 8; k++)
            ai[k] = 0x9e3779b9;

        for(int l = 0; l < 4; l++)
            mix(ai);

        for(int i1 = 0; i1 < 2; i1++)
        {
            for(int j1 = 0; j1 < 256; j1 += 8)
            {
                for(int k1 = 0; k1 < 8; k1++)
                    ai[k1] += i1 >= 1 ? engineState[j1 + k1] : results[j1 + k1];

                mix(ai);
                for(int l1 = 0; l1 < 8; l1++)
                    engineState[j1 + l1] = ai[l1];

            }

        }

        isaac();
        initialised = true;
    }

    private void isaac()
    {
        b += ++c;
        for(int i = 0; i < 256; i++)
        {
            int j = engineState[i];
            switch(i & 3)
            {
            case 0: // '\0'
                a ^= a << 13;
                break;

            case 1: // '\001'
                a ^= a >>> 6;
                break;

            case 2: // '\002'
                a ^= a << 2;
                break;

            case 3: // '\003'
                a ^= a >>> 16;
                break;
            }
            a += engineState[i + 128 & 0xff];
            int k;
            engineState[i] = k = engineState[j >>> 2 & 0xff] + a + b;
            results[i] = b = engineState[k >>> 10 & 0xff] + j;
        }

    }

    private void mix(int ai[])
    {
        ai[0] ^= ai[1] << 11;
        ai[3] += ai[0];
        ai[1] += ai[2];
        ai[1] ^= ai[2] >>> 2;
        ai[4] += ai[1];
        ai[2] += ai[3];
        ai[2] ^= ai[3] << 8;
        ai[5] += ai[2];
        ai[3] += ai[4];
        ai[3] ^= ai[4] >>> 16;
        ai[6] += ai[3];
        ai[4] += ai[5];
        ai[4] ^= ai[5] << 10;
        ai[7] += ai[4];
        ai[5] += ai[6];
        ai[5] ^= ai[6] >>> 4;
        ai[0] += ai[5];
        ai[6] += ai[7];
        ai[6] ^= ai[7] << 8;
        ai[1] += ai[6];
        ai[7] += ai[0];
        ai[7] ^= ai[0] >>> 9;
        ai[2] += ai[7];
        ai[0] += ai[1];
    }

    private int byteToIntLittle(byte abyte0[], int i)
    {
        return abyte0[i++] & 0xff | (abyte0[i++] & 0xff) << 8 | (abyte0[i++] & 0xff) << 16 | abyte0[i++] << 24;
    }

    private byte[] intToByteLittle(int i)
    {
        byte abyte0[] = new byte[4];
        abyte0[3] = (byte)i;
        abyte0[2] = (byte)(i >>> 8);
        abyte0[1] = (byte)(i >>> 16);
        abyte0[0] = (byte)(i >>> 24);
        return abyte0;
    }

    private byte[] intToByteLittle(int ai[])
    {
        byte abyte0[] = new byte[4 * ai.length];
        int i = 0;
        for(int j = 0; i < ai.length; j += 4)
        {
            System.arraycopy(intToByteLittle(ai[i]), 0, abyte0, j, 4);
            i++;
        }

        return abyte0;
    }

    private final int sizeL = 8;
    private final int stateArraySize = 256;
    private int engineState[];
    private int results[];
    private int a;
    private int b;
    private int c;
    private int index;
    private byte keyStream[];
    private byte workingKey[];
    private boolean initialised;
}
