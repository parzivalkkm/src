// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.openssl;

import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.security.interfaces.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKeyStructure;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DSAParameter;
import org.bouncycastle.jce.PKCS10CertificationRequest;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.Base64;
import org.bouncycastle.util.encoders.Hex;
import org.bouncycastle.x509.X509AttributeCertificate;
import org.bouncycastle.x509.X509V2AttributeCertificate;

// Referenced classes of package org.bouncycastle.openssl:
//            PEMUtilities

public class PEMWriter extends BufferedWriter
{

    public PEMWriter(Writer writer)
    {
        this(writer, "BC");
    }

    public PEMWriter(Writer writer, String s)
    {
        super(writer);
        provider = s;
    }

    private void writeHexEncoded(byte abyte0[])
        throws IOException
    {
        abyte0 = Hex.encode(abyte0);
        for(int i = 0; i != abyte0.length; i++)
            write((char)abyte0[i]);

    }

    private void writeEncoded(byte abyte0[])
        throws IOException
    {
        char ac[] = new char[64];
        abyte0 = Base64.encode(abyte0);
        for(int i = 0; i < abyte0.length; i += ac.length)
        {
            int j;
            for(j = 0; j != ac.length && i + j < abyte0.length; j++)
                ac[j] = (char)abyte0[i + j];

            write(ac, 0, j);
            newLine();
        }

    }

    public void writeObject(Object obj)
        throws IOException
    {
        String s;
        byte abyte0[];
        if(obj instanceof X509Certificate)
        {
            s = "CERTIFICATE";
            try
            {
                abyte0 = ((X509Certificate)obj).getEncoded();
            }
            catch(CertificateEncodingException certificateencodingexception)
            {
                throw new IOException("Cannot encode object: " + certificateencodingexception.toString());
            }
        } else
        if(obj instanceof X509CRL)
        {
            s = "X509 CRL";
            try
            {
                abyte0 = ((X509CRL)obj).getEncoded();
            }
            catch(CRLException crlexception)
            {
                throw new IOException("Cannot encode object: " + crlexception.toString());
            }
        } else
        {
            if(obj instanceof KeyPair)
            {
                writeObject(((KeyPair)obj).getPrivate());
                return;
            }
            if(obj instanceof PrivateKey)
            {
                PrivateKeyInfo privatekeyinfo = new PrivateKeyInfo((ASN1Sequence)ASN1Object.fromByteArray(((Key)obj).getEncoded()));
                if(obj instanceof RSAPrivateKey)
                {
                    s = "RSA PRIVATE KEY";
                    abyte0 = privatekeyinfo.getPrivateKey().getEncoded();
                } else
                if(obj instanceof DSAPrivateKey)
                {
                    s = "DSA PRIVATE KEY";
                    DSAParameter dsaparameter = DSAParameter.getInstance(privatekeyinfo.getAlgorithmId().getParameters());
                    ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
                    asn1encodablevector.add(new DERInteger(0));
                    asn1encodablevector.add(new DERInteger(dsaparameter.getP()));
                    asn1encodablevector.add(new DERInteger(dsaparameter.getQ()));
                    asn1encodablevector.add(new DERInteger(dsaparameter.getG()));
                    BigInteger biginteger = ((DSAPrivateKey)obj).getX();
                    BigInteger biginteger1 = dsaparameter.getG().modPow(biginteger, dsaparameter.getP());
                    asn1encodablevector.add(new DERInteger(biginteger1));
                    asn1encodablevector.add(new DERInteger(biginteger));
                    abyte0 = (new DERSequence(asn1encodablevector)).getEncoded();
                } else
                {
                    throw new IOException("Cannot identify private key");
                }
            } else
            if(obj instanceof PublicKey)
            {
                s = "PUBLIC KEY";
                abyte0 = ((PublicKey)obj).getEncoded();
            } else
            if(obj instanceof X509AttributeCertificate)
            {
                s = "ATTRIBUTE CERTIFICATE";
                abyte0 = ((X509V2AttributeCertificate)obj).getEncoded();
            } else
            if(obj instanceof PKCS10CertificationRequest)
            {
                s = "CERTIFICATE REQUEST";
                abyte0 = ((PKCS10CertificationRequest)obj).getEncoded();
            } else
            if(obj instanceof ContentInfo)
            {
                s = "PKCS7";
                abyte0 = ((ContentInfo)obj).getEncoded();
            } else
            {
                throw new IOException("unknown object passed - can't encode.");
            }
        }
        writeHeader(s);
        writeEncoded(abyte0);
        writeFooter(s);
    }

