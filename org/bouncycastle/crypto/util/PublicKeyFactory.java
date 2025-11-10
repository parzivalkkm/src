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
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.asn1.x9.*;
import org.bouncycastle.crypto.params.*;

public class PublicKeyFactory
{

    public PublicKeyFactory()
    {
    }

    public static AsymmetricKeyParameter createKey(byte abyte0[])
        throws IOException
    {
        return createKey(SubjectPublicKeyInfo.getInstance(ASN1Object.fromByteArray(abyte0)));
    }

    public static AsymmetricKeyParameter createKey(InputStream inputstream)
        throws IOException
    {
        return createKey(SubjectPublicKeyInfo.getInstance((new ASN1InputStream(inputstream)).readObject()));
    }

    public static AsymmetricKeyParameter createKey(SubjectPublicKeyInfo subjectpublickeyinfo)
        throws IOException
    {
        AlgorithmIdentifier algorithmidentifier = subjectpublickeyinfo.getAlgorithmId();
        if(algorithmidentifier.getObjectId().equals(PKCSObjectIdentifiers.rsaEncryption) || algorithmidentifier.getObjectId().equals(X509ObjectIdentifiers.id_ea_rsa))
        {
            RSAPublicKeyStructure rsapublickeystructure = new RSAPublicKeyStructure((ASN1Sequence)subjectpublickeyinfo.getPublicKey());
            return new RSAKeyParameters(false, rsapublickeystructure.getModulus(), rsapublickeystructure.getPublicExponent());
        }
        if(algorithmidentifier.getObjectId().equals(PKCSObjectIdentifiers.dhKeyAgreement) || algorithmidentifier.getObjectId().equals(X9ObjectIdentifiers.dhpublicnumber))
        {
            DHParameter dhparameter = new DHParameter((ASN1Sequence)subjectpublickeyinfo.getAlgorithmId().getParameters());
            DERInteger derinteger = (DERInteger)subjectpublickeyinfo.getPublicKey();
            return new DHPublicKeyParameters(derinteger.getValue(), new DHParameters(dhparameter.getP(), dhparameter.getG()));
        }
        if(algorithmidentifier.getObjectId().equals(OIWObjectIdentifiers.elGamalAlgorithm))
        {
            ElGamalParameter elgamalparameter = new ElGamalParameter((ASN1Sequence)subjectpublickeyinfo.getAlgorithmId().getParameters());
            DERInteger derinteger1 = (DERInteger)subjectpublickeyinfo.getPublicKey();
            return new ElGamalPublicKeyParameters(derinteger1.getValue(), new ElGamalParameters(elgamalparameter.getP(), elgamalparameter.getG()));
        }
        if(algorithmidentifier.getObjectId().equals(X9ObjectIdentifiers.id_dsa) || algorithmidentifier.getObjectId().equals(OIWObjectIdentifiers.dsaWithSHA1))
        {
            DSAParameter dsaparameter = new DSAParameter((ASN1Sequence)subjectpublickeyinfo.getAlgorithmId().getParameters());
            DERInteger derinteger2 = (DERInteger)subjectpublickeyinfo.getPublicKey();
            return new DSAPublicKeyParameters(derinteger2.getValue(), new DSAParameters(dsaparameter.getP(), dsaparameter.getQ(), dsaparameter.getG()));
        }
        if(algorithmidentifier.getObjectId().equals(X9ObjectIdentifiers.id_ecPublicKey))
        {
            X962Parameters x962parameters = new X962Parameters((DERObject)subjectpublickeyinfo.getAlgorithmId().getParameters());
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
            DERBitString derbitstring = subjectpublickeyinfo.getPublicKeyData();
            byte abyte0[] = derbitstring.getBytes();
            DEROctetString deroctetstring = new DEROctetString(abyte0);
            X9ECPoint x9ecpoint = new X9ECPoint(ecdomainparameters.getCurve(), deroctetstring);
            return new ECPublicKeyParameters(x9ecpoint.getPoint(), ecdomainparameters);
        } else
        {
            throw new RuntimeException("algorithm identifier in key not recognised");
        }
    }
}
