// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.io.*;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.*;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.util.Strings;

// Referenced classes of package org.bouncycastle.jce:
//            X509Principal

public class PKCS10CertificationRequest extends CertificationRequest
{

    private static RSASSAPSSparams creatPSSParams(AlgorithmIdentifier algorithmidentifier, int i)
    {
        return new RSASSAPSSparams(algorithmidentifier, new AlgorithmIdentifier(PKCSObjectIdentifiers.id_mgf1, algorithmidentifier), new DERInteger(i), new DERInteger(1));
    }

    private static ASN1Sequence toDERSequence(byte abyte0[])
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(abyte0);
        return (ASN1Sequence)asn1inputstream.readObject();
        Exception exception;
        exception;
        throw new IllegalArgumentException("badly encoded request");
    }

    public PKCS10CertificationRequest(byte abyte0[])
    {
        super(toDERSequence(abyte0));
    }

    public PKCS10CertificationRequest(ASN1Sequence asn1sequence)
    {
        super(asn1sequence);
    }

    public PKCS10CertificationRequest(String s, X509Name x509name, PublicKey publickey, ASN1Set asn1set, PrivateKey privatekey)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException
    {
        this(s, x509name, publickey, asn1set, privatekey, "BC");
    }

    private static X509Name convertName(X500Principal x500principal)
    {
        return new X509Principal(x500principal.getEncoded());
        IOException ioexception;
        ioexception;
        throw new IllegalArgumentException("can't convert name");
    }

    public PKCS10CertificationRequest(String s, X500Principal x500principal, PublicKey publickey, ASN1Set asn1set, PrivateKey privatekey)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException
    {
        this(s, convertName(x500principal), publickey, asn1set, privatekey, "BC");
    }

    public PKCS10CertificationRequest(String s, X500Principal x500principal, PublicKey publickey, ASN1Set asn1set, PrivateKey privatekey, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException
    {
        this(s, convertName(x500principal), publickey, asn1set, privatekey, s1);
    }

    public PKCS10CertificationRequest(String s, X509Name x509name, PublicKey publickey, ASN1Set asn1set, PrivateKey privatekey, String s1)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException
    {
        String s2 = Strings.toUpperCase(s);
        DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)algorithms.get(s2);
        if(derobjectidentifier == null)
            throw new IllegalArgumentException("Unknown signature type requested");
        if(x509name == null)
            throw new IllegalArgumentException("subject must not be null");
        if(publickey == null)
            throw new IllegalArgumentException("public key must not be null");
        if(noParams.contains(derobjectidentifier))
            sigAlgId = new AlgorithmIdentifier(derobjectidentifier);
        else
        if(params.containsKey(s2))
            sigAlgId = new AlgorithmIdentifier(derobjectidentifier, (DEREncodable)params.get(s2));
        else
            sigAlgId = new AlgorithmIdentifier(derobjectidentifier, null);
        byte abyte0[] = publickey.getEncoded();
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
        ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
        try
        {
            reqInfo = new CertificationRequestInfo(x509name, new SubjectPublicKeyInfo((ASN1Sequence)asn1inputstream.readObject()), asn1set);
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("can't encode public key");
        }
        Signature signature = Signature.getInstance(s, s1);
        signature.initSign(privatekey);
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            deroutputstream.writeObject(reqInfo);
            signature.update(bytearrayoutputstream.toByteArray());
        }
        catch(Exception exception)
        {
            throw new IllegalArgumentException("exception encoding TBS cert request - " + exception);
        }
        sigBits = new DERBitString(signature.sign());
    }

    public PublicKey getPublicKey()
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException
    {
        return getPublicKey("BC");
    }

    public PublicKey getPublicKey(String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException
    {
        X509EncodedKeySpec x509encodedkeyspec;
        AlgorithmIdentifier algorithmidentifier;
        SubjectPublicKeyInfo subjectpublickeyinfo = reqInfo.getSubjectPublicKeyInfo();
        x509encodedkeyspec = new X509EncodedKeySpec((new DERBitString(subjectpublickeyinfo)).getBytes());
        algorithmidentifier = subjectpublickeyinfo.getAlgorithmId();
        return KeyFactory.getInstance(algorithmidentifier.getObjectId().getId(), s).generatePublic(x509encodedkeyspec);
        NoSuchAlgorithmException nosuchalgorithmexception;
        nosuchalgorithmexception;
        String s1;
        if(keyAlgorithms.get(algorithmidentifier.getObjectId()) == null)
            break MISSING_BLOCK_LABEL_93;
        s1 = (String)keyAlgorithms.get(algorithmidentifier.getObjectId());
        return KeyFactory.getInstance(s1, s).generatePublic(x509encodedkeyspec);
        try
        {
            throw nosuchalgorithmexception;
        }
        catch(InvalidKeySpecException invalidkeyspecexception)
        {
            throw new InvalidKeyException("error decoding public key");
        }
    }

    public boolean verify()
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException
    {
        return verify("BC");
    }

    public boolean verify(String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException
    {
        return verify(getPublicKey(s), s);
    }

    public boolean verify(PublicKey publickey, String s)
        throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException, SignatureException
    {
        Signature signature;
        try
        {
            signature = Signature.getInstance(getSignatureName(sigAlgId), s);
        }
        catch(NoSuchAlgorithmException nosuchalgorithmexception)
        {
            if(oids.get(sigAlgId.getObjectId()) != null)
            {
                String s1 = (String)oids.get(sigAlgId.getObjectId());
                signature = Signature.getInstance(s1, s);
            } else
            {
                throw nosuchalgorithmexception;
            }
        }
        setSignatureParameters(signature, sigAlgId.getParameters());
        signature.initVerify(publickey);
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            deroutputstream.writeObject(reqInfo);
            signature.update(bytearrayoutputstream.toByteArray());
        }
        catch(Exception exception)
        {
            throw new SignatureException("exception encoding TBS cert request - " + exception);
        }
        return signature.verify(sigBits.getBytes());
    }

    public byte[] getEncoded()
    {
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        try
        {
            deroutputstream.writeObject(this);
        }
        catch(IOException ioexception)
        {
            throw new RuntimeException(ioexception.toString());
        }
        return bytearrayoutputstream.toByteArray();
    }

    private void setSignatureParameters(Signature signature, DEREncodable derencodable)
        throws NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        if(derencodable != null && !DERNull.INSTANCE.equals(derencodable))
        {
            AlgorithmParameters algorithmparameters = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
            try
            {
                algorithmparameters.init(derencodable.getDERObject().getDEREncoded());
            }
            catch(IOException ioexception)
            {
                throw new SignatureException("IOException decoding parameters: " + ioexception.getMessage());
            }
            if(signature.getAlgorithm().endsWith("MGF1"))
                try
                {
                    signature.setParameter(algorithmparameters.getParameterSpec(java.security.spec.PSSParameterSpec.class));
                }
                catch(GeneralSecurityException generalsecurityexception)
                {
                    throw new SignatureException("Exception extracting parameters: " + generalsecurityexception.getMessage());
                }
        }
    }

    static String getSignatureName(AlgorithmIdentifier algorithmidentifier)
    {
        DEREncodable derencodable = algorithmidentifier.getParameters();
        if(derencodable != null && !DERNull.INSTANCE.equals(derencodable) && algorithmidentifier.getObjectId().equals(PKCSObjectIdentifiers.id_RSASSA_PSS))
        {
            RSASSAPSSparams rsassapssparams = RSASSAPSSparams.getInstance(derencodable);
            return getDigestAlgName(rsassapssparams.getHashAlgorithm().getObjectId()) + "withRSAandMGF1";
        } else
        {
            return algorithmidentifier.getObjectId().getId();
        }
    }

    private static String getDigestAlgName(DERObjectIdentifier derobjectidentifier)
    {
        if(PKCSObjectIdentifiers.md5.equals(derobjectidentifier))
            return "MD5";
        if(OIWObjectIdentifiers.idSHA1.equals(derobjectidentifier))
            return "SHA1";
        if(NISTObjectIdentifiers.id_sha224.equals(derobjectidentifier))
            return "SHA224";
        if(NISTObjectIdentifiers.id_sha256.equals(derobjectidentifier))
            return "SHA256";
        if(NISTObjectIdentifiers.id_sha384.equals(derobjectidentifier))
            return "SHA384";
        if(NISTObjectIdentifiers.id_sha512.equals(derobjectidentifier))
            return "SHA512";
        if(TeleTrusTObjectIdentifiers.ripemd128.equals(derobjectidentifier))
            return "RIPEMD128";
        if(TeleTrusTObjectIdentifiers.ripemd160.equals(derobjectidentifier))
            return "RIPEMD160";
        if(TeleTrusTObjectIdentifiers.ripemd256.equals(derobjectidentifier))
            return "RIPEMD256";
        if(CryptoProObjectIdentifiers.gostR3411.equals(derobjectidentifier))
            return "GOST3411";
        else
            return derobjectidentifier.getId();
    }

    private static Hashtable algorithms;
    private static Hashtable params;
    private static Hashtable keyAlgorithms;
    private static Hashtable oids;
    private static Set noParams;

    static 
    {
        algorithms = new Hashtable();
        params = new Hashtable();
        keyAlgorithms = new Hashtable();
        oids = new Hashtable();
        noParams = new HashSet();
        algorithms.put("MD2WITHRSAENCRYPTION", new DERObjectIdentifier("1.2.840.113549.1.1.2"));
        algorithms.put("MD2WITHRSA", new DERObjectIdentifier("1.2.840.113549.1.1.2"));
        algorithms.put("MD5WITHRSAENCRYPTION", new DERObjectIdentifier("1.2.840.113549.1.1.4"));
        algorithms.put("MD5WITHRSA", new DERObjectIdentifier("1.2.840.113549.1.1.4"));
        algorithms.put("RSAWITHMD5", new DERObjectIdentifier("1.2.840.113549.1.1.4"));
        algorithms.put("SHA1WITHRSAENCRYPTION", new DERObjectIdentifier("1.2.840.113549.1.1.5"));
        algorithms.put("SHA1WITHRSA", new DERObjectIdentifier("1.2.840.113549.1.1.5"));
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
        algorithms.put("RSAWITHSHA1", new DERObjectIdentifier("1.2.840.113549.1.1.5"));
        algorithms.put("RIPEMD160WITHRSAENCRYPTION", new DERObjectIdentifier("1.3.36.3.3.1.2"));
        algorithms.put("RIPEMD160WITHRSA", new DERObjectIdentifier("1.3.36.3.3.1.2"));
        algorithms.put("SHA1WITHDSA", new DERObjectIdentifier("1.2.840.10040.4.3"));
        algorithms.put("DSAWITHSHA1", new DERObjectIdentifier("1.2.840.10040.4.3"));
        algorithms.put("SHA224WITHDSA", NISTObjectIdentifiers.dsa_with_sha224);
        algorithms.put("SHA256WITHDSA", NISTObjectIdentifiers.dsa_with_sha256);
        algorithms.put("SHA1WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA1);
        algorithms.put("SHA224WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA224);
        algorithms.put("SHA256WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA256);
        algorithms.put("SHA384WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA384);
        algorithms.put("SHA512WITHECDSA", X9ObjectIdentifiers.ecdsa_with_SHA512);
        algorithms.put("ECDSAWITHSHA1", X9ObjectIdentifiers.ecdsa_with_SHA1);
        algorithms.put("GOST3411WITHGOST3410", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94);
        algorithms.put("GOST3410WITHGOST3411", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94);
        algorithms.put("GOST3411WITHECGOST3410", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        algorithms.put("GOST3411WITHECGOST3410-2001", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        algorithms.put("GOST3411WITHGOST3410-2001", CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001);
        oids.put(new DERObjectIdentifier("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        oids.put(PKCSObjectIdentifiers.sha224WithRSAEncryption, "SHA224WITHRSA");
        oids.put(PKCSObjectIdentifiers.sha256WithRSAEncryption, "SHA256WITHRSA");
        oids.put(PKCSObjectIdentifiers.sha384WithRSAEncryption, "SHA384WITHRSA");
        oids.put(PKCSObjectIdentifiers.sha512WithRSAEncryption, "SHA512WITHRSA");
        oids.put(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94, "GOST3411WITHGOST3410");
        oids.put(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001, "GOST3411WITHECGOST3410");
        oids.put(new DERObjectIdentifier("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        oids.put(new DERObjectIdentifier("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        oids.put(new DERObjectIdentifier("1.2.840.10040.4.3"), "SHA1WITHDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA1, "SHA1WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA224, "SHA224WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA256, "SHA256WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA384, "SHA384WITHECDSA");
        oids.put(X9ObjectIdentifiers.ecdsa_with_SHA512, "SHA512WITHECDSA");
        oids.put(OIWObjectIdentifiers.sha1WithRSA, "SHA1WITHRSA");
        oids.put(OIWObjectIdentifiers.dsaWithSHA1, "SHA1WITHDSA");
        oids.put(NISTObjectIdentifiers.dsa_with_sha224, "SHA224WITHDSA");
        oids.put(NISTObjectIdentifiers.dsa_with_sha256, "SHA256WITHDSA");
        keyAlgorithms.put(PKCSObjectIdentifiers.rsaEncryption, "RSA");
        keyAlgorithms.put(X9ObjectIdentifiers.id_dsa, "DSA");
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
