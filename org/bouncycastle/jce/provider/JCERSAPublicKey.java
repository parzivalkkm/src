// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class JCERSAPublicKey
    implements RSAPublicKey
{

    JCERSAPublicKey(RSAKeyParameters rsakeyparameters)
    {
        modulus = rsakeyparameters.getModulus();
        publicExponent = rsakeyparameters.getExponent();
    }

    JCERSAPublicKey(RSAPublicKeySpec rsapublickeyspec)
    {
        modulus = rsapublickeyspec.getModulus();
        publicExponent = rsapublickeyspec.getPublicExponent();
    }

    JCERSAPublicKey(RSAPublicKey rsapublickey)
    {
        modulus = rsapublickey.getModulus();
        publicExponent = rsapublickey.getPublicExponent();
    }

    JCERSAPublicKey(SubjectPublicKeyInfo subjectpublickeyinfo)
    {
        try
        {
            RSAPublicKeyStructure rsapublickeystructure = new RSAPublicKeyStructure((ASN1Sequence)subjectpublickeyinfo.getPublicKey());
            modulus = rsapublickeystructure.getModulus();
            publicExponent = rsapublickeystructure.getPublicExponent();
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("invalid info structure in RSA public key");
        }
    }

    public BigInteger getModulus()
    {
        return modulus;
    }

    public BigInteger getPublicExponent()
    {
        return publicExponent;
    }

    public String getAlgorithm()
    {
        return "RSA";
    }

    public String getFormat()
    {
        return "X.509";
    }

    public byte[] getEncoded()
    {
        SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, new DERNull()), (new RSAPublicKeyStructure(getModulus(), getPublicExponent())).getDERObject());
        return subjectpublickeyinfo.getDEREncoded();
    }

    public int hashCode()
    {
        return getModulus().hashCode() ^ getPublicExponent().hashCode();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof RSAPublicKey))
        {
            return false;
        } else
        {
            RSAPublicKey rsapublickey = (RSAPublicKey)obj;
            return getModulus().equals(rsapublickey.getModulus()) && getPublicExponent().equals(rsapublickey.getPublicExponent());
        }
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s = System.getProperty("line.separator");
        stringbuffer.append("RSA Public Key").append(s);
        stringbuffer.append("            modulus: ").append(getModulus().toString(16)).append(s);
        stringbuffer.append("    public exponent: ").append(getPublicExponent().toString(16)).append(s);
        return stringbuffer.toString();
    }

    static final long serialVersionUID = 0x25226a0e5bfa6c84L;
    private BigInteger modulus;
    private BigInteger publicExponent;
}
