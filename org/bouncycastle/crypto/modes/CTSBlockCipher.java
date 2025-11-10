// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.*;

// Referenced classes of package org.bouncycastle.crypto.modes:
//            OFBBlockCipher, CFBBlockCipher, CBCBlockCipher

public class CTSBlockCipher extends BufferedBlockCipher
{

    public CTSBlockCipher(BlockCipher blockcipher)
    {
        if((blockcipher instanceof OFBBlockCipher) || (blockcipher instanceof CFBBlockCipher))
        {
            throw new IllegalArgumentException("CTSBlockCipher can only accept ECB, or CBC ciphers");
        } else
        {
            cipher = blockcipher;
            blockSize = blockcipher.getBlockSize();
            buf = new byte[blockSize * 2];
            bufOff = 0;
            return;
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

    public int getOutputSize(int i)
    {
        return i + bufOff;
    }

    public int processByte(byte byte0, byte abyte0[], int i)
        throws DataLengthException, IllegalStateException
    {
        int j = 0;
        if(bufOff == buf.length)
        {
            j = cipher.processBlock(buf, 0, abyte0, i);
            System.arraycopy(buf, blockSize, buf, 0, blockSize);
            bufOff = blockSize;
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
            System.arraycopy(buf, l, buf, 0, l);
            bufOff = l;
            j -= k1;
            for(i += k1; j > l; i += l)
            {
                System.arraycopy(abyte0, i, buf, bufOff, l);
                j1 += cipher.processBlock(buf, 0, abyte1, k + j1);
                System.arraycopy(buf, l, buf, 0, l);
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
        if(bufOff + i > abyte0.length)
            throw new DataLengthException("output buffer to small in doFinal");
        int j = cipher.getBlockSize();
        int k = bufOff - j;
        byte abyte1[] = new byte[j];
        if(forEncryption)
        {
            cipher.processBlock(buf, 0, abyte1, 0);
            if(bufOff < j)
                throw new DataLengthException("need at least one block of input for CTS");
            for(int l = bufOff; l != buf.length; l++)
                buf[l] = abyte1[l - j];

            for(int i1 = j; i1 != bufOff; i1++)
                buf[i1] ^= abyte1[i1 - j];

            if(cipher instanceof CBCBlockCipher)
            {
                BlockCipher blockcipher = ((CBCBlockCipher)cipher).getUnderlyingCipher();
                blockcipher.processBlock(buf, j, abyte0, i);
            } else
            {
                cipher.processBlock(buf, j, abyte0, i);
            }
            System.arraycopy(abyte1, 0, abyte0, i + j, k);
        } else
        {
            byte abyte2[] = new byte[j];
            if(cipher instanceof CBCBlockCipher)
            {
                BlockCipher blockcipher1 = ((CBCBlockCipher)cipher).getUnderlyingCipher();
                blockcipher1.processBlock(buf, 0, abyte1, 0);
            } else
            {
                cipher.processBlock(buf, 0, abyte1, 0);
            }
            for(int k1 = j; k1 != bufOff; k1++)
                abyte2[k1 - j] = (byte)(abyte1[k1 - j] ^ buf[k1]);

            System.arraycopy(buf, j, abyte1, 0, k);
            cipher.processBlock(abyte1, 0, abyte0, i);
            System.arraycopy(abyte2, 0, abyte0, i + j, k);
        }
        int j1 = bufOff;
        reset();
        return j1;
    }

    private int blockSize;
}
