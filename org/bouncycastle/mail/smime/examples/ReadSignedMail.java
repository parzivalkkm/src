// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.FileInputStream;
import java.io.PrintStream;
import java.security.cert.CertStore;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Iterator;
import javax.mail.*;
import javax.mail.internet.*;
import org.bouncycastle.cms.SignerInformation;
import org.bouncycastle.cms.SignerInformationStore;
import org.bouncycastle.mail.smime.SMIMESigned;

public class ReadSignedMail
{

    public ReadSignedMail()
    {
    }

    private static void verify(SMIMESigned smimesigned)
        throws Exception
    {
        CertStore certstore = smimesigned.getCertificatesAndCRLs("Collection", "BC");
        SignerInformationStore signerinformationstore = smimesigned.getSignerInfos();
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
        MimeMessage mimemessage = new MimeMessage(session, new FileInputStream("signed.message"));
        if(mimemessage.isMimeType("multipart/signed"))
        {
            SMIMESigned smimesigned = new SMIMESigned((MimeMultipart)mimemessage.getContent());
            MimeBodyPart mimebodypart = smimesigned.getContent();
            System.out.println("Content:");
            Object obj = mimebodypart.getContent();
            if(obj instanceof String)
                System.out.println((String)obj);
            else
            if(obj instanceof Multipart)
            {
                Multipart multipart = (Multipart)obj;
                int i = multipart.getCount();
                for(int j = 0; j < i; j++)
                {
                    BodyPart bodypart = multipart.getBodyPart(j);
                    Object obj2 = bodypart.getContent();
                    System.out.println("Part " + j);
                    System.out.println("---------------------------");
                    if(obj2 instanceof String)
                        System.out.println((String)obj2);
                    else
                        System.out.println("can't print...");
                }

            }
            System.out.println("Status:");
            verify(smimesigned);
        } else
        if(mimemessage.isMimeType("application/pkcs7-mime") || mimemessage.isMimeType("application/x-pkcs7-mime"))
        {
            SMIMESigned smimesigned1 = new SMIMESigned(mimemessage);
            MimeBodyPart mimebodypart1 = smimesigned1.getContent();
            System.out.println("Content:");
            Object obj1 = mimebodypart1.getContent();
            if(obj1 instanceof String)
                System.out.println((String)obj1);
            System.out.println("Status:");
            verify(smimesigned1);
        } else
        {
            System.err.println("Not a signed message!");
        }
    }
}
