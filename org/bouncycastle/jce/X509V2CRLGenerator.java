// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import java.text.SimpleDateFormat;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.provider.X509CRLObject;
import org.bouncycastle.util.Strings;

/**
 * @deprecated Class X509V2CRLGenerator is deprecated
 */

public class X509V2CRLGenerator
{

    public X509V2CRLGenerator()
    {
        dateF = new SimpleDateFormat("yyMMddHHmmss");
        tz = new SimpleTimeZone(0, "Z");
        extensions = null;
        extOrdering = null;
        dateF.setTimeZone(tz);
        tbsGen = new V2TBSCertListGenerator();
    }

    public void reset()
    {
        tbsGen = new V2TBSCertListGenerator();
    }

    public void setIssuerDN(X509Name x509name)
    {
        tbsGen.setIssuer(x509name);
    }

    public void setThisUpdate(Date date)
    {
        tbsGen.setThisUpdate(new DERUTCTime(dateF.format(date) + "Z"));
    }

    public void setNextUpdate(Date date)
    {
        tbsGen.setNextUpdate(new DERUTCTime(dateF.format(date) + "Z"));
    }

    public void addCRLEntry(BigInteger biginteger, Date date, int i)
    {
        tbsGen.addCRLEntry(new DERInteger(biginteger), new DERUTCTime(dateF.format(date) + "Z"), i);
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
            sigAlgId = new AlgorithmIdentifier(sigOID, null);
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

    public X509CRL generateX509CRL(PrivateKey privatekey)
        throws SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509CRL(privatekey, "BC", null);
        NoSuchProviderException nosuchproviderexception;
        nosuchproviderexception;
        throw new SecurityException("BC provider not installed!");
    }

    public X509CRL generateX509CRL(PrivateKey privatekey, SecureRandom securerandom)
        throws SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509CRL(privatekey, "BC", securerandom);
        NoSuchProviderException nosuchproviderexception;
        nosuchproviderexception;
        throw new SecurityException("BC provider not installed!");
    }

    public X509CRL generateX509CRL(PrivateKey privatekey, String s)
        throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509CRL(privatekey, s, null);
    }

    public X509CRL generateX509CRL(PrivateKey privatekey, String s, SecureRandom securerandom)
        throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException
    {
        ASN1EncodableVector asn1encodablevector;
        Signature signature = null;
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
        org.bouncycastle.asn1.x509.TBSCertList tbscertlist = tbsGen.generateTBSCertList();
        try
        {
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
            deroutputstream.writeObject(tbscertlist);
            signature.update(bytearrayoutputstream.toByteArray());
        }
        catch(Exception exception)
        {
            throw new SecurityException("exception encoding TBS cert - " + exception);
        }
        asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(tbscertlist);
        asn1encodablevector.add(sigAlgId);
        asn1encodablevector.add(new DERBitString(signature.sign()));
        return new X509CRLObject(new CertificateList(new DERSequence(asn1encodablevector)));
        CRLException crlexception;
        crlexception;
        throw new IllegalStateException("attempt to create malformed CRL: " + crlexception.getMessage());
    }

    private SimpleDateFormat dateF;
    private SimpleTimeZone tz;
    private V2TBSCertListGenerator tbsGen;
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
