// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.security.*;
import java.security.interfaces.*;
import java.security.spec.*;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.*;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jce.interfaces.ElGamalPrivateKey;
import org.bouncycastle.jce.interfaces.ElGamalPublicKey;
import org.bouncycastle.jce.spec.*;

// Referenced classes of package org.bouncycastle.jce.provider:
//            JCERSAPublicKey, JCERSAPrivateCrtKey, JCERSAPrivateKey, JCEElGamalPublicKey, 
//            JCEDHPublicKey, JCEElGamalPrivateKey, JCEDHPrivateKey, JDKDSAPublicKey, 
//            JDKDSAPrivateKey, JCEECPublicKey, JDKGOST3410PublicKey, JCEECPrivateKey, 
//            JDKGOST3410PrivateKey, RSAUtil

public abstract class JDKKeyFactory extends KeyFactorySpi
{
    public static class ECDHC extends EC
    {

        public ECDHC()
        {
            super("ECDHC");
        }
    }

    public static class ECDH extends EC
    {

        public ECDH()
        {
            super("ECDH");
        }
    }

    public static class ECGOST3410 extends EC
    {

        public ECGOST3410()
        {
            super("ECGOST3410");
        }
    }

    public static class ECDSA extends EC
    {

        public ECDSA()
        {
            super("ECDSA");
        }
    }

    public static class EC extends JDKKeyFactory
    {