    public void writeObject(Object obj, String s, char ac[], SecureRandom securerandom)
        throws IOException
    {
        if(obj instanceof KeyPair)
        {
            writeObject(((KeyPair)obj).getPrivate());
            return;
        }
        String s1 = null;
        byte abyte0[] = null;
        if(obj instanceof RSAPrivateCrtKey)
        {
            s1 = "RSA PRIVATE KEY";
            RSAPrivateCrtKey rsaprivatecrtkey = (RSAPrivateCrtKey)obj;
            RSAPrivateKeyStructure rsaprivatekeystructure = new RSAPrivateKeyStructure(rsaprivatecrtkey.getModulus(), rsaprivatecrtkey.getPublicExponent(), rsaprivatecrtkey.getPrivateExponent(), rsaprivatecrtkey.getPrimeP(), rsaprivatecrtkey.getPrimeQ(), rsaprivatecrtkey.getPrimeExponentP(), rsaprivatecrtkey.getPrimeExponentQ(), rsaprivatecrtkey.getCrtCoefficient());
            abyte0 = rsaprivatekeystructure.getEncoded();
        } else
        if(obj instanceof DSAPrivateKey)
        {
            s1 = "DSA PRIVATE KEY";
            DSAPrivateKey dsaprivatekey = (DSAPrivateKey)obj;
            DSAParams dsaparams = dsaprivatekey.getParams();
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            asn1encodablevector.add(new DERInteger(0));
            asn1encodablevector.add(new DERInteger(dsaparams.getP()));
            asn1encodablevector.add(new DERInteger(dsaparams.getQ()));
            asn1encodablevector.add(new DERInteger(dsaparams.getG()));
            BigInteger biginteger = dsaprivatekey.getX();
            BigInteger biginteger1 = dsaparams.getG().modPow(biginteger, dsaparams.getP());
            asn1encodablevector.add(new DERInteger(biginteger1));
            asn1encodablevector.add(new DERInteger(biginteger));
            abyte0 = (new DERSequence(asn1encodablevector)).getEncoded();
        }
        if(s1 == null || abyte0 == null)
            throw new IllegalArgumentException("Object type not supported: " + obj.getClass().getName());
        String s2 = Strings.toUpperCase(s);
        if(s2.equals("DESEDE"))
            s2 = "DES-EDE3-CBC";
        byte byte0 = ((byte)(s2.startsWith("AES-") ? 16 : 8));
        byte abyte1[] = new byte[byte0];
        securerandom.nextBytes(abyte1);
        byte abyte2[] = PEMUtilities.crypt(true, provider, abyte0, ac, s2, abyte1);
        writeHeader(s1);
        write("Proc-Type: 4,ENCRYPTED");
        newLine();
        write("DEK-Info: " + s2 + ",");
        writeHexEncoded(abyte1);
        newLine();
        newLine();
        writeEncoded(abyte2);
        writeFooter(s1);
    }

    private void writeHeader(String s)
        throws IOException
    {
        write("-----BEGIN " + s + "-----");
        newLine();
    }

    private void writeFooter(String s)
        throws IOException
    {
        write("-----END " + s + "-----");
        newLine();
    }

    private String provider;
}
