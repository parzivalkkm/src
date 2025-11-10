// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.IOException;
import java.security.*;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.util.Strings;

class X509Util
{
    static class Implementation
    {

        Object getEngine()
        {
            return engine;
        }

        Provider getProvider()
        {
            return provider;
        }

        Object engine;
        Provider provider;

        Implementation(Object obj, Provider provider1)
        {
            engine = obj;
            provider = provider1;
        }
    }


    X509Util()
    {
    }

    private static RSASSAPSSparams creatPSSParams(AlgorithmIdentifier algorithmidentifier, int i)
    {
        return new RSASSAPSSparams(algorithmidentifier, new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, algorithmidentifier), new DERInteger(i), new DERInteger(1));
    }

    static DERObjectIdentifier getAlgorithmOID(String s)
    {
        s = Strings.toUpperCase(s);
        if(algorithms.containsKey(s))
            return (DERObjectIdentifier)algorithms.get(s);
        else
            return new DERObjectIdentifier(s);
    }

    static AlgorithmIdentifier getSigAlgID(DERObjectIdentifier derobjectidentifier, String s)
    {
        if(noParams.contains(derobjectidentifier))
            return new AlgorithmIdentifier(derobjectidentifier);
        s = Strings.toUpperCase(s);
        if(params.containsKey(s))
            return new AlgorithmIdentifier(derobjectidentifier, (DEREncodable)params.get(s));
        else
            return new AlgorithmIdentifier(derobjectidentifier, new DERNull());
    }

    static Iterator getAlgNames()
    {
        Enumeration enumeration = algorithms.keys();
        ArrayList arraylist = new ArrayList();
        for(; enumeration.hasMoreElements(); arraylist.add(enumeration.nextElement()));
        return arraylist.iterator();
    }

    static Signature getSignatureInstance(String s)
        throws NoSuchAlgorithmException
    {
        return Signature.getInstance(s);
    }

    static Signature getSignatureInstance(String s, String s1)
        throws NoSuchProviderException, NoSuchAlgorithmException
    {
        if(s1 != null)
            return Signature.getInstance(s, s1);
        else
            return Signature.getInstance(s);
    }

    static byte[] calculateSignature(DERObjectIdentifier derobjectidentifier, String s, PrivateKey privatekey, SecureRandom securerandom, ASN1Encodable asn1encodable)
        throws IOException, NoSuchAlgorithmException, InvalidKeyException, SignatureException
    {
        if(derobjectidentifier == null)
            throw new IllegalStateException("no signature algorithm specified");
        Signature signature = getSignatureInstance(s);
        if(securerandom != null)
            signature.initSign(privatekey, securerandom);
        else
            signature.initSign(privatekey);
        signature.update(asn1encodable.getEncoded("DER"));
        return signature.sign();
    }

    static byte[] calculateSignature(DERObjectIdentifier derobjectidentifier, String s, String s1, PrivateKey privatekey, SecureRandom securerandom, ASN1Encodable asn1encodable)
        throws IOException, NoSuchProviderException, NoSuchAlgorithmException, InvalidKeyException, SignatureException
    {
        if(derobjectidentifier == null)
            throw new IllegalStateException("no signature algorithm specified");
        Signature signature = getSignatureInstance(s, s1);
        if(securerandom != null)
            signature.initSign(privatekey, securerandom);
        else
            signature.initSign(privatekey);
        signature.update(asn1encodable.getEncoded("DER"));
        return signature.sign();
    }

    static X509Principal convertPrincipal(X500Principal x500principal)
    {
        return new X509Principal(x500principal.getEncoded());
        IOException ioexception;
        ioexception;
        throw new IllegalArgumentException("cannot convert principal");
    }

    static Implementation getImplementation(String s, String s1, Provider provider)
        throws NoSuchAlgorithmException
    {
        String s3;
        String s2;
        for(s1 = Strings.toUpperCase(s1); (s2 = provider.getProperty("Alg.Alias." + s + "." + s1)) != null; s1 = s2);
        s3 = provider.getProperty(s + "." + s1);
        if(s3 == null)
            break MISSING_BLOCK_LABEL_240;
        Class class1;
        ClassLoader classloader = provider.getClass().getClassLoader();
        if(classloader != null)
            class1 = classloader.loadClass(s3);
        else
            class1 = Class.forName(s3);
        return new Implementation(class1.newInstance(), provider);
        Object obj;
        obj;
        throw new IllegalStateException("algorithm " + s1 + " in provider " + provider.getName() + " but no class \"" + s3 + "\" found!");
        obj;
        throw new IllegalStateException("algorithm " + s1 + " in provider " + provider.getName() + " but class \"" + s3 + "\" inaccessible!");
        throw new NoSuchAlgorithmException("cannot find implementation " + s1 + " for provider " + provider.getName());
    }

    static Implementation getImplementation(String s, String s1)
        throws NoSuchAlgorithmException
    {
        Provider aprovider[] = Security.getProviders();
        for(int i = 0; i != aprovider.length; i++)
        {
            Implementation implementation = getImplementation(s, Strings.toUpperCase(s1), aprovider[i]);
            if(implementation != null)
                return implementation;
            try
            {
                implementation = getImplementation(s, s1, aprovider[i]);
            }
            catch(NoSuchAlgorithmException nosuchalgorithmexception) { }
        }

        throw new NoSuchAlgorithmException("cannot find implementation " + s1);
    }

    static Provider getProvider(String s)
        throws NoSuchProviderException
    {
        Provider provider = Security.getProvider(s);
        if(provider == null)
            throw new NoSuchProviderException("Provider " + s + " not found");
        else
            return provider;
    }

    private static Hashtable algorithms;
    private static Hashtable params;
    private static Set noParams;

    static 
    {
        algorithms = new Hashtable();
        params = new Hashtable();
        noParams = new HashSet();
        algorithms.put("MD2WITHRSAENCRYPTION", PKCSObjectIdentifiers.md2WithRSAEncryption);
        algorithms.put("MD2WITHRSA", PKCSObjectIdentifiers.md2WithRSAEncryption);
        algorithms.put("MD5WITHRSAENCRYPTION", PKCSObjectIdentifiers.md5WithRSAEncryption);
        algorithms.put("MD5WITHRSA", PKCSObjectIdentifiers.md5WithRSAEncryption);
        algorithms.put("SHA1WITHRSAENCRYPTION", PKCSObjectIdentifiers.sha1WithRSAEncryption);
        algorithms.put("SHA1WITHRSA", PKCSObjectIdentifiers.sha1WithRSAEncryption);
        algorithms.put("SHA224WITHRSAENCRYPTION", PKCSObjectIdentifiers.sha224WithRSAEncryption);
        algorithms.put("SHA224WITHRSA", PKCSObjectIdentifiers.sha224WithRSAEncryption);
        algorithms.put("SHA256WITHRSAENCRYPTION", PKCSObjectIdentifiers.sha256WithRSAEncryption);
        algorithms.put("SHA256WITHRSA", PKCSObjectIdentifiers.sha256WithRSAEncryption);
        algorithms.put("SHA384WITHRSAENCRYPTION", PKCSObjectIdentifiers.sha384WithRSAEncryption);
        algorithms.put("SHA384WITHRSA", PKCSObjectIdentifiers.sha384WithRSAEncryption);
        algorithms.put("SHA512WITHRSAENCRYPTION", PKCSObjectIdentifiers.sha512WithRSAEncryption);
        algorithms.put("SHA512WITHRSA", PKCSObjectIdentifiers.sha512WithRSAEncryption);
        algorithms.put("SHA1WITHRSAANDMGF1", PKCSObjectIdentifiers.id_RSASSA_PSS);
        algorithms.put("SHA224WITHRSAANDMGF1", PKCSObjectIdentifiers.id_RSASSA_PSS);
        algorithms.put("SHA256WITHRSAANDMGF1", PKCSObjectIdentifiers.id_RSASSA_PSS);
        algorithms.put("SHA384WITHRSAANDMGF1", PKCSObjectIdentifiers.id_RSASSA_PSS);
        algorithms.put("SHA512WITHRSAANDMGF1", PKCSObjectIdentifiers.id_RSASSA_PSS);
        algorithms.put("RIPEMD160WITHRSAENCRYPTION", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd160);
        algorithms.put("RIPEMD160WITHRSA", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd160);
        algorithms.put("RIPEMD128WITHRSAENCRYPTION", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd128);
        algorithms.put("RIPEMD128WITHRSA", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd128);
        algorithms.put("RIPEMD256WITHRSAENCRYPTION", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd256);
        algorithms.put("RIPEMD256WITHRSA", TeleTrusTObjectIdentifiers.rsaSignatureWithripemd256);
        algorithms.put("SHA1WITHDSA", X9ObjectIdentifiers.id_dsa_with_sha1);
        algorithms.put("DSAWITHSHA1", X9ObjectIdentifiers.id_dsa_with_sha1);
        algorithms.put("SHA224WITHDSA", NISTObjectIdentifiers.dsa_with_sha224);
        algorithms.put("SHA256WITHDSA", NISTObjectIdentifiers.dsa_with_sha256);
        algorithms.put("SHA1WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA1);
        algorithms.put("ECDSAWITHSHA1", X9ObjectIdentifiers.ecdsa_with_SHA1);
        algorithms.put("SHA224WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA224);
        algorithms.put("SHA256WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA256);
        algorithms.put("SHA384WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA384);
        algorithms.put("SHA512WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA512);
        algorithms.put("GOST3411WITHGOST3410", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94);
        algorithms.put("GOST3411WITHGOST3410-94", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94);
        algorithms.put("GOST3411WITHECGOST3410", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        algorithms.put("GOST3411WITHECGOST3410-2001", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        algorithms.put("GOST3411WITHGOST3410-2001", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA1);
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA224);
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA256);
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA384);
        noParams.add(X9ObjectIdentifiers.ecdsa_with_SHA512);
        noParams.add(X9ObjectIdentifiers.id_dsa_with_sha1);
        noParams.add(NISTObjectIdentifiers.dsa_with_sha224);
        noParams.add(NISTObjectIdentifiers.dsa_with_sha256);
        noParams.add(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94);
        noParams.add(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        AlgorithmIdentifier algorithmidentifier = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, new DERNull());
        params.put("SHA1WITHRSAANDMGF1", creatPSSParams(algorithmidentifier, 20));
        AlgorithmIdentifier algorithmidentifier1 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha224, new DERNull());
        params.put("SHA224WITHRSAANDMGF1", creatPSSParams(algorithmidentifier1, 28));
        AlgorithmIdentifier algorithmidentifier2 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha256, new DERNull());
        params.put("SHA256WITHRSAANDMGF1", creatPSSParams(algorithmidentifier2, 32));
        AlgorithmIdentifier algorithmidentifier3 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha384, new DERNull());
        params.put("SHA384WITHRSAANDMGF1", creatPSSParams(algorithmidentifier3, 48));
        AlgorithmIdentifier algorithmidentifier4 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512, new DERNull());
        params.put("SHA512WITHRSAANDMGF1", creatPSSParams(algorithmidentifier4, 64));
    }
}
