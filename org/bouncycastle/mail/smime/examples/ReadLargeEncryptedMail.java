// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.PrintStream;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import javax.mail.Session;
import javax.mail.internet.MimeMessage;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.cms.*;
import org.bouncycastle.mail.smime.SMIMEEnvelopedParser;
import org.bouncycastle.mail.smime.SMIMEUtil;
import org.bouncycastle.mail.smime.util.SharedFileInputStream;

// Referenced classes of package org.bouncycastle.mail.smime.examples:
//            ExampleUtils

public class ReadLargeEncryptedMail
{

    public ReadLargeEncryptedMail()
    {
    }

    public static void main(String args[])
        throws Exception
    {
        if(args.length != 3)
        {
            System.err.println("usage: ReadLargeEncryptedMail pkcs12Keystore password outputFile");
            System.exit(0);
        }
        KeyStore keystore = KeyStore.getInstance("PKCS12", "BC");
        String s = ExampleUtils.findKeyAlias(keystore, args[0], args[1].toCharArray());
        X509Certificate x509certificate = (X509Certificate)keystore.getCertificate(s);
        RecipientId recipientid = new RecipientId();
        recipientid.setSerialNumber(x509certificate.getSerialNumber());
        recipientid.setIssuer(x509certificate.getIssuerX500Principal().getEncoded());
        java.util.Properties properties = System.getProperties();
        Session session = Session.getDefaultInstance(properties, null);
        MimeMessage mimemessage = new MimeMessage(session, new SharedFileInputStream("encrypted.message"));
        SMIMEEnvelopedParser smimeenvelopedparser = new SMIMEEnvelopedParser(mimemessage);
        RecipientInformationStore recipientinformationstore = smimeenvelopedparser.getRecipientInfos();
        RecipientInformation recipientinformation = recipientinformationstore.get(recipientid);
        org.bouncycastle.mail.smime.util.FileBackedMimeBodyPart filebackedmimebodypart = SMIMEUtil.toMimeBodyPart(recipientinformation.getContentStream(keystore.getKey(s, null), "BC"));
        ExampleUtils.dumpContent(filebackedmimebodypart, args[2]);
    }
}
