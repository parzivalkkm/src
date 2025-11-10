// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Strings;

public class Salsa20Engine
    implements StreamCipher
{

    public Salsa20Engine()
    {
        index = 0;
        engineState = new int[16];
        x = new int[16];
        keyStream = new byte[64];
        workingKey = null;
        workingIV = null;
        initialised = false;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(!(cipherparameters instanceof ParametersWithIV))
            throw new IllegalArgumentException("Salsa20 Init parameters must include an IV");
        ParametersWithIV parameterswithiv = (ParametersWithIV)cipherparameters;
        byte abyte0[] = parameterswithiv.getIV();
        if(abyte0 == null || abyte0.length != 8)
            throw new IllegalArgumentException("Salsa20 requires exactly 8 bytes of IV");
        if(!(parameterswithiv.getParameters() instanceof KeyParameter))
        {
            throw new IllegalArgumentException("Salsa20 Init parameters must include a key");
        } else
        {
            KeyParameter keyparameter = (KeyParameter)parameterswithiv.getParameters();
            workingKey = keyparameter.getKey();
            workingIV = abyte0;
            setKey(workingKey, workingIV);
            return;
        }
    }

    public String getAlgorithmName()
    {
        return "Salsa20";
    }

    public byte returnByte(byte byte0)
    {
        if(limitExceeded())
            throw new MaxBytesExceededException("2^70 byte limit per IV; Change IV");
        if(index == 0)
        {
            salsa20WordToByte(engineState, keyStream);
            engineState[8]++;
            if(engineState[8] == 0)
                engineState[9]++;
        }
        byte byte1 = (byte)(keyStream[index] ^ byte0);
        index = index + 1 & 0x3f;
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
        if(limitExceeded(j))
            throw new MaxBytesExceededException("2^70 byte limit per IV would be exceeded; Change IV");
        for(int l = 0; l < j; l++)
        {
            if(index == 0)
            {
                salsa20WordToByte(engineState, keyStream);
                engineState[8]++;
                if(engineState[8] == 0)
                    engineState[9]++;
            }
            abyte1[l + k] = (byte)(keyStream[index] ^ abyte0[l + i]);
            index = index + 1 & 0x3f;
        }

    }

    public void reset()
    {
        setKey(workingKey, workingIV);
    }

    private void setKey(byte abyte0[], byte abyte1[])
    {
        workingKey = abyte0;
        workingIV = abyte1;
        index = 0;
        resetCounter();
        byte byte0 = 0;
        engineState[1] = byteToIntLittle(workingKey, 0);
        engineState[2] = byteToIntLittle(workingKey, 4);
        engineState[3] = byteToIntLittle(workingKey, 8);
        engineState[4] = byteToIntLittle(workingKey, 12);
        byte abyte2[];
        if(workingKey.length == 32)
        {
            abyte2 = sigma;
            byte0 = 16;
        } else
        {
            abyte2 = tau;
        }
        engineState[11] = byteToIntLittle(workingKey, byte0);
        engineState[12] = byteToIntLittle(workingKey, byte0 + 4);
        engineState[13] = byteToIntLittle(workingKey, byte0 + 8);
        engineState[14] = byteToIntLittle(workingKey, byte0 + 12);
        engineState[0] = byteToIntLittle(abyte2, 0);
        engineState[5] = byteToIntLittle(abyte2, 4);
        engineState[10] = byteToIntLittle(abyte2, 8);
        engineState[15] = byteToIntLittle(abyte2, 12);
        engineState[6] = byteToIntLittle(workingIV, 0);
        engineState[7] = byteToIntLittle(workingIV, 4);
        engineState[8] = engineState[9] = 0;
        initialised = true;
    }

    private void salsa20WordToByte(int ai[], byte abyte0[])
    {
        System.arraycopy(ai, 0, x, 0, ai.length);
        for(int i = 0; i < 10; i++)
        {
            x[4] ^= rotl(x[0] + x[12], 7);
            x[8] ^= rotl(x[4] + x[0], 9);
            x[12] ^= rotl(x[8] + x[4], 13);
            x[0] ^= rotl(x[12] + x[8], 18);
            x[9] ^= rotl(x[5] + x[1], 7);
            x[13] ^= rotl(x[9] + x[5], 9);
            x[1] ^= rotl(x[13] + x[9], 13);
            x[5] ^= rotl(x[1] + x[13], 18);
            x[14] ^= rotl(x[10] + x[6], 7);
            x[2] ^= rotl(x[14] + x[10], 9);
            x[6] ^= rotl(x[2] + x[14], 13);
            x[10] ^= rotl(x[6] + x[2], 18);
            x[3] ^= rotl(x[15] + x[11], 7);
            x[7] ^= rotl(x[3] + x[15], 9);
            x[11] ^= rotl(x[7] + x[3], 13);
            x[15] ^= rotl(x[11] + x[7], 18);
            x[1] ^= rotl(x[0] + x[3], 7);
            x[2] ^= rotl(x[1] + x[0], 9);
            x[3] ^= rotl(x[2] + x[1], 13);
            x[0] ^= rotl(x[3] + x[2], 18);
            x[6] ^= rotl(x[5] + x[4], 7);
            x[7] ^= rotl(x[6] + x[5], 9);
            x[4] ^= rotl(x[7] + x[6], 13);
            x[5] ^= rotl(x[4] + x[7], 18);
            x[11] ^= rotl(x[10] + x[9], 7);
            x[8] ^= rotl(x[11] + x[10], 9);
            x[9] ^= rotl(x[8] + x[11], 13);
            x[10] ^= rotl(x[9] + x[8], 18);
            x[12] ^= rotl(x[15] + x[14], 7);
            x[13] ^= rotl(x[12] + x[15], 9);
            x[14] ^= rotl(x[13] + x[12], 13);
            x[15] ^= rotl(x[14] + x[13], 18);
        }

        int j = 0;
        for(int k = 0; k < 16; k++)
        {
            intToByteLittle(x[k] + ai[k], abyte0, j);
            j += 4;
        }

        for(int l = 16; l < x.length; l++)
        {
            intToByteLittle(x[l], abyte0, j);
            j += 4;
        }

    }

    private byte[] intToByteLittle(int i, byte abyte0[], int j)
    {
        abyte0[j] = (byte)i;
        abyte0[j + 1] = (byte)(i >>> 8);
        abyte0[j + 2] = (byte)(i >>> 16);
        abyte0[j + 3] = (byte)(i >>> 24);
        return abyte0;
    }

    private int rotl(int i, int j)
    {
        return i << j | i >>> -j;
    }

    private int byteToIntLittle(byte abyte0[], int i)
    {
        return abyte0[i] & 0xff | (abyte0[i + 1] & 0xff) << 8 | (abyte0[i + 2] & 0xff) << 16 | abyte0[i + 3] << 24;
    }

    private void resetCounter()
    {
        cW0 = 0;
        cW1 = 0;
        cW2 = 0;
    }

    private boolean limitExceeded()
    {
        cW0++;
        if(cW0 == 0)
        {
            cW1++;
            if(cW1 == 0)
            {
                cW2++;
                return (cW2 & 0x20) != 0;
            }
        }
        return false;
    }

    private boolean limitExceeded(int i)
    {
        if(cW0 >= 0)
        {
            cW0 += i;
        } else
        {
            cW0 += i;
            if(cW0 >= 0)
            {
                cW1++;
                if(cW1 == 0)
                {
                    cW2++;
                    return (cW2 & 0x20) != 0;
                }
            }
        }
        return false;
    }

    private static final int stateSize = 16;
    private static final byte sigma[] = Strings.toByteArray("expand 32-byte k");
    private static final byte tau[] = Strings.toByteArray("expand 16-byte k");
    private int index;
    private int engineState[];
    private int x[];
    private byte keyStream[];
    private byte workingKey[];
    private byte workingIV[];
    private boolean initialised;
    private int cW0;
    private int cW1;
    private int cW2;

}
