// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.*;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jce.ECGOST3410NamedCurveTable;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.jce.spec.*;
import org.bouncycastle.math.ec.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            ProviderUtil, ECUtil

public class JCEECPublicKey
    implements ECPublicKey, ECPointEncoder
{

    JCEECPublicKey(String s, JCEECPublicKey jceecpublickey)
    {
        algorithm = "EC";
        algorithm = s;
        q = jceecpublickey.q;
        ecSpec = jceecpublickey.ecSpec;
        withCompression = jceecpublickey.withCompression;
        gostParams = jceecpublickey.gostParams;
    }

    JCEECPublicKey(String s, ECPublicKeySpec ecpublickeyspec)
    {
        algorithm = "EC";
        algorithm = s;
        q = ecpublickeyspec.getQ();
        if(ecpublickeyspec.getParams() != null)
        {
            ecSpec = ecpublickeyspec.getParams();
        } else
        {
            if(q.getCurve() == null)
            {
                ECParameterSpec ecparameterspec = ProviderUtil.getEcImplicitlyCa();
                q = ecparameterspec.getCurve().createPoint(q.getX().toBigInteger(), q.getY().toBigInteger(), false);
            }
            ecSpec = null;
        }
    }

    JCEECPublicKey(String s, ECPublicKeyParameters ecpublickeyparameters, ECParameterSpec ecparameterspec)
    {
        algorithm = "EC";
        ECDomainParameters ecdomainparameters = ecpublickeyparameters.getParameters();
        algorithm = s;
        q = ecpublickeyparameters.getQ();
        if(ecparameterspec == null)
            ecSpec = new ECParameterSpec(ecdomainparameters.getCurve(), ecdomainparameters.getG(), ecdomainparameters.getN(), ecdomainparameters.getH(), ecdomainparameters.getSeed());
        else
            ecSpec = ecparameterspec;
    }

    JCEECPublicKey(String s, ECPublicKeyParameters ecpublickeyparameters)
    {
        algorithm = "EC";
        algorithm = s;
        q = ecpublickeyparameters.getQ();
        ecSpec = null;
    }

    JCEECPublicKey(ECPublicKey ecpublickey)
    {
        algorithm = "EC";
        q = ecpublickey.getQ();
        algorithm = ecpublickey.getAlgorithm();
        ecSpec = ecpublickey.getParameters();
    }

    JCEECPublicKey(String s, ECPoint ecpoint, ECParameterSpec ecparameterspec)
    {
        algorithm = "EC";
        algorithm = s;
        q = ecpoint;
        ecSpec = ecparameterspec;
    }

    JCEECPublicKey(SubjectPublicKeyInfo subjectpublickeyinfo)
    {
        algorithm = "EC";
        if(subjectpublickeyinfo.getAlgorithmId().getObjectId().equals(CryptoProObjectIdentifiers.gostR3410_2001))
        {
            DERBitString derbitstring = subjectpublickeyinfo.getPublicKeyData();
            algorithm = "ECGOST3410";
            ASN1OctetString asn1octetstring;
            try
            {
                ASN1InputStream asn1inputstream = new ASN1InputStream(derbitstring.getBytes());
                asn1octetstring = (ASN1OctetString)asn1inputstream.readObject();
            }
            catch(IOException ioexception)
            {
                throw new IllegalArgumentException("error recovering public key");
            }
            byte abyte0[] = asn1octetstring.getOctets();
            byte abyte1[] = new byte[32];
            byte abyte3[] = new byte[32];
            for(int i = 0; i != abyte3.length; i++)
                abyte1[i] = abyte0[31 - i];

            for(int j = 0; j != abyte1.length; j++)
                abyte3[j] = abyte0[63 - j];

            gostParams = new GOST3410PublicKeyAlgParameters((ASN1Sequence)subjectpublickeyinfo.getAlgorithmId().getParameters());
            ECNamedCurveParameterSpec ecnamedcurveparameterspec = ECGOST3410NamedCurveTable.getParameterSpec(ECGOST3410NamedCurves.getName(gostParams.getPublicKeyParamSet()));
            ecSpec = ecnamedcurveparameterspec;
            q = ecnamedcurveparameterspec.getCurve().createPoint(new BigInteger(1, abyte1), new BigInteger(1, abyte3), false);
        } else
        {
            X962Parameters x962parameters = new X962Parameters((DERObject)subjectpublickeyinfo.getAlgorithmId().getParameters());
            ECCurve eccurve;
            if(x962parameters.isNamedCurve())
            {
                DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)x962parameters.getParameters();
                X9ECParameters x9ecparameters1 = ECUtil.getNamedCurveByOid(derobjectidentifier);
                ecSpec = new ECNamedCurveParameterSpec(ECUtil.getCurveName(derobjectidentifier), x9ecparameters1.getCurve(), x9ecparameters1.getG(), x9ecparameters1.getN(), x9ecparameters1.getH(), x9ecparameters1.getSeed());
                eccurve = ecSpec.getCurve();
            } else
            if(x962parameters.isImplicitlyCA())
            {
                ecSpec = null;
                eccurve = ProviderUtil.getEcImplicitlyCa().getCurve();
            } else
            {
                X9ECParameters x9ecparameters = new X9ECParameters((ASN1Sequence)x962parameters.getParameters());
                ecSpec = new ECParameterSpec(x9ecparameters.getCurve(), x9ecparameters.getG(), x9ecparameters.getN(), x9ecparameters.getH(), x9ecparameters.getSeed());
                eccurve = ecSpec.getCurve();
            }
            DERBitString derbitstring1 = subjectpublickeyinfo.getPublicKeyData();
            byte abyte2[] = derbitstring1.getBytes();
            Object obj = new DEROctetString(abyte2);
            if(abyte2[0] == 4 && abyte2[1] == abyte2.length - 2 && (abyte2[2] == 2 || abyte2[2] == 3))
            {
                int k = (new X9IntegerConverter()).getByteLength(eccurve);
                if(k >= abyte2.length - 3)
                    try
                    {
                        ASN1InputStream asn1inputstream1 = new ASN1InputStream(abyte2);
                        obj = (ASN1OctetString)asn1inputstream1.readObject();
                    }
                    catch(IOException ioexception1)
                    {
                        throw new IllegalArgumentException("error recovering public key");
                    }
            }
            X9ECPoint x9ecpoint = new X9ECPoint(eccurve, ((ASN1OctetString) (obj)));
            q = x9ecpoint.getPoint();
        }
    }

    public String getAlgorithm()
    {
        return algorithm;
    }

    public String getFormat()
    {
        return "X.509";
    }

    public byte[] getEncoded()
    {
        SubjectPublicKeyInfo subjectpublickeyinfo;
        if(algorithm.equals("ECGOST3410"))
        {
            GOST3410PublicKeyAlgParameters gost3410publickeyalgparameters = null;
            if(gostParams != null)
                gost3410publickeyalgparameters = gostParams;
            else
                gost3410publickeyalgparameters = new GOST3410PublicKeyAlgParameters(ECGOST3410NamedCurves.getOID(((ECNamedCurveParameterSpec)ecSpec).getName()), CryptoProObjectIdentifiers.gostR3411_94_CryptoProParamSet);
            ECPoint ecpoint = getQ();
            ECPoint ecpoint1 = ecpoint.getCurve().createPoint(ecpoint.getX().toBigInteger(), ecpoint.getY().toBigInteger(), false);
            ASN1OctetString asn1octetstring = (ASN1OctetString)(new X9ECPoint(ecpoint1)).getDERObject();
            BigInteger biginteger = q.getX().toBigInteger();
            BigInteger biginteger1 = q.getY().toBigInteger();
            byte abyte0[] = new byte[64];
            byte abyte1[] = biginteger.toByteArray();
            for(int i = 0; i != 32; i++)
                abyte0[i] = abyte1[abyte1.length - 1 - i];

            abyte1 = biginteger1.toByteArray();
            for(int j = 0; j != 32; j++)
                abyte0[32 + j] = abyte1[abyte1.length - 1 - j];

            subjectpublickeyinfo = new SubjectPublicKeyInfo(new AlgorithmIdentifier(CryptoProObjectIdentifiers.gostR3410_2001, gost3410publickeyalgparameters.getDERObject()), new DEROctetString(abyte0));
        } else
        {
            X962Parameters x962parameters = null;
            if(ecSpec instanceof ECNamedCurveParameterSpec)
            {
                DERObjectIdentifier derobjectidentifier = ECUtil.getNamedCurveOid(((ECNamedCurveParameterSpec)ecSpec).getName());
                x962parameters = new X962Parameters(derobjectidentifier);
            } else
            if(ecSpec == null)
            {
                x962parameters = new X962Parameters(DERNull.INSTANCE);
            } else
            {
                ECParameterSpec ecparameterspec = ecSpec;
                ECCurve eccurve1 = ecparameterspec.getG().getCurve();
                ECPoint ecpoint3 = eccurve1.createPoint(ecparameterspec.getG().getX().toBigInteger(), ecparameterspec.getG().getY().toBigInteger(), withCompression);
                X9ECParameters x9ecparameters = new X9ECParameters(ecparameterspec.getCurve(), ecpoint3, ecparameterspec.getN(), ecparameterspec.getH(), ecparameterspec.getSeed());
                x962parameters = new X962Parameters(x9ecparameters);
            }
            ECCurve eccurve = engineGetQ().getCurve();
            ECPoint ecpoint2 = eccurve.createPoint(getQ().getX().toBigInteger(), getQ().getY().toBigInteger(), withCompression);
            ASN1OctetString asn1octetstring1 = (ASN1OctetString)(new X9ECPoint(ecpoint2)).getDERObject();
            subjectpublickeyinfo = new SubjectPublicKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, x962parameters.getDERObject()), asn1octetstring1.getOctets());
        }
        return subjectpublickeyinfo.getDEREncoded();
    }

    public ECParameterSpec getParams()
    {
        return ecSpec;
    }

    public ECParameterSpec getParameters()
    {
        return ecSpec;
    }

    public ECPoint getQ()
    {
        if(ecSpec == null)
        {
            if(q instanceof org.bouncycastle.math.ec.ECPoint.Fp)
                return new org.bouncycastle.math.ec.ECPoint.Fp(null, q.getX(), q.getY());
            else
                return new org.bouncycastle.math.ec.ECPoint.F2m(null, q.getX(), q.getY());
        } else
        {
            return q;
        }
    }

    ECPoint engineGetQ()
    {
        return q;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s = System.getProperty("line.separator");
        stringbuffer.append("EC Public Key").append(s);
        stringbuffer.append("            X: ").append(getQ().getX().toBigInteger().toString(16)).append(s);
        stringbuffer.append("            Y: ").append(getQ().getY().toBigInteger().toString(16)).append(s);
        return stringbuffer.toString();
    }

    public void setPointFormat(String s)
    {
        withCompression = !"UNCOMPRESSED".equalsIgnoreCase(s);
    }

    ECParameterSpec engineGetSpec()
    {
        if(ecSpec != null)
            return ecSpec;
        else
            return ProviderUtil.getEcImplicitlyCa();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof JCEECPublicKey))
        {
            return false;
        } else
        {
            JCEECPublicKey jceecpublickey = (JCEECPublicKey)obj;
            return getQ().equals(jceecpublickey.getQ()) && engineGetSpec().equals(jceecpublickey.engineGetSpec());
        }
    }

    public int hashCode()
    {
        return getQ().hashCode() ^ engineGetSpec().hashCode();
    }

    private String algorithm;
    private ECPoint q;
    private ECParameterSpec ecSpec;
    private boolean withCompression;
    private GOST3410PublicKeyAlgParameters gostParams;
}
