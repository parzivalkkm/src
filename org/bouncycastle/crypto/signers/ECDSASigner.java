// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.math.ec.*;

public class ECDSASigner
    implements ECConstants, DSA
{

    public ECDSASigner()
    {
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        if(flag)
        {
            if(cipherparameters instanceof ParametersWithRandom)
            {
                ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
                random = parameterswithrandom.getRandom();
                key = (ECPrivateKeyParameters)parameterswithrandom.getParameters();
            } else
            {
                random = new SecureRandom();
                key = (ECPrivateKeyParameters)cipherparameters;
            }
        } else
        {
            key = (ECPublicKeyParameters)cipherparameters;
        }
    }

    public BigInteger[] generateSignature(byte abyte0[])
    {
        BigInteger biginteger = key.getParameters().getN();
        BigInteger biginteger1 = calculateE(biginteger, abyte0);
        BigInteger biginteger2 = null;
        BigInteger biginteger3 = null;
        do
        {
            BigInteger biginteger4 = null;
            int i = biginteger.bitLength();
            do
            {
                do
                    biginteger4 = new BigInteger(i, random);
                while(biginteger4.equals(ECConstants.ZERO));
                ECPoint ecpoint = key.getParameters().getG().multiply(biginteger4);
                BigInteger biginteger6 = ecpoint.getX().toBigInteger();
                biginteger2 = biginteger6.mod(biginteger);
            } while(biginteger2.equals(ECConstants.ZERO));
            BigInteger biginteger5 = ((ECPrivateKeyParameters)key).getD();
            biginteger3 = biginteger4.modInverse(biginteger).multiply(biginteger1.add(biginteger5.multiply(biginteger2))).mod(biginteger);
        } while(biginteger3.equals(ECConstants.ZERO));
        BigInteger abiginteger[] = new BigInteger[2];
        abiginteger[0] = biginteger2;
        abiginteger[1] = biginteger3;
        return abiginteger;
    }

    public boolean verifySignature(byte abyte0[], BigInteger biginteger, BigInteger biginteger1)
    {
        BigInteger biginteger2 = key.getParameters().getN();
        BigInteger biginteger3 = calculateE(biginteger2, abyte0);
        if(biginteger.compareTo(ECConstants.ONE) < 0 || biginteger.compareTo(biginteger2) >= 0)
            return false;
        if(biginteger1.compareTo(ECConstants.ONE) < 0 || biginteger1.compareTo(biginteger2) >= 0)
        {
            return false;
        } else
        {
            BigInteger biginteger4 = biginteger1.modInverse(biginteger2);
            BigInteger biginteger5 = biginteger3.multiply(biginteger4).mod(biginteger2);
            BigInteger biginteger6 = biginteger.multiply(biginteger4).mod(biginteger2);
            ECPoint ecpoint = key.getParameters().getG();
            ECPoint ecpoint1 = ((ECPublicKeyParameters)key).getQ();
            ECPoint ecpoint2 = ECAlgorithms.sumOfTwoMultiplies(ecpoint, biginteger5, ecpoint1, biginteger6);
            BigInteger biginteger7 = ecpoint2.getX().toBigInteger().mod(biginteger2);
            return biginteger7.equals(biginteger);
        }
    }

    private BigInteger calculateE(BigInteger biginteger, byte abyte0[])
    {
        if(biginteger.bitLength() > abyte0.length * 8)
        {
            return new BigInteger(1, abyte0);
        } else
        {
            byte abyte1[] = new byte[biginteger.bitLength() / 8];
            System.arraycopy(abyte0, 0, abyte1, 0, abyte1.length);
            return new BigInteger(1, abyte1);
        }
    }

    ECKeyParameters key;
    SecureRandom random;
}
