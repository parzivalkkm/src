// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.interfaces.*;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;

class RSAUtil
{

    RSAUtil()
    {
    }

    static boolean isRsaOid(DERObjectIdentifier derobjectidentifier)
    {
        return derobjectidentifier.equals(PKCSObjectIdentifiers.rsaEncryption) || derobjectidentifier.equals(X509ObjectIdentifiers.id_ea_rsa) || derobjectidentifier.equals(PKCSObjectIdentifiers.id_RSASSA_PSS) || derobjectidentifier.equals(PKCSObjectIdentifiers.id_RSAES_OAEP);
    }

    static RSAKeyParameters generatePublicKeyParameter(RSAPublicKey rsapublickey)
    {
        return new RSAKeyParameters(false, rsapublickey.getModulus(), rsapublickey.getPublicExponent());
    }

    static RSAKeyParameters generatePrivateKeyParameter(RSAPrivateKey rsaprivatekey)
    {
        if(rsaprivatekey instanceof RSAPrivateCrtKey)
        {
            RSAPrivateCrtKey rsaprivatecrtkey = (RSAPrivateCrtKey)rsaprivatekey;
            return new RSAPrivateCrtKeyParameters(rsaprivatecrtkey.getModulus(), rsaprivatecrtkey.getPublicExponent(), rsaprivatecrtkey.getPrivateExponent(), rsaprivatecrtkey.getPrimeP(), rsaprivatecrtkey.getPrimeQ(), rsaprivatecrtkey.getPrimeExponentP(), rsaprivatecrtkey.getPrimeExponentQ(), rsaprivatecrtkey.getCrtCoefficient());
        } else
        {
            RSAPrivateKey rsaprivatekey1 = rsaprivatekey;
            return new RSAKeyParameters(true, rsaprivatekey1.getModulus(), rsaprivatekey1.getPrivateExponent());
        }
    }
}
