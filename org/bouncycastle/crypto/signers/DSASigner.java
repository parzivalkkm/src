// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.params.*;

public class DSASigner
    implements DSA
{

    public DSASigner()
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
                key = (DSAPrivateKeyParameters)parameterswithrandom.getParameters();
            } else
            {
                random = new SecureRandom();
                key = (DSAPrivateKeyParameters)cipherparameters;
            }
        } else
        {
            key = (DSAPublicKeyParameters)cipherparameters;
        }
    }

    public BigInteger[] generateSignature(byte abyte0[])
    {
        DSAParameters dsaparameters = key.getParameters();
        BigInteger biginteger = calculateE(dsaparameters.getQ(), abyte0);
        int i = dsaparameters.getQ().bitLength();
        BigInteger biginteger1;
        do
            biginteger1 = new BigInteger(i, random);
        while(biginteger1.compareTo(dsaparameters.getQ()) >= 0);
        BigInteger biginteger2 = dsaparameters.getG().modPow(biginteger1, dsaparameters.getP()).mod(dsaparameters.getQ());
        biginteger1 = biginteger1.modInverse(dsaparameters.getQ()).multiply(biginteger.add(((DSAPrivateKeyParameters)key).getX().multiply(biginteger2)));
        BigInteger biginteger3 = biginteger1.mod(dsaparameters.getQ());
        BigInteger abiginteger[] = new BigInteger[2];
        abiginteger[0] = biginteger2;
        abiginteger[1] = biginteger3;
        return abiginteger;
    }

    public boolean verifySignature(byte abyte0[], BigInteger biginteger, BigInteger biginteger1)
    {
        DSAParameters dsaparameters = key.getParameters();
        BigInteger biginteger2 = calculateE(dsaparameters.getQ(), abyte0);
        BigInteger biginteger3 = BigInteger.valueOf(0L);
        if(biginteger3.compareTo(biginteger) >= 0 || dsaparameters.getQ().compareTo(biginteger) <= 0)
            return false;
        if(biginteger3.compareTo(biginteger1) >= 0 || dsaparameters.getQ().compareTo(biginteger1) <= 0)
        {
            return false;
        } else
        {
            BigInteger biginteger4 = biginteger1.modInverse(dsaparameters.getQ());
            BigInteger biginteger5 = biginteger2.multiply(biginteger4).mod(dsaparameters.getQ());
            BigInteger biginteger6 = biginteger.multiply(biginteger4).mod(dsaparameters.getQ());
            biginteger5 = dsaparameters.getG().modPow(biginteger5, dsaparameters.getP());
            biginteger6 = ((DSAPublicKeyParameters)key).getY().modPow(biginteger6, dsaparameters.getP());
            BigInteger biginteger7 = biginteger5.multiply(biginteger6).mod(dsaparameters.getP()).mod(dsaparameters.getQ());
            return biginteger7.equals(biginteger);
        }
    }

    private BigInteger calculateE(BigInteger biginteger, byte abyte0[])
    {
        if(biginteger.bitLength() >= abyte0.length * 8)
        {
            return new BigInteger(1, abyte0);
        } else
        {
            byte abyte1[] = new byte[biginteger.bitLength() / 8];
            System.arraycopy(abyte0, 0, abyte1, 0, abyte1.length);
            return new BigInteger(1, abyte1);
        }
    }

    DSAKeyParameters key;
    SecureRandom random;
}
