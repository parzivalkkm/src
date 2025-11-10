// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto;


// Referenced classes of package org.bouncycastle.crypto:
//            DataLengthException, InvalidCipherTextException, AsymmetricBlockCipher, CipherParameters

public class BufferedAsymmetricBlockCipher
{

    public BufferedAsymmetricBlockCipher(AsymmetricBlockCipher asymmetricblockcipher)
    {
        cipher = asymmetricblockcipher;
    }

    public AsymmetricBlockCipher getUnderlyingCipher()
    {
        return cipher;
    }

    public int getBufferPosition()
    {
        return bufOff;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        reset();
        cipher.init(flag, cipherparameters);
        buf = new byte[cipher.getInputBlockSize() + (flag ? 1 : 0)];
        bufOff = 0;
    }

    public int getInputBlockSize()
    {
        return cipher.getInputBlockSize();
    }

    public int getOutputBlockSize()
    {
        return cipher.getOutputBlockSize();
    }

    public void processByte(byte byte0)
    {
        if(bufOff >= buf.length)
        {
            throw new DataLengthException("attempt to process message too long for cipher");
        } else
        {
            buf[bufOff++] = byte0;
            return;
        }
    }

    public void processBytes(byte abyte0[], int i, int j)
    {
        if(j == 0)
            return;
        if(j < 0)
            throw new IllegalArgumentException("Can't have a negative input length!");
        if(bufOff + j > buf.length)
        {
            throw new DataLengthException("attempt to process message too long for cipher");
        } else
        {
            System.arraycopy(abyte0, i, buf, bufOff, j);
            bufOff += j;
            return;
        }
    }

    public byte[] doFinal()
        throws InvalidCipherTextException
    {
        byte abyte0[] = cipher.processBlock(buf, 0, bufOff);
        reset();
        return abyte0;
    }

    public void reset()
    {
        if(buf != null)
        {
            for(int i = 0; i < buf.length; i++)
                buf[0] = 0;

        }
        bufOff = 0;
    }

    protected byte buf[];
    protected int bufOff;
    private final AsymmetricBlockCipher cipher;
}
