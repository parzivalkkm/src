// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.*;
import java.security.*;
import java.security.cert.*;
import java.util.*;
import javax.activation.CommandMap;
import javax.activation.MailcapCommandMap;
import javax.mail.*;
import javax.mail.internet.*;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.IssuerAndSerialNumber;
import org.bouncycastle.asn1.smime.*;
import org.bouncycastle.asn1.x509.X509Name;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.mail.smime.*;
import org.bouncycastle.util.Strings;

public class SendSignedAndEncryptedMail
{

    public SendSignedAndEncryptedMail()
    {
    }

    public static void main(String args[])
    {
        if(args.length != 5)
        {
            System.err.println("usage: SendSignedAndEncryptedMail <pkcs12Keystore> <password> <keyalias> <smtp server> <email address>");
            System.exit(0);
        }
        try
        {
            MailcapCommandMap mailcapcommandmap = (MailcapCommandMap)CommandMap.getDefaultCommandMap();
            mailcapcommandmap.addMailcap("application/pkcs7-signature;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.pkcs7_signature");
            mailcapcommandmap.addMailcap("application/pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.pkcs7_mime");
            mailcapcommandmap.addMailcap("application/x-pkcs7-signature;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.x_pkcs7_signature");
            mailcapcommandmap.addMailcap("application/x-pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.x_pkcs7_mime");
            mailcapcommandmap.addMailcap("multipart/signed;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.multipart_signed");
            CommandMap.setDefaultCommandMap(mailcapcommandmap);
            Security.addProvider(new BouncyCastleProvider());
            KeyStore keystore = KeyStore.getInstance("PKCS12", "BC");
            keystore.load(new FileInputStream(args[0]), args[1].toCharArray());
            java.security.cert.Certificate acertificate[] = keystore.getCertificateChain(args[2]);
            PrivateKey privatekey = (PrivateKey)keystore.getKey(args[2], args[1].toCharArray());
            if(privatekey == null)
                throw new Exception("cannot find private key for alias: " + args[2]);
            Properties properties = System.getProperties();
            properties.put("mail.smtp.host", args[3]);
            Session session = Session.getDefaultInstance(properties, null);
            MimeMessage mimemessage = new MimeMessage(session);
            mimemessage.setFrom(new InternetAddress(args[4]));
            mimemessage.setRecipient(javax.mail.Message.RecipientType.TO, new InternetAddress(args[4]));
            mimemessage.setSubject("example encrypted message");
            mimemessage.setContent("example encrypted message", "text/plain");
            mimemessage.saveChanges();
            SMIMECapabilityVector smimecapabilityvector = new SMIMECapabilityVector();
            smimecapabilityvector.addCapability(SMIMECapability.dES_EDE3_CBC);
            smimecapabilityvector.addCapability(SMIMECapability.rC2_CBC, 128);
            smimecapabilityvector.addCapability(SMIMECapability.dES_CBC);
            ASN1EncodableVector asn1encodablevector = new ASN1EncodableVector();
            asn1encodablevector.add(new SMIMEEncryptionKeyPreferenceAttribute(new IssuerAndSerialNumber(new X509Name(((X509Certificate)acertificate[0]).getIssuerDN().getName()), ((X509Certificate)acertificate[0]).getSerialNumber())));
            asn1encodablevector.add(new SMIMECapabilitiesAttribute(smimecapabilityvector));
            SMIMESignedGenerator smimesignedgenerator = new SMIMESignedGenerator();
            smimesignedgenerator.addSigner(privatekey, (X509Certificate)acertificate[0], "DSA".equals(privatekey.getAlgorithm()) ? SMIMESignedGenerator.DIGEST_SHA1 : SMIMESignedGenerator.DIGEST_MD5, new AttributeTable(asn1encodablevector), null);
            ArrayList arraylist = new ArrayList();
            arraylist.add(acertificate[0]);
            CertStore certstore = CertStore.getInstance("Collection", new CollectionCertStoreParameters(arraylist), "BC");
            smimesignedgenerator.addCertificatesAndCRLs(certstore);
            javax.mail.internet.MimeMultipart mimemultipart = smimesignedgenerator.generate(mimemessage, "BC");
            MimeMessage mimemessage1 = new MimeMessage(session);
            for(Enumeration enumeration = mimemessage.getAllHeaderLines(); enumeration.hasMoreElements(); mimemessage1.addHeaderLine((String)enumeration.nextElement()));
            mimemessage1.setContent(mimemultipart);
            mimemessage1.saveChanges();
            SMIMEEnvelopedGenerator smimeenvelopedgenerator = new SMIMEEnvelopedGenerator();
            smimeenvelopedgenerator.addKeyTransRecipient((X509Certificate)acertificate[0]);
            MimeBodyPart mimebodypart = smimeenvelopedgenerator.generate(mimemessage1, SMIMEEnvelopedGenerator.RC2_CBC, "BC");
            ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
            mimebodypart.writeTo(bytearrayoutputstream);
            MimeMessage mimemessage2 = new MimeMessage(session, new ByteArrayInputStream(bytearrayoutputstream.toByteArray()));
            Enumeration enumeration1 = mimemessage.getAllHeaderLines();
            do
            {
                if(!enumeration1.hasMoreElements())
                    break;
                String s = (String)enumeration1.nextElement();
                if(!Strings.toLowerCase(s).startsWith("content-"))
                    mimemessage2.addHeaderLine(s);
            } while(true);
            Transport.send(mimemessage2);
        }
        catch(SMIMEException smimeexception)
        {
            smimeexception.getUnderlyingException().printStackTrace(System.err);
            smimeexception.printStackTrace(System.err);
        }
        catch(Exception exception)
        {
            exception.printStackTrace(System.err);
        }
    }
}
