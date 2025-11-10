// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.X509Certificate;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.provider.X509CertificateObject;
import org.bouncycastle.util.Strings;

/**
 * @deprecated Class X509V3CertificateGenerator is deprecated
 */

public class X509V3CertificateGenerator
{

    public X509V3CertificateGenerator()
    {
        extensions = null;
        extOrdering = null;
        tbsGen = new V3TBSCertificateGenerator();
    }

    public void reset()
    {
        tbsGen = new V3TBSCertificateGenerator();
        extensions = null;
        extOrdering = null;
    }

    public void setSerialNumber(BigInteger biginteger)
    {
        tbsGen.setSerialNumber(new DERInteger(biginteger));
    }

    public void setIssuerDN(X509Name x509name)
    {
        tbsGen.setIssuer(x509name);
    }

    public void setNotBefore(Date date)
    {
        tbsGen.setStartDate(new Time(date));
    }

    public void setNotAfter(Date date)
    {
        tbsGen.setEndDate(new Time(date));
    }

    public void setSubjectDN(X509Name x509name)
    {
        tbsGen.setSubject(x509name);
    }

    public void setPublicKey(PublicKey publickey)
    {
        try
        {
            tbsGen.setSubjectPublicKeyInfo(new SubjectPublicKeyInfo((ASN1Sequence)(new ASN1InputStream(new ByteArrayInputStream(publickey.getEncoded()))).readObject()));
        }
        catch(Exception exception)
        {
            throw new IllegalArgumentException("unable to process key - " + exception.toString());
        }
    }

    public void setSignatureAlgorithm(String s)
    {
        signatureAlgorithm = s;
        sigOID = (DERObjectIdentifier)algorithms.get(Strings.toUpperCase(s));
        if(sigOID == null)
        {
            throw new IllegalArgumentException("Unknown signature type requested");
        } else
        {
            sigAlgId = new AlgorithmIdentifier(sigOID, new DERNull());
            tbsGen.setSignature(sigAlgId);
            return;
        }
    }

    public void addExtension(String s, boolean flag, DEREncodable derencodable)
    {
        addExtension(new DERObjectIdentifier(s), flag, derencodable);
    }

    public void addExtension(DERObjectIdentifier derobjectidentifier, boolean flag, DEREncodable derencodable)
    {
        if(extensions == null)
        {
            extensions = new Hashtable();
            extOrdering = new Vector();
        }
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        try
        {
            deroutputstream.writeObject(derencodable);
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("error encoding value: " + ioexception);
        }
        addExtension(derobjectidentifier, flag, bytearrayoutputstream.toByteArray());
    }

    public void addExtension(String s, boolean flag, byte abyte0[])
    {
        addExtension(new DERObjectIdentifier(s), flag, abyte0);
    }

    public void addExtension(DERObjectIdentifier derobjectidentifier, boolean flag, byte abyte0[])
    {
        if(extensions == null)
        {
            extensions = new Hashtable();
            extOrdering = new Vector();
        }
        extensions.put(derobjectidentifier, new X509Extension(flag, new DEROctetString(abyte0)));
        extOrdering.addElement(derobjectidentifier);
    }

    public X509Certificate generateX509Certificate(PrivateKey privatekey)
        throws SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509Certificate(privatekey, "BC", null);
        NoSuchProviderException nosuchproviderexception;
        nosuchproviderexception;
        throw new SecurityException("BC provider not installed!");
    }

    public X509Certificate generateX509Certificate(PrivateKey privatekey, SecureRandom securerandom)
        throws SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509Certificate(privatekey, "BC", securerandom);
        NoSuchProviderException nosuchproviderexception;
        nosuchproviderexception;
        throw new SecurityException("BC provider not installed!");
    }

    public X509Certificate generateX509Certificate(PrivateKey privatekey, String s)
        throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509Certificate(privatekey, s, null);
    }

    public X509Certificate generateX509Certificate(PrivateKey privatekey, String s, SecureRandom securerandom)
        throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException
    {
        Signature signature;
        org.bouncycastle.asn1.x509.TBSCertificateStructure tbscertificatestructure;
        signature = null;
        if(sigOID == null)
            throw new IllegalStateException("no signature algorithm specified");
        try
        {
            signature = Signature.getInstance(sigOID.getId(), s);
        }
        catch(NoSuchAlgorithmException nosuchalgorithmexception)
        {
            try
            {
                signature = Signature.getInstance(signatureAlgorithm, s);
            }
            catch(NoSuchAlgorithmException nosuchalgorithmexception1)
            {
                throw new SecurityException("exception creating signature: " + nosuchalgorithmexception1.toString());
            }
        }
        if(securerandom != null)
            signature.initSign(privatekey, securerandom);
        else
            signature.initSign(privatekey);
        if(extensions != null)
            tbsGen.setExtensions(new X509Extensions(extOrdering, extensions));
        tbscertificatestructure = tbsGen.generateTBSCertificate();
        ASN1EncodableVector asn1encodablevector;
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(tbscertificatestructure);
        signature.update(bytearrayoutputstream.toByteArray());
        asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(tbscertificatestructure);
        asn1encodablevector.add(sigAlgId);
        asn1encodablevector.add(new DERBitString(signature.sign()));
        return new X509CertificateObject(new X509CertificateStructure(new DERSequence(asn1encodablevector)));
        Exception exception;
        exception;
        throw new SecurityException("exception encoding TBS cert - " + exception);
    }

    private V3TBSCertificateGenerator tbsGen;
    private DERObjectIdentifier sigOID;
    private AlgorithmIdentifier sigAlgId;
    private String signatureAlgorithm;
    private Hashtable extensions;
    private Vector extOrdering;
    private static Hashtable algorithms;

    static 
    {
        algorithms = new Hashtable();
        algorithms.put("MD2WITHRSAENCRYPTION", new DERObjectIdentifier("1.2.840.113549.1.1.2"));
        algorithms.put("MD2WITHRSA", new DERObjectIdentifier("1.2.840.113549.1.1.2"));
        algorithms.put("MD5WITHRSAENCRYPTION", new DERObjectIdentifier("1.2.840.113549.1.1.4"));
        algorithms.put("MD5WITHRSA", new DERObjectIdentifier("1.2.840.113549.1.1.4"));
        algorithms.put("SHA1WITHRSAENCRYPTION", new DERObjectIdentifier("1.2.840.113549.1.1.5"));
        algorithms.put("SHA1WITHRSA", new DERObjectIdentifier("1.2.840.113549.1.1.5"));
        algorithms.put("RIPEMD160WITHRSAENCRYPTION", new DERObjectIdentifier("1.3.36.3.3.1.2"));
        algorithms.put("RIPEMD160WITHRSA", new DERObjectIdentifier("1.3.36.3.3.1.2"));
        algorithms.put("SHA1WITHDSA", new DERObjectIdentifier("1.2.840.10040.4.3"));
        algorithms.put("DSAWITHSHA1", new DERObjectIdentifier("1.2.840.10040.4.3"));
        algorithms.put("SHA1WITHECDSA", new DERObjectIdentifier("1.2.840.10045.4.1"));
        algorithms.put("ECDSAWITHSHA1", new DERObjectIdentifier("1.2.840.10045.4.1"));
    }
}
