// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithRandom;

// Referenced classes of package org.bouncycastle.crypto.engines:
//            RC2Engine

public class RC2WrapEngine
    implements Wrapper
{

    public RC2WrapEngine()
    {
        sha1 = new SHA1Digest();
        digest = new byte[20];
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        forWrapping = flag;
        engine = new CBCBlockCipher(new RC2Engine());
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            sr = parameterswithrandom.getRandom();
            cipherparameters = parameterswithrandom.getParameters();
        } else
        {
            sr = new SecureRandom();
        }
        if(cipherparameters instanceof ParametersWithIV)
        {
            paramPlusIV = (ParametersWithIV)cipherparameters;
            iv = paramPlusIV.getIV();
            param = paramPlusIV.getParameters();
            if(forWrapping)
            {
                if(iv == null || iv.length != 8)
                    throw new IllegalArgumentException("IV is not 8 octets");
            } else
            {
                throw new IllegalArgumentException("You should not supply an IV for unwrapping");
            }
        } else
        {
            param = cipherparameters;
            if(forWrapping)
            {
                iv = new byte[8];
                sr.nextBytes(iv);
                paramPlusIV = new ParametersWithIV(param, iv);
            }
        }
    }

    public String getAlgorithmName()
    {
        return "RC2";
    }

    public byte[] wrap(byte abyte0[], int i, int j)
    {
        if(!forWrapping)
            throw new IllegalStateException("Not initialized for wrapping");
        int k = j + 1;
        if(k % 8 != 0)
            k += 8 - k % 8;
        byte abyte1[] = new byte[k];
        abyte1[0] = (byte)j;
        System.arraycopy(abyte0, i, abyte1, 1, j);
        byte abyte2[] = new byte[abyte1.length - j - 1];
        if(abyte2.length > 0)
        {
            sr.nextBytes(abyte2);
            System.arraycopy(abyte2, 0, abyte1, j + 1, abyte2.length);
        }
        byte abyte3[] = calculateCMSKeyChecksum(abyte1);
        byte abyte4[] = new byte[abyte1.length + abyte3.length];
        System.arraycopy(abyte1, 0, abyte4, 0, abyte1.length);
        System.arraycopy(abyte3, 0, abyte4, abyte1.length, abyte3.length);
        byte abyte5[] = new byte[abyte4.length];
        System.arraycopy(abyte4, 0, abyte5, 0, abyte4.length);
        int l = abyte4.length / engine.getBlockSize();
        int i1 = abyte4.length % engine.getBlockSize();
        if(i1 != 0)
            throw new IllegalStateException("Not multiple of block length");
        engine.init(true, paramPlusIV);
        for(int j1 = 0; j1 < l; j1++)
        {
            int k1 = j1 * engine.getBlockSize();
            engine.processBlock(abyte5, k1, abyte5, k1);
        }

        byte abyte6[] = new byte[iv.length + abyte5.length];
        System.arraycopy(iv, 0, abyte6, 0, iv.length);
        System.arraycopy(abyte5, 0, abyte6, iv.length, abyte5.length);
        byte abyte7[] = new byte[abyte6.length];
        for(int l1 = 0; l1 < abyte6.length; l1++)
            abyte7[l1] = abyte6[abyte6.length - (l1 + 1)];

        ParametersWithIV parameterswithiv = new ParametersWithIV(param, IV2);
        engine.init(true, parameterswithiv);
        for(int i2 = 0; i2 < l + 1; i2++)
        {
            int j2 = i2 * engine.getBlockSize();
            engine.processBlock(abyte7, j2, abyte7, j2);
        }

        return abyte7;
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
        if(abyte5.length - ((abyte5[0] & 0xff) + 1) > 7)
        {
            throw new InvalidCipherTextException("too many pad bytes (" + (abyte5.length - ((abyte5[0] & 0xff) + 1)) + ")");
        } else
        {
            byte abyte7[] = new byte[abyte5[0]];
            System.arraycopy(abyte5, 1, abyte7, 0, abyte7.length);
            return abyte7;
        }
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
    private CipherParameters param;
    private ParametersWithIV paramPlusIV;
    private byte iv[];
    private boolean forWrapping;
    private SecureRandom sr;
    private static final byte IV2[] = {
        74, -35, -94, 44, 121, -24, 33, 5
    };
    Digest sha1;
    byte digest[];

}
