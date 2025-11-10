// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.FileInputStream;
import java.io.PrintStream;
import javax.mail.Session;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import org.bouncycastle.mail.smime.SMIMECompressed;
import org.bouncycastle.mail.smime.SMIMEUtil;

public class ReadCompressedMail
{

    public ReadCompressedMail()
    {
    }

    public static void main(String args[])
        throws Exception
    {
        java.util.Properties properties = System.getProperties();
        Session session = Session.getDefaultInstance(properties, null);
        MimeMessage mimemessage = new MimeMessage(session, new FileInputStream("compressed.message"));
        SMIMECompressed smimecompressed = new SMIMECompressed(mimemessage);
        MimeBodyPart mimebodypart = SMIMEUtil.toMimeBodyPart(smimecompressed.getContent());
        System.out.println("Message Contents");
        System.out.println("----------------");
        System.out.println(mimebodypart.getContent());
    }
}
