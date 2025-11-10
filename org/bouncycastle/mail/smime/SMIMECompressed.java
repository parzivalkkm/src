// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.IOException;
import java.io.InputStream;
import javax.mail.MessagingException;
import javax.mail.Part;
import javax.mail.internet.*;
import org.bouncycastle.cms.CMSCompressedData;
import org.bouncycastle.cms.CMSException;

public class SMIMECompressed extends CMSCompressedData
{

    private static InputStream getInputStream(Part part)
        throws MessagingException
    {
        return part.getInputStream();
        IOException ioexception;
        ioexception;
        throw new MessagingException("can't extract input stream: " + ioexception);
    }

    public SMIMECompressed(MimeBodyPart mimebodypart)
        throws MessagingException, CMSException
    {
        super(getInputStream(mimebodypart));
        message = mimebodypart;
    }

    public SMIMECompressed(MimeMessage mimemessage)
        throws MessagingException, CMSException
    {
        super(getInputStream(mimemessage));
        message = mimemessage;
    }

    public MimePart getCompressedContent()
    {
        return message;
    }

    MimePart message;
}
