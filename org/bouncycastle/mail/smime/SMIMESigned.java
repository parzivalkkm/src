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
//            CMSProcessableBodyPartInbound, SMIMEException, SMIMEUtil

public class SMIMESigned extends CMSSignedData
{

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

    public SMIMESigned(MimeMultipart mimemultipart)
        throws MessagingException, CMSException
    {
        super(new CMSProcessableBodyPartInbound(mimemultipart.getBodyPart(0)), getInputStream(mimemultipart.getBodyPart(1)));
        message = mimemultipart;
        content = (MimeBodyPart)mimemultipart.getBodyPart(0);
    }

    public SMIMESigned(MimeMultipart mimemultipart, String s)
        throws MessagingException, CMSException
    {
        super(new CMSProcessableBodyPartInbound(mimemultipart.getBodyPart(0), s), getInputStream(mimemultipart.getBodyPart(1)));
        message = mimemultipart;
        content = (MimeBodyPart)mimemultipart.getBodyPart(0);
    }

    public SMIMESigned(Part part)
        throws MessagingException, CMSException, SMIMEException
    {
        super(getInputStream(part));
        message = part;
        CMSProcessable cmsprocessable = getSignedContent();
        if(cmsprocessable != null)
        {
            byte abyte0[] = (byte[])cmsprocessable.getContent();
            content = SMIMEUtil.toMimeBodyPart(abyte0);
        }
    }

    public MimeBodyPart getContent()
    {
        return content;
    }

    public MimeMessage getContentAsMimeMessage(Session session)
        throws MessagingException, IOException
    {
        Object obj = getSignedContent().getContent();
        byte abyte0[] = null;
        if(obj instanceof byte[])
            abyte0 = (byte[])obj;
        else
        if(obj instanceof MimePart)
        {
            MimePart mimepart = (MimePart)obj;
            ByteArrayOutputStream bytearrayoutputstream;
            if(mimepart.getSize() > 0)
                bytearrayoutputstream = new ByteArrayOutputStream(mimepart.getSize());
            else
                bytearrayoutputstream = new ByteArrayOutputStream();
            mimepart.writeTo(bytearrayoutputstream);
            abyte0 = bytearrayoutputstream.toByteArray();
        } else
        {
            String s = "<null>";
            if(obj != null)
                s = obj.getClass().getName();
            throw new MessagingException("Could not transfrom content of type " + s + " into MimeMessage.");
        }
        if(abyte0 != null)
        {
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte0);
            return new MimeMessage(session, bytearrayinputstream);
        } else
        {
            return null;
        }
    }

    public Object getContentWithSignature()
    {
        return message;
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
