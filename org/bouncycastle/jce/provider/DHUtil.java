// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.*;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.crypto.params.*;

public class DHUtil
{

    public DHUtil()
    {
    }

    public static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publickey)
        throws InvalidKeyException
    {
        if(publickey instanceof DHPublicKey)
        {
            DHPublicKey dhpublickey = (DHPublicKey)publickey;
            return new DHPublicKeyParameters(dhpublickey.getY(), new DHParameters(dhpublickey.getParams().getP(), dhpublickey.getParams().getG(), null, dhpublickey.getParams().getL()));
        } else
        {
            throw new InvalidKeyException("can't identify DH public key.");
        }
    }

    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privatekey)
        throws InvalidKeyException
    {
        if(privatekey instanceof DHPrivateKey)
        {
            DHPrivateKey dhprivatekey = (DHPrivateKey)privatekey;
            return new DHPrivateKeyParameters(dhprivatekey.getX(), new DHParameters(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG(), null, dhprivatekey.getParams().getL()));
        } else
        {
            throw new InvalidKeyException("can't identify DH private key.");
        }
    }
}
