// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.ParametersWithIV;

// Referenced classes of package org.bouncycastle.crypto.modes:
//            SICBlockCipher, AEADBlockCipher

public class EAXBlockCipher
    implements AEADBlockCipher
{

    public EAXBlockCipher(BlockCipher blockcipher)
    {
        blockSize = blockcipher.getBlockSize();
        mac = new CMac(blockcipher);
        macBlock = new byte[blockSize];
        bufBlock = new byte[blockSize * 2];
        associatedTextMac = new byte[mac.getMacSize()];
        nonceMac = new byte[mac.getMacSize()];
        cipher = new SICBlockCipher(blockcipher);
    }

    public String getAlgorithmName()
    {
        return cipher.getUnderlyingCipher().getAlgorithmName() + "/EAX";
    }

    public BlockCipher getUnderlyingCipher()
    {
        return cipher.getUnderlyingCipher();
    }

    public int getBlockSize()
    {
        return cipher.getBlockSize();
    }

    public void init(boolean flag, CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        forEncryption = flag;
        byte abyte0[];
        byte abyte1[];
        Object obj;
        if(cipherparameters instanceof AEADParameters)
        {
            AEADParameters aeadparameters = (AEADParameters)cipherparameters;
            abyte0 = aeadparameters.getNonce();
            abyte1 = aeadparameters.getAssociatedText();
            macSize = aeadparameters.getMacSize() / 8;
            obj = aeadparameters.getKey();
        } else
        if(cipherparameters instanceof ParametersWithIV)
        {
            ParametersWithIV parameterswithiv = (ParametersWithIV)cipherparameters;
            abyte0 = parameterswithiv.getIV();
            abyte1 = new byte[0];
            macSize = mac.getMacSize() / 2;
            obj = parameterswithiv.getParameters();
        } else
        {
            throw new IllegalArgumentException("invalid parameters passed to EAX");
        }
        byte abyte2[] = new byte[blockSize];
        mac.init(((CipherParameters) (obj)));
        abyte2[blockSize - 1] = 1;
        mac.update(abyte2, 0, blockSize);
        mac.update(abyte1, 0, abyte1.length);
        mac.doFinal(associatedTextMac, 0);
        abyte2[blockSize - 1] = 0;
        mac.update(abyte2, 0, blockSize);
        mac.update(abyte0, 0, abyte0.length);
        mac.doFinal(nonceMac, 0);
        abyte2[blockSize - 1] = 2;
        mac.update(abyte2, 0, blockSize);
        cipher.init(true, new ParametersWithIV(((CipherParameters) (obj)), nonceMac));
    }

    private void calculateMac()
    {
        byte abyte0[] = new byte[blockSize];
        mac.doFinal(abyte0, 0);
        for(int i = 0; i < macBlock.length; i++)
            macBlock[i] = (byte)(nonceMac[i] ^ associatedTextMac[i] ^ abyte0[i]);

    }

    public void reset()
    {
        cipher.reset();
        mac.reset();
        bufOff = 0;
    }

    public int processByte(byte byte0, byte abyte0[], int i)
        throws DataLengthException
    {
        return process(byte0, abyte0, i);
    }

    public int processBytes(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws DataLengthException
    {
        int l = 0;
        for(int i1 = 0; i1 != j; i1++)
            l += process(abyte0[i + i1], abyte1, k + l);

        return l;
    }

    public int doFinal(byte abyte0[], int i)
        throws IllegalStateException, InvalidCipherTextException
    {
        int j = bufOff;
        byte abyte1[] = new byte[bufBlock.length];
        bufOff = 0;
        if(forEncryption)
        {
            cipher.processBlock(bufBlock, 0, abyte1, 0);
            cipher.processBlock(bufBlock, blockSize, abyte1, blockSize);
            System.arraycopy(abyte1, 0, abyte0, i, j);
            mac.update(abyte1, 0, j);
            calculateMac();
            System.arraycopy(macBlock, 0, abyte0, i + j, macSize);
            return j + macSize;
        }
        if(j > macSize)
        {
            mac.update(bufBlock, 0, j - macSize);
            cipher.processBlock(bufBlock, 0, abyte1, 0);
            cipher.processBlock(bufBlock, blockSize, abyte1, blockSize);
            System.arraycopy(abyte1, 0, abyte0, i, j - macSize);
        }
        calculateMac();
        if(!verifyMac(bufBlock, j - macSize))
            throw new InvalidCipherTextException("mac check in EAX failed");
        else
            return j - macSize;
    }

    public byte[] getMac()
    {
        byte abyte0[] = new byte[macSize];
        System.arraycopy(macBlock, 0, abyte0, 0, macSize);
        return abyte0;
    }

    public int getUpdateOutputSize(int i)
    {
        return ((i + bufOff) / blockSize) * blockSize;
    }

    public int getOutputSize(int i)
    {
        if(forEncryption)
            return i + bufOff + macSize;
        else
            return (i + bufOff) - macSize;
    }

    private int process(byte byte0, byte abyte0[], int i)
    {
        bufBlock[bufOff++] = byte0;
        if(bufOff == bufBlock.length)
        {
            int j;
            if(forEncryption)
            {
                j = cipher.processBlock(bufBlock, 0, abyte0, i);
                mac.update(abyte0, 0, blockSize);
            } else
            {
                mac.update(bufBlock, 0, blockSize);
                j = cipher.processBlock(bufBlock, 0, abyte0, i);
            }
            bufOff = blockSize;
            System.arraycopy(bufBlock, blockSize, bufBlock, 0, blockSize);
            return j;
        } else
        {
            return 0;
        }
    }

    private boolean verifyMac(byte abyte0[], int i)
    {
        for(int j = 0; j < macSize; j++)
            if(macBlock[j] != abyte0[i + j])
                return false;

        return true;
    }

    private static final byte nTAG = 0;
    private static final byte hTAG = 1;
    private static final byte cTAG = 2;
    private SICBlockCipher cipher;
    private boolean forEncryption;
    private int blockSize;
    private Mac mac;
    private byte nonceMac[];
    private byte associatedTextMac[];
    private byte macBlock[];
    private int macSize;
    private byte bufBlock[];
    private int bufOff;
}
