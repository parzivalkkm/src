// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.Date;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.jce.provider.X509CertificateObject;

// Referenced classes of package org.bouncycastle.x509:
//            ExtCertificateEncodingException, X509Util

public class X509V1CertificateGenerator
{

    public X509V1CertificateGenerator()
    {
        tbsGen = new V1TBSCertificateGenerator();
    }

    public void reset()
    {
        tbsGen = new V1TBSCertificateGenerator();
    }

    public void setSerialNumber(BigInteger biginteger)
    {
        if(biginteger.compareTo(BigInteger.ZERO) <= 0)
        {
            throw new IllegalArgumentException("serial number must be a positive integer");
        } else
        {
            tbsGen.setSerialNumber(new DERInteger(biginteger));
            return;
        }
    }

    public void setIssuerDN(X500Principal x500principal)
    {
        try
        {
            tbsGen.setIssuer(new X509Principal(x500principal.getEncoded()));
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("can't process principal: " + ioexception);
        }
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

    public void setSubjectDN(X500Principal x500principal)
    {
        try
        {
            tbsGen.setSubject(new X509Principal(x500principal.getEncoded()));
        }
        catch(IOException ioexception)
        {
            throw new IllegalArgumentException("can't process principal: " + ioexception);
        }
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
        try
        {
            sigOID = X509Util.getAlgorithmOID(s);
        }
        catch(Exception exception)
        {
            throw new IllegalArgumentException("Unknown signature type requested");
        }
        sigAlgId = X509Util.getSigAlgID(sigOID, s);
        tbsGen.setSignature(sigAlgId);
    }

    /**
     * @deprecated Method generateX509Certificate is deprecated
     */

    public X509Certificate generateX509Certificate(PrivateKey privatekey)
        throws SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509Certificate(privatekey, "BC", null);
        NoSuchProviderException nosuchproviderexception;
        nosuchproviderexception;
        throw new SecurityException("BC provider not installed!");
    }

    /**
     * @deprecated Method generateX509Certificate is deprecated
     */

    public X509Certificate generateX509Certificate(PrivateKey privatekey, SecureRandom securerandom)
        throws SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509Certificate(privatekey, "BC", securerandom);
        NoSuchProviderException nosuchproviderexception;
        nosuchproviderexception;
        throw new SecurityException("BC provider not installed!");
    }

    /**
     * @deprecated Method generateX509Certificate is deprecated
     */

    public X509Certificate generateX509Certificate(PrivateKey privatekey, String s)
        throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509Certificate(privatekey, s, null);
    }

    /**
     * @deprecated Method generateX509Certificate is deprecated
     */

    public X509Certificate generateX509Certificate(PrivateKey privatekey, String s, SecureRandom securerandom)
        throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException
    {
        return generate(privatekey, s, securerandom);
        Object obj;
        obj;
        throw obj;
        obj;
        throw obj;
        obj;
        throw obj;
        obj;
        throw new SecurityException("exception: " + obj);
    }

    public X509Certificate generate(PrivateKey privatekey)
        throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        return generate(privatekey, (SecureRandom)null);
    }

    public X509Certificate generate(PrivateKey privatekey, SecureRandom securerandom)
        throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        TBSCertificateStructure tbscertificatestructure = tbsGen.generateTBSCertificate();
        byte abyte0[];
        try
        {
            abyte0 = X509Util.calculateSignature(sigOID, signatureAlgorithm, privatekey, securerandom, tbscertificatestructure);
        }
        catch(IOException ioexception)
        {
            throw new ExtCertificateEncodingException("exception encoding TBS cert", ioexception);
        }
        return generateJcaObject(tbscertificatestructure, abyte0);
    }

    public X509Certificate generate(PrivateKey privatekey, String s)
        throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        return generate(privatekey, s, null);
    }

    public X509Certificate generate(PrivateKey privatekey, String s, SecureRandom securerandom)
        throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        TBSCertificateStructure tbscertificatestructure = tbsGen.generateTBSCertificate();
        byte abyte0[];
        try
        {
            abyte0 = X509Util.calculateSignature(sigOID, signatureAlgorithm, s, privatekey, securerandom, tbscertificatestructure);
        }
        catch(IOException ioexception)
        {
            throw new ExtCertificateEncodingException("exception encoding TBS cert", ioexception);
        }
        return generateJcaObject(tbscertificatestructure, abyte0);
    }

    private X509Certificate generateJcaObject(TBSCertificateStructure tbscertificatestructure, byte abyte0[])
        throws CertificateEncodingException
    {
        ASN1EncodableVector asn1encodablevector;
        asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(tbscertificatestructure);
        asn1encodablevector.add(sigAlgId);
        asn1encodablevector.add(new DERBitString(abyte0));
        return new X509CertificateObject(new X509CertificateStructure(new DERSequence(asn1encodablevector)));
        CertificateParsingException certificateparsingexception;
        certificateparsingexception;
        throw new ExtCertificateEncodingException("exception producing certificate object", certificateparsingexception);
    }

    public Iterator getSignatureAlgNames()
    {
        return X509Util.getAlgNames();
    }

    private V1TBSCertificateGenerator tbsGen;
    private DERObjectIdentifier sigOID;
    private AlgorithmIdentifier sigAlgId;
    private String signatureAlgorithm;
}
