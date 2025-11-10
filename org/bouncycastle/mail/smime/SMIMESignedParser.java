// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.*;
import javax.activation.CommandMap;
import javax.activation.MailcapCommandMap;
import javax.mail.*;
import javax.mail.internet.*;
import org.bouncycastle.cms.*;

// Referenced classes of package org.bouncycastle.mail.smime:
//            SMIMEException, SMIMEUtil

public class SMIMESignedParser extends CMSSignedDataParser
{
    private static class TemporaryFileInputStream extends BufferedInputStream
    {

        public void close()
            throws IOException
        {
            super.close();
            _file.delete();
        }

        private final File _file;

        TemporaryFileInputStream(File file)
            throws FileNotFoundException
        {
            super(new FileInputStream(file));
            _file = file;
        }
    }


    private static InputStream getInputStream(Part part)
        throws MessagingException
    {
        if(part.isMimeType("multipart/signed"))
            throw new MessagingException("attempt to create signed data object from multipart content - use MimeMultipart constructor.");
        return part.getInputStream();
        IOException ioexception;
        ioexception;
        throw new MessagingException("can't extract input stream: " + ioexception);
    }

    private static File getTmpFile()
        throws MessagingException
    {
        return File.createTempFile("bcMail", ".mime");
        IOException ioexception;
        ioexception;
        throw new MessagingException("can't extract input stream: " + ioexception);
    }

    private static CMSTypedStream getSignedInputStream(BodyPart bodypart, String s, File file)
        throws MessagingException
    {
        TemporaryFileInputStream temporaryfileinputstream;
        BufferedOutputStream bufferedoutputstream = new BufferedOutputStream(new FileOutputStream(file));
        SMIMEUtil.outputBodyPart(bufferedoutputstream, bodypart, s);
        bufferedoutputstream.close();
        temporaryfileinputstream = new TemporaryFileInputStream(file);
        return new CMSTypedStream(temporaryfileinputstream);
        IOException ioexception;
        ioexception;
        throw new MessagingException("can't extract input stream: " + ioexception);
    }

    public SMIMESignedParser(MimeMultipart mimemultipart)
        throws MessagingException, CMSException
    {
        this(mimemultipart, getTmpFile());
    }

    public SMIMESignedParser(MimeMultipart mimemultipart, File file)
        throws MessagingException, CMSException
    {
        this(mimemultipart, "7bit", file);
    }

    public SMIMESignedParser(MimeMultipart mimemultipart, String s)
        throws MessagingException, CMSException
    {
        this(mimemultipart, s, getTmpFile());
    }

    public SMIMESignedParser(MimeMultipart mimemultipart, String s, File file)
        throws MessagingException, CMSException
    {
        super(getSignedInputStream(mimemultipart.getBodyPart(0), s, file), getInputStream(mimemultipart.getBodyPart(1)));
        message = mimemultipart;
        content = (MimeBodyPart)mimemultipart.getBodyPart(0);
        drainContent();
    }

    public SMIMESignedParser(Part part)
        throws MessagingException, CMSException, SMIMEException
    {
        super(getInputStream(part));
        message = part;
        CMSTypedStream cmstypedstream = getSignedContent();
        if(cmstypedstream != null)
            content = SMIMEUtil.toWriteOnceBodyPart(cmstypedstream);
    }

    public SMIMESignedParser(Part part, File file)
        throws MessagingException, CMSException, SMIMEException
    {
        super(getInputStream(part));
        message = part;
        CMSTypedStream cmstypedstream = getSignedContent();
        if(cmstypedstream != null)
            content = SMIMEUtil.toMimeBodyPart(cmstypedstream, file);
    }

    public MimeBodyPart getContent()
    {
        return content;
    }

    public MimeMessage getContentAsMimeMessage(Session session)
        throws MessagingException, IOException
    {
        return new MimeMessage(session, getSignedContent().getContentStream());
    }

    public Object getContentWithSignature()
    {
        return message;
    }

    private void drainContent()
        throws CMSException
    {
        try
        {
            getSignedContent().drain();
        }
        catch(IOException ioexception)
        {
            throw new CMSException("unable to read content for verification: " + ioexception, ioexception);
        }
    }

    Object message;
    MimeBodyPart content;

    static 
    {
        MailcapCommandMap mailcapcommandmap = (MailcapCommandMap)CommandMap.getDefaultCommandMap();
        mailcapcommandmap.addMailcap("application/pkcs7-signature;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.pkcs7_signature");
        mailcapcommandmap.addMailcap("application/pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.pkcs7_mime");
        mailcapcommandmap.addMailcap("application/x-pkcs7-signature;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.x_pkcs7_signature");
        mailcapcommandmap.addMailcap("application/x-pkcs7-mime;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.x_pkcs7_mime");
        mailcapcommandmap.addMailcap("multipart/signed;; x-java-content-handler=org.bouncycastle.mail.smime.handlers.multipart_signed");
        CommandMap.setDefaultCommandMap(mailcapcommandmap);
    }
}
