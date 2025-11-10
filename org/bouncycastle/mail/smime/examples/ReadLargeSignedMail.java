// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.PrintStream;
import java.security.cert.CertStore;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Iterator;
import javax.mail.Session;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import org.bouncycastle.cms.SignerInformation;
import org.bouncycastle.cms.SignerInformationStore;
import org.bouncycastle.mail.smime.SMIMESignedParser;
import org.bouncycastle.mail.smime.util.SharedFileInputStream;

public class ReadLargeSignedMail
{

    public ReadLargeSignedMail()
    {
    }

    private static void verify(SMIMESignedParser smimesignedparser)
        throws Exception
    {
        CertStore certstore = smimesignedparser.getCertificatesAndCRLs("Collection", "BC");
        SignerInformationStore signerinformationstore = smimesignedparser.getSignerInfos();
        Collection collection = signerinformationstore.getSigners();
        for(Iterator iterator = collection.iterator(); iterator.hasNext();)
        {
            SignerInformation signerinformation = (SignerInformation)iterator.next();
            Collection collection1 = certstore.getCertificates(signerinformation.getSID());
            Iterator iterator1 = collection1.iterator();
            X509Certificate x509certificate = (X509Certificate)iterator1.next();
            if(signerinformation.verify(x509certificate, "BC"))
                System.out.println("signature verified");
            else
                System.out.println("signature failed!");
        }

    }

    public static void main(String args[])
        throws Exception
    {
        java.util.Properties properties = System.getProperties();
        Session session = Session.getDefaultInstance(properties, null);
        MimeMessage mimemessage = new MimeMessage(session, new SharedFileInputStream("signed.message"));
        if(mimemessage.isMimeType("multipart/signed"))
        {
            SMIMESignedParser smimesignedparser = new SMIMESignedParser((MimeMultipart)mimemessage.getContent());
            System.out.println("Status:");
            verify(smimesignedparser);
        } else
        if(mimemessage.isMimeType("application/pkcs7-mime"))
        {
            SMIMESignedParser smimesignedparser1 = new SMIMESignedParser(mimemessage);
            System.out.println("Status:");
            verify(smimesignedparser1);
        } else
        {
            System.err.println("Not a signed message!");
        }
    }
}
