// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.params.*;

public class ISO9796d2PSSSigner
    implements SignerWithRecovery
{

    public ISO9796d2PSSSigner(AsymmetricBlockCipher asymmetricblockcipher, Digest digest1, int i, boolean flag)
    {
        cipher = asymmetricblockcipher;
        digest = digest1;
        hLen = digest1.getDigestSize();
        saltLength = i;
        if(flag)
            trailer = 188;
        else
        if(digest1 instanceof SHA1Digest)
            trailer = 13260;
        else
        if(digest1 instanceof RIPEMD160Digest)
            trailer = 12748;
        else
        if(digest1 instanceof RIPEMD128Digest)
            trailer = 13004;
        else
            throw new IllegalArgumentException("no valid trailer for digest");
    }

    public ISO9796d2PSSSigner(AsymmetricBlockCipher asymmetricblockcipher, Digest digest1, int i)
    {
        this(asymmetricblockcipher, digest1, i, false);
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        int i = saltLength;
        RSAKeyParameters rsakeyparameters;
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            rsakeyparameters = (RSAKeyParameters)parameterswithrandom.getParameters();
            if(flag)
                random = parameterswithrandom.getRandom();
        } else
        if(cipherparameters instanceof ParametersWithSalt)
        {
            ParametersWithSalt parameterswithsalt = (ParametersWithSalt)cipherparameters;
            rsakeyparameters = (RSAKeyParameters)parameterswithsalt.getParameters();
            standardSalt = parameterswithsalt.getSalt();
            i = standardSalt.length;
            if(standardSalt.length != saltLength)
                throw new IllegalArgumentException("Fixed salt is of wrong length");
        } else
        {
            rsakeyparameters = (RSAKeyParameters)cipherparameters;
            if(flag)
                random = new SecureRandom();
        }
        cipher.init(flag, rsakeyparameters);
        keyBits = rsakeyparameters.getModulus().bitLength();
        block = new byte[(keyBits + 7) / 8];
        if(trailer == 188)
            mBuf = new byte[block.length - digest.getDigestSize() - i - 1 - 1];
        else
            mBuf = new byte[block.length - digest.getDigestSize() - i - 1 - 2];
        reset();
    }

    private boolean isSameAs(byte abyte0[], byte abyte1[])
    {
        if(messageLength != abyte1.length)
            return false;
        for(int i = 0; i != abyte1.length; i++)
            if(abyte0[i] != abyte1[i])
                return false;

        return true;
    }

    private void clearBlock(byte abyte0[])
    {
        for(int i = 0; i != abyte0.length; i++)
            abyte0[i] = 0;

    }

    public void update(byte byte0)
    {
        if(messageLength < mBuf.length)
            mBuf[messageLength++] = byte0;
        else
            digest.update(byte0);
    }

    public void update(byte abyte0[], int i, int j)
    {
        for(; j > 0 && messageLength < mBuf.length; j--)
        {
            update(abyte0[i]);
            i++;
        }

        if(j > 0)
            digest.update(abyte0, i, j);
    }

    public void reset()
    {
        digest.reset();
        messageLength = 0;
        if(mBuf != null)
            clearBlock(mBuf);
        if(recoveredMessage != null)
        {
            clearBlock(recoveredMessage);
            recoveredMessage = null;
        }
        fullMessage = false;
    }

    public byte[] generateSignature()
        throws CryptoException
    {
        int i = digest.getDigestSize();
        byte abyte0[] = new byte[i];
        digest.doFinal(abyte0, 0);
        byte abyte1[] = new byte[8];
        LtoOSP(messageLength * 8, abyte1);
        digest.update(abyte1, 0, abyte1.length);
        digest.update(mBuf, 0, messageLength);
        digest.update(abyte0, 0, abyte0.length);
        byte abyte2[];
        if(standardSalt != null)
        {
            abyte2 = standardSalt;
        } else
        {
            abyte2 = new byte[saltLength];
            random.nextBytes(abyte2);
        }
        digest.update(abyte2, 0, abyte2.length);
        byte abyte3[] = new byte[digest.getDigestSize()];
        digest.doFinal(abyte3, 0);
        byte byte0 = 2;
        if(trailer == 188)
            byte0 = 1;
        int j = block.length - messageLength - abyte2.length - hLen - byte0 - 1;
        block[j] = 1;
        System.arraycopy(mBuf, 0, block, j + 1, messageLength);
        System.arraycopy(abyte2, 0, block, j + 1 + messageLength, abyte2.length);
        byte abyte4[] = maskGeneratorFunction1(abyte3, 0, abyte3.length, block.length - hLen - byte0);
        for(int k = 0; k != abyte4.length; k++)
            block[k] ^= abyte4[k];

        System.arraycopy(abyte3, 0, block, block.length - hLen - byte0, hLen);
        if(trailer == 188)
        {
            block[block.length - 1] = -68;
        } else
        {
            block[block.length - 2] = (byte)(trailer >>> 8);
            block[block.length - 1] = (byte)trailer;
        }
        block[0] &= 0x7f;
        byte abyte5[] = cipher.processBlock(block, 0, block.length);
        clearBlock(mBuf);
        clearBlock(block);
        messageLength = 0;
        return abyte5;
    }

    public boolean verifySignature(byte abyte0[])
    {
        byte abyte1[];
        try
        {
            abyte1 = cipher.processBlock(abyte0, 0, abyte0.length);
        }
        catch(Exception exception)
        {
            return false;
        }
        if(abyte1.length < (keyBits + 7) / 8)
        {
            byte abyte2[] = new byte[(keyBits + 7) / 8];
            System.arraycopy(abyte1, 0, abyte2, abyte2.length - abyte1.length, abyte1.length);
            clearBlock(abyte1);
            abyte1 = abyte2;
        }
        byte byte0;
        if((abyte1[abyte1.length - 1] & 0xff ^ 0xbc) == 0)
        {
            byte0 = 1;
        } else
        {
            int i = (abyte1[abyte1.length - 2] & 0xff) << 8 | abyte1[abyte1.length - 1] & 0xff;
            switch(i)
            {
            case 12748: 
                if(!(digest instanceof RIPEMD160Digest))
                    throw new IllegalStateException("signer should be initialised with RIPEMD160");
                break;

            case 13260: 
                if(!(digest instanceof SHA1Digest))
                    throw new IllegalStateException("signer should be initialised with SHA1");
                break;

            case 13004: 
                if(!(digest instanceof RIPEMD128Digest))
                    throw new IllegalStateException("signer should be initialised with RIPEMD128");
                break;

            default:
                throw new IllegalArgumentException("unrecognised hash in signature");
            }
            byte0 = 2;
        }
        byte abyte3[] = new byte[hLen];
        digest.doFinal(abyte3, 0);
        byte abyte4[] = maskGeneratorFunction1(abyte1, abyte1.length - hLen - byte0, hLen, abyte1.length - hLen - byte0);
        for(int j = 0; j != abyte4.length; j++)
            abyte1[j] ^= abyte4[j];

        abyte1[0] &= 0x7f;
        int k;
        for(k = 0; k != abyte1.length && abyte1[k] != 1; k++);
        if(++k >= abyte1.length)
        {
            clearBlock(abyte1);
            return false;
        }
        fullMessage = k > 1;
        recoveredMessage = new byte[abyte4.length - k - saltLength];
        System.arraycopy(abyte1, k, recoveredMessage, 0, recoveredMessage.length);
        byte abyte5[] = new byte[8];
        LtoOSP(recoveredMessage.length * 8, abyte5);
        digest.update(abyte5, 0, abyte5.length);
        if(recoveredMessage.length != 0)
            digest.update(recoveredMessage, 0, recoveredMessage.length);
        digest.update(abyte3, 0, abyte3.length);
        digest.update(abyte1, k + recoveredMessage.length, saltLength);
        byte abyte6[] = new byte[digest.getDigestSize()];
        digest.doFinal(abyte6, 0);
        int l = abyte1.length - byte0 - abyte6.length;
        for(int i1 = 0; i1 != abyte6.length; i1++)
            if(abyte6[i1] != abyte1[l + i1])
            {
                clearBlock(abyte1);
                clearBlock(abyte6);
                clearBlock(recoveredMessage);
                fullMessage = false;
                return false;
            }

        clearBlock(abyte1);
        clearBlock(abyte6);
        if(messageLength != 0)
        {
            if(!isSameAs(mBuf, recoveredMessage))
            {
                clearBlock(mBuf);
                return false;
            }
            messageLength = 0;
        }
        clearBlock(mBuf);
        return true;
    }

    public boolean hasFullMessage()
    {
        return fullMessage;
    }

    public byte[] getRecoveredMessage()
    {
        return recoveredMessage;
    }

    private void ItoOSP(int i, byte abyte0[])
    {
        abyte0[0] = (byte)(i >>> 24);
        abyte0[1] = (byte)(i >>> 16);
        abyte0[2] = (byte)(i >>> 8);
        abyte0[3] = (byte)(i >>> 0);
    }

    private void LtoOSP(long l, byte abyte0[])
    {
        abyte0[0] = (byte)(int)(l >>> 56);
        abyte0[1] = (byte)(int)(l >>> 48);
        abyte0[2] = (byte)(int)(l >>> 40);
        abyte0[3] = (byte)(int)(l >>> 32);
        abyte0[4] = (byte)(int)(l >>> 24);
        abyte0[5] = (byte)(int)(l >>> 16);
        abyte0[6] = (byte)(int)(l >>> 8);
        abyte0[7] = (byte)(int)(l >>> 0);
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

    public static final int TRAILER_IMPLICIT = 188;
    public static final int TRAILER_RIPEMD160 = 12748;
    public static final int TRAILER_RIPEMD128 = 13004;
    public static final int TRAILER_SHA1 = 13260;
    private Digest digest;
    private AsymmetricBlockCipher cipher;
    private SecureRandom random;
    private byte standardSalt[];
    private int hLen;
    private int trailer;
    private int keyBits;
    private byte block[];
    private byte mBuf[];
    private int messageLength;
    private int saltLength;
    private boolean fullMessage;
    private byte recoveredMessage[];
}
