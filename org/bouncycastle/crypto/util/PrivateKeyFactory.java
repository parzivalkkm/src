// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.nist.NISTNamedCurves;
import org.bouncycastle.asn1.oiw.ElGamalParameter;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.*;
import org.bouncycastle.asn1.sec.ECPrivateKeyStructure;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DSAParameter;
import org.bouncycastle.asn1.x9.*;
import org.bouncycastle.crypto.params.*;

public class PrivateKeyFactory
{

    public PrivateKeyFactory()
    {
    }

    public static AsymmetricKeyParameter createKey(byte abyte0[])
        throws IOException
    {
        return createKey(PrivateKeyInfo.getInstance(ASN1Object.fromByteArray(abyte0)));
    }

    public static AsymmetricKeyParameter createKey(InputStream inputstream)
        throws IOException
    {
        return createKey(PrivateKeyInfo.getInstance((new ASN1InputStream(inputstream)).readObject()));
    }

    public static AsymmetricKeyParameter createKey(PrivateKeyInfo privatekeyinfo)
        throws IOException
    {
        AlgorithmIdentifier algorithmidentifier = privatekeyinfo.getAlgorithmId();
        if(algorithmidentifier.getObjectId().equals(PKCSObjectIdentifiers.rsaEncryption))
        {
            RSAPrivateKeyStructure rsaprivatekeystructure = new RSAPrivateKeyStructure((ASN1Sequence)privatekeyinfo.getPrivateKey());
            return new RSAPrivateCrtKeyParameters(rsaprivatekeystructure.getModulus(), rsaprivatekeystructure.getPublicExponent(), rsaprivatekeystructure.getPrivateExponent(), rsaprivatekeystructure.getPrime1(), rsaprivatekeystructure.getPrime2(), rsaprivatekeystructure.getExponent1(), rsaprivatekeystructure.getExponent2(), rsaprivatekeystructure.getCoefficient());
        }
        if(algorithmidentifier.getObjectId().equals(PKCSObjectIdentifiers.dhKeyAgreement))
        {
            DHParameter dhparameter = new DHParameter((ASN1Sequence)privatekeyinfo.getAlgorithmId().getParameters());
            DERInteger derinteger = (DERInteger)privatekeyinfo.getPrivateKey();
            return new DHPrivateKeyParameters(derinteger.getValue(), new DHParameters(dhparameter.getP(), dhparameter.getG()));
        }
        if(algorithmidentifier.getObjectId().equals(OIWObjectIdentifiers.elGamalAlgorithm))
        {
            ElGamalParameter elgamalparameter = new ElGamalParameter((ASN1Sequence)privatekeyinfo.getAlgorithmId().getParameters());
            DERInteger derinteger1 = (DERInteger)privatekeyinfo.getPrivateKey();
            return new ElGamalPrivateKeyParameters(derinteger1.getValue(), new ElGamalParameters(elgamalparameter.getP(), elgamalparameter.getG()));
        }
        if(algorithmidentifier.getObjectId().equals(X9ObjectIdentifiers.id_dsa))
        {
            DSAParameter dsaparameter = new DSAParameter((ASN1Sequence)privatekeyinfo.getAlgorithmId().getParameters());
            DERInteger derinteger2 = (DERInteger)privatekeyinfo.getPrivateKey();
            return new DSAPrivateKeyParameters(derinteger2.getValue(), new DSAParameters(dsaparameter.getP(), dsaparameter.getQ(), dsaparameter.getG()));
        }
        if(algorithmidentifier.getObjectId().equals(X9ObjectIdentifiers.id_ecPublicKey))
        {
            X962Parameters x962parameters = new X962Parameters((DERObject)privatekeyinfo.getAlgorithmId().getParameters());
            ECDomainParameters ecdomainparameters = null;
            if(x962parameters.isNamedCurve())
            {
                DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)x962parameters.getParameters();
                X9ECParameters x9ecparameters1 = X962NamedCurves.getByOID(derobjectidentifier);
                if(x9ecparameters1 == null)
                {
                    x9ecparameters1 = SECNamedCurves.getByOID(derobjectidentifier);
                    if(x9ecparameters1 == null)
                    {
                        x9ecparameters1 = NISTNamedCurves.getByOID(derobjectidentifier);
                        if(x9ecparameters1 == null)
                            x9ecparameters1 = TeleTrusTNamedCurves.getByOID(derobjectidentifier);
                    }
                }
                ecdomainparameters = new ECDomainParameters(x9ecparameters1.getCurve(), x9ecparameters1.getG(), x9ecparameters1.getN(), x9ecparameters1.getH(), x9ecparameters1.getSeed());
            } else
            {
                X9ECParameters x9ecparameters = new X9ECParameters((ASN1Sequence)x962parameters.getParameters());
                ecdomainparameters = new ECDomainParameters(x9ecparameters.getCurve(), x9ecparameters.getG(), x9ecparameters.getN(), x9ecparameters.getH(), x9ecparameters.getSeed());
            }
            ECPrivateKeyStructure ecprivatekeystructure = new ECPrivateKeyStructure((ASN1Sequence)privatekeyinfo.getPrivateKey());
            return new ECPrivateKeyParameters(ecprivatekeystructure.getKey(), ecdomainparameters);
        } else
        {
            throw new RuntimeException("algorithm identifier in key not recognised");
        }
    }
}
