// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.encodings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.params.ParametersWithRandom;

public class OAEPEncoding
    implements AsymmetricBlockCipher
{

    public OAEPEncoding(AsymmetricBlockCipher asymmetricblockcipher)
    {
        this(asymmetricblockcipher, ((Digest) (new SHA1Digest())), null);
    }

    public OAEPEncoding(AsymmetricBlockCipher asymmetricblockcipher, Digest digest)
    {
        this(asymmetricblockcipher, digest, null);
    }

    public OAEPEncoding(AsymmetricBlockCipher asymmetricblockcipher, Digest digest, byte abyte0[])
    {
        engine = asymmetricblockcipher;
        hash = digest;
        defHash = new byte[digest.getDigestSize()];
        if(abyte0 != null)
            digest.update(abyte0, 0, abyte0.length);
        digest.doFinal(defHash, 0);
    }

    public AsymmetricBlockCipher getUnderlyingCipher()
    {
        return engine;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            random = parameterswithrandom.getRandom();
        } else
        {
            random = new SecureRandom();
        }
        engine.init(flag, cipherparameters);
        forEncryption = flag;
    }

    public int getInputBlockSize()
    {
        int i = engine.getInputBlockSize();
        if(forEncryption)
            return i - 1 - 2 * defHash.length;
        else
            return i;
    }

    public int getOutputBlockSize()
    {
        int i = engine.getOutputBlockSize();
        if(forEncryption)
            return i;
        else
            return i - 1 - 2 * defHash.length;
    }

    public byte[] processBlock(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        if(forEncryption)
            return encodeBlock(abyte0, i, j);
        else
            return decodeBlock(abyte0, i, j);
    }

    public byte[] encodeBlock(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        byte abyte1[] = new byte[getInputBlockSize() + 1 + 2 * defHash.length];
        System.arraycopy(abyte0, i, abyte1, abyte1.length - j, j);
        abyte1[abyte1.length - j - 1] = 1;
        System.arraycopy(defHash, 0, abyte1, defHash.length, defHash.length);
        byte abyte2[] = new byte[defHash.length];
        random.nextBytes(abyte2);
        byte abyte3[] = maskGeneratorFunction1(abyte2, 0, abyte2.length, abyte1.length - defHash.length);
        for(int k = defHash.length; k != abyte1.length; k++)
            abyte1[k] ^= abyte3[k - defHash.length];

        System.arraycopy(abyte2, 0, abyte1, 0, defHash.length);
        abyte3 = maskGeneratorFunction1(abyte1, defHash.length, abyte1.length - defHash.length, defHash.length);
        for(int l = 0; l != defHash.length; l++)
            abyte1[l] ^= abyte3[l];

        return engine.processBlock(abyte1, 0, abyte1.length);
    }

    public byte[] decodeBlock(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        byte abyte1[] = engine.processBlock(abyte0, i, j);
        byte abyte2[] = null;
        if(abyte1.length < engine.getOutputBlockSize())
        {
            abyte2 = new byte[engine.getOutputBlockSize()];
            System.arraycopy(abyte1, 0, abyte2, abyte2.length - abyte1.length, abyte1.length);
        } else
        {
            abyte2 = abyte1;
        }
        if(abyte2.length < 2 * defHash.length + 1)
            throw new InvalidCipherTextException("data too short");
        byte abyte3[] = maskGeneratorFunction1(abyte2, defHash.length, abyte2.length - defHash.length, defHash.length);
        for(int k = 0; k != defHash.length; k++)
            abyte2[k] ^= abyte3[k];

        abyte3 = maskGeneratorFunction1(abyte2, 0, defHash.length, abyte2.length - defHash.length);
        for(int l = defHash.length; l != abyte2.length; l++)
            abyte2[l] ^= abyte3[l - defHash.length];

        for(int i1 = 0; i1 != defHash.length; i1++)
            if(defHash[i1] != abyte2[defHash.length + i1])
                throw new InvalidCipherTextException("data hash wrong");

        int j1;
        for(j1 = 2 * defHash.length; j1 != abyte2.length && abyte2[j1] != 1 && abyte2[j1] == 0; j1++);
        if(j1 >= abyte2.length - 1 || abyte2[j1] != 1)
        {
            throw new InvalidCipherTextException("data start wrong " + j1);
        } else
        {
            j1++;
            byte abyte4[] = new byte[abyte2.length - j1];
            System.arraycopy(abyte2, j1, abyte4, 0, abyte4.length);
            return abyte4;
        }
    }

    private void ItoOSP(int i, byte abyte0[])
    {
        abyte0[0] = (byte)(i >>> 24);
        abyte0[1] = (byte)(i >>> 16);
        abyte0[2] = (byte)(i >>> 8);
        abyte0[3] = (byte)(i >>> 0);
    }

    private byte[] maskGeneratorFunction1(byte abyte0[], int i, int j, int k)
    {
        byte abyte1[] = new byte[k];
        byte abyte2[] = new byte[defHash.length];
        byte abyte3[] = new byte[4];
        int l = 0;
        hash.reset();
        do
        {
            ItoOSP(l, abyte3);
            hash.update(abyte0, i, j);
            hash.update(abyte3, 0, abyte3.length);
            hash.doFinal(abyte2, 0);
            System.arraycopy(abyte2, 0, abyte1, l * defHash.length, defHash.length);
        } while(++l < k / defHash.length);
        if(l * defHash.length < k)
        {
            ItoOSP(l, abyte3);
            hash.update(abyte0, i, j);
            hash.update(abyte3, 0, abyte3.length);
            hash.doFinal(abyte2, 0);
            System.arraycopy(abyte2, 0, abyte1, l * defHash.length, abyte1.length - l * defHash.length);
        }
        return abyte1;
    }

    private byte defHash[];
    private Digest hash;
    private AsymmetricBlockCipher engine;
    private SecureRandom random;
    private boolean forEncryption;
}
