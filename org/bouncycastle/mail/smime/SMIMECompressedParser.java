// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.*;
import javax.mail.MessagingException;
import javax.mail.Part;
import javax.mail.internet.*;
import org.bouncycastle.cms.CMSCompressedDataParser;
import org.bouncycastle.cms.CMSException;

public class SMIMECompressedParser extends CMSCompressedDataParser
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

    public SMIMECompressedParser(MimeBodyPart mimebodypart)
        throws MessagingException, CMSException
    {
        this(mimebodypart, 0);
    }

    public SMIMECompressedParser(MimeMessage mimemessage)
        throws MessagingException, CMSException
    {
        this(mimemessage, 0);
    }

    public SMIMECompressedParser(MimeBodyPart mimebodypart, int i)
        throws MessagingException, CMSException
    {
        super(getInputStream(mimebodypart, i));
        message = mimebodypart;
    }

    public SMIMECompressedParser(MimeMessage mimemessage, int i)
        throws MessagingException, CMSException
    {
        super(getInputStream(mimemessage, i));
        message = mimemessage;
    }

    public MimePart getCompressedContent()
    {
        return message;
    }

    private final MimePart message;
}
