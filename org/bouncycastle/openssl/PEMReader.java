// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.openssl;

import java.io.*;
import java.security.*;
import java.security.cert.*;
import java.security.spec.*;
import java.util.StringTokenizer;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.sec.ECPrivateKeyStructure;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jce.ECNamedCurveTable;
import org.bouncycastle.jce.PKCS10CertificationRequest;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
import org.bouncycastle.util.encoders.Base64;
import org.bouncycastle.util.encoders.Hex;
import org.bouncycastle.x509.X509AttributeCertificate;
import org.bouncycastle.x509.X509V2AttributeCertificate;

// Referenced classes of package org.bouncycastle.openssl:
//            PasswordFinder, PEMUtilities

public class PEMReader extends BufferedReader
{

    public PEMReader(Reader reader)
    {
        this(reader, null, "BC");
    }

    public PEMReader(Reader reader, PasswordFinder passwordfinder)
    {
        this(reader, passwordfinder, "BC");
    }

    public PEMReader(Reader reader, PasswordFinder passwordfinder, String s)
    {
        super(reader);
        pFinder = passwordfinder;
        provider = s;
    }

    public Object readObject()
        throws IOException
    {
_L2:
        String s;
        if((s = readLine()) == null)
            break; /* Loop/switch isn't completed */
        if(s.indexOf("-----BEGIN PUBLIC KEY") != -1)
            return readPublicKey("-----END PUBLIC KEY");
        if(s.indexOf("-----BEGIN RSA PUBLIC KEY") != -1)
            return readRSAPublicKey("-----END RSA PUBLIC KEY");
        if(s.indexOf("-----BEGIN CERTIFICATE REQUEST") != -1)
            return readCertificateRequest("-----END CERTIFICATE REQUEST");
        if(s.indexOf("-----BEGIN NEW CERTIFICATE REQUEST") != -1)
            return readCertificateRequest("-----END NEW CERTIFICATE REQUEST");
        if(s.indexOf("-----BEGIN CERTIFICATE") != -1)
            return readCertificate("-----END CERTIFICATE");
        if(s.indexOf("-----BEGIN PKCS7") != -1)
            return readPKCS7("-----END PKCS7");
        if(s.indexOf("-----BEGIN X509 CERTIFICATE") != -1)
            return readCertificate("-----END X509 CERTIFICATE");
        if(s.indexOf("-----BEGIN X509 CRL") != -1)
            return readCRL("-----END X509 CRL");
        if(s.indexOf("-----BEGIN ATTRIBUTE CERTIFICATE") != -1)
            return readAttributeCertificate("-----END ATTRIBUTE CERTIFICATE");
        if(s.indexOf("-----BEGIN RSA PRIVATE KEY") == -1)
            break MISSING_BLOCK_LABEL_212;
        return readKeyPair("RSA", "-----END RSA PRIVATE KEY");
        Exception exception;
        exception;
        throw new IOException("problem creating RSA private key: " + exception.toString());
        if(s.indexOf("-----BEGIN DSA PRIVATE KEY") == -1)
            break MISSING_BLOCK_LABEL_262;
        return readKeyPair("DSA", "-----END DSA PRIVATE KEY");
        exception;
        throw new IOException("problem creating DSA private key: " + exception.toString());
        if(s.indexOf("-----BEGIN EC PARAMETERS-----") != -1)
            return readECParameters("-----END EC PARAMETERS-----");
        if(s.indexOf("-----BEGIN EC PRIVATE KEY-----") != -1)
            return readECPrivateKey("-----END EC PRIVATE KEY-----");
        if(true) goto _L2; else goto _L1
_L1:
        return null;
    }

    private byte[] readBytes(String s)
        throws IOException
    {
        StringBuffer stringbuffer = new StringBuffer();
        String s1;
        for(; (s1 = readLine()) != null && s1.indexOf(s) == -1; stringbuffer.append(s1.trim()));
        if(s1 == null)
            throw new IOException(s + " not found");
        else
            return Base64.decode(stringbuffer.toString());
    }

    private PublicKey readRSAPublicKey(String s)
        throws IOException
    {
        RSAPublicKeySpec rsapublickeyspec;
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(readBytes(s));
        ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
        org.bouncycastle.asn1.DERObject derobject = asn1inputstream.readObject();
        ASN1Sequence asn1sequence = (ASN1Sequence)derobject;
        RSAPublicKeyStructure rsapublickeystructure = new RSAPublicKeyStructure(asn1sequence);
        rsapublickeyspec = new RSAPublicKeySpec(rsapublickeystructure.getModulus(), rsapublickeystructure.getPublicExponent());
        KeyFactory keyfactory = KeyFactory.getInstance("RSA", provider);
        return keyfactory.generatePublic(rsapublickeyspec);
        Object obj;
        obj;
        throw new IOException("can't find provider " + provider);
        obj;
        throw new IOException("problem extracting key: " + ((Exception) (obj)).toString());
    }

