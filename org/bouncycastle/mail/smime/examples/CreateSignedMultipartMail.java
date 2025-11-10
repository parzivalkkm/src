// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.*;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.internet.*;
import org.bouncycastle.asn1.*;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import org.bouncycastle.asn1.smime.*;
import org.bouncycastle.asn1.x509.*;
import org.bouncycastle.mail.smime.SMIMESignedGenerator;
import org.bouncycastle.x509.X509V3CertificateGenerator;

public class CreateSignedMultipartMail
{

    public CreateSignedMultipartMail()
    {
    }

    static AuthorityKeyIdentifier createAuthorityKeyId(PublicKey publickey)
        throws IOException
    {
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(publickey.getEncoded());
        SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo((ASN1Sequence)(new ASN1InputStream(bytearrayinputstream)).readObject());
        return new AuthorityKeyIdentifier(subjectpublickeyinfo);
    }

    static SubjectKeyIdentifier createSubjectKeyId(PublicKey publickey)
        throws IOException
    {
        ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(publickey.getEncoded());
        SubjectPublicKeyInfo subjectpublickeyinfo = new SubjectPublicKeyInfo((ASN1Sequence)(new ASN1InputStream(bytearrayinputstream)).readObject());
        return new SubjectKeyIdentifier(subjectpublickeyinfo);
    }

    static X509Certificate makeCertificate(KeyPair keypair, String s, KeyPair keypair1, String s1)
        throws GeneralSecurityException, IOException
    {
        X509Name x509name = new X509Name(s);
        PublicKey publickey = keypair.getPublic();
        java.security.PrivateKey privatekey = keypair1.getPrivate();
        PublicKey publickey1 = keypair1.getPublic();
        X509V3CertificateGenerator x509v3certificategenerator = new X509V3CertificateGenerator();
        x509v3certificategenerator.setSerialNumber(BigInteger.valueOf(serialNo++));
        x509v3certificategenerator.setIssuerDN(new X509Name(s1));
        x509v3certificategenerator.setNotBefore(new Date(System.currentTimeMillis()));
        x509v3certificategenerator.setNotAfter(new Date(System.currentTimeMillis() + 0x202fbf000L));
        x509v3certificategenerator.setSubjectDN(new X509Name(s));
        x509v3certificategenerator.setPublicKey(publickey);
        x509v3certificategenerator.setSignatureAlgorithm("MD5WithRSAEncryption");
        x509v3certificategenerator.addExtension(X509Extensions.SubjectKeyIdentifier, false, createSubjectKeyId(publickey));
        x509v3certificategenerator.addExtension(X509Extensions.AuthorityKeyIdentifier, false, createAuthorityKeyId(publickey1));
        return x509v3certificategenerator.generateX509Certificate(privatekey);
    }

    public static void main(String args[])
        throws Exception
    {
        KeyPairGenerator keypairgenerator = KeyPairGenerator.getInstance("RSA", "BC");
        keypairgenerator.initialize(1024, new SecureRandom());
        String s = "O=Bouncy Castle, C=AU";
        KeyPair keypair = keypairgenerator.generateKeyPair();
        X509Certificate x509certificate = makeCertificate(keypair, s, keypair, s);
        String s1 = "CN=Eric H. Echidna, E=eric@bouncycastle.org, O=Bouncy Castle, C=AU";
        KeyPair keypair1 = keypairgenerator.generateKeyPair();
        X509Certificate x509certificate1 = makeCertificate(keypair1, s1, keypair, s);
        ArrayList arraylist = new ArrayList();
        arraylist.add(x509certificate1);
        arraylist.add(x509certificate);
        CertStore certstore = CertStore.getInstance("Collection", new CollectionCertStoreParameters(arraylist), "BC");
        ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
        SMIMECapabilityVector smimecapabilityvector = new SMIMECapabilityVector();
        smimecapabilityvector.addCapability(SMIMECapability.dES_EDE3_CBC);
        smimecapabilityvector.addCapability(SMIMECapability.rC2_CBC, 128);
        smimecapabilityvector.addCapability(SMIMECapability.dES_CBC);
        asn1encodablevector.add(new SMIMECapabilitiesAttribute(smimecapabilityvector));
        IssuerAndSerialNumber issuerandserialnumber = new IssuerAndSerialNumber(new X509Name(s), x509certificate1.getSerialNumber());
        asn1encodablevector.add(new SMIMEEncryptionKeyPreferenceAttribute(issuerandserialnumber));
        SMIMESignedGenerator smimesignedgenerator = new SMIMESignedGenerator();
        smimesignedgenerator.addSigner(keypair1.getPrivate(), x509certificate1, SMIMESignedGenerator.DIGEST_SHA1, new AttributeTable(asn1encodablevector), null);
        smimesignedgenerator.addCertificatesAndCRLs(certstore);
        MimeBodyPart mimebodypart = new MimeBodyPart();
        mimebodypart.setText("Hello part 1!");
        MimeBodyPart mimebodypart1 = new MimeBodyPart();
        mimebodypart1.setText("Hello part 2!");
        MimeMultipart mimemultipart = new MimeMultipart();
        mimemultipart.addBodyPart(mimebodypart);
        mimemultipart.addBodyPart(mimebodypart1);
        MimeBodyPart mimebodypart2 = new MimeBodyPart();
        mimebodypart2.setContent(mimemultipart);
        MimeMultipart mimemultipart1 = smimesignedgenerator.generate(mimebodypart2, "BC");
        java.util.Properties properties = System.getProperties();
        Session session = Session.getDefaultInstance(properties, null);
        InternetAddress internetaddress = new InternetAddress("\"Eric H. Echidna\"<eric@bouncycastle.org>");
        InternetAddress internetaddress1 = new InternetAddress("example@bouncycastle.org");
        MimeMessage mimemessage = new MimeMessage(session);
        mimemessage.setFrom(internetaddress);
        mimemessage.setRecipient(javax.mail.Message.RecipientType.TO, internetaddress1);
        mimemessage.setSubject("example signed message");
        mimemessage.setContent(mimemultipart1, mimemultipart1.getContentType());
        mimemessage.saveChanges();
        mimemessage.writeTo(new FileOutputStream("signed.message"));
    }

    static int serialNo = 1;

}
