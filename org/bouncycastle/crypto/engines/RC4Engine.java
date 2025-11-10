// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class RC4Engine
    implements StreamCipher
{

    public RC4Engine()
    {
        engineState = null;
        x = 0;
        y = 0;
        workingKey = null;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof KeyParameter)
        {
            workingKey = ((KeyParameter)cipherparameters).getKey();
            setKey(workingKey);
            return;
        } else
        {
            throw new IllegalArgumentException("invalid parameter passed to RC4 init - " + cipherparameters.getClass().getName());
        }
    }

    public String getAlgorithmName()
    {
        return "RC4";
    }

    public byte returnByte(byte byte0)
    {
        x = x + 1 & 0xff;
        y = engineState[x] + y & 0xff;
        byte byte1 = engineState[x];
        engineState[x] = engineState[y];
        engineState[y] = byte1;
        return (byte)(byte0 ^ engineState[engineState[x] + engineState[y] & 0xff]);
    }

    public void processBytes(byte abyte0[], int i, int j, byte abyte1[], int k)
    {
        if(i + j > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(k + j > abyte1.length)
            throw new DataLengthException("output buffer too short");
        for(int l = 0; l < j; l++)
        {
            x = x + 1 & 0xff;
            y = engineState[x] + y & 0xff;
            byte byte0 = engineState[x];
            engineState[x] = engineState[y];
            engineState[y] = byte0;
            abyte1[l + k] = (byte)(abyte0[l + i] ^ engineState[engineState[x] + engineState[y] & 0xff]);
        }

    }

    public void reset()
    {
        setKey(workingKey);
    }

    private void setKey(byte abyte0[])
    {
        workingKey = abyte0;
        x = 0;
        y = 0;
        if(engineState == null)
            engineState = new byte[256];
        for(int i = 0; i < 256; i++)
            engineState[i] = (byte)i;

        int j = 0;
        int k = 0;
        for(int l = 0; l < 256; l++)
        {
            k = (abyte0[j] & 0xff) + engineState[l] + k & 0xff;
            byte byte0 = engineState[l];
            engineState[l] = engineState[k];
            engineState[k] = byte0;
            j = (j + 1) % abyte0.length;
        }

    }

    private static final int STATE_LENGTH = 256;
    private byte engineState[];
    private int x;
    private int y;
    private byte workingKey[];
}
