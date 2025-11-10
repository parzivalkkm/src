// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.paddings;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.ParametersWithRandom;

// Referenced classes of package org.bouncycastle.crypto.paddings:
//            PKCS7Padding, BlockCipherPadding

public class PaddedBufferedBlockCipher extends BufferedBlockCipher
{

    public PaddedBufferedBlockCipher(BlockCipher blockcipher, BlockCipherPadding blockcipherpadding)
    {
        cipher = blockcipher;
        padding = blockcipherpadding;
        buf = new byte[blockcipher.getBlockSize()];
        bufOff = 0;
    }

    public PaddedBufferedBlockCipher(BlockCipher blockcipher)
    {
        this(blockcipher, ((BlockCipherPadding) (new PKCS7Padding())));
    }

    public void init(boolean flag, CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        forEncryption = flag;
        reset();
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            padding.init(parameterswithrandom.getRandom());
            cipher.init(flag, parameterswithrandom.getParameters());
        } else
        {
            padding.init(null);
            cipher.init(flag, cipherparameters);
        }
    }

    public int getOutputSize(int i)
    {
        int j = i + bufOff;
        int k = j % buf.length;
        if(k == 0)
        {
            if(forEncryption)
                return j + buf.length;
            else
                return j;
        } else
        {
            return (j - k) + buf.length;
        }
    }

    public int getUpdateOutputSize(int i)
    {
        int j = i + bufOff;
        int k = j % buf.length;
        if(k == 0)
            return j - buf.length;
        else
            return j - k;
    }

    public int processByte(byte byte0, byte abyte0[], int i)
        throws DataLengthException, IllegalStateException
    {
        int j = 0;
        if(bufOff == buf.length)
        {
            j = cipher.processBlock(buf, 0, abyte0, i);
            bufOff = 0;
        }
        buf[bufOff++] = byte0;
        return j;
    }

    public int processBytes(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws DataLengthException, IllegalStateException
    {
        if(j < 0)
            throw new IllegalArgumentException("Can't have a negative input length!");
        int l = getBlockSize();
        int i1 = getUpdateOutputSize(j);
        if(i1 > 0 && k + i1 > abyte1.length)
            throw new DataLengthException("output buffer too short");
        int j1 = 0;
        int k1 = buf.length - bufOff;
        if(j > k1)
        {
            System.arraycopy(abyte0, i, buf, bufOff, k1);
            j1 += cipher.processBlock(buf, 0, abyte1, k);
            bufOff = 0;
            j -= k1;
            for(i += k1; j > buf.length; i += l)
            {
                j1 += cipher.processBlock(abyte0, i, abyte1, k + j1);
                j -= l;
            }

        }
        System.arraycopy(abyte0, i, buf, bufOff, j);
        bufOff += j;
        return j1;
    }

    public int doFinal(byte abyte0[], int i)
        throws DataLengthException, IllegalStateException, InvalidCipherTextException
    {
        int k;
        int j = cipher.getBlockSize();
        k = 0;
        if(forEncryption)
        {
            if(bufOff == j)
            {
                if(i + 2 * j > abyte0.length)
                {
                    reset();
                    throw new DataLengthException("output buffer too short");
                }
                k = cipher.processBlock(buf, 0, abyte0, i);
                bufOff = 0;
            }
            padding.addPadding(buf, bufOff);
            k += cipher.processBlock(buf, 0, abyte0, i + k);
            reset();
            break MISSING_BLOCK_LABEL_221;
        }
        if(bufOff == j)
        {
            k = cipher.processBlock(buf, 0, buf, 0);
            bufOff = 0;
        } else
        {
            reset();
            throw new DataLengthException("last block incomplete in decryption");
        }
        k -= padding.padCount(buf);
        System.arraycopy(buf, 0, abyte0, i, k);
        reset();
        break MISSING_BLOCK_LABEL_221;
        Exception exception;
        exception;
        reset();
        throw exception;
        return k;
    }

    BlockCipherPadding padding;
}
