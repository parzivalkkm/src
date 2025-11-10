// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.signers;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.*;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.math.ec.*;

public class ECNRSigner
    implements DSA
{

    public ECNRSigner()
    {
    }

    public void init(boolean flag, CipherParameters cipherparameters)
    {
        forSigning = flag;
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
        if(!forSigning)
            throw new IllegalStateException("not initialised for signing");
        BigInteger biginteger = ((ECPrivateKeyParameters)key).getParameters().getN();
        int i = biginteger.bitLength();
        BigInteger biginteger1 = new BigInteger(1, abyte0);
        int j = biginteger1.bitLength();
        ECPrivateKeyParameters ecprivatekeyparameters = (ECPrivateKeyParameters)key;
        if(j > i)
            throw new DataLengthException("input too large for ECNR key.");
        BigInteger biginteger2 = null;
        BigInteger biginteger3 = null;
        AsymmetricCipherKeyPair asymmetriccipherkeypair;
        do
        {
            ECKeyPairGenerator eckeypairgenerator = new ECKeyPairGenerator();
            eckeypairgenerator.init(new ECKeyGenerationParameters(ecprivatekeyparameters.getParameters(), random));
            asymmetriccipherkeypair = eckeypairgenerator.generateKeyPair();
            ECPublicKeyParameters ecpublickeyparameters = (ECPublicKeyParameters)asymmetriccipherkeypair.getPublic();
            BigInteger biginteger6 = ecpublickeyparameters.getQ().getX().toBigInteger();
            biginteger2 = biginteger6.add(biginteger1).mod(biginteger);
        } while(biginteger2.equals(ECConstants.ZERO));
        BigInteger biginteger4 = ecprivatekeyparameters.getD();
        BigInteger biginteger5 = ((ECPrivateKeyParameters)asymmetriccipherkeypair.getPrivate()).getD();
        biginteger3 = biginteger5.subtract(biginteger2.multiply(biginteger4)).mod(biginteger);
        BigInteger abiginteger[] = new BigInteger[2];
        abiginteger[0] = biginteger2;
        abiginteger[1] = biginteger3;
        return abiginteger;
    }

    public boolean verifySignature(byte abyte0[], BigInteger biginteger, BigInteger biginteger1)
    {
        if(forSigning)
            throw new IllegalStateException("not initialised for verifying");
        ECPublicKeyParameters ecpublickeyparameters = (ECPublicKeyParameters)key;
        BigInteger biginteger2 = ecpublickeyparameters.getParameters().getN();
        int i = biginteger2.bitLength();
        BigInteger biginteger3 = new BigInteger(1, abyte0);
        int j = biginteger3.bitLength();
        if(j > i)
            throw new DataLengthException("input too large for ECNR key.");
        if(biginteger.compareTo(ECConstants.ONE) < 0 || biginteger.compareTo(biginteger2) >= 0)
            return false;
        if(biginteger1.compareTo(ECConstants.ZERO) < 0 || biginteger1.compareTo(biginteger2) >= 0)
        {
            return false;
        } else
        {
            ECPoint ecpoint = ecpublickeyparameters.getParameters().getG();
            ECPoint ecpoint1 = ecpublickeyparameters.getQ();
            ECPoint ecpoint2 = ECAlgorithms.sumOfTwoMultiplies(ecpoint, biginteger1, ecpoint1, biginteger);
            BigInteger biginteger4 = ecpoint2.getX().toBigInteger();
            BigInteger biginteger5 = biginteger.subtract(biginteger4).mod(biginteger2);
            return biginteger5.equals(biginteger3);
        }
    }

    private boolean forSigning;
    private ECKeyParameters key;
    private SecureRandom random;
}
