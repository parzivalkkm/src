// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.*;

public class DHBasicAgreement
    implements BasicAgreement
{

    public DHBasicAgreement()
    {
    }

    public void init(CipherParameters cipherparameters)
    {
        AsymmetricKeyParameter asymmetrickeyparameter;
        if(cipherparameters instanceof ParametersWithRandom)
        {
            ParametersWithRandom parameterswithrandom = (ParametersWithRandom)cipherparameters;
            asymmetrickeyparameter = (AsymmetricKeyParameter)parameterswithrandom.getParameters();
        } else
        {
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

    public BigInteger calculateAgreement(CipherParameters cipherparameters)
    {
        DHPublicKeyParameters dhpublickeyparameters = (DHPublicKeyParameters)cipherparameters;
        if(!dhpublickeyparameters.getParameters().equals(dhParams))
            throw new IllegalArgumentException("Diffie-Hellman public key has wrong parameters.");
        else
            return dhpublickeyparameters.getY().modPow(key.getX(), dhParams.getP());
    }

    private DHPrivateKeyParameters key;
    private DHParameters dhParams;
}
