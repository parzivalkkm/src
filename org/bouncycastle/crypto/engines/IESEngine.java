// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;

public class IESEngine
{

    public IESEngine(BasicAgreement basicagreement, DerivationFunction derivationfunction, Mac mac1)
    {
        agree = basicagreement;
        kdf = derivationfunction;
        mac = mac1;
        macBuf = new byte[mac1.getMacSize()];
        cipher = null;
    }

    public IESEngine(BasicAgreement basicagreement, DerivationFunction derivationfunction, Mac mac1, BufferedBlockCipher bufferedblockcipher)
    {
        agree = basicagreement;
        kdf = derivationfunction;
        mac = mac1;
        macBuf = new byte[mac1.getMacSize()];
        cipher = bufferedblockcipher;
    }

    public void init(boolean flag, CipherParameters cipherparameters, CipherParameters cipherparameters1, CipherParameters cipherparameters2)
    {
        forEncryption = flag;
        privParam = cipherparameters;
        pubParam = cipherparameters1;
        param = (IESParameters)cipherparameters2;
    }

    private byte[] decryptBlock(byte abyte0[], int i, int j, byte abyte1[])
        throws InvalidCipherTextException
    {
        byte abyte2[] = null;
        KeyParameter keyparameter = null;
        KDFParameters kdfparameters = new KDFParameters(abyte1, param.getDerivationV());
        int k = param.getMacKeySize();
        kdf.init(kdfparameters);
        j -= mac.getMacSize();
        if(cipher == null)
        {
            byte abyte3[] = generateKdfBytes(kdfparameters, j + k / 8);
            abyte2 = new byte[j];
            for(int i1 = 0; i1 != j; i1++)
                abyte2[i1] = (byte)(abyte0[i + i1] ^ abyte3[i1]);

            keyparameter = new KeyParameter(abyte3, j, k / 8);
        } else
        {
            int l = ((IESWithCipherParameters)param).getCipherKeySize();
            byte abyte5[] = generateKdfBytes(kdfparameters, l / 8 + k / 8);
            cipher.init(false, new KeyParameter(abyte5, 0, l / 8));
            byte abyte6[] = new byte[cipher.getOutputSize(j)];
            int k1 = cipher.processBytes(abyte0, i, j, abyte6, 0);
            k1 += cipher.doFinal(abyte6, k1);
            abyte2 = new byte[k1];
            System.arraycopy(abyte6, 0, abyte2, 0, k1);
            keyparameter = new KeyParameter(abyte5, l / 8, k / 8);
        }
        byte abyte4[] = param.getEncodingV();
        mac.init(keyparameter);
        mac.update(abyte0, i, j);
        mac.update(abyte4, 0, abyte4.length);
        mac.doFinal(macBuf, 0);
        i += j;
        for(int j1 = 0; j1 < macBuf.length; j1++)
            if(macBuf[j1] != abyte0[i + j1])
                throw new InvalidCipherTextException("Mac codes failed to equal.");

        return abyte2;
    }

    private byte[] encryptBlock(byte abyte0[], int i, int j, byte abyte1[])
        throws InvalidCipherTextException
    {
        byte abyte2[] = null;
        KeyParameter keyparameter = null;
        KDFParameters kdfparameters = new KDFParameters(abyte1, param.getDerivationV());
        int k = 0;
        int l = param.getMacKeySize();
        if(cipher == null)
        {
            byte abyte3[] = generateKdfBytes(kdfparameters, j + l / 8);
            abyte2 = new byte[j + mac.getMacSize()];
            k = j;
            for(int j1 = 0; j1 != j; j1++)
                abyte2[j1] = (byte)(abyte0[i + j1] ^ abyte3[j1]);

            keyparameter = new KeyParameter(abyte3, j, l / 8);
        } else
        {
            int i1 = ((IESWithCipherParameters)param).getCipherKeySize();
            byte abyte5[] = generateKdfBytes(kdfparameters, i1 / 8 + l / 8);
            cipher.init(true, new KeyParameter(abyte5, 0, i1 / 8));
            k = cipher.getOutputSize(j);
            byte abyte6[] = new byte[k];
            int k1 = cipher.processBytes(abyte0, i, j, abyte6, 0);
            k1 += cipher.doFinal(abyte6, k1);
            abyte2 = new byte[k1 + mac.getMacSize()];
            k = k1;
            System.arraycopy(abyte6, 0, abyte2, 0, k1);
            keyparameter = new KeyParameter(abyte5, i1 / 8, l / 8);
        }
        byte abyte4[] = param.getEncodingV();
        mac.init(keyparameter);
        mac.update(abyte2, 0, k);
        mac.update(abyte4, 0, abyte4.length);
        mac.doFinal(abyte2, k);
        return abyte2;
    }

    private byte[] generateKdfBytes(KDFParameters kdfparameters, int i)
    {
        byte abyte0[] = new byte[i];
        kdf.init(kdfparameters);
        kdf.generateBytes(abyte0, 0, abyte0.length);
        return abyte0;
    }

    public byte[] processBlock(byte abyte0[], int i, int j)
        throws InvalidCipherTextException
    {
        agree.init(privParam);
        BigInteger biginteger = agree.calculateAgreement(pubParam);
        if(forEncryption)
            return encryptBlock(abyte0, i, j, biginteger.toByteArray());
        else
            return decryptBlock(abyte0, i, j, biginteger.toByteArray());
    }

    BasicAgreement agree;
    DerivationFunction kdf;
    Mac mac;
    BufferedBlockCipher cipher;
    byte macBuf[];
    boolean forEncryption;
    CipherParameters privParam;
    CipherParameters pubParam;
    IESParameters param;
}