        protected PrivateKey engineGeneratePrivate(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof PKCS8EncodedKeySpec))
                break MISSING_BLOCK_LABEL_47;
            JCEECPrivateKey jceecprivatekey = (JCEECPrivateKey)JDKKeyFactory.createPrivateKeyFromDERStream(((PKCS8EncodedKeySpec)keyspec).getEncoded());
            return new JCEECPrivateKey(algorithm, jceecprivatekey);
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof ECPrivateKeySpec)
                return new JCEECPrivateKey(algorithm, (ECPrivateKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        protected PublicKey engineGeneratePublic(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof X509EncodedKeySpec))
                break MISSING_BLOCK_LABEL_47;
            JCEECPublicKey jceecpublickey = (JCEECPublicKey)JDKKeyFactory.createPublicKeyFromDERStream(((X509EncodedKeySpec)keyspec).getEncoded());
            return new JCEECPublicKey(algorithm, jceecpublickey);
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof ECPublicKeySpec)
                return new JCEECPublicKey(algorithm, (ECPublicKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        String algorithm;

        public EC()
        {
            this("EC");
        }

        public EC(String s)
        {
            algorithm = s;
        }
    }

    public static class X509 extends JDKKeyFactory
    {

        protected PrivateKey engineGeneratePrivate(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof PKCS8EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPrivateKeyFromDERStream(((PKCS8EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        protected PublicKey engineGeneratePublic(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof X509EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPublicKeyFromDERStream(((X509EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        public X509()
        {
        }
    }

    public static class ElGamal extends JDKKeyFactory
    {

        protected PrivateKey engineGeneratePrivate(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof PKCS8EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPrivateKeyFromDERStream(((PKCS8EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof ElGamalPrivateKeySpec)
                return new JCEElGamalPrivateKey((ElGamalPrivateKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        protected PublicKey engineGeneratePublic(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof X509EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPublicKeyFromDERStream(((X509EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof ElGamalPublicKeySpec)
                return new JCEElGamalPublicKey((ElGamalPublicKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        public ElGamal()
        {
            elGamalFactory = true;
        }
    }

    public static class GOST3410 extends JDKKeyFactory
    {

        protected PrivateKey engineGeneratePrivate(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof PKCS8EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPrivateKeyFromDERStream(((PKCS8EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof GOST3410PrivateKeySpec)
                return new JDKGOST3410PrivateKey((GOST3410PrivateKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        protected PublicKey engineGeneratePublic(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof X509EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPublicKeyFromDERStream(((X509EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof GOST3410PublicKeySpec)
                return new JDKGOST3410PublicKey((GOST3410PublicKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        public GOST3410()
        {
        }
    }

    public static class DSA extends JDKKeyFactory
    {

        protected PrivateKey engineGeneratePrivate(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof PKCS8EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPrivateKeyFromDERStream(((PKCS8EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof DSAPrivateKeySpec)
                return new JDKDSAPrivateKey((DSAPrivateKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        protected PublicKey engineGeneratePublic(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof X509EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPublicKeyFromDERStream(((X509EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof DSAPublicKeySpec)
                return new JDKDSAPublicKey((DSAPublicKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        public DSA()
        {
        }
    }

    public static class DH extends JDKKeyFactory
    {

        protected PrivateKey engineGeneratePrivate(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof PKCS8EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPrivateKeyFromDERStream(((PKCS8EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof DHPrivateKeySpec)
                return new JCEDHPrivateKey((DHPrivateKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        protected PublicKey engineGeneratePublic(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof X509EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPublicKeyFromDERStream(((X509EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof DHPublicKeySpec)
                return new JCEDHPublicKey((DHPublicKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        public DH()
        {
        }
    }

    public static class RSA extends JDKKeyFactory
    {

        protected PrivateKey engineGeneratePrivate(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof PKCS8EncodedKeySpec))
                break MISSING_BLOCK_LABEL_67;
            return JDKKeyFactory.createPrivateKeyFromDERStream(((PKCS8EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            return new JCERSAPrivateCrtKey(new RSAPrivateKeyStructure((ASN1Sequence)(new ASN1InputStream(((PKCS8EncodedKeySpec)keyspec).getEncoded())).readObject()));
            Exception exception1;
            exception1;
            throw new InvalidKeySpecException(exception1.toString());
            if(keyspec instanceof RSAPrivateCrtKeySpec)
                return new JCERSAPrivateCrtKey((RSAPrivateCrtKeySpec)keyspec);
            if(keyspec instanceof RSAPrivateKeySpec)
                return new JCERSAPrivateKey((RSAPrivateKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        protected PublicKey engineGeneratePublic(KeySpec keyspec)
            throws InvalidKeySpecException
        {
            if(!(keyspec instanceof X509EncodedKeySpec))
                break MISSING_BLOCK_LABEL_31;
            return JDKKeyFactory.createPublicKeyFromDERStream(((X509EncodedKeySpec)keyspec).getEncoded());
            Exception exception;
            exception;
            throw new InvalidKeySpecException(exception.toString());
            if(keyspec instanceof RSAPublicKeySpec)
                return new JCERSAPublicKey((RSAPublicKeySpec)keyspec);
            else
                throw new InvalidKeySpecException("Unknown KeySpec type: " + keyspec.getClass().getName());
        }

        public RSA()
        {
        }
    }


    public JDKKeyFactory()
    {
        elGamalFactory = false;
    }

    protected KeySpec engineGetKeySpec(Key key, Class class1)
        throws InvalidKeySpecException
    {
        if(class1.isAssignableFrom(java.security.spec.PKCS8EncodedKeySpec.class) && key.getFormat().equals("PKCS#8"))
            return new PKCS8EncodedKeySpec(key.getEncoded());
        if(class1.isAssignableFrom(java.security.spec.X509EncodedKeySpec.class) && key.getFormat().equals("X.509"))
            return new X509EncodedKeySpec(key.getEncoded());
        if(class1.isAssignableFrom(java.security.spec.RSAPublicKeySpec.class) && (key instanceof RSAPublicKey))
        {
            RSAPublicKey rsapublickey = (RSAPublicKey)key;
            return new RSAPublicKeySpec(rsapublickey.getModulus(), rsapublickey.getPublicExponent());
        }
        if(class1.isAssignableFrom(java.security.spec.RSAPrivateKeySpec.class) && (key instanceof RSAPrivateKey))
        {
            RSAPrivateKey rsaprivatekey = (RSAPrivateKey)key;
            return new RSAPrivateKeySpec(rsaprivatekey.getModulus(), rsaprivatekey.getPrivateExponent());
        }
        if(class1.isAssignableFrom(java.security.spec.RSAPrivateCrtKeySpec.class) && (key instanceof RSAPrivateCrtKey))
        {
            RSAPrivateCrtKey rsaprivatecrtkey = (RSAPrivateCrtKey)key;
            return new RSAPrivateCrtKeySpec(rsaprivatecrtkey.getModulus(), rsaprivatecrtkey.getPublicExponent(), rsaprivatecrtkey.getPrivateExponent(), rsaprivatecrtkey.getPrimeP(), rsaprivatecrtkey.getPrimeQ(), rsaprivatecrtkey.getPrimeExponentP(), rsaprivatecrtkey.getPrimeExponentQ(), rsaprivatecrtkey.getCrtCoefficient());
        }
        if(class1.isAssignableFrom(javax.crypto.spec.DHPrivateKeySpec.class) && (key instanceof DHPrivateKey))
        {
            DHPrivateKey dhprivatekey = (DHPrivateKey)key;
            return new DHPrivateKeySpec(dhprivatekey.getX(), dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG());
        }
        if(class1.isAssignableFrom(javax.crypto.spec.DHPublicKeySpec.class) && (key instanceof DHPublicKey))
        {
            DHPublicKey dhpublickey = (DHPublicKey)key;
            return new DHPublicKeySpec(dhpublickey.getY(), dhpublickey.getParams().getP(), dhpublickey.getParams().getG());
        } else
        {
            throw new RuntimeException("not implemented yet " + key + " " + class1);
        }
    }

    protected Key engineTranslateKey(Key key)
        throws InvalidKeyException
    {
        if(key instanceof RSAPublicKey)
            return new JCERSAPublicKey((RSAPublicKey)key);
        if(key instanceof RSAPrivateCrtKey)
            return new JCERSAPrivateCrtKey((RSAPrivateCrtKey)key);
        if(key instanceof RSAPrivateKey)
            return new JCERSAPrivateKey((RSAPrivateKey)key);
        if(key instanceof DHPublicKey)
            if(elGamalFactory)
                return new JCEElGamalPublicKey((DHPublicKey)key);
            else
                return new JCEDHPublicKey((DHPublicKey)key);
        if(key instanceof DHPrivateKey)
            if(elGamalFactory)
                return new JCEElGamalPrivateKey((DHPrivateKey)key);
            else
                return new JCEDHPrivateKey((DHPrivateKey)key);
        if(key instanceof DSAPublicKey)
            return new JDKDSAPublicKey((DSAPublicKey)key);
        if(key instanceof DSAPrivateKey)
            return new JDKDSAPrivateKey((DSAPrivateKey)key);
        if(key instanceof ElGamalPublicKey)
            return new JCEElGamalPublicKey((ElGamalPublicKey)key);
        if(key instanceof ElGamalPrivateKey)
            return new JCEElGamalPrivateKey((ElGamalPrivateKey)key);
        else
            throw new InvalidKeyException("key type unknown");
    }

    static PublicKey createPublicKeyFromDERStream(byte abyte0[])
        throws IOException
    {
        return createPublicKeyFromPublicKeyInfo(new SubjectPublicKeyInfo((ASN1Sequence)(new ASN1InputStream(abyte0)).readObject()));
    }

    static PublicKey createPublicKeyFromPublicKeyInfo(SubjectPublicKeyInfo subjectpublickeyinfo)
    {
        DERObjectIdentifier derobjectidentifier = subjectpublickeyinfo.getAlgorithmId().getObjectId();
        if(RSAUtil.isRsaOid(derobjectidentifier))
            return new JCERSAPublicKey(subjectpublickeyinfo);
        if(derobjectidentifier.equals(PKCSObjectIdentifiers.dhKeyAgreement))
            return new JCEDHPublicKey(subjectpublickeyinfo);
        if(derobjectidentifier.equals(X9ObjectIdentifiers.dhpublicnumber))
            return new JCEDHPublicKey(subjectpublickeyinfo);
        if(derobjectidentifier.equals(OIWObjectIdentifiers.elGamalAlgorithm))
            return new JCEElGamalPublicKey(subjectpublickeyinfo);
        if(derobjectidentifier.equals(X9ObjectIdentifiers.id_dsa))
            return new JDKDSAPublicKey(subjectpublickeyinfo);
        if(derobjectidentifier.equals(OIWObjectIdentifiers.dsaWithSHA1))
            return new JDKDSAPublicKey(subjectpublickeyinfo);
        if(derobjectidentifier.equals(X9ObjectIdentifiers.id_ecPublicKey))
            return new JCEECPublicKey(subjectpublickeyinfo);
        if(derobjectidentifier.equals(CryptoProObjectIdentifiers.gostR3410_94))
            return new JDKGOST3410PublicKey(subjectpublickeyinfo);
        if(derobjectidentifier.equals(CryptoProObjectIdentifiers.gostR3410_2001))
            return new JCEECPublicKey(subjectpublickeyinfo);
        else
            throw new RuntimeException("algorithm identifier " + derobjectidentifier + " in key not recognised");
    }

    static PrivateKey createPrivateKeyFromDERStream(byte abyte0[])
        throws IOException
    {
        return createPrivateKeyFromPrivateKeyInfo(new PrivateKeyInfo((ASN1Sequence)(new ASN1InputStream(abyte0)).readObject()));
    }

    static PrivateKey createPrivateKeyFromPrivateKeyInfo(PrivateKeyInfo privatekeyinfo)
    {
        DERObjectIdentifier derobjectidentifier = privatekeyinfo.getAlgorithmId().getObjectId();
        if(RSAUtil.isRsaOid(derobjectidentifier))
            return new JCERSAPrivateCrtKey(privatekeyinfo);
        if(derobjectidentifier.equals(PKCSObjectIdentifiers.dhKeyAgreement))
            return new JCEDHPrivateKey(privatekeyinfo);
        if(derobjectidentifier.equals(OIWObjectIdentifiers.elGamalAlgorithm))
            return new JCEElGamalPrivateKey(privatekeyinfo);
        if(derobjectidentifier.equals(X9ObjectIdentifiers.id_dsa))
            return new JDKDSAPrivateKey(privatekeyinfo);
        if(derobjectidentifier.equals(X9ObjectIdentifiers.id_ecPublicKey))
            return new JCEECPrivateKey(privatekeyinfo);
        if(derobjectidentifier.equals(CryptoProObjectIdentifiers.gostR3410_94))
            return new JDKGOST3410PrivateKey(privatekeyinfo);
        if(derobjectidentifier.equals(CryptoProObjectIdentifiers.gostR3410_2001))
            return new JCEECPrivateKey(privatekeyinfo);
        else
            throw new RuntimeException("algorithm identifier " + derobjectidentifier + " in key not recognised");
    }

    protected boolean elGamalFactory;
}
