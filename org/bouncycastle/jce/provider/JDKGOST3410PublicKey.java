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
import org.bouncycastle.crypto.params.GOST3410PublicKeyParameters;
import org.bouncycastle.jce.interfaces.GOST3410Params;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;
import org.bouncycastle.jce.spec.*;

public class JDKGOST3410PublicKey
    implements GOST3410PublicKey
{

    JDKGOST3410PublicKey(GOST3410PublicKeySpec gost3410publickeyspec)
    {
        y = gost3410publickeyspec.getY();
        gost3410Spec = new GOST3410ParameterSpec(new GOST3410PublicKeyParameterSetSpec(gost3410publickeyspec.getP(), gost3410publickeyspec.getQ(), gost3410publickeyspec.getA()));
    }

    JDKGOST3410PublicKey(GOST3410PublicKey gost3410publickey)
    {
        y = gost3410publickey.getY();
        gost3410Spec = gost3410publickey.getParameters();
    }

    JDKGOST3410PublicKey(GOST3410PublicKeyParameters gost3410publickeyparameters, GOST3410ParameterSpec gost3410parameterspec)
    {
        y = gost3410publickeyparameters.getY();
        gost3410Spec = gost3410parameterspec;
    }

    JDKGOST3410PublicKey(BigInteger biginteger, GOST3410ParameterSpec gost3410parameterspec)
    {
        y = biginteger;
        gost3410Spec = gost3410parameterspec;
    }

    JDKGOST3410PublicKey(SubjectPublicKeyInfo subjectpublickeyinfo)
    {
        GOST3410PublicKeyAlgParameters gost3410publickeyalgparameters = new GOST3410PublicKeyAlgParameters((ASN1Sequence)subjectpublickeyinfo.getAlgorithmId().getParameters());
        try
        {
            DEROctetString deroctetstring = (DEROctetString)subjectpublickeyinfo.getPublicKey();
            byte abyte0[] = deroctetstring.getOctets();
            byte abyte1[] = new byte[abyte0.length];
            for(int i = 0; i != abyte0.length; i++)
                abyte1[i] = abyte0[abyte0.length - 1 - i];

            y = new BigInteger(1, abyte1);
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("invalid info structure in GOST3410 public key");
        }
        org.bouncycastle.asn1.cryptopro.GOST3410ParamSetParameters gost3410paramsetparameters = GOST3410NamedParameters.getByOID(gost3410publickeyalgparameters.getPublicKeyParamSet());
        if(gost3410publickeyalgparameters.getEncryptionParamSet() != null)
            gost3410Spec = new GOST3410ParameterSpec(gost3410publickeyalgparameters.getPublicKeyParamSet().getId(), gost3410publickeyalgparameters.getDigestParamSet().getId(), gost3410publickeyalgparameters.getEncryptionParamSet().getId());
        else
            gost3410Spec = new GOST3410ParameterSpec(gost3410publickeyalgparameters.getPublicKeyParamSet().getId(), gost3410publickeyalgparameters.getDigestParamSet().getId());
    }

    public String getAlgorithm()
    {
        return "GOST3410";
    }

    public String getFormat()
    {
        return "X.509";
    }

    public byte[] getEncoded()
    {
        byte abyte0[] = getY().toByteArray();
        byte abyte1[];
        if(abyte0[0] == 0)
            abyte1 = new byte[abyte0.length - 1];
        else
            abyte1 = new byte[abyte0.length];
        for(int i = 0; i != abyte1.length; i++)
            abyte1[i] = abyte0[abyte0.length - 1 - i];

        SubjectPublicKeyInfo subjectpublickeyinfo;
        if(gost3410Spec instanceof GOST3410ParameterSpec)
        {
            if(gost3410Spec.getEncryptionParamSetOID() != null)
                subjectpublickeyinfo = new SubjectPublicKeyInfo(new AlgorithmIdentifier(CryptoProObjectIdentifiers.gostR3410_94, (new GOST3410PublicKeyAlgParameters(new DERObjectIdentifier(gost3410Spec.getPublicKeyParamSetOID()), new DERObjectIdentifier(gost3410Spec.getDigestParamSetOID()), new DERObjectIdentifier(gost3410Spec.getEncryptionParamSetOID()))).getDERObject()), new DEROctetString(abyte1));
            else
                subjectpublickeyinfo = new SubjectPublicKeyInfo(new AlgorithmIdentifier(CryptoProObjectIdentifiers.gostR3410_94, (new GOST3410PublicKeyAlgParameters(new DERObjectIdentifier(gost3410Spec.getPublicKeyParamSetOID()), new DERObjectIdentifier(gost3410Spec.getDigestParamSetOID()))).getDERObject()), new DEROctetString(abyte1));
        } else
        {
            subjectpublickeyinfo = new SubjectPublicKeyInfo(new AlgorithmIdentifier(CryptoProObjectIdentifiers.gostR3410_94), new DEROctetString(abyte1));
        }
        return subjectpublickeyinfo.getDEREncoded();
    }

    public GOST3410Params getParameters()
    {
        return gost3410Spec;
    }

    public BigInteger getY()
    {
        return y;
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s = System.getProperty("line.separator");
        stringbuffer.append("GOST3410 Public Key").append(s);
        stringbuffer.append("            y: ").append(getY().toString(16)).append(s);
        return stringbuffer.toString();
    }

    public boolean equals(Object obj)
    {
        if(obj instanceof JDKGOST3410PublicKey)
        {
            JDKGOST3410PublicKey jdkgost3410publickey = (JDKGOST3410PublicKey)obj;
            return y.equals(jdkgost3410publickey.y) && gost3410Spec.equals(jdkgost3410publickey.gost3410Spec);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return y.hashCode() ^ gost3410Spec.hashCode();
    }

    private BigInteger y;
    private GOST3410Params gost3410Spec;
}
