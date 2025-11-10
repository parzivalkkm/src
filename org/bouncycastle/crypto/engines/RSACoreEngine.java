// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.params.*;

class RSACoreEngine
{

    RSACoreEngine()
    {
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            key = (RSAKeyParameters)parameterswithrandom.getParameters();
        } else
        {
            key = (RSAKeyParameters)cipherparameters;
        }
        forEncryption = flag;
    }

    public int getInputBlockSize()
    {
        int i = key.getModulus().bitLength();
        if(forEncryption)
            return (i + 7) / 8 - 1;
        else
            return (i + 7) / 8;
    }

    public int getOutputBlockSize()
    {
        int i = key.getModulus().bitLength();
        if(forEncryption)
            return (i + 7) / 8;
        else
            return (i + 7) / 8 - 1;
    }

    public BigInteger convertInput(byte abyte0[], int i, int j)
    {
        if(j > getInputBlockSize() + 1)
            throw new DataLengthException("input too large for RSA cipher.");
        if(j == getInputBlockSize() + 1 && !forEncryption)
            throw new DataLengthException("input too large for RSA cipher.");
        byte abyte1[];
        if(i != 0 || j != abyte0.length)
        {
            abyte1 = new byte[j];
            System.arraycopy(abyte0, i, abyte1, 0, j);
        } else
        {
            abyte1 = abyte0;
        }
        BigInteger biginteger = new BigInteger(1, abyte1);
        if(biginteger.compareTo(key.getModulus()) >= 0)
            throw new DataLengthException("input too large for RSA cipher.");
        else
            return biginteger;
    }

    public byte[] convertOutput(BigInteger biginteger)
    {
        byte abyte0[] = biginteger.toByteArray();
        if(forEncryption)
        {
            if(abyte0[0] == 0 && abyte0.length > getOutputBlockSize())
            {
                byte abyte1[] = new byte[abyte0.length - 1];
                System.arraycopy(abyte0, 1, abyte1, 0, abyte1.length);
                return abyte1;
            }
            if(abyte0.length < getOutputBlockSize())
            {
                byte abyte2[] = new byte[getOutputBlockSize()];
                System.arraycopy(abyte0, 0, abyte2, abyte2.length - abyte0.length, abyte0.length);
                return abyte2;
            }
        } else
        if(abyte0[0] == 0)
        {
            byte abyte3[] = new byte[abyte0.length - 1];
            System.arraycopy(abyte0, 1, abyte3, 0, abyte3.length);
            return abyte3;
        }
        return abyte0;
    }

    public BigInteger processBlock(BigInteger biginteger)
    {
        if(key instanceof RSAPrivateCrtKeyParameters)
        {
            RSAPrivateCrtKeyParameters rsaprivatecrtkeyparameters = (RSAPrivateCrtKeyParameters)key;
            BigInteger biginteger1 = rsaprivatecrtkeyparameters.getP();
            BigInteger biginteger2 = rsaprivatecrtkeyparameters.getQ();
            BigInteger biginteger3 = rsaprivatecrtkeyparameters.getDP();
            BigInteger biginteger4 = rsaprivatecrtkeyparameters.getDQ();
            BigInteger biginteger5 = rsaprivatecrtkeyparameters.getQInv();
            BigInteger biginteger6 = biginteger.remainder(biginteger1).modPow(biginteger3, biginteger1);
            BigInteger biginteger7 = biginteger.remainder(biginteger2).modPow(biginteger4, biginteger2);
            BigInteger biginteger8 = biginteger6.subtract(biginteger7);
            biginteger8 = biginteger8.multiply(biginteger5);
            biginteger8 = biginteger8.mod(biginteger1);
            BigInteger biginteger9 = biginteger8.multiply(biginteger2);
            biginteger9 = biginteger9.add(biginteger7);
            return biginteger9;
        } else
        {
            return biginteger.modPow(key.getExponent(), key.getModulus());
        }
    }

    private RSAKeyParameters key;
    private boolean forEncryption;
}
