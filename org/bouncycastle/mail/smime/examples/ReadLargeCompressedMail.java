// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.examples;

import javax.mail.Session;
import javax.mail.internet.MimeMessage;
import org.bouncycastle.mail.smime.SMIMECompressedParser;
import org.bouncycastle.mail.smime.SMIMEUtil;
import org.bouncycastle.mail.smime.util.SharedFileInputStream;

// Referenced classes of package org.bouncycastle.mail.smime.examples:
//            ExampleUtils

public class ReadLargeCompressedMail
{

    public ReadLargeCompressedMail()
    {
    }

    public static void main(String args[])
        throws Exception
    {
        java.util.Properties properties = System.getProperties();
        Session session = Session.getDefaultInstance(properties, null);
        MimeMessage mimemessage = new MimeMessage(session, new SharedFileInputStream("compressed.message"));
        SMIMECompressedParser smimecompressedparser = new SMIMECompressedParser(mimemessage);
        org.bouncycastle.mail.smime.util.FileBackedMimeBodyPart filebackedmimebodypart = SMIMEUtil.toMimeBodyPart(smimecompressedparser.getContent());
        ExampleUtils.dumpContent(filebackedmimebodypart, args[0]);
    }
}
