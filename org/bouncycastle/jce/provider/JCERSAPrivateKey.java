// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.*;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.pkcs.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

// Referenced classes of package org.bouncycastle.jce.provider:
//            PKCS12BagAttributeCarrierImpl

public class JCERSAPrivateKey
    implements RSAPrivateKey, PKCS12BagAttributeCarrier
{

    protected JCERSAPrivateKey()
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    JCERSAPrivateKey(RSAKeyParameters rsakeyparameters)
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
        modulus = rsakeyparameters.getModulus();
        privateExponent = rsakeyparameters.getExponent();
    }

    JCERSAPrivateKey(RSAPrivateKeySpec rsaprivatekeyspec)
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
        modulus = rsaprivatekeyspec.getModulus();
        privateExponent = rsaprivatekeyspec.getPrivateExponent();
    }

    JCERSAPrivateKey(RSAPrivateKey rsaprivatekey)
    {
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
        modulus = rsaprivatekey.getModulus();
        privateExponent = rsaprivatekey.getPrivateExponent();
    }

    public BigInteger getModulus()
    {
        return modulus;
    }

    public BigInteger getPrivateExponent()
    {
        return privateExponent;
    }

    public String getAlgorithm()
    {
        return "RSA";
    }

    public String getFormat()
    {
        return "PKCS#8";
    }

    public byte[] getEncoded()
    {
        PrivateKeyInfo privatekeyinfo = new PrivateKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, new DERNull()), (new RSAPrivateKeyStructure(getModulus(), ZERO, getPrivateExponent(), ZERO, ZERO, ZERO, ZERO, ZERO)).getDERObject());
        return privatekeyinfo.getDEREncoded();
    }

    public boolean equals(Object obj)
    {
        if(!(obj instanceof RSAPrivateKey))
            return false;
        if(obj == this)
        {
            return true;
        } else
        {
            RSAPrivateKey rsaprivatekey = (RSAPrivateKey)obj;
            return getModulus().equals(rsaprivatekey.getModulus()) && getPrivateExponent().equals(rsaprivatekey.getPrivateExponent());
        }
    }

    public int hashCode()
    {
        return getModulus().hashCode() ^ getPrivateExponent().hashCode();
    }

    public void setBagAttribute(DERObjectIdentifier derobjectidentifier, DEREncodable derencodable)
    {
        attrCarrier.setBagAttribute(derobjectidentifier, derencodable);
    }

    public DEREncodable getBagAttribute(DERObjectIdentifier derobjectidentifier)
    {
        return attrCarrier.getBagAttribute(derobjectidentifier);
    }

    public Enumeration getBagAttributeKeys()
    {
        return attrCarrier.getBagAttributeKeys();
    }

    private void readObject(ObjectInputStream objectinputstream)
        throws IOException, ClassNotFoundException
    {
        modulus = (BigInteger)objectinputstream.readObject();
        attrCarrier = new PKCS12BagAttributeCarrierImpl();
        attrCarrier.readObject(objectinputstream);
        privateExponent = (BigInteger)objectinputstream.readObject();
    }

    private void writeObject(ObjectOutputStream objectoutputstream)
        throws IOException
    {
        objectoutputstream.writeObject(modulus);
        attrCarrier.writeObject(objectoutputstream);
        objectoutputstream.writeObject(privateExponent);
    }

    static final long serialVersionUID = 0x46eb09c007cf411cL;
    private static BigInteger ZERO = BigInteger.valueOf(0L);
    protected BigInteger modulus;
    protected BigInteger privateExponent;
    private PKCS12BagAttributeCarrierImpl attrCarrier;

}
