// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.*;
import org.bouncycastle.asn1.DERObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.asn1.nist.NISTNamedCurves;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves;
import org.bouncycastle.asn1.x9.X962NamedCurves;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.params.*;
import org.bouncycastle.jce.interfaces.ECPrivateKey;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.jce.spec.ECParameterSpec;

// Referenced classes of package org.bouncycastle.jce.provider:
//            JCEECPublicKey, ProviderUtil

public class ECUtil
{

    public ECUtil()
    {
    }

    static int[] convertMidTerms(int ai[])
    {
        int ai1[] = new int[3];
        if(ai.length == 1)
        {
            ai1[0] = ai[0];
        } else
        {
            if(ai.length != 3)
                throw new IllegalArgumentException("Only Trinomials and pentanomials supported");
            if(ai[0] < ai[1] && ai[0] < ai[2])
            {
                ai1[0] = ai[0];
                if(ai[1] < ai[2])
                {
                    ai1[1] = ai[1];
                    ai1[2] = ai[2];
                } else
                {
                    ai1[1] = ai[2];
                    ai1[2] = ai[1];
                }
            } else
            if(ai[1] < ai[2])
            {
                ai1[0] = ai[1];
                if(ai[0] < ai[2])
                {
                    ai1[1] = ai[0];
                    ai1[2] = ai[2];
                } else
                {
                    ai1[1] = ai[2];
                    ai1[2] = ai[0];
                }
            } else
            {
                ai1[0] = ai[2];
                if(ai[0] < ai[1])
                {
                    ai1[1] = ai[0];
                    ai1[2] = ai[1];
                } else
                {
                    ai1[1] = ai[1];
                    ai1[2] = ai[0];
                }
            }
        }
        return ai1;
    }

    static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publickey)
        throws InvalidKeyException
    {
        if(publickey instanceof ECPublicKey)
        {
            ECPublicKey ecpublickey = (ECPublicKey)publickey;
            ECParameterSpec ecparameterspec = ecpublickey.getParameters();
            if(ecparameterspec == null)
            {
                ecparameterspec = ProviderUtil.getEcImplicitlyCa();
                return new ECPublicKeyParameters(((JCEECPublicKey)ecpublickey).engineGetQ(), new ECDomainParameters(ecparameterspec.getCurve(), ecparameterspec.getG(), ecparameterspec.getN(), ecparameterspec.getH(), ecparameterspec.getSeed()));
            } else
            {
                return new ECPublicKeyParameters(ecpublickey.getQ(), new ECDomainParameters(ecparameterspec.getCurve(), ecparameterspec.getG(), ecparameterspec.getN(), ecparameterspec.getH(), ecparameterspec.getSeed()));
            }
        } else
        {
            throw new InvalidKeyException("can't identify EC public key.");
        }
    }

    static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privatekey)
        throws InvalidKeyException
    {
        if(privatekey instanceof ECPrivateKey)
        {
            ECPrivateKey ecprivatekey = (ECPrivateKey)privatekey;
            ECParameterSpec ecparameterspec = ecprivatekey.getParameters();
            if(ecparameterspec == null)
                ecparameterspec = ProviderUtil.getEcImplicitlyCa();
            return new ECPrivateKeyParameters(ecprivatekey.getD(), new ECDomainParameters(ecparameterspec.getCurve(), ecparameterspec.getG(), ecparameterspec.getN(), ecparameterspec.getH(), ecparameterspec.getSeed()));
        } else
        {
            throw new InvalidKeyException("can't identify EC private key.");
        }
    }

    public static DERObjectIdentifier getNamedCurveOid(String s)
    {
        DERObjectIdentifier derobjectidentifier = X962NamedCurves.getOID(s);
        if(derobjectidentifier == null)
        {
            derobjectidentifier = SECNamedCurves.getOID(s);
            if(derobjectidentifier == null)
                derobjectidentifier = NISTNamedCurves.getOID(s);
            if(derobjectidentifier == null)
                derobjectidentifier = TeleTrusTNamedCurves.getOID(s);
            if(derobjectidentifier == null)
                derobjectidentifier = ECGOST3410NamedCurves.getOID(s);
        }
        return derobjectidentifier;
    }

    public static X9ECParameters getNamedCurveByOid(DERObjectIdentifier derobjectidentifier)
    {
        X9ECParameters x9ecparameters = X962NamedCurves.getByOID(derobjectidentifier);
        if(x9ecparameters == null)
        {
            x9ecparameters = SECNamedCurves.getByOID(derobjectidentifier);
            if(x9ecparameters == null)
                x9ecparameters = NISTNamedCurves.getByOID(derobjectidentifier);
            if(x9ecparameters == null)
                x9ecparameters = TeleTrusTNamedCurves.getByOID(derobjectidentifier);
        }
        return x9ecparameters;
    }

    public static String getCurveName(DERObjectIdentifier derobjectidentifier)
    {
        String s = X962NamedCurves.getName(derobjectidentifier);
        if(s == null)
        {
            s = SECNamedCurves.getName(derobjectidentifier);
            if(s == null)
                s = NISTNamedCurves.getName(derobjectidentifier);
            if(s == null)
                s = TeleTrusTNamedCurves.getName(derobjectidentifier);
        }
        return s;
    }
}
