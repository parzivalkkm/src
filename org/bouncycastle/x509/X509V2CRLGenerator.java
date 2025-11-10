// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.x509;

import java.io.IOException;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.jce.provider.X509CRLObject;

// Referenced classes of package org.bouncycastle.x509:
//            X509Util

public class X509V2CRLGenerator
{
    private static class ExtCRLException extends CRLException
    {

        public Throwable getCause()
        {
            return cause;
        }

        Throwable cause;

        ExtCRLException(String s, Throwable throwable)
        {
            super(s);
            cause = throwable;
        }
    }


    public X509V2CRLGenerator()
    {
        tbsGen = new V2TBSCertListGenerator();
        extGenerator = new X509ExtensionsGenerator();
    }

    public void reset()
    {
        tbsGen = new V2TBSCertListGenerator();
        extGenerator.reset();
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

    public void setThisUpdate(Date date)
    {
        tbsGen.setThisUpdate(new Time(date));
    }

    public void setNextUpdate(Date date)
    {
        tbsGen.setNextUpdate(new Time(date));
    }

    public void addCRLEntry(BigInteger biginteger, Date date, int i)
    {
        tbsGen.addCRLEntry(new DERInteger(biginteger), new Time(date), i);
    }

    public void addCRLEntry(BigInteger biginteger, Date date, int i, Date date1)
    {
        tbsGen.addCRLEntry(new DERInteger(biginteger), new Time(date), i, new DERGeneralizedTime(date1));
    }

    public void addCRLEntry(BigInteger biginteger, Date date, X509Extensions x509extensions)
    {
        tbsGen.addCRLEntry(new DERInteger(biginteger), new Time(date), x509extensions);
    }

    public void addCRL(X509CRL x509crl)
        throws CRLException
    {
        Set set = x509crl.getRevokedCertificates();
        if(set != null)
        {
            for(Iterator iterator = set.iterator(); iterator.hasNext();)
            {
                X509CRLEntry x509crlentry = (X509CRLEntry)iterator.next();
                ASN1InputStream asn1inputstream = new ASN1InputStream(x509crlentry.getEncoded());
                try
                {
                    tbsGen.addCRLEntry(ASN1Sequence.getInstance(asn1inputstream.readObject()));
                }
                catch(IOException ioexception)
                {
                    throw new CRLException("exception processing encoding of CRL: " + ioexception.toString());
                }
            }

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

    public void addExtension(String s, boolean flag, DEREncodable derencodable)
    {
        addExtension(new DERObjectIdentifier(s), flag, derencodable);
    }

    public void addExtension(DERObjectIdentifier derobjectidentifier, boolean flag, DEREncodable derencodable)
    {
        extGenerator.addExtension(derobjectidentifier, flag, derencodable);
    }

    public void addExtension(String s, boolean flag, byte abyte0[])
    {
        addExtension(new DERObjectIdentifier(s), flag, abyte0);
    }

    public void addExtension(DERObjectIdentifier derobjectidentifier, boolean flag, byte abyte0[])
    {
        extGenerator.addExtension(derobjectidentifier, flag, abyte0);
    }

    /**
     * @deprecated Method generateX509CRL is deprecated
     */

    public X509CRL generateX509CRL(PrivateKey privatekey)
        throws SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509CRL(privatekey, "BC", null);
        NoSuchProviderException nosuchproviderexception;
        nosuchproviderexception;
        throw new SecurityException("BC provider not installed!");
    }

    /**
     * @deprecated Method generateX509CRL is deprecated
     */

    public X509CRL generateX509CRL(PrivateKey privatekey, SecureRandom securerandom)
        throws SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509CRL(privatekey, "BC", securerandom);
        NoSuchProviderException nosuchproviderexception;
        nosuchproviderexception;
        throw new SecurityException("BC provider not installed!");
    }

    /**
     * @deprecated Method generateX509CRL is deprecated
     */

    public X509CRL generateX509CRL(PrivateKey privatekey, String s)
        throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException
    {
        return generateX509CRL(privatekey, s, null);
    }

    /**
     * @deprecated Method generateX509CRL is deprecated
     */

    public X509CRL generateX509CRL(PrivateKey privatekey, String s, SecureRandom securerandom)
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

    public X509CRL generate(PrivateKey privatekey)
        throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        return generate(privatekey, (SecureRandom)null);
    }

    public X509CRL generate(PrivateKey privatekey, SecureRandom securerandom)
        throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        TBSCertList tbscertlist = generateCertList();
        byte abyte0[];
        try
        {
            abyte0 = X509Util.calculateSignature(sigOID, signatureAlgorithm, privatekey, securerandom, tbscertlist);
        }
        catch(IOException ioexception)
        {
            throw new ExtCRLException("cannot generate CRL encoding", ioexception);
        }
        return generateJcaObject(tbscertlist, abyte0);
    }

    public X509CRL generate(PrivateKey privatekey, String s)
        throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        return generate(privatekey, s, null);
    }

    public X509CRL generate(PrivateKey privatekey, String s, SecureRandom securerandom)
        throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException
    {
        TBSCertList tbscertlist = generateCertList();
        byte abyte0[];
        try
        {
            abyte0 = X509Util.calculateSignature(sigOID, signatureAlgorithm, s, privatekey, securerandom, tbscertlist);
        }
        catch(IOException ioexception)
        {
            throw new ExtCRLException("cannot generate CRL encoding", ioexception);
        }
        return generateJcaObject(tbscertlist, abyte0);
    }

    private TBSCertList generateCertList()
    {
        if(!extGenerator.isEmpty())
            tbsGen.setExtensions(extGenerator.generate());
        return tbsGen.generateTBSCertList();
    }

    private X509CRL generateJcaObject(TBSCertList tbscertlist, byte abyte0[])
        throws CRLException
    {
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        asn1encodablevector.add(tbscertlist);
        asn1encodablevector.add(sigAlgId);
        asn1encodablevector.add(new DERBitString(abyte0));
        return new X509CRLObject(new CertificateList(new DERSequence(asn1encodablevector)));
    }

    public Iterator getSignatureAlgNames()
    {
        return X509Util.getAlgNames();
    }

    private V2TBSCertListGenerator tbsGen;
    private DERObjectIdentifier sigOID;
    private AlgorithmIdentifier sigAlgId;
    private String signatureAlgorithm;
    private X509ExtensionsGenerator extGenerator;
}
