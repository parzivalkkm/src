// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.RC5Parameters;

public class RC532Engine
    implements BlockCipher
{

    public RC532Engine()
    {
        _noRounds = 12;
        _S = null;
    }

    public String getAlgorithmName()
    {
        return "RC5-32";
    }

    public int getBlockSize()
    {
        return 8;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof RC5Parameters)
        {
            RC5Parameters rc5parameters = (RC5Parameters)cipherparameters;
            _noRounds = rc5parameters.getRounds();
            setKey(rc5parameters.getKey());
        } else
        if(cipherparameters instanceof KeyParameter)
        {
            KeyParameter keyparameter = (KeyParameter)cipherparameters;
            setKey(keyparameter.getKey());
        } else
        {
            throw new IllegalArgumentException("invalid parameter passed to RC532 init - " + cipherparameters.getClass().getName());
        }
        forEncryption = flag;
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        return forEncryption ? encryptBlock(abyte0, i, abyte1, j) : decryptBlock(abyte0, i, abyte1, j);
    }

    public void reset()
    {
    }

    private void setKey(byte abyte0[])
    {
        int ai[] = new int[(abyte0.length + 3) / 4];
        for(int i = 0; i != abyte0.length; i++)
            ai[i / 4] += (abyte0[i] & 0xff) << 8 * (i % 4);

        _S = new int[2 * (_noRounds + 1)];
        _S[0] = 0xb7e15163;
        for(int j = 1; j < _S.length; j++)
            _S[j] = _S[j - 1] + 0x9e3779b9;

        int k;
        if(ai.length > _S.length)
            k = 3 * ai.length;
        else
            k = 3 * _S.length;
        int l = 0;
        int i1 = 0;
        int j1 = 0;
        int k1 = 0;
        for(int l1 = 0; l1 < k; l1++)
        {
            l = _S[j1] = rotateLeft(_S[j1] + l + i1, 3);
            i1 = ai[k1] = rotateLeft(ai[k1] + l + i1, l + i1);
            j1 = (j1 + 1) % _S.length;
            k1 = (k1 + 1) % ai.length;
        }

    }

    private int encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = bytesToWord(abyte0, i) + _S[0];
        int l = bytesToWord(abyte0, i + 4) + _S[1];
        for(int i1 = 1; i1 <= _noRounds; i1++)
        {
            k = rotateLeft(k ^ l, l) + _S[2 * i1];
            l = rotateLeft(l ^ k, k) + _S[2 * i1 + 1];
        }

        wordToBytes(k, abyte1, j);
        wordToBytes(l, abyte1, j + 4);
        return 8;
    }

    private int decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = bytesToWord(abyte0, i);
        int l = bytesToWord(abyte0, i + 4);
        for(int i1 = _noRounds; i1 >= 1; i1--)
        {
            l = rotateRight(l - _S[2 * i1 + 1], k) ^ k;
            k = rotateRight(k - _S[2 * i1], l) ^ l;
        }

        wordToBytes(k - _S[0], abyte1, j);
        wordToBytes(l - _S[1], abyte1, j + 4);
        return 8;
    }

    private int rotateLeft(int i, int j)
    {
        return i << (j & 0x1f) | i >>> 32 - (j & 0x1f);
    }

    private int rotateRight(int i, int j)
    {
        return i >>> (j & 0x1f) | i << 32 - (j & 0x1f);
    }

    private int bytesToWord(byte abyte0[], int i)
    {
        return abyte0[i] & 0xff | (abyte0[i + 1] & 0xff) << 8 | (abyte0[i + 2] & 0xff) << 16 | (abyte0[i + 3] & 0xff) << 24;
    }

    private void wordToBytes(int i, byte abyte0[], int j)
    {
        abyte0[j] = (byte)i;
        abyte0[j + 1] = (byte)(i >> 8);
        abyte0[j + 2] = (byte)(i >> 16);
        abyte0[j + 3] = (byte)(i >> 24);
    }

    private int _noRounds;
    private int _S[];
    private static final int P32 = 0xb7e15163;
    private static final int Q32 = 0x9e3779b9;
    private boolean forEncryption;
}
