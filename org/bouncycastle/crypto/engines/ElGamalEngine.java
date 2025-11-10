// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.util.BigIntegers;

public class ElGamalEngine
    implements AsymmetricBlockCipher
{

    public ElGamalEngine()
    {
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            key = (ElGamalKeyParameters)parameterswithrandom.getParameters();
            random = parameterswithrandom.getRandom();
        } else
        {
            key = (ElGamalKeyParameters)cipherparameters;
            random = new SecureRandom();
        }
        forEncryption = flag;
        bitSize = key.getParameters().getP().bitLength();
        if(flag)
        {
            if(!(key instanceof ElGamalPublicKeyParameters))
                throw new IllegalArgumentException("ElGamalPublicKeyParameters are required for encryption.");
        } else
        if(!(key instanceof ElGamalPrivateKeyParameters))
            throw new IllegalArgumentException("ElGamalPrivateKeyParameters are required for decryption.");
    }

    public int getInputBlockSize()
    {
        if(forEncryption)
            return (bitSize - 1) / 8;
        else
            return 2 * ((bitSize + 7) / 8);
    }

    public int getOutputBlockSize()
    {
        if(forEncryption)
            return 2 * ((bitSize + 7) / 8);
        else
            return (bitSize - 1) / 8;
    }

    public byte[] processBlock(byte abyte0[], int i, int j)
    {
        if(key == null)
            throw new IllegalStateException("ElGamal engine not initialised");
        int k = forEncryption ? ((bitSize - 1) + 7) / 8 : getInputBlockSize();
        if(j > k)
            throw new DataLengthException("input too large for ElGamal cipher.\n");
        BigInteger biginteger = key.getParameters().getP();
        if(key instanceof ElGamalPrivateKeyParameters)
        {
            byte abyte1[] = new byte[j / 2];
            byte abyte3[] = new byte[j / 2];
            System.arraycopy(abyte0, i, abyte1, 0, abyte1.length);
            System.arraycopy(abyte0, i + abyte1.length, abyte3, 0, abyte3.length);
            BigInteger biginteger2 = new BigInteger(1, abyte1);
            BigInteger biginteger3 = new BigInteger(1, abyte3);
            ElGamalPrivateKeyParameters elgamalprivatekeyparameters = (ElGamalPrivateKeyParameters)key;
            BigInteger biginteger5 = biginteger2.modPow(biginteger.subtract(ONE).subtract(elgamalprivatekeyparameters.getX()), biginteger).multiply(biginteger3).mod(biginteger);
            return BigIntegers.asUnsignedByteArray(biginteger5);
        }
        byte abyte2[];
        if(i != 0 || j != abyte0.length)
        {
            abyte2 = new byte[j];
            System.arraycopy(abyte0, i, abyte2, 0, j);
        } else
        {
            abyte2 = abyte0;
        }
        BigInteger biginteger1 = new BigInteger(1, abyte2);
        if(biginteger1.bitLength() >= biginteger.bitLength())
            throw new DataLengthException("input too large for ElGamal cipher.\n");
        ElGamalPublicKeyParameters elgamalpublickeyparameters = (ElGamalPublicKeyParameters)key;
        int l = biginteger.bitLength();
        BigInteger biginteger4;
        for(biginteger4 = new BigInteger(l, random); biginteger4.equals(ZERO) || biginteger4.compareTo(biginteger.subtract(TWO)) > 0; biginteger4 = new BigInteger(l, random));
        BigInteger biginteger6 = key.getParameters().getG();
        BigInteger biginteger7 = biginteger6.modPow(biginteger4, biginteger);
        BigInteger biginteger8 = biginteger1.multiply(elgamalpublickeyparameters.getY().modPow(biginteger4, biginteger)).mod(biginteger);
        byte abyte4[] = biginteger7.toByteArray();
        byte abyte5[] = biginteger8.toByteArray();
        byte abyte6[] = new byte[getOutputBlockSize()];
        if(abyte4.length > abyte6.length / 2)
            System.arraycopy(abyte4, 1, abyte6, abyte6.length / 2 - (abyte4.length - 1), abyte4.length - 1);
        else
            System.arraycopy(abyte4, 0, abyte6, abyte6.length / 2 - abyte4.length, abyte4.length);
        if(abyte5.length > abyte6.length / 2)
            System.arraycopy(abyte5, 1, abyte6, abyte6.length - (abyte5.length - 1), abyte5.length - 1);
        else
            System.arraycopy(abyte5, 0, abyte6, abyte6.length - abyte5.length, abyte5.length);
        return abyte6;
    }

    private ElGamalKeyParameters key;
    private SecureRandom random;
    private boolean forEncryption;
    private int bitSize;
    private static final BigInteger ZERO = BigInteger.valueOf(0L);
    private static final BigInteger ONE = BigInteger.valueOf(1L);
    private static final BigInteger TWO = BigInteger.valueOf(2L);

}
