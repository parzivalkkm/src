// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.*;

public class DHAgreement
{

    public DHAgreement()
    {
    }

    public void init(CipherParameters cipherparameters)
    {
        AsymmetricKeyParameter asymmetrickeyparameter;
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            random = parameterswithrandom.getRandom();
            asymmetrickeyparameter = (AsymmetricKeyParameter)parameterswithrandom.getParameters();
        } else
        {
            random = new SecureRandom();
            asymmetrickeyparameter = (AsymmetricKeyParameter)cipherparameters;
        }
        if(!(asymmetrickeyparameter instanceof DHPrivateKeyParameters))
        {
            throw new IllegalArgumentException("DHEngine expects DHPrivateKeyParameters");
        } else
        {
            key = (DHPrivateKeyParameters)asymmetrickeyparameter;
            dhParams = key.getParameters();
            return;
        }
    }

    public BigInteger calculateMessage()
    {
        int i = dhParams.getP().bitLength() - 1;
        privateValue = (new BigInteger(i, random)).setBit(i - 1);
        return dhParams.getG().modPow(privateValue, dhParams.getP());
    }

    public BigInteger calculateAgreement(DHPublicKeyParameters dhpublickeyparameters, BigInteger biginteger)
    {
        if(!dhpublickeyparameters.getParameters().equals(dhParams))
            throw new IllegalArgumentException("Diffie-Hellman public key has wrong parameters.");
        else
            return biginteger.modPow(key.getX(), dhParams.getP()).multiply(dhpublickeyparameters.getY().modPow(privateValue, dhParams.getP())).mod(dhParams.getP());
    }

    private DHPrivateKeyParameters key;
    private DHParameters dhParams;
    private BigInteger privateValue;
    private SecureRandom random;
}
