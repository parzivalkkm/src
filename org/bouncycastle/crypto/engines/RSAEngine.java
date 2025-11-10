// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;

// Referenced classes of package org.bouncycastle.crypto.engines:
//            RSACoreEngine

public class RSAEngine
    implements AsymmetricBlockCipher
{

    public RSAEngine()
    {
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(core == null)
            core = new RSACoreEngine();
        core.init(flag, cipherparameters);
    }

    public int getInputBlockSize()
    {
        return core.getInputBlockSize();
    }

    public int getOutputBlockSize()
    {
        return core.getOutputBlockSize();
    }

    public byte[] processBlock(byte abyte0[], int i, int j)
    {
        if(core == null)
            throw new IllegalStateException("RSA engine not initialised");
        else
            return core.convertOutput(core.processBlock(core.convertInput(abyte0, i, j)));
    }

    private RSACoreEngine core;
}
