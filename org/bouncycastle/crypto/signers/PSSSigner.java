// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;

public class PSSSigner
    implements Signer
{

    public PSSSigner(AsymmetricBlockCipher asymmetricblockcipher, Digest digest1, int i)
    {
        this(asymmetricblockcipher, digest1, i, (byte)-68);
    }

    public PSSSigner(AsymmetricBlockCipher asymmetricblockcipher, Digest digest1, int i, byte byte0)
    {
        cipher = asymmetricblockcipher;
        digest = digest1;
        hLen = digest1.getDigestSize();
        sLen = i;
        salt = new byte[i];
        mDash = new byte[8 + i + hLen];
        trailer = byte0;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        CipherParameters cipherparameters1;
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            cipherparameters1 = parameterswithrandom.getParameters();
            random = parameterswithrandom.getRandom();
        } else
        {
            cipherparameters1 = cipherparameters;
            if(flag)
                random = new SecureRandom();
        }
        cipher.init(flag, cipherparameters1);
        RSAKeyParameters rsakeyparameters;
        if(cipherparameters1 instanceof RSABlindingParameters)
            rsakeyparameters = ((RSABlindingParameters)cipherparameters1).getPublicKey();
        else
            rsakeyparameters = (RSAKeyParameters)cipherparameters1;
        emBits = rsakeyparameters.getModulus().bitLength() - 1;
        block = new byte[(emBits + 7) / 8];
        reset();
    }

    private void clearBlock(byte abyte0[])
    {
        for(int i = 0; i != abyte0.length; i++)
            abyte0[i] = 0;

    }

    public void update(byte byte0)
    {
        digest.update(byte0);
    }

    public void update(byte abyte0[], int i, int j)
    {
        digest.update(abyte0, i, j);
    }

    public void reset()
    {
        digest.reset();
    }

    public byte[] generateSignature()
        throws CryptoException, DataLengthException
    {
        if(emBits < 8 * hLen + 8 * sLen + 9)
            throw new DataLengthException("encoding error");
        digest.doFinal(mDash, mDash.length - hLen - sLen);
        if(sLen != 0)
        {
            random.nextBytes(salt);
            System.arraycopy(salt, 0, mDash, mDash.length - sLen, sLen);
        }
        byte abyte0[] = new byte[hLen];
        digest.update(mDash, 0, mDash.length);
        digest.doFinal(abyte0, 0);
        block[block.length - sLen - 1 - hLen - 1] = 1;
        System.arraycopy(salt, 0, block, block.length - sLen - hLen - 1, sLen);
        byte abyte1[] = maskGeneratorFunction1(abyte0, 0, abyte0.length, block.length - hLen - 1);
        for(int i = 0; i != abyte1.length; i++)
            block[i] ^= abyte1[i];

        block[0] &= 255 >> block.length * 8 - emBits;
        System.arraycopy(abyte0, 0, block, block.length - hLen - 1, hLen);
        block[block.length - 1] = trailer;
        byte abyte2[] = cipher.processBlock(block, 0, block.length);
        clearBlock(block);
        return abyte2;
    }

    public boolean verifySignature(byte abyte0[])
    {
        if(emBits < 8 * hLen + 8 * sLen + 9)
            return false;
        digest.doFinal(mDash, mDash.length - hLen - sLen);
        try
        {
            byte abyte1[] = cipher.processBlock(abyte0, 0, abyte0.length);
            System.arraycopy(abyte1, 0, block, block.length - abyte1.length, abyte1.length);
        }
        catch(Exception exception)
        {
            return false;
        }
        if(block[block.length - 1] != trailer)
        {
            clearBlock(block);
            return false;
        }
        byte abyte2[] = maskGeneratorFunction1(block, block.length - hLen - 1, hLen, block.length - hLen - 1);
        for(int i = 0; i != abyte2.length; i++)
            block[i] ^= abyte2[i];

        block[0] &= 255 >> block.length * 8 - emBits;
        for(int j = 0; j != block.length - hLen - sLen - 2; j++)
            if(block[j] != 0)
            {
                clearBlock(block);
                return false;
            }

        if(block[block.length - hLen - sLen - 2] != 1)
        {
            clearBlock(block);
            return false;
        }
        System.arraycopy(block, block.length - sLen - hLen - 1, mDash, mDash.length - sLen, sLen);
        digest.update(mDash, 0, mDash.length);
        digest.doFinal(mDash, mDash.length - hLen);
        int k = block.length - hLen - 1;
        for(int l = mDash.length - hLen; l != mDash.length; l++)
        {
            if((block[k] ^ mDash[l]) != 0)
            {
                clearBlock(mDash);
                clearBlock(block);
                return false;
            }
            k++;
        }

        clearBlock(mDash);
        clearBlock(block);
        return true;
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
        byte abyte2[] = new byte[hLen];
        byte abyte3[] = new byte[4];
        int l = 0;
        digest.reset();
        for(; l < k / hLen; l++)
        {
            ItoOSP(l, abyte3);
            digest.update(abyte0, i, j);
            digest.update(abyte3, 0, abyte3.length);
            digest.doFinal(abyte2, 0);
            System.arraycopy(abyte2, 0, abyte1, l * hLen, hLen);
        }

        if(l * hLen < k)
        {
            ItoOSP(l, abyte3);
            digest.update(abyte0, i, j);
            digest.update(abyte3, 0, abyte3.length);
            digest.doFinal(abyte2, 0);
            System.arraycopy(abyte2, 0, abyte1, l * hLen, abyte1.length - l * hLen);
        }
        return abyte1;
    }

    public static final byte TRAILER_IMPLICIT = -68;
    private Digest digest;
    private AsymmetricBlockCipher cipher;
    private SecureRandom random;
    private int hLen;
    private int sLen;
    private int emBits;
    private byte salt[];
    private byte mDash[];
    private byte block[];
    private byte trailer;
}
