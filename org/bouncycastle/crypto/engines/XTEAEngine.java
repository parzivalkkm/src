// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class XTEAEngine
    implements BlockCipher
{

    public XTEAEngine()
    {
        _S = new int[4];
        _initialised = false;
    }

    public String getAlgorithmName()
    {
        return "XTEA";
    }

    public int getBlockSize()
    {
        return 8;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(!(cipherparameters instanceof KeyParameter))
        {
            throw new IllegalArgumentException("invalid parameter passed to TEA init - " + cipherparameters.getClass().getName());
        } else
        {
            _forEncryption = flag;
            _initialised = true;
            KeyParameter keyparameter = (KeyParameter)cipherparameters;
            setKey(keyparameter.getKey());
            return;
        }
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        if(!_initialised)
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        if(i + 8 > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + 8 > abyte1.length)
            throw new DataLengthException("output buffer too short");
        else
            return _forEncryption ? encryptBlock(abyte0, i, abyte1, j) : decryptBlock(abyte0, i, abyte1, j);
    }

    public void reset()
    {
    }

    private void setKey(byte abyte0[])
    {
        _S[0] = bytesToInt(abyte0, 0);
        _S[1] = bytesToInt(abyte0, 4);
        _S[2] = bytesToInt(abyte0, 8);
        _S[3] = bytesToInt(abyte0, 12);
    }

    private int encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = bytesToInt(abyte0, i);
        int l = bytesToInt(abyte0, i + 4);
        int i1 = 0;
        for(int j1 = 0; j1 != 32; j1++)
        {
            k += (l << 4 ^ l >>> 5) + l ^ i1 + _S[i1 & 3];
            i1 += 0x9e3779b9;
            l += (k << 4 ^ k >>> 5) + k ^ i1 + _S[i1 >>> 11 & 3];
        }

        unpackInt(k, abyte1, j);
        unpackInt(l, abyte1, j + 4);
        return 8;
    }

    private int decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = bytesToInt(abyte0, i);
        int l = bytesToInt(abyte0, i + 4);
        int i1 = 0xc6ef3720;
        for(int j1 = 0; j1 != 32; j1++)
        {
            l -= (k << 4 ^ k >>> 5) + k ^ i1 + _S[i1 >>> 11 & 3];
            i1 -= 0x9e3779b9;
            k -= (l << 4 ^ l >>> 5) + l ^ i1 + _S[i1 & 3];
        }

        unpackInt(k, abyte1, j);
        unpackInt(l, abyte1, j + 4);
        return 8;
    }

    private int bytesToInt(byte abyte0[], int i)
    {
        return abyte0[i++] << 24 | (abyte0[i++] & 0xff) << 16 | (abyte0[i++] & 0xff) << 8 | abyte0[i] & 0xff;
    }

    private void unpackInt(int i, byte abyte0[], int j)
    {
        abyte0[j++] = (byte)(i >>> 24);
        abyte0[j++] = (byte)(i >>> 16);
        abyte0[j++] = (byte)(i >>> 8);
        abyte0[j] = (byte)i;
    }

    private static final int rounds = 32;
    private static final int block_size = 8;
    private static final int key_size = 16;
    private static final int delta = 0x9e3779b9;
    private static final int d_sum = 0xc6ef3720;
    private int _S[];
    private boolean _initialised;
    private boolean _forEncryption;
}
