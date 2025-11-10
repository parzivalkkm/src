// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.*;
import javax.mail.MessagingException;
import javax.mail.Part;
import javax.mail.internet.*;
import org.bouncycastle.cms.CMSEnvelopedDataParser;
import org.bouncycastle.cms.CMSException;

public class SMIMEEnvelopedParser extends CMSEnvelopedDataParser
{

    private static InputStream getInputStream(Part part, int i)
        throws MessagingException
    {
        InputStream inputstream = part.getInputStream();
        if(i == 0)
            return new BufferedInputStream(inputstream);
        return new BufferedInputStream(inputstream, i);
        IOException ioexception;
        ioexception;
        throw new MessagingException("can't extract input stream: " + ioexception);
    }

    public SMIMEEnvelopedParser(MimeBodyPart mimebodypart)
        throws IOException, MessagingException, CMSException
    {
        this(mimebodypart, 0);
    }

    public SMIMEEnvelopedParser(MimeMessage mimemessage)
        throws IOException, MessagingException, CMSException
    {
        this(mimemessage, 0);
    }

    public SMIMEEnvelopedParser(MimeBodyPart mimebodypart, int i)
        throws IOException, MessagingException, CMSException
    {
        super(getInputStream(mimebodypart, i));
        message = mimebodypart;
    }

    public SMIMEEnvelopedParser(MimeMessage mimemessage, int i)
        throws IOException, MessagingException, CMSException
    {
        super(getInputStream(mimemessage, i));
        message = mimemessage;
    }

    public MimePart getEncryptedContent()
    {
        return message;
    }

    private final MimePart message;
}
