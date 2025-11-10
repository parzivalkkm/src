// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.*;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.internet.*;
import org.bouncycastle.mail.smime.SMIMEEnvelopedGenerator;

public class CreateEncryptedMail
{

    public CreateEncryptedMail()
    {
    }

    public static void main(String args[])
        throws Exception
    {
        if(args.length != 2)
        {
            System.err.println("usage: CreateEncryptedMail pkcs12Keystore password");
            System.exit(0);
        }
        KeyStore keystore = KeyStore.getInstance("PKCS12", "BC");
        keystore.load(new FileInputStream(args[0]), args[1].toCharArray());
        Enumeration enumeration = keystore.aliases();
        String s = null;
        do
        {
            if(!enumeration.hasMoreElements())
                break;
            String s1 = (String)enumeration.nextElement();
            if(keystore.isKeyEntry(s1))
                s = s1;
        } while(true);
        if(s == null)
        {
            System.err.println("can't find a private key!");
            System.exit(0);
        }
        java.security.cert.Certificate acertificate[] = keystore.getCertificateChain(s);
        SMIMEEnvelopedGenerator smimeenvelopedgenerator = new SMIMEEnvelopedGenerator();
        smimeenvelopedgenerator.addKeyTransRecipient((X509Certificate)acertificate[0]);
        MimeBodyPart mimebodypart = new MimeBodyPart();
        mimebodypart.setText("Hello world!");
        MimeBodyPart mimebodypart1 = smimeenvelopedgenerator.generate(mimebodypart, SMIMEEnvelopedGenerator.RC2_CBC, "BC");
        java.util.Properties properties = System.getProperties();
        Session session = Session.getDefaultInstance(properties, null);
        InternetAddress internetaddress = new InternetAddress("\"Eric H. Echidna\"<eric@bouncycastle.org>");
        InternetAddress internetaddress1 = new InternetAddress("example@bouncycastle.org");
        MimeMessage mimemessage = new MimeMessage(session);
        mimemessage.setFrom(internetaddress);
        mimemessage.setRecipient(javax.mail.Message.RecipientType.TO, internetaddress1);
        mimemessage.setSubject("example encrypted message");
        mimemessage.setContent(mimebodypart1.getContent(), mimebodypart1.getContentType());
        mimemessage.saveChanges();
        mimemessage.writeTo(new FileOutputStream("encrypted.message"));
    }
}
