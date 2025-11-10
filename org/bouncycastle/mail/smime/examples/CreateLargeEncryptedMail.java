// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.*;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.internet.*;
import org.bouncycastle.mail.smime.SMIMEEnvelopedGenerator;

// Referenced classes of package org.bouncycastle.mail.smime.examples:
//            ExampleUtils

public class CreateLargeEncryptedMail
{

    public CreateLargeEncryptedMail()
    {
    }

    public static void main(String args[])
        throws Exception
    {
        if(args.length != 3)
        {
            System.err.println("usage: CreateLargeEncryptedMail pkcs12Keystore password inputFile");
            System.exit(0);
        }
        KeyStore keystore = KeyStore.getInstance("PKCS12", "BC");
        String s = ExampleUtils.findKeyAlias(keystore, args[0], args[1].toCharArray());
        java.security.cert.Certificate acertificate[] = keystore.getCertificateChain(s);
        SMIMEEnvelopedGenerator smimeenvelopedgenerator = new SMIMEEnvelopedGenerator();
        smimeenvelopedgenerator.addKeyTransRecipient((X509Certificate)acertificate[0]);
        MimeBodyPart mimebodypart = new MimeBodyPart();
        mimebodypart.setDataHandler(new DataHandler(new FileDataSource(new File(args[2]))));
        mimebodypart.setHeader("Content-Type", "application/octet-stream");
        mimebodypart.setHeader("Content-Transfer-Encoding", "binary");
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