    private PublicKey readPublicKey(String s)
        throws IOException
    {
        X509EncodedKeySpec x509encodedkeyspec;
        String as[];
        int i;
        x509encodedkeyspec = new X509EncodedKeySpec(readBytes(s));
        as = (new String[] {
            "DSA", "RSA"
        });
        i = 0;
_L3:
        if(i >= as.length) goto _L2; else goto _L1
_L1:
        PublicKey publickey;
        KeyFactory keyfactory = KeyFactory.getInstance(as[i], provider);
        publickey = keyfactory.generatePublic(x509encodedkeyspec);
        return publickey;
        Object obj;
        obj;
        continue; /* Loop/switch isn't completed */
        obj;
        continue; /* Loop/switch isn't completed */
        obj;
        throw new RuntimeException("can't find provider " + provider);
        i++;
          goto _L3
_L2:
        return null;
    }

    private X509Certificate readCertificate(String s)
        throws IOException
    {
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(readBytes(s));
        CertificateFactory certificatefactory = CertificateFactory.getInstance("X.509", provider);
        return (X509Certificate)certificatefactory.generateCertificate(bytearrayinputstream);
        Exception exception;
        exception;
        throw new IOException("problem parsing cert: " + exception.toString());
    }

    private X509CRL readCRL(String s)
        throws IOException
    {
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(readBytes(s));
        CertificateFactory certificatefactory = CertificateFactory.getInstance("X.509", provider);
        return (X509CRL)certificatefactory.generateCRL(bytearrayinputstream);
        Exception exception;
        exception;
        throw new IOException("problem parsing cert: " + exception.toString());
    }

    private PKCS10CertificationRequest readCertificateRequest(String s)
        throws IOException
    {
        return new PKCS10CertificationRequest(readBytes(s));
        Exception exception;
        exception;
        throw new IOException("problem parsing cert: " + exception.toString());
    }

    private X509AttributeCertificate readAttributeCertificate(String s)
        throws IOException
    {
        return new X509V2AttributeCertificate(readBytes(s));
    }

    private ContentInfo readPKCS7(String s)
        throws IOException
    {
        ByteArrayInputStream bytearrayinputstream;
        StringBuffer stringbuffer = new StringBuffer();
        ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
        String s1;
        for(; (s1 = readLine()) != null && s1.indexOf(s) == -1; stringbuffer.delete(0, (stringbuffer.length() / 4) * 4))
        {
            s1 = s1.trim();
            stringbuffer.append(s1.trim());
            Base64.decode(stringbuffer.substring(0, (stringbuffer.length() / 4) * 4), bytearrayoutputstream);
        }

        if(stringbuffer.length() != 0)
            throw new RuntimeException("base64 data appears to be truncated");
        if(s1 == null)
            throw new IOException(s + " not found");
        bytearrayinputstream = new ByteArrayInputStream(bytearrayoutputstream.toByteArray());
        ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
        return ContentInfo.getInstance(asn1inputstream.readObject());
        Exception exception;
        exception;
        throw new IOException("problem parsing PKCS7 object: " + exception.toString());
    }

