// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.pdf.crypto;

import org.bouncycastle.crypto.engines.AESFastEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class AESCipher
{

    public AESCipher(boolean flag, byte abyte0[], byte abyte1[])
    {
        AESFastEngine aesfastengine = new AESFastEngine();
        CBCBlockCipher cbcblockcipher = new CBCBlockCipher(aesfastengine);
        bp = new PaddedBufferedBlockCipher(cbcblockcipher);
        KeyParameter keyparameter = new KeyParameter(abyte0);
        ParametersWithIV parameterswithiv = new ParametersWithIV(keyparameter, abyte1);
        bp.init(flag, parameterswithiv);
    }

    public byte[] update(byte abyte0[], int i, int j)
    {
        int k = bp.getUpdateOutputSize(j);
        byte abyte1[] = null;
        if(k > 0)
            abyte1 = new byte[k];
        else
            k = 0;
        bp.processBytes(abyte0, i, j, abyte1, 0);
        return abyte1;
    }

    public byte[] doFinal()
    {
        int i = bp.getOutputSize(0);
        byte abyte0[] = new byte[i];
        int j = 0;
        try
        {
            j = bp.doFinal(abyte0, 0);
        }
        catch(Exception exception)
        {
            return abyte0;
        }
        if(j != abyte0.length)
        {
            byte abyte1[] = new byte[j];
            System.arraycopy(abyte0, 0, abyte1, 0, j);
            return abyte1;
        } else
        {
            return abyte0;
        }
    }

    private PaddedBufferedBlockCipher bp;
}
