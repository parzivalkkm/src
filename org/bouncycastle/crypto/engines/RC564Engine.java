// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.RC5Parameters;

public class RC564Engine
    implements BlockCipher
{

    public RC564Engine()
    {
        _noRounds = 12;
        _S = null;
    }

    public String getAlgorithmName()
    {
        return "RC5-64";
    }

    public int getBlockSize()
    {
        return 16;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(!(cipherparameters instanceof RC5Parameters))
        {
            throw new IllegalArgumentException("invalid parameter passed to RC564 init - " + cipherparameters.getClass().getName());
        } else
        {
            RC5Parameters rc5parameters = (RC5Parameters)cipherparameters;
            forEncryption = flag;
            _noRounds = rc5parameters.getRounds();
            setKey(rc5parameters.getKey());
            return;
        }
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
        long al[] = new long[(abyte0.length + 7) / 8];
        for(int i = 0; i != abyte0.length; i++)
            al[i / 8] += (long)(abyte0[i] & 0xff) << 8 * (i % 8);

        _S = new long[2 * (_noRounds + 1)];
        _S[0] = 0xb7e151628aed2a6bL;
        for(int j = 1; j < _S.length; j++)
            _S[j] = _S[j - 1] + 0x9e3779b97f4a7c15L;

        int k;
        if(al.length > _S.length)
            k = 3 * al.length;
        else
            k = 3 * _S.length;
        long l = 0L;
        long l1 = 0L;
        int i1 = 0;
        int j1 = 0;
        for(int k1 = 0; k1 < k; k1++)
        {
            l = _S[i1] = rotateLeft(_S[i1] + l + l1, 3L);
            l1 = al[j1] = rotateLeft(al[j1] + l + l1, l + l1);
            i1 = (i1 + 1) % _S.length;
            j1 = (j1 + 1) % al.length;
        }

    }

    private int encryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        long l = bytesToWord(abyte0, i) + _S[0];
        long l1 = bytesToWord(abyte0, i + 8) + _S[1];
        for(int k = 1; k <= _noRounds; k++)
        {
            l = rotateLeft(l ^ l1, l1) + _S[2 * k];
            l1 = rotateLeft(l1 ^ l, l) + _S[2 * k + 1];
        }

        wordToBytes(l, abyte1, j);
        wordToBytes(l1, abyte1, j + 8);
        return 16;
    }

    private int decryptBlock(byte abyte0[], int i, byte abyte1[], int j)
    {
        long l = bytesToWord(abyte0, i);
        long l1 = bytesToWord(abyte0, i + 8);
        for(int k = _noRounds; k >= 1; k--)
        {
            l1 = rotateRight(l1 - _S[2 * k + 1], l) ^ l;
            l = rotateRight(l - _S[2 * k], l1) ^ l1;
        }

        wordToBytes(l - _S[0], abyte1, j);
        wordToBytes(l1 - _S[1], abyte1, j + 8);
        return 16;
    }

    private long rotateLeft(long l, long l1)
    {
        return l << (int)(l1 & 63L) | l >>> (int)(64L - (l1 & 63L));
    }

    private long rotateRight(long l, long l1)
    {
        return l >>> (int)(l1 & 63L) | l << (int)(64L - (l1 & 63L));
    }

    private long bytesToWord(byte abyte0[], int i)
    {
        long l = 0L;
        for(int j = 7; j >= 0; j--)
            l = (l << 8) + (long)(abyte0[j + i] & 0xff);

        return l;
    }

    private void wordToBytes(long l, byte abyte0[], int i)
    {
        for(int j = 0; j < 8; j++)
        {
            abyte0[j + i] = (byte)(int)l;
            l >>>= 8;
        }

    }

    private static final int wordSize = 64;
    private static final int bytesPerWord = 8;
    private int _noRounds;
    private long _S[];
    private static final long P64 = 0xb7e151628aed2a6bL;
    private static final long Q64 = 0x9e3779b97f4a7c15L;
    private boolean forEncryption;
}
