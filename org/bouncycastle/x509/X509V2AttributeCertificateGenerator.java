// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.CertificateEncodingException;
import java.util.Date;
import java.util.Iterator;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;

// Referenced classes of package org.bouncycastle.x509:
//            X509V2AttributeCertificate, ExtCertificateEncodingException, AttributeCertificateHolder, AttributeCertificateIssuer, 
//            X509Util, X509Attribute, X509AttributeCertificate

public class X509V2AttributeCertificateGenerator
{

    public X509V2AttributeCertificateGenerator()
    {
        acInfoGen = new V2AttributeCertificateInfoGenerator();
        extGenerator = new X509ExtensionsGenerator();
    }

    public void reset()
    {
        acInfoGen = new V2AttributeCertificateInfoGenerator();
        extGenerator.reset();
    }

    public void setHolder(AttributeCertificateHolder attributecertificateholder)
    {
        acInfoGen.setHolder(attributecertificateholder.holder);
    }

    public void setIssuer(AttributeCertificateIssuer attributecertificateissuer)
    {
        acInfoGen.setIssuer(AttCertIssuer.getInstance(attributecertificateissuer.form));
    }

    public void setSerialNumber(BigInteger biginteger)
    {
        acInfoGen.setSerialNumber(new DERInteger(biginteger));
    }

    public void setNotBefore(Date date)
    {
        acInfoGen.setStartDate(new DERGeneralizedTime(date));
    }

    public void setNotAfter(Date date)
    {
        acInfoGen.setEndDate(new DERGeneralizedTime(date));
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
        acInfoGen.setSignature(sigAlgId);
    }

    public void addAttribute(X509Attribute x509attribute)
    {
        acInfoGen.addAttribute(Attribute.getInstance(x509attribute.toASN1Object()));
    }

    public void setIssuerUniqueId(boolean aflag[])
    {
        throw new RuntimeException("not implemented (yet)");
    }

    public void addExtension(String s, boolean flag, ASN1Encodable asn1encodable)
        throws IOException
    {
        extGenerator.addExtension(new DERObjectIdentifier(s), flag, asn1encodable);
    }

    public void addExtension(String s, boolean flag, byte abyte0[])
    {
        extGenerator.addExtension(new DERObjectIdentifier(s), flag, abyte0);
    }

    /**
     * @deprecated Method generateCertificate is deprecated
     */

    public X509AttributeCertificate generateCertificate(PrivateKey privatekey, String s)
        throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException
    {
        return generateCertificate(privatekey, s, null);
    }

    /**
     * @deprecated Method generateCertificate is deprecated
     */

    public X509AttributeCertificate generateCertificate(PrivateKey privatekey, String s, SecureRandom securerandom)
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
        throw new SecurityException("exception creating certificate: " + obj);
    }

    public X509AttributeCertificate generate(PrivateKey privatekey, String s)
        throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, SignatureException, InvalidKeyException, NoSuchAlgorithmException
    {
        return generate(privatekey, s, null);
    }

    public X509AttributeCertificate generate(PrivateKey privatekey, String s, SecureRandom securerandom)
        throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        org.bouncycastle.asn1.x509.AttributeCertificateInfo attributecertificateinfo;
        ASN1EncodableVector asn1encodablevector;
        if(!extGenerator.isEmpty())
            acInfoGen.setExtensions(extGenerator.generate());
        attributecertificateinfo = acInfoGen.generateAttributeCertificateInfo();
        asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(attributecertificateinfo);
        asn1encodablevector.add(sigAlgId);
        asn1encodablevector.add(new DERBitString(X509Util.calculateSignature(sigOID, signatureAlgorithm, s, privatekey, securerandom, attributecertificateinfo)));
        return new X509V2AttributeCertificate(new AttributeCertificate(new DERSequence(asn1encodablevector)));
        IOException ioexception;
        ioexception;
        throw new ExtCertificateEncodingException("constructed invalid certificate", ioexception);
    }

    public Iterator getSignatureAlgNames()
    {
        return X509Util.getAlgNames();
    }

    private V2AttributeCertificateInfoGenerator acInfoGen;
    private DERObjectIdentifier sigOID;
    private AlgorithmIdentifier sigAlgId;
    private String signatureAlgorithm;
    private X509ExtensionsGenerator extGenerator;
}
