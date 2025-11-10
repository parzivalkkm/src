// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class RC6Engine
    implements BlockCipher
{

    public RC6Engine()
    {
        _S = null;
    }

    public String getAlgorithmName()
    {
        return "RC6";
    }

    public int getBlockSize()
    {
        return 16;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(!(cipherparameters instanceof KeyParameter))
        {
            throw new IllegalArgumentException("invalid parameter passed to RC6 init - " + cipherparameters.getClass().getName());
        } else
        {
            KeyParameter keyparameter = (KeyParameter)cipherparameters;
            forEncryption = flag;
            setKey(keyparameter.getKey());
            return;
        }
    }

    public int processBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = getBlockSize();
        if(_S == null)
            throw new IllegalStateException("RC6 engine not initialised");
        if(i + k > abyte0.length)
            throw new DataLengthException("input buffer too short");
        if(j + k > abyte1.length)
            throw new DataLengthException("output buffer too short");
        else
            return forEncryption ? encryptBlock(abyte0, i, abyte1, j) : decryptBlock(abyte0, i, abyte1, j);
    }

    public void reset()
    {
    }

    private void setKey(byte abyte0[])
    {
        int i = (abyte0.length + 3) / 4;
        if(i == 0)
            i = 1;
        int ai[] = new int[((abyte0.length + 4) - 1) / 4];
        for(int j = abyte0.length - 1; j >= 0; j--)
            ai[j / 4] = (ai[j / 4] << 8) + (abyte0[j] & 0xff);

        _S = new int[44];
        _S[0] = 0xb7e15163;
        for(int k = 1; k < _S.length; k++)
            _S[k] = _S[k - 1] + 0x9e3779b9;

        int l;
        if(ai.length > _S.length)
            l = 3 * ai.length;
        else
            l = 3 * _S.length;
        int i1 = 0;
        int j1 = 0;
        int k1 = 0;
        int l1 = 0;
        for(int i2 = 0; i2 < l; i2++)
        {
            i1 = _S[k1] = rotateLeft(_S[k1] + i1 + j1, 3);
            j1 = ai[l1] = rotateLeft(ai[l1] + i1 + j1, i1 + j1);
            k1 = (k1 + 1) % _S.length;
            l1 = (l1 + 1) % ai.length;
        }

    }

    private int encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = bytesToWord(abyte0, i);
        int l = bytesToWord(abyte0, i + 4);
        int i1 = bytesToWord(abyte0, i + 8);
        int j1 = bytesToWord(abyte0, i + 12);
        l += _S[0];
        j1 += _S[1];
        for(int k1 = 1; k1 <= 20; k1++)
        {
            int l1 = 0;
            int i2 = 0;
            l1 = l * (2 * l + 1);
            l1 = rotateLeft(l1, 5);
            i2 = j1 * (2 * j1 + 1);
            i2 = rotateLeft(i2, 5);
            k ^= l1;
            k = rotateLeft(k, i2);
            k += _S[2 * k1];
            i1 ^= i2;
            i1 = rotateLeft(i1, l1);
            i1 += _S[2 * k1 + 1];
            int j2 = k;
            k = l;
            l = i1;
            i1 = j1;
            j1 = j2;
        }

        k += _S[42];
        i1 += _S[43];
        wordToBytes(k, abyte1, j);
        wordToBytes(l, abyte1, j + 4);
        wordToBytes(i1, abyte1, j + 8);
        wordToBytes(j1, abyte1, j + 12);
        return 16;
    }

    private int decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        int k = bytesToWord(abyte0, i);
        int l = bytesToWord(abyte0, i + 4);
        int i1 = bytesToWord(abyte0, i + 8);
        int j1 = bytesToWord(abyte0, i + 12);
        i1 -= _S[43];
        k -= _S[42];
        for(int k1 = 20; k1 >= 1; k1--)
        {
            int l1 = 0;
            int i2 = 0;
            int j2 = j1;
            j1 = i1;
            i1 = l;
            l = k;
            k = j2;
            l1 = l * (2 * l + 1);
            l1 = rotateLeft(l1, 5);
            i2 = j1 * (2 * j1 + 1);
            i2 = rotateLeft(i2, 5);
            i1 -= _S[2 * k1 + 1];
            i1 = rotateRight(i1, l1);
            i1 ^= i2;
            k -= _S[2 * k1];
            k = rotateRight(k, i2);
            k ^= l1;
        }

        j1 -= _S[1];
        l -= _S[0];
        wordToBytes(k, abyte1, j);
        wordToBytes(l, abyte1, j + 4);
        wordToBytes(i1, abyte1, j + 8);
        wordToBytes(j1, abyte1, j + 12);
        return 16;
    }

    private int rotateLeft(int i, int j)
    {
        return i << j | i >>> -j;
    }

    private int rotateRight(int i, int j)
    {
        return i >>> j | i << -j;
    }

    private int bytesToWord(byte abyte0[], int i)
    {
        int j = 0;
        for(int k = 3; k >= 0; k--)
            j = (j << 8) + (abyte0[k + i] & 0xff);

        return j;
    }

    private void wordToBytes(int i, byte abyte0[], int j)
    {
        for(int k = 0; k < 4; k++)
        {
            abyte0[k + j] = (byte)i;
            i >>>= 8;
        }

    }

    private static final int wordSize = 32;
    private static final int bytesPerWord = 4;
    private static final int _noRounds = 20;
    private int _S[];
    private static final int P32 = 0xb7e15163;
    private static final int Q32 = 0x9e3779b9;
    private static final int LGW = 5;
    private boolean forEncryption;
}
