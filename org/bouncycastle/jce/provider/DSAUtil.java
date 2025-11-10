// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.*;
import java.security.interfaces.*;
import org.bouncycastle.crypto.params.*;

public class DSAUtil
{

    public DSAUtil()
    {
    }

    public static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publickey)
        throws InvalidKeyException
    {
        if(publickey instanceof DSAPublicKey)
        {
            DSAPublicKey dsapublickey = (DSAPublicKey)publickey;
            return new DSAPublicKeyParameters(dsapublickey.getY(), new DSAParameters(dsapublickey.getParams().getP(), dsapublickey.getParams().getQ(), dsapublickey.getParams().getG()));
        } else
        {
            throw new InvalidKeyException("can't identify DSA public key: " + publickey.getClass().getName());
        }
    }

    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privatekey)
        throws InvalidKeyException
    {
        if(privatekey instanceof DSAPrivateKey)
        {
            DSAPrivateKey dsaprivatekey = (DSAPrivateKey)privatekey;
            return new DSAPrivateKeyParameters(dsaprivatekey.getX(), new DSAParameters(dsaprivatekey.getParams().getP(), dsaprivatekey.getParams().getQ(), dsaprivatekey.getParams().getG()));
        } else
        {
            throw new InvalidKeyException("can't identify DSA private key.");
        }
    }
}
