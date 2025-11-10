// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.*;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.jce.interfaces.ElGamalPrivateKey;
import org.bouncycastle.jce.interfaces.ElGamalPublicKey;
import org.bouncycastle.jce.spec.ElGamalParameterSpec;

public class ElGamalUtil
{

    public ElGamalUtil()
    {
    }

    public static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publickey)
        throws InvalidKeyException
    {
        if(publickey instanceof ElGamalPublicKey)
        {
            ElGamalPublicKey elgamalpublickey = (ElGamalPublicKey)publickey;
            return new ElGamalPublicKeyParameters(elgamalpublickey.getY(), new ElGamalParameters(elgamalpublickey.getParameters().getP(), elgamalpublickey.getParameters().getG()));
        }
        if(publickey instanceof DHPublicKey)
        {
            DHPublicKey dhpublickey = (DHPublicKey)publickey;
            return new ElGamalPublicKeyParameters(dhpublickey.getY(), new ElGamalParameters(dhpublickey.getParams().getP(), dhpublickey.getParams().getG()));
        } else
        {
            throw new InvalidKeyException("can't identify public key for El Gamal.");
        }
    }

    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privatekey)
        throws InvalidKeyException
    {
        if(privatekey instanceof ElGamalPrivateKey)
        {
            ElGamalPrivateKey elgamalprivatekey = (ElGamalPrivateKey)privatekey;
            return new ElGamalPrivateKeyParameters(elgamalprivatekey.getX(), new ElGamalParameters(elgamalprivatekey.getParameters().getP(), elgamalprivatekey.getParameters().getG()));
        }
        if(privatekey instanceof DHPrivateKey)
        {
            DHPrivateKey dhprivatekey = (DHPrivateKey)privatekey;
            return new ElGamalPrivateKeyParameters(dhprivatekey.getX(), new ElGamalParameters(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG()));
        } else
        {
            throw new InvalidKeyException("can't identify private key for El Gamal.");
        }
    }
}
