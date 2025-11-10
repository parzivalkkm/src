// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

// Referenced classes of package org.bouncycastle.crypto.engines:
//            DESedeEngine

public class DESedeWrapEngine
    implements Wrapper
{

    public DESedeWrapEngine()
    {
        sha1 = new SHA1Digest();
        digest = new byte[20];
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        forWrapping = flag;
        engine = new CBCBlockCipher(new DESedeEngine());
        if(cipherparameters instanceof KeyParameter)
        {
            param = (KeyParameter)cipherparameters;
            if(forWrapping)
            {
                iv = new byte[8];
                SecureRandom securerandom = new SecureRandom();
                securerandom.nextBytes(iv);
                paramPlusIV = new ParametersWithIV(param, iv);
            }
        } else
        if(cipherparameters instanceof ParametersWithIV)
        {
            paramPlusIV = (ParametersWithIV)cipherparameters;
            iv = paramPlusIV.getIV();
            param = (KeyParameter)paramPlusIV.getParameters();
            if(forWrapping)
            {
                if(iv == null || iv.length != 8)
                    throw new IllegalArgumentException("IV is not 8 octets");
            } else
            {
                throw new IllegalArgumentException("You should not supply an IV for unwrapping");
            }
        }
    }

    public String getAlgorithmName()
    {
        return "DESede";
    }

    public byte[] wrap(byte abyte0[], int i, int j)
    {
        if(!forWrapping)
            throw new IllegalStateException("Not initialized for wrapping");
        byte abyte1[] = new byte[j];
        System.arraycopy(abyte0, i, abyte1, 0, j);
        byte abyte2[] = calculateCMSKeyChecksum(abyte1);
        byte abyte3[] = new byte[abyte1.length + abyte2.length];
        System.arraycopy(abyte1, 0, abyte3, 0, abyte1.length);
        System.arraycopy(abyte2, 0, abyte3, abyte1.length, abyte2.length);
        byte abyte4[] = new byte[abyte3.length];
        System.arraycopy(abyte3, 0, abyte4, 0, abyte3.length);
        int k = abyte3.length / engine.getBlockSize();
        int l = abyte3.length % engine.getBlockSize();
        if(l != 0)
            throw new IllegalStateException("Not multiple of block length");
        engine.init(true, paramPlusIV);
        for(int i1 = 0; i1 < k; i1++)
        {
            int j1 = i1 * engine.getBlockSize();
            engine.processBlock(abyte4, j1, abyte4, j1);
        }

        byte abyte5[] = new byte[iv.length + abyte4.length];
        System.arraycopy(iv, 0, abyte5, 0, iv.length);
        System.arraycopy(abyte4, 0, abyte5, iv.length, abyte4.length);
        byte abyte6[] = new byte[abyte5.length];
        for(int k1 = 0; k1 < abyte5.length; k1++)
            abyte6[k1] = abyte5[abyte5.length - (k1 + 1)];

        ParametersWithIV parameterswithiv = new ParametersWithIV(param, IV2);
        engine.init(true, parameterswithiv);
        for(int l1 = 0; l1 < k + 1; l1++)
        {
            int i2 = l1 * engine.getBlockSize();
            engine.processBlock(abyte6, i2, abyte6, i2);
        }

        return abyte6;
    }

    public byte[] unwrap(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        if(forWrapping)
            throw new IllegalStateException("Not set for unwrapping");
        if(abyte0 == null)
            throw new InvalidCipherTextException("Null pointer as ciphertext");
        if(j % engine.getBlockSize() != 0)
            throw new InvalidCipherTextException("Ciphertext not multiple of " + engine.getBlockSize());
        ParametersWithIV parameterswithiv = new ParametersWithIV(param, IV2);
        engine.init(false, parameterswithiv);
        byte abyte1[] = new byte[j];
        System.arraycopy(abyte0, i, abyte1, 0, j);
        for(int k = 0; k < abyte1.length / engine.getBlockSize(); k++)
        {
            int l = k * engine.getBlockSize();
            engine.processBlock(abyte1, l, abyte1, l);
        }

        byte abyte2[] = new byte[abyte1.length];
        for(int i1 = 0; i1 < abyte1.length; i1++)
            abyte2[i1] = abyte1[abyte1.length - (i1 + 1)];

        iv = new byte[8];
        byte abyte3[] = new byte[abyte2.length - 8];
        System.arraycopy(abyte2, 0, iv, 0, 8);
        System.arraycopy(abyte2, 8, abyte3, 0, abyte2.length - 8);
        paramPlusIV = new ParametersWithIV(param, iv);
        engine.init(false, paramPlusIV);
        byte abyte4[] = new byte[abyte3.length];
        System.arraycopy(abyte3, 0, abyte4, 0, abyte3.length);
        for(int j1 = 0; j1 < abyte4.length / engine.getBlockSize(); j1++)
        {
            int k1 = j1 * engine.getBlockSize();
            engine.processBlock(abyte4, k1, abyte4, k1);
        }

        byte abyte5[] = new byte[abyte4.length - 8];
        byte abyte6[] = new byte[8];
        System.arraycopy(abyte4, 0, abyte5, 0, abyte4.length - 8);
        System.arraycopy(abyte4, abyte4.length - 8, abyte6, 0, 8);
        if(!checkCMSKeyChecksum(abyte5, abyte6))
            throw new InvalidCipherTextException("Checksum inside ciphertext is corrupted");
        else
            return abyte5;
    }

    private byte[] calculateCMSKeyChecksum(byte abyte0[])
    {
        byte abyte1[] = new byte[8];
        sha1.update(abyte0, 0, abyte0.length);
        sha1.doFinal(digest, 0);
        System.arraycopy(digest, 0, abyte1, 0, 8);
        return abyte1;
    }

    private boolean checkCMSKeyChecksum(byte abyte0[], byte abyte1[])
    {
        byte abyte2[] = calculateCMSKeyChecksum(abyte0);
        if(abyte1.length != abyte2.length)
            return false;
        for(int i = 0; i != abyte1.length; i++)
            if(abyte1[i] != abyte2[i])
                return false;

        return true;
    }

    private CBCBlockCipher engine;
    private KeyParameter param;
    private ParametersWithIV paramPlusIV;
    private byte iv[];
    private boolean forWrapping;
    private static final byte IV2[] = {
        74, -35, -94, 44, 121, -24, 33, 5
    };
    Digest sha1;
    byte digest[];

}
