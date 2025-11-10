// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.modes;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;

// Referenced classes of package org.bouncycastle.crypto.modes:
//            SICBlockCipher, AEADBlockCipher

public class CCMBlockCipher
    implements AEADBlockCipher
{

    public CCMBlockCipher(BlockCipher blockcipher)
    {
        data = new ByteArrayOutputStream();
        cipher = blockcipher;
        blockSize = blockcipher.getBlockSize();
        macBlock = new byte[blockSize];
        if(blockSize != 16)
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        else
            return;
    }

    public BlockCipher getUnderlyingCipher()
    {
        return cipher;
    }

    public void init(boolean flag, CipherParameters cipherparameters)
        throws IllegalArgumentException
    {
        forEncryption = flag;
        if(cipherparameters instanceof AEADParameters)
        {
            AEADParameters aeadparameters = (AEADParameters)cipherparameters;
            nonce = aeadparameters.getNonce();
            associatedText = aeadparameters.getAssociatedText();
            macSize = aeadparameters.getMacSize() / 8;
            keyParam = aeadparameters.getKey();
        } else
        if(cipherparameters instanceof ParametersWithIV)
        {
            ParametersWithIV parameterswithiv = (ParametersWithIV)cipherparameters;
            nonce = parameterswithiv.getIV();
            associatedText = null;
            macSize = macBlock.length / 2;
            keyParam = parameterswithiv.getParameters();
        } else
        {
            throw new IllegalArgumentException("invalid parameters passed to CCM");
        }
    }

    public String getAlgorithmName()
    {
        return cipher.getAlgorithmName() + "/CCM";
    }

    public int processByte(byte byte0, byte abyte0[], int i)
        throws DataLengthException, IllegalStateException
    {
        data.write(byte0);
        return 0;
    }

    public int processBytes(byte abyte0[], int i, int j, byte abyte1[], int k)
        throws DataLengthException, IllegalStateException
    {
        data.write(abyte0, i, j);
        return 0;
    }

    public int doFinal(byte abyte0[], int i)
        throws IllegalStateException, InvalidCipherTextException
    {
        byte abyte1[] = data.toByteArray();
        byte abyte2[] = processPacket(abyte1, 0, abyte1.length);
        System.arraycopy(abyte2, 0, abyte0, i, abyte2.length);
        reset();
        return abyte2.length;
    }

    public void reset()
    {
        cipher.reset();
        data.reset();
    }

    public byte[] getMac()
    {
        byte abyte0[] = new byte[macSize];
        System.arraycopy(macBlock, 0, abyte0, 0, abyte0.length);
        return abyte0;
    }

    public int getUpdateOutputSize(int i)
    {
        return 0;
    }

    public int getOutputSize(int i)
    {
        if(forEncryption)
            return data.size() + i + macSize;
        else
            return (data.size() + i) - macSize;
    }

    public byte[] processPacket(byte abyte0[], int i, int j)
        throws IllegalStateException, InvalidCipherTextException
    {
        if(keyParam == null)
            throw new IllegalStateException("CCM cipher unitialized.");
        SICBlockCipher sicblockcipher = new SICBlockCipher(cipher);
        byte abyte1[] = new byte[blockSize];
        abyte1[0] = (byte)(15 - nonce.length - 1 & 7);
        System.arraycopy(nonce, 0, abyte1, 1, nonce.length);
        sicblockcipher.init(forEncryption, new ParametersWithIV(keyParam, abyte1));
        byte abyte2[];
        if(forEncryption)
        {
            int k = i;
            int i1 = 0;
            abyte2 = new byte[j + macSize];
            calculateMac(abyte0, i, j, macBlock);
            sicblockcipher.processBlock(macBlock, 0, macBlock, 0);
            for(; k < j - blockSize; k += blockSize)
            {
                sicblockcipher.processBlock(abyte0, k, abyte2, i1);
                i1 += blockSize;
            }

            byte abyte3[] = new byte[blockSize];
            System.arraycopy(abyte0, k, abyte3, 0, j - k);
            sicblockcipher.processBlock(abyte3, 0, abyte3, 0);
            System.arraycopy(abyte3, 0, abyte2, i1, j - k);
            i1 += j - k;
            System.arraycopy(macBlock, 0, abyte2, i1, abyte2.length - i1);
        } else
        {
            int l = i;
            int j1 = 0;
            abyte2 = new byte[j - macSize];
            System.arraycopy(abyte0, (i + j) - macSize, macBlock, 0, macSize);
            sicblockcipher.processBlock(macBlock, 0, macBlock, 0);
            for(int k1 = macSize; k1 != macBlock.length; k1++)
                macBlock[k1] = 0;

            while(j1 < abyte2.length - blockSize) 
            {
                sicblockcipher.processBlock(abyte0, l, abyte2, j1);
                j1 += blockSize;
                l += blockSize;
            }
            byte abyte4[] = new byte[blockSize];
            System.arraycopy(abyte0, l, abyte4, 0, abyte2.length - j1);
            sicblockcipher.processBlock(abyte4, 0, abyte4, 0);
            System.arraycopy(abyte4, 0, abyte2, j1, abyte2.length - j1);
            byte abyte5[] = new byte[blockSize];
            calculateMac(abyte2, 0, abyte2.length, abyte5);
            if(!Arrays.areEqual(macBlock, abyte5))
                throw new InvalidCipherTextException("mac check in CCM failed");
        }
        return abyte2;
    }

    private int calculateMac(byte abyte0[], int i, int j, byte abyte1[])
    {
        CBCBlockCipherMac cbcblockciphermac = new CBCBlockCipherMac(cipher, macSize * 8);
        cbcblockciphermac.init(keyParam);
        byte abyte2[] = new byte[16];
        if(hasAssociatedText())
            abyte2[0] |= 0x40;
        abyte2[0] |= ((cbcblockciphermac.getMacSize() - 2) / 2 & 7) << 3;
        abyte2[0] |= 15 - nonce.length - 1 & 7;
        System.arraycopy(nonce, 0, abyte2, 1, nonce.length);
        int k = j;
        for(int l = 1; k > 0; l++)
        {
            abyte2[abyte2.length - l] = (byte)(k & 0xff);
            k >>>= 8;
        }

        cbcblockciphermac.update(abyte2, 0, abyte2.length);
        if(hasAssociatedText())
        {
            int i1;
            if(associatedText.length < 65280)
            {
                cbcblockciphermac.update((byte)(associatedText.length >> 8));
                cbcblockciphermac.update((byte)associatedText.length);
                i1 = 2;
            } else
            {
                cbcblockciphermac.update((byte)-1);
                cbcblockciphermac.update((byte)-2);
                cbcblockciphermac.update((byte)(associatedText.length >> 24));
                cbcblockciphermac.update((byte)(associatedText.length >> 16));
                cbcblockciphermac.update((byte)(associatedText.length >> 8));
                cbcblockciphermac.update((byte)associatedText.length);
                i1 = 6;
            }
            cbcblockciphermac.update(associatedText, 0, associatedText.length);
            i1 = (i1 + associatedText.length) % 16;
            if(i1 != 0)
            {
                for(int j1 = 0; j1 != 16 - i1; j1++)
                    cbcblockciphermac.update((byte)0);

            }
        }
        cbcblockciphermac.update(abyte0, i, j);
        return cbcblockciphermac.doFinal(abyte1, 0);
    }

    private boolean hasAssociatedText()
    {
        return associatedText != null && associatedText.length != 0;
    }

    private BlockCipher cipher;
    private int blockSize;
    private boolean forEncryption;
    private byte nonce[];
    private byte associatedText[];
    private int macSize;
    private CipherParameters keyParam;
    private byte macBlock[];
    private ByteArrayOutputStream data;
}
