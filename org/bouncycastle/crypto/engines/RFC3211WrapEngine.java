// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithRandom;

public class RFC3211WrapEngine
    implements Wrapper
{

    public RFC3211WrapEngine(BlockCipher blockcipher)
    {
        engine = new CBCBlockCipher(blockcipher);
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        forWrapping = flag;
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            rand = parameterswithrandom.getRandom();
            param = (ParametersWithIV)parameterswithrandom.getParameters();
        } else
        {
            if(flag)
                rand = new SecureRandom();
            param = (ParametersWithIV)cipherparameters;
        }
    }

    public String getAlgorithmName()
    {
        return engine.getUnderlyingCipher().getAlgorithmName() + "/RFC3211Wrap";
    }

    public byte[] wrap(byte abyte0[], int i, int j)
    {
        if(!forWrapping)
            throw new IllegalStateException("not set for wrapping");
        engine.init(true, param);
        int k = engine.getBlockSize();
        byte abyte1[];
        if(j + 4 < k * 2)
            abyte1 = new byte[k * 2];
        else
            abyte1 = new byte[(j + 4) % k != 0 ? ((j + 4) / k + 1) * k : j + 4];
        abyte1[0] = (byte)j;
        abyte1[1] = (byte)(~abyte0[i]);
        abyte1[2] = (byte)(~abyte0[i + 1]);
        abyte1[3] = (byte)(~abyte0[i + 2]);
        System.arraycopy(abyte0, i, abyte1, 4, j);
        for(int l = j + 4; l < abyte1.length; l++)
            abyte1[l] = (byte)rand.nextInt();

        for(int i1 = 0; i1 < abyte1.length; i1 += k)
            engine.processBlock(abyte1, i1, abyte1, i1);

        for(int j1 = 0; j1 < abyte1.length; j1 += k)
            engine.processBlock(abyte1, j1, abyte1, j1);

        return abyte1;
    }

    public byte[] unwrap(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        if(forWrapping)
            throw new IllegalStateException("not set for unwrapping");
        int k = engine.getBlockSize();
        if(j < 2 * k)
            throw new InvalidCipherTextException("input too short");
        byte abyte1[] = new byte[j];
        byte abyte2[] = new byte[k];
        System.arraycopy(abyte0, i, abyte1, 0, j);
        System.arraycopy(abyte0, i, abyte2, 0, abyte2.length);
        engine.init(false, new ParametersWithIV(param.getParameters(), abyte2));
        for(int l = k; l < abyte1.length; l += k)
            engine.processBlock(abyte1, l, abyte1, l);

        System.arraycopy(abyte1, abyte1.length - abyte2.length, abyte2, 0, abyte2.length);
        engine.init(false, new ParametersWithIV(param.getParameters(), abyte2));
        engine.processBlock(abyte1, 0, abyte1, 0);
        engine.init(false, param);
        for(int i1 = 0; i1 < abyte1.length; i1 += k)
            engine.processBlock(abyte1, i1, abyte1, i1);

        if((abyte1[0] & 0xff) > abyte1.length - 4)
            throw new InvalidCipherTextException("wrapped key corrupted");
        byte abyte3[] = new byte[abyte1[0] & 0xff];
        System.arraycopy(abyte1, 4, abyte3, 0, abyte1[0]);
        for(int j1 = 0; j1 != 3; j1++)
        {
            byte byte0 = (byte)(~abyte1[1 + j1]);
            if(byte0 != abyte3[j1])
                throw new InvalidCipherTextException("wrapped key fails checksum");
        }

        return abyte3;
    }

    private CBCBlockCipher engine;
    private ParametersWithIV param;
    private boolean forWrapping;
    private SecureRandom rand;
}
