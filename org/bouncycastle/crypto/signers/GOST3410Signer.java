// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.params.*;

public class GOST3410Signer
    implements DSA
{

    public GOST3410Signer()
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
                key = (GOST3410PrivateKeyParameters)parameterswithrandom.getParameters();
            } else
            {
                random = new SecureRandom();
                key = (GOST3410PrivateKeyParameters)cipherparameters;
            }
        } else
        {
            key = (GOST3410PublicKeyParameters)cipherparameters;
        }
    }

    public BigInteger[] generateSignature(byte abyte0[])
    {
        byte abyte1[] = new byte[abyte0.length];
        for(int i = 0; i != abyte1.length; i++)
            abyte1[i] = abyte0[abyte1.length - 1 - i];

        BigInteger biginteger = new BigInteger(1, abyte1);
        GOST3410Parameters gost3410parameters = key.getParameters();
        BigInteger biginteger1;
        do
            biginteger1 = new BigInteger(gost3410parameters.getQ().bitLength(), random);
        while(biginteger1.compareTo(gost3410parameters.getQ()) >= 0);
        BigInteger biginteger2 = gost3410parameters.getA().modPow(biginteger1, gost3410parameters.getP()).mod(gost3410parameters.getQ());
        BigInteger biginteger3 = biginteger1.multiply(biginteger).add(((GOST3410PrivateKeyParameters)key).getX().multiply(biginteger2)).mod(gost3410parameters.getQ());
        BigInteger abiginteger[] = new BigInteger[2];
        abiginteger[0] = biginteger2;
        abiginteger[1] = biginteger3;
        return abiginteger;
    }

    public boolean verifySignature(byte abyte0[], BigInteger biginteger, BigInteger biginteger1)
    {
        byte abyte1[] = new byte[abyte0.length];
        for(int i = 0; i != abyte1.length; i++)
            abyte1[i] = abyte0[abyte1.length - 1 - i];

        BigInteger biginteger2 = new BigInteger(1, abyte1);
        GOST3410Parameters gost3410parameters = key.getParameters();
        BigInteger biginteger3 = BigInteger.valueOf(0L);
        if(biginteger3.compareTo(biginteger) >= 0 || gost3410parameters.getQ().compareTo(biginteger) <= 0)
            return false;
        if(biginteger3.compareTo(biginteger1) >= 0 || gost3410parameters.getQ().compareTo(biginteger1) <= 0)
        {
            return false;
        } else
        {
            BigInteger biginteger4 = biginteger2.modPow(gost3410parameters.getQ().subtract(new BigInteger("2")), gost3410parameters.getQ());
            BigInteger biginteger5 = biginteger1.multiply(biginteger4).mod(gost3410parameters.getQ());
            BigInteger biginteger6 = gost3410parameters.getQ().subtract(biginteger).multiply(biginteger4).mod(gost3410parameters.getQ());
            biginteger5 = gost3410parameters.getA().modPow(biginteger5, gost3410parameters.getP());
            biginteger6 = ((GOST3410PublicKeyParameters)key).getY().modPow(biginteger6, gost3410parameters.getP());
            BigInteger biginteger7 = biginteger5.multiply(biginteger6).mod(gost3410parameters.getP()).mod(gost3410parameters.getQ());
            return biginteger7.equals(biginteger);
        }
    }

    GOST3410KeyParameters key;
    SecureRandom random;
}