    private KeyPair readKeyPair(String s, String s1)
        throws Exception
    {
        boolean flag = false;
        Object obj = null;
        String s3 = null;
        StringBuffer stringbuffer = new StringBuffer();
        do
        {
            String s2;
            if((s2 = readLine()) == null)
                break;
            if(s2.startsWith("Proc-Type: 4,ENCRYPTED"))
            {
                flag = true;
                continue;
            }
            if(s2.startsWith("DEK-Info:"))
            {
                s3 = s2.substring(10);
                continue;
            }
            if(s2.indexOf(s1) != -1)
                break;
            stringbuffer.append(s2.trim());
        } while(true);
        byte abyte0[] = Base64.decode(stringbuffer.toString());
        if(flag)
        {
            if(pFinder == null)
                throw new IOException("No password finder specified, but a password is required");
            char ac[] = pFinder.getPassword();
            if(ac == null)
                throw new IOException("Password is null, but a password is required");
            StringTokenizer stringtokenizer = new StringTokenizer(s3, ",");
            String s4 = stringtokenizer.nextToken();
            byte abyte1[] = Hex.decode(stringtokenizer.nextToken());
            abyte0 = PEMUtilities.crypt(false, provider, abyte0, ac, s4, abyte1);
        }
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
        ASN1InputStream asn1inputstream = new ASN1InputStream(bytearrayinputstream);
        ASN1Sequence asn1sequence = (ASN1Sequence)asn1inputstream.readObject();
        Object obj1;
        Object obj2;
        if(s.equals("RSA"))
        {
            DERInteger derinteger = (DERInteger)asn1sequence.getObjectAt(1);
            DERInteger derinteger2 = (DERInteger)asn1sequence.getObjectAt(2);
            DERInteger derinteger4 = (DERInteger)asn1sequence.getObjectAt(3);
            DERInteger derinteger6 = (DERInteger)asn1sequence.getObjectAt(4);
            DERInteger derinteger8 = (DERInteger)asn1sequence.getObjectAt(5);
            DERInteger derinteger10 = (DERInteger)asn1sequence.getObjectAt(6);
            DERInteger derinteger11 = (DERInteger)asn1sequence.getObjectAt(7);
            DERInteger derinteger12 = (DERInteger)asn1sequence.getObjectAt(8);
            obj1 = new RSAPublicKeySpec(derinteger.getValue(), derinteger2.getValue());
            obj2 = new RSAPrivateCrtKeySpec(derinteger.getValue(), derinteger2.getValue(), derinteger4.getValue(), derinteger6.getValue(), derinteger8.getValue(), derinteger10.getValue(), derinteger11.getValue(), derinteger12.getValue());
        } else
        {
            DERInteger derinteger1 = (DERInteger)asn1sequence.getObjectAt(1);
            DERInteger derinteger3 = (DERInteger)asn1sequence.getObjectAt(2);
            DERInteger derinteger5 = (DERInteger)asn1sequence.getObjectAt(3);
            DERInteger derinteger7 = (DERInteger)asn1sequence.getObjectAt(4);
            DERInteger derinteger9 = (DERInteger)asn1sequence.getObjectAt(5);
            obj2 = new DSAPrivateKeySpec(derinteger9.getValue(), derinteger1.getValue(), derinteger3.getValue(), derinteger5.getValue());
            obj1 = new DSAPublicKeySpec(derinteger7.getValue(), derinteger1.getValue(), derinteger3.getValue(), derinteger5.getValue());
        }
        KeyFactory keyfactory = KeyFactory.getInstance(s, provider);
        return new KeyPair(keyfactory.generatePublic(((java.security.spec.KeySpec) (obj1))), keyfactory.generatePrivate(((java.security.spec.KeySpec) (obj2))));
    }

    private ECNamedCurveParameterSpec readECParameters(String s)
        throws IOException
    {
        DERObjectIdentifier derobjectidentifier = (DERObjectIdentifier)ASN1Object.fromByteArray(readBytes(s));
        return ECNamedCurveTable.getParameterSpec(derobjectidentifier.getId());
    }

    private KeyPair readECPrivateKey(String s)
        throws IOException
    {
        PKCS8EncodedKeySpec pkcs8encodedkeyspec;
        X509EncodedKeySpec x509encodedkeyspec;
        KeyFactory keyfactory;
        ECPrivateKeyStructure ecprivatekeystructure = new ECPrivateKeyStructure((ASN1Sequence)ASN1Object.fromByteArray(readBytes(s)));
        AlgorithmIdentifier algorithmidentifier = new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, ecprivatekeystructure.getParameters());
        PrivateKeyInfo privatekeyinfo = new PrivateKeyInfo(algorithmidentifier, ecprivatekeystructure.getDERObject());
        SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo(algorithmidentifier, ecprivatekeystructure.getPublicKey().getBytes());
        pkcs8encodedkeyspec = new PKCS8EncodedKeySpec(privatekeyinfo.getEncoded());
        x509encodedkeyspec = new X509EncodedKeySpec(subjectpublickeyinfo.getEncoded());
        keyfactory = KeyFactory.getInstance("ECDSA", provider);
        return new KeyPair(keyfactory.generatePublic(x509encodedkeyspec), keyfactory.generatePrivate(pkcs8encodedkeyspec));
        Object obj;
        obj;
        throw new IOException("wrong ASN.1 object found in stream");
        obj;
        throw new IOException("problem parsing EC private key: " + obj);
    }

    private final PasswordFinder pFinder;
    private final String provider;
}
