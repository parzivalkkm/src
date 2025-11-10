// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.KeyParameter;

public class OldHMac
    implements Mac
{

    /**
     * @deprecated Method OldHMac is deprecated
     */

    public OldHMac(Digest digest1)
    {
        inputPad = new byte[64];
        outputPad = new byte[64];
        digest = digest1;
        digestSize = digest1.getDigestSize();
    }

    public String getAlgorithmName()
    {
        return digest.getAlgorithmName() + "/HMAC";
    }

    public Digest getUnderlyingDigest()
    {
        return digest;
    }

    public void init(CipherParameters cipherparameters)
    {
        digest.reset();
        byte abyte0[] = ((KeyParameter)cipherparameters).getKey();
        if(abyte0.length > 64)
        {
            digest.update(abyte0, 0, abyte0.length);
            digest.doFinal(inputPad, 0);
            for(int i = digestSize; i < inputPad.length; i++)
                inputPad[i] = 0;

        } else
        {
            System.arraycopy(abyte0, 0, inputPad, 0, abyte0.length);
            for(int j = abyte0.length; j < inputPad.length; j++)
                inputPad[j] = 0;

        }
        outputPad = new byte[inputPad.length];
        System.arraycopy(inputPad, 0, outputPad, 0, inputPad.length);
        for(int k = 0; k < inputPad.length; k++)
            inputPad[k] ^= 0x36;

        for(int l = 0; l < outputPad.length; l++)
            outputPad[l] ^= 0x5c;

        digest.update(inputPad, 0, inputPad.length);
    }

    public int getMacSize()
    {
        return digestSize;
    }

    public void update(byte byte0)
    {
        digest.update(byte0);
    }

    public void update(byte abyte0[], int i, int j)
    {
        digest.update(abyte0, i, j);
    }

    public int doFinal(byte abyte0[], int i)
    {
        byte abyte1[] = new byte[digestSize];
        digest.doFinal(abyte1, 0);
        digest.update(outputPad, 0, outputPad.length);
        digest.update(abyte1, 0, abyte1.length);
        int j = digest.doFinal(abyte0, i);
        reset();
        return j;
    }

    public void reset()
    {
        digest.reset();
        digest.update(inputPad, 0, inputPad.length);
    }

    private static final int BLOCK_LENGTH = 64;
    private static final byte IPAD = 54;
    private static final byte OPAD = 92;
    private Digest digest;
    private int digestSize;
    private byte inputPad[];
    private byte outputPad[];
}
