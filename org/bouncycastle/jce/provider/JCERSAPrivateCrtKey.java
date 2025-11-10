// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;

// Referenced classes of package org.bouncycastle.jce.provider:
//            JCERSAPrivateKey

public class JCERSAPrivateCrtKey extends JCERSAPrivateKey
    implements RSAPrivateCrtKey
{

    JCERSAPrivateCrtKey(RSAPrivateCrtKeyParameters rsaprivatecrtkeyparameters)
    {
        super(rsaprivatecrtkeyparameters);
        publicExponent = rsaprivatecrtkeyparameters.getPublicExponent();
        primeP = rsaprivatecrtkeyparameters.getP();
        primeQ = rsaprivatecrtkeyparameters.getQ();
        primeExponentP = rsaprivatecrtkeyparameters.getDP();
        primeExponentQ = rsaprivatecrtkeyparameters.getDQ();
        crtCoefficient = rsaprivatecrtkeyparameters.getQInv();
    }

    JCERSAPrivateCrtKey(RSAPrivateCrtKeySpec rsaprivatecrtkeyspec)
    {
        modulus = rsaprivatecrtkeyspec.getModulus();
        publicExponent = rsaprivatecrtkeyspec.getPublicExponent();
        privateExponent = rsaprivatecrtkeyspec.getPrivateExponent();
        primeP = rsaprivatecrtkeyspec.getPrimeP();
        primeQ = rsaprivatecrtkeyspec.getPrimeQ();
        primeExponentP = rsaprivatecrtkeyspec.getPrimeExponentP();
        primeExponentQ = rsaprivatecrtkeyspec.getPrimeExponentQ();
        crtCoefficient = rsaprivatecrtkeyspec.getCrtCoefficient();
    }

    JCERSAPrivateCrtKey(RSAPrivateCrtKey rsaprivatecrtkey)
    {
        modulus = rsaprivatecrtkey.getModulus();
        publicExponent = rsaprivatecrtkey.getPublicExponent();
        privateExponent = rsaprivatecrtkey.getPrivateExponent();
        primeP = rsaprivatecrtkey.getPrimeP();
        primeQ = rsaprivatecrtkey.getPrimeQ();
        primeExponentP = rsaprivatecrtkey.getPrimeExponentP();
        primeExponentQ = rsaprivatecrtkey.getPrimeExponentQ();
        crtCoefficient = rsaprivatecrtkey.getCrtCoefficient();
    }

    JCERSAPrivateCrtKey(PrivateKeyInfo privatekeyinfo)
    {
        this(new RSAPrivateKeyStructure((ASN1Sequence)privatekeyinfo.getPrivateKey()));
    }

    JCERSAPrivateCrtKey(RSAPrivateKeyStructure rsaprivatekeystructure)
    {
        modulus = rsaprivatekeystructure.getModulus();
        publicExponent = rsaprivatekeystructure.getPublicExponent();
        privateExponent = rsaprivatekeystructure.getPrivateExponent();
        primeP = rsaprivatekeystructure.getPrime1();
        primeQ = rsaprivatekeystructure.getPrime2();
        primeExponentP = rsaprivatekeystructure.getExponent1();
        primeExponentQ = rsaprivatekeystructure.getExponent2();
        crtCoefficient = rsaprivatekeystructure.getCoefficient();
    }

    public String getFormat()
    {
        return "PKCS#8";
    }

    public byte[] getEncoded()
    {
        PrivateKeyInfo privatekeyinfo = new PrivateKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, new DERNull()), (new RSAPrivateKeyStructure(getModulus(), getPublicExponent(), getPrivateExponent(), getPrimeP(), getPrimeQ(), getPrimeExponentP(), getPrimeExponentQ(), getCrtCoefficient())).getDERObject());
        return privatekeyinfo.getDEREncoded();
    }

    public BigInteger getPublicExponent()
    {
        return publicExponent;
    }

    public BigInteger getPrimeP()
    {
        return primeP;
    }

    public BigInteger getPrimeQ()
    {
        return primeQ;
    }

    public BigInteger getPrimeExponentP()
    {
        return primeExponentP;
    }

    public BigInteger getPrimeExponentQ()
    {
        return primeExponentQ;
    }

    public BigInteger getCrtCoefficient()
    {
        return crtCoefficient;
    }

    public int hashCode()
    {
        return getModulus().hashCode() ^ getPublicExponent().hashCode() ^ getPrivateExponent().hashCode();
    }

    public boolean equals(Object obj)
    {
        if(obj == this)
            return true;
        if(!(obj instanceof RSAPrivateCrtKey))
        {
            return false;
        } else
        {
            RSAPrivateCrtKey rsaprivatecrtkey = (RSAPrivateCrtKey)obj;
            return getModulus().equals(rsaprivatecrtkey.getModulus()) && getPublicExponent().equals(rsaprivatecrtkey.getPublicExponent()) && getPrivateExponent().equals(rsaprivatecrtkey.getPrivateExponent()) && getPrimeP().equals(rsaprivatecrtkey.getPrimeP()) && getPrimeQ().equals(rsaprivatecrtkey.getPrimeQ()) && getPrimeExponentP().equals(rsaprivatecrtkey.getPrimeExponentP()) && getPrimeExponentQ().equals(rsaprivatecrtkey.getPrimeExponentQ()) && getCrtCoefficient().equals(rsaprivatecrtkey.getCrtCoefficient());
        }
    }

    public String toString()
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s = System.getProperty("line.separator");
        stringbuffer.append("RSA Private CRT Key").append(s);
        stringbuffer.append("            modulus: ").append(getModulus().toString(16)).append(s);
        stringbuffer.append("    public exponent: ").append(getPublicExponent().toString(16)).append(s);
        stringbuffer.append("   private exponent: ").append(getPrivateExponent().toString(16)).append(s);
        stringbuffer.append("             primeP: ").append(getPrimeP().toString(16)).append(s);
        stringbuffer.append("             primeQ: ").append(getPrimeQ().toString(16)).append(s);
        stringbuffer.append("     primeExponentP: ").append(getPrimeExponentP().toString(16)).append(s);
        stringbuffer.append("     primeExponentQ: ").append(getPrimeExponentQ().toString(16)).append(s);
        stringbuffer.append("     crtCoefficient: ").append(getCrtCoefficient().toString(16)).append(s);
        return stringbuffer.toString();
    }

    static final long serialVersionUID = 0x6cba87ce0273552eL;
    private BigInteger publicExponent;
    private BigInteger primeP;
    private BigInteger primeQ;
    private BigInteger primeExponentP;
    private BigInteger primeExponentQ;
    private BigInteger crtCoefficient;
}
