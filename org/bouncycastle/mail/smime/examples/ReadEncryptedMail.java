// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.FileInputStream;
import java.io.PrintStream;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.Enumeration;
import javax.mail.Session;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.cms.*;
import org.bouncycastle.mail.smime.SMIMEEnveloped;
import org.bouncycastle.mail.smime.SMIMEUtil;

public class ReadEncryptedMail
{

    public ReadEncryptedMail()
    {
    }

    public static void main(String args[])
        throws Exception
    {
        if(args.length != 2)
        {
            System.err.println("usage: ReadEncryptedMail pkcs12Keystore password");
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
        X509Certificate x509certificate = (X509Certificate)keystore.getCertificate(s);
        RecipientId recipientid = new RecipientId();
        recipientid.setSerialNumber(x509certificate.getSerialNumber());
        recipientid.setIssuer(x509certificate.getIssuerX500Principal().getEncoded());
        java.util.Properties properties = System.getProperties();
        Session session = Session.getDefaultInstance(properties, null);
        MimeMessage mimemessage = new MimeMessage(session, new FileInputStream("encrypted.message"));
        SMIMEEnveloped smimeenveloped = new SMIMEEnveloped(mimemessage);
        RecipientInformationStore recipientinformationstore = smimeenveloped.getRecipientInfos();
        RecipientInformation recipientinformation = recipientinformationstore.get(recipientid);
        MimeBodyPart mimebodypart = SMIMEUtil.toMimeBodyPart(recipientinformation.getContent(keystore.getKey(s, null), "BC"));
        System.out.println("Message Contents");
        System.out.println("----------------");
        System.out.println(mimebodypart.getContent());
    }
}
