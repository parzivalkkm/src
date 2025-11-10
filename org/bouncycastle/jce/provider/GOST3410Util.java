// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.*;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.jce.interfaces.*;
import org.bouncycastle.jce.spec.GOST3410PublicKeyParameterSetSpec;

public class GOST3410Util
{

    public GOST3410Util()
    {
    }

    public static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publickey)
        throws InvalidKeyException
    {
        if(publickey instanceof GOST3410PublicKey)
        {
            GOST3410PublicKey gost3410publickey = (GOST3410PublicKey)publickey;
            GOST3410PublicKeyParameterSetSpec gost3410publickeyparametersetspec = gost3410publickey.getParameters().getPublicKeyParameters();
            return new GOST3410PublicKeyParameters(gost3410publickey.getY(), new GOST3410Parameters(gost3410publickeyparametersetspec.getP(), gost3410publickeyparametersetspec.getQ(), gost3410publickeyparametersetspec.getA()));
        } else
        {
            throw new InvalidKeyException("can't identify GOST3410 public key: " + publickey.getClass().getName());
        }
    }

    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privatekey)
        throws InvalidKeyException
    {
        if(privatekey instanceof GOST3410PrivateKey)
        {
            GOST3410PrivateKey gost3410privatekey = (GOST3410PrivateKey)privatekey;
            GOST3410PublicKeyParameterSetSpec gost3410publickeyparametersetspec = gost3410privatekey.getParameters().getPublicKeyParameters();
            return new GOST3410PrivateKeyParameters(gost3410privatekey.getX(), new GOST3410Parameters(gost3410publickeyparametersetspec.getP(), gost3410publickeyparametersetspec.getQ(), gost3410publickeyparametersetspec.getA()));
        } else
        {
            throw new InvalidKeyException("can't identify GOST3410 private key.");
        }
    }
}
