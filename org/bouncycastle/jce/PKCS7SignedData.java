// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce;

import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.pkcs.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.jce.provider.X509CRLObject;
import org.bouncycastle.jce.provider.X509CertificateObject;

// Referenced classes of package org.bouncycastle.jce:
//            X509Principal

/**
 * @deprecated Class PKCS7SignedData is deprecated
 */

public class PKCS7SignedData
    implements PKCSObjectIdentifiers
{

    public PKCS7SignedData(byte abyte0[])
        throws SecurityException, CRLException, InvalidKeyException, NoSuchProviderException, NoSuchAlgorithmException
    {
        this(abyte0, "BC");
    }

    public PKCS7SignedData(byte abyte0[], String s)
        throws SecurityException, CRLException, InvalidKeyException, NoSuchProviderException, NoSuchAlgorithmException
    {
        ASN1InputStream asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(abyte0));
        DERObject derobject;
        try
        {
            derobject = asn1inputstream.readObject();
        }
        catch(IOException ioexception)
        {
            throw new SecurityException("can't decode PKCS7SignedData object");
        }
        if(!(derobject instanceof ASN1Sequence))
            throw new SecurityException("Not a valid PKCS#7 object - not a sequence");
        ContentInfo contentinfo = ContentInfo.getInstance(derobject);
        if(!contentinfo.getContentType().equals(PKCSObjectIdentifiers.signedData))
            throw new SecurityException("Not a valid PKCS#7 signed-data object - wrong header " + contentinfo.getContentType().getId());
        SignedData signeddata = SignedData.getInstance(contentinfo.getContent());
        certs = new ArrayList();
        if(signeddata.getCertificates() != null)
        {
            for(Enumeration enumeration = ASN1Set.getInstance(signeddata.getCertificates()).getObjects(); enumeration.hasMoreElements();)
                try
                {
                    certs.add(new X509CertificateObject(X509CertificateStructure.getInstance(enumeration.nextElement())));
                }
                catch(CertificateParsingException certificateparsingexception)
                {
                    throw new SecurityException(certificateparsingexception.toString());
                }

        }
        crls = new ArrayList();
        if(signeddata.getCRLs() != null)
        {
            for(Enumeration enumeration1 = ASN1Set.getInstance(signeddata.getCRLs()).getObjects(); enumeration1.hasMoreElements(); crls.add(new X509CRLObject(CertificateList.getInstance(enumeration1.nextElement()))));
        }
        version = signeddata.getVersion().getValue().intValue();
        digestalgos = new HashSet();
        DERObjectIdentifier derobjectidentifier;
        for(Enumeration enumeration2 = signeddata.getDigestAlgorithms().getObjects(); enumeration2.hasMoreElements(); digestalgos.add(derobjectidentifier.getId()))
        {
            ASN1Sequence asn1sequence = (ASN1Sequence)enumeration2.nextElement();
            derobjectidentifier = (DERObjectIdentifier)asn1sequence.getObjectAt(0);
        }

        ASN1Set asn1set = signeddata.getSignerInfos();
        if(asn1set.size() != 1)
            throw new SecurityException("This PKCS#7 object has multiple SignerInfos - only one is supported at this time");
        SignerInfo signerinfo = SignerInfo.getInstance(asn1set.getObjectAt(0));
        signerversion = signerinfo.getVersion().getValue().intValue();
        IssuerAndSerialNumber issuerandserialnumber = signerinfo.getIssuerAndSerialNumber();
        BigInteger biginteger = issuerandserialnumber.getCertificateSerialNumber().getValue();
        X509Principal x509principal = new X509Principal(issuerandserialnumber.getName());
        Iterator iterator = certs.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            X509Certificate x509certificate = (X509Certificate)iterator.next();
            if(!biginteger.equals(x509certificate.getSerialNumber()) || !x509principal.equals(x509certificate.getIssuerDN()))
                continue;
            signCert = x509certificate;
            break;
        } while(true);
        if(signCert == null)
        {
            throw new SecurityException("Can't find signing certificate with serial " + biginteger.toString(16));
        } else
        {
            digestAlgorithm = signerinfo.getDigestAlgorithm().getObjectId().getId();
            digest = signerinfo.getEncryptedDigest().getOctets();
            digestEncryptionAlgorithm = signerinfo.getDigestEncryptionAlgorithm().getObjectId().getId();
            sig = Signature.getInstance(getDigestAlgorithm(), s);
            sig.initVerify(signCert.getPublicKey());
            return;
        }
    }

    public PKCS7SignedData(PrivateKey privatekey, Certificate acertificate[], String s)
        throws SecurityException, InvalidKeyException, NoSuchProviderException, NoSuchAlgorithmException
    {
        this(privatekey, acertificate, s, "BC");
    }

    public PKCS7SignedData(PrivateKey privatekey, Certificate acertificate[], String s, String s1)
        throws SecurityException, InvalidKeyException, NoSuchProviderException, NoSuchAlgorithmException
    {
        this(privatekey, acertificate, null, s, s1);
    }

    public PKCS7SignedData(PrivateKey privatekey, Certificate acertificate[], CRL acrl[], String s, String s1)
        throws SecurityException, InvalidKeyException, NoSuchProviderException, NoSuchAlgorithmException
    {
        privKey = privatekey;
        if(s.equals("MD5"))
            digestAlgorithm = "1.2.840.113549.2.5";
        else
        if(s.equals("MD2"))
            digestAlgorithm = "1.2.840.113549.2.2";
        else
        if(s.equals("SHA"))
            digestAlgorithm = "1.3.14.3.2.26";
        else
        if(s.equals("SHA1"))
            digestAlgorithm = "1.3.14.3.2.26";
        else
            throw new NoSuchAlgorithmException("Unknown Hash Algorithm " + s);
        version = signerversion = 1;
        certs = new ArrayList();
        crls = new ArrayList();
        digestalgos = new HashSet();
        digestalgos.add(digestAlgorithm);
        signCert = (X509Certificate)acertificate[0];
        for(int i = 0; i < acertificate.length; i++)
            certs.add(acertificate[i]);

        if(acrl != null)
        {
            for(int j = 0; j < acrl.length; j++)
                crls.add(acrl[j]);

        }
        digestEncryptionAlgorithm = privatekey.getAlgorithm();
        if(digestEncryptionAlgorithm.equals("RSA"))
            digestEncryptionAlgorithm = "1.2.840.113549.1.1.1";
        else
        if(digestEncryptionAlgorithm.equals("DSA"))
            digestEncryptionAlgorithm = "1.2.840.10040.4.1";
        else
            throw new NoSuchAlgorithmException("Unknown Key Algorithm " + digestEncryptionAlgorithm);
        sig = Signature.getInstance(getDigestAlgorithm(), s1);
        sig.initSign(privatekey);
    }

    public String getDigestAlgorithm()
    {
        String s = digestAlgorithm;
        String s1 = digestEncryptionAlgorithm;
        if(digestAlgorithm.equals("1.2.840.113549.2.5"))
            s = "MD5";
        else
        if(digestAlgorithm.equals("1.2.840.113549.2.2"))
            s = "MD2";
        else
        if(digestAlgorithm.equals("1.3.14.3.2.26"))
            s = "SHA1";
        if(digestEncryptionAlgorithm.equals("1.2.840.113549.1.1.1"))
            s1 = "RSA";
        else
        if(digestEncryptionAlgorithm.equals("1.2.840.10040.4.1"))
            s1 = "DSA";
        return s + "with" + s1;
    }

    public void reset()
    {
        try
        {
            if(privKey == null)
                sig.initVerify(signCert.getPublicKey());
            else
                sig.initSign(privKey);
        }
        catch(Exception exception)
        {
            throw new RuntimeException(exception.toString());
        }
    }

    public Certificate[] getCertificates()
    {
        return (X509Certificate[])certs.toArray(new X509Certificate[certs.size()]);
    }

    public Collection getCRLs()
    {
        return crls;
    }

    public X509Certificate getSigningCertificate()
    {
        return signCert;
    }

    public int getVersion()
    {
        return version;
    }

    public int getSigningInfoVersion()
    {
        return signerversion;
    }

    public void update(byte byte0)
        throws SignatureException
    {
        sig.update(byte0);
    }

    public void update(byte abyte0[], int i, int j)
        throws SignatureException
    {
        sig.update(abyte0, i, j);
    }

    public boolean verify()
        throws SignatureException
    {
        return sig.verify(digest);
    }

    private DERObject getIssuer(byte abyte0[])
    {
        ASN1Sequence asn1sequence;
        ASN1InputStream asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(abyte0));
        asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
        return (DERObject)asn1sequence.getObjectAt((asn1sequence.getObjectAt(0) instanceof DERTaggedObject) ? 3 : 2);
        IOException ioexception;
        ioexception;
        throw new Error("IOException reading from ByteArray: " + ioexception);
    }

    public byte[] getEncoded()
    {
        ByteArrayOutputStream bytearrayoutputstream;
        digest = sig.sign();
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        AlgorithmIdentifier algorithmidentifier;
        for(Iterator iterator = digestalgos.iterator(); iterator.hasNext(); asn1encodablevector.add(algorithmidentifier))
            algorithmidentifier = new AlgorithmIdentifier(new DERObjectIdentifier((String)iterator.next()), null);

        DERSet derset = new DERSet(asn1encodablevector);
        DERSequence dersequence = new DERSequence(new DERObjectIdentifier("1.2.840.113549.1.7.1"));
        asn1encodablevector = new ASN1EncodableVector();
        ASN1InputStream asn1inputstream;
        for(Iterator iterator1 = certs.iterator(); iterator1.hasNext(); asn1encodablevector.add(asn1inputstream.readObject()))
            asn1inputstream = new ASN1InputStream(new ByteArrayInputStream(((X509Certificate)iterator1.next()).getEncoded()));

        DERSet derset1 = new DERSet(asn1encodablevector);
        ASN1EncodableVector asn1encodablevector2 = new ASN1EncodableVector();
        asn1encodablevector2.add(new DERInteger(signerversion));
        IssuerAndSerialNumber issuerandserialnumber = new IssuerAndSerialNumber(new X509Name((ASN1Sequence)getIssuer(signCert.getTBSCertificate())), new DERInteger(signCert.getSerialNumber()));
        asn1encodablevector2.add(issuerandserialnumber);
        asn1encodablevector2.add(new AlgorithmIdentifier(new DERObjectIdentifier(digestAlgorithm), new DERNull()));
        asn1encodablevector2.add(new AlgorithmIdentifier(new DERObjectIdentifier(digestEncryptionAlgorithm), new DERNull()));
        asn1encodablevector2.add(new DEROctetString(digest));
        ASN1EncodableVector asn1encodablevector3 = new ASN1EncodableVector();
        asn1encodablevector3.add(new DERInteger(version));
        asn1encodablevector3.add(derset);
        asn1encodablevector3.add(dersequence);
        asn1encodablevector3.add(new DERTaggedObject(false, 0, derset1));
        if(crls.size() > 0)
        {
            ASN1EncodableVector asn1encodablevector1 = new ASN1EncodableVector();
            ASN1InputStream asn1inputstream1;
            for(Iterator iterator2 = crls.iterator(); iterator2.hasNext(); asn1encodablevector1.add(asn1inputstream1.readObject()))
                asn1inputstream1 = new ASN1InputStream(new ByteArrayInputStream(((X509CRL)iterator2.next()).getEncoded()));

            DERSet derset2 = new DERSet(asn1encodablevector1);
            asn1encodablevector3.add(new DERTaggedObject(false, 1, derset2));
        }
        asn1encodablevector3.add(new DERSet(new DERSequence(asn1encodablevector2)));
        ASN1EncodableVector asn1encodablevector4 = new ASN1EncodableVector();
        asn1encodablevector4.add(new DERObjectIdentifier("1.2.840.113549.1.7.2"));
        asn1encodablevector4.add(new DERTaggedObject(0, new DERSequence(asn1encodablevector3)));
        bytearrayoutputstream = new ByteArrayOutputStream();
        DEROutputStream deroutputstream = new DEROutputStream(bytearrayoutputstream);
        deroutputstream.writeObject(new DERSequence(asn1encodablevector4));
        deroutputstream.close();
        return bytearrayoutputstream.toByteArray();
        Exception exception;
        exception;
        throw new RuntimeException(exception.toString());
    }

    private int version;
    private int signerversion;
    private Set digestalgos;
    private Collection certs;
    private Collection crls;
    private X509Certificate signCert;
    private byte digest[];
    private String digestAlgorithm;
    private String digestEncryptionAlgorithm;
    private Signature sig;
    private transient PrivateKey privKey;
    private final String ID_PKCS7_DATA = "1.2.840.113549.1.7.1";
    private final String ID_PKCS7_SIGNED_DATA = "1.2.840.113549.1.7.2";
    private final String ID_MD5 = "1.2.840.113549.2.5";
    private final String ID_MD2 = "1.2.840.113549.2.2";
    private final String ID_SHA1 = "1.3.14.3.2.26";
    private final String ID_RSA = "1.2.840.113549.1.1.1";
    private final String ID_DSA = "1.2.840.10040.4.1";
}
