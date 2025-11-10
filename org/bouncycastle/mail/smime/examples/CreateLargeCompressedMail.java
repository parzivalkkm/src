// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import java.io.File;
import java.io.FileOutputStream;
import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.internet.*;
import org.bouncycastle.mail.smime.SMIMECompressedGenerator;

public class CreateLargeCompressedMail
{

    public CreateLargeCompressedMail()
    {
    }

    public static void main(String args[])
        throws Exception
    {
        SMIMECompressedGenerator smimecompressedgenerator = new SMIMECompressedGenerator();
        MimeBodyPart mimebodypart = new MimeBodyPart();
        mimebodypart.setDataHandler(new DataHandler(new FileDataSource(new File(args[0]))));
        mimebodypart.setHeader("Content-Type", "application/octet-stream");
        mimebodypart.setHeader("Content-Transfer-Encoding", "binary");
        MimeBodyPart mimebodypart1 = smimecompressedgenerator.generate(mimebodypart, "1.2.840.113549.1.9.16.3.8");
        java.util.Properties properties = System.getProperties();
        Session session = Session.getDefaultInstance(properties, null);
        InternetAddress internetaddress = new InternetAddress("\"Eric H. Echidna\"<eric@bouncycastle.org>");
        InternetAddress internetaddress1 = new InternetAddress("example@bouncycastle.org");
        MimeMessage mimemessage = new MimeMessage(session);
        mimemessage.setFrom(internetaddress);
        mimemessage.setRecipient(javax.mail.Message.RecipientType.TO, internetaddress1);
        mimemessage.setSubject("example compressed message");
        mimemessage.setContent(mimebodypart1.getContent(), mimebodypart1.getContentType());
        mimemessage.saveChanges();
        mimemessage.writeTo(new FileOutputStream("compressed.message"));
    }
}
