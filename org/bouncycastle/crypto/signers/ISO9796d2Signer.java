// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.digests.*;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class ISO9796d2Signer
    implements SignerWithRecovery
{

    public ISO9796d2Signer(AsymmetricBlockCipher asymmetricblockcipher, Digest digest1, boolean flag)
    {
        cipher = asymmetricblockcipher;
        digest = digest1;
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

    public ISO9796d2Signer(AsymmetricBlockCipher asymmetricblockcipher, Digest digest1)
    {
        this(asymmetricblockcipher, digest1, false);
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        RSAKeyParameters rsakeyparameters = (RSAKeyParameters)cipherparameters;
        cipher.init(flag, rsakeyparameters);
        keyBits = rsakeyparameters.getModulus().bitLength();
        block = new byte[(keyBits + 7) / 8];
        if(trailer == 188)
            mBuf = new byte[block.length - digest.getDigestSize() - 2];
        else
            mBuf = new byte[block.length - digest.getDigestSize() - 3];
        reset();
    }

    private boolean isSameAs(byte abyte0[], byte abyte1[])
    {
        if(messageLength > mBuf.length)
        {
            if(mBuf.length > abyte1.length)
                return false;
            for(int i = 0; i != mBuf.length; i++)
                if(abyte0[i] != abyte1[i])
                    return false;

        } else
        {
            if(messageLength != abyte1.length)
                return false;
            for(int j = 0; j != abyte1.length; j++)
                if(abyte0[j] != abyte1[j])
                    return false;

        }
        return true;
    }

    private void clearBlock(byte abyte0[])
    {
        for(int i = 0; i != abyte0.length; i++)
            abyte0[i] = 0;

    }

    public void update(byte byte0)
    {
        digest.update(byte0);
        if(messageLength < mBuf.length)
            mBuf[messageLength] = byte0;
        messageLength++;
    }

    public void update(byte abyte0[], int i, int j)
    {
        digest.update(abyte0, i, j);
        if(messageLength < mBuf.length)
        {
            for(int k = 0; k < j && k + messageLength < mBuf.length; k++)
                mBuf[messageLength + k] = abyte0[i + k];

        }
        messageLength += j;
    }

    public void reset()
    {
        digest.reset();
        messageLength = 0;
        clearBlock(mBuf);
        if(recoveredMessage != null)
            clearBlock(recoveredMessage);
        recoveredMessage = null;
        fullMessage = false;
    }

    public byte[] generateSignature()
        throws CryptoException
    {
        int i = digest.getDigestSize();
        byte byte0 = 0;
        int j = 0;
        if(trailer == 188)
        {
            byte0 = 8;
            j = block.length - i - 1;
            digest.doFinal(block, j);
            block[block.length - 1] = -68;
        } else
        {
            byte0 = 16;
            j = block.length - i - 2;
            digest.doFinal(block, j);
            block[block.length - 2] = (byte)(trailer >>> 8);
            block[block.length - 1] = (byte)trailer;
        }
        byte byte1 = 0;
        int k = ((i + messageLength) * 8 + byte0 + 4) - keyBits;
        if(k > 0)
        {
            int l = messageLength - (k + 7) / 8;
            byte1 = 96;
            j -= l;
            System.arraycopy(mBuf, 0, block, j, l);
        } else
        {
            byte1 = 64;
            j -= messageLength;
            System.arraycopy(mBuf, 0, block, j, messageLength);
        }
        if(j - 1 > 0)
        {
            for(int i1 = j - 1; i1 != 0; i1--)
                block[i1] = -69;

            block[j - 1] ^= 1;
            block[0] = 11;
            block[0] |= byte1;
        } else
        {
            block[0] = 10;
            block[0] |= byte1;
        }
        byte abyte0[] = cipher.processBlock(block, 0, block.length);
        clearBlock(mBuf);
        clearBlock(block);
        return abyte0;
    }

    public boolean verifySignature(byte abyte0[])
    {
        byte abyte1[] = null;
        try
        {
            abyte1 = cipher.processBlock(abyte0, 0, abyte0.length);
        }
        catch(Exception exception)
        {
            return false;
        }
        if((abyte1[0] & 0xc0 ^ 0x40) != 0)
        {
            clearBlock(mBuf);
            clearBlock(abyte1);
            return false;
        }
        if((abyte1[abyte1.length - 1] & 0xf ^ 0xc) != 0)
        {
            clearBlock(mBuf);
            clearBlock(abyte1);
            return false;
        }
        byte byte0 = 0;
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
        int j = 0;
        for(j = 0; j != abyte1.length && (abyte1[j] & 0xf ^ 0xa) != 0; j++);
        j++;
        byte abyte2[] = new byte[digest.getDigestSize()];
        int k = abyte1.length - byte0 - abyte2.length;
        if(k - j <= 0)
        {
            clearBlock(mBuf);
            clearBlock(abyte1);
            return false;
        }
        if((abyte1[0] & 0x20) == 0)
        {
            fullMessage = true;
            digest.reset();
            digest.update(abyte1, j, k - j);
            digest.doFinal(abyte2, 0);
            for(int l = 0; l != abyte2.length; l++)
            {
                abyte1[k + l] ^= abyte2[l];
                if(abyte1[k + l] != 0)
                {
                    clearBlock(mBuf);
                    clearBlock(abyte1);
                    return false;
                }
            }

            recoveredMessage = new byte[k - j];
            System.arraycopy(abyte1, j, recoveredMessage, 0, recoveredMessage.length);
        } else
        {
            fullMessage = false;
            digest.doFinal(abyte2, 0);
            for(int i1 = 0; i1 != abyte2.length; i1++)
            {
                abyte1[k + i1] ^= abyte2[i1];
                if(abyte1[k + i1] != 0)
                {
                    clearBlock(mBuf);
                    clearBlock(abyte1);
                    return false;
                }
            }

            recoveredMessage = new byte[k - j];
            System.arraycopy(abyte1, j, recoveredMessage, 0, recoveredMessage.length);
        }
        if(messageLength != 0 && !isSameAs(mBuf, recoveredMessage))
        {
            clearBlock(mBuf);
            clearBlock(abyte1);
            return false;
        } else
        {
            clearBlock(mBuf);
            clearBlock(abyte1);
            return true;
        }
    }

    public boolean hasFullMessage()
    {
        return fullMessage;
    }

    public byte[] getRecoveredMessage()
    {
        return recoveredMessage;
    }

    public static final int TRAILER_IMPLICIT = 188;
    public static final int TRAILER_RIPEMD160 = 12748;
    public static final int TRAILER_RIPEMD128 = 13004;
    public static final int TRAILER_SHA1 = 13260;
    private Digest digest;
    private AsymmetricBlockCipher cipher;
    private int trailer;
    private int keyBits;
    private byte block[];
    private byte mBuf[];
    private int messageLength;
    private boolean fullMessage;
    private byte recoveredMessage[];
}
