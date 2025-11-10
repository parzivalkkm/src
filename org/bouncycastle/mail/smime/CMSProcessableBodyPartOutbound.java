// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.IOException;
import java.io.OutputStream;
import javax.mail.BodyPart;
import javax.mail.MessagingException;
import javax.mail.internet.MimeBodyPart;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.CMSProcessable;
import org.bouncycastle.mail.smime.util.CRLFOutputStream;

// Referenced classes of package org.bouncycastle.mail.smime:
//            SMIMEUtil

public class CMSProcessableBodyPartOutbound
    implements CMSProcessable
{

    public CMSProcessableBodyPartOutbound(BodyPart bodypart)
    {
        bodyPart = bodypart;
    }

    public CMSProcessableBodyPartOutbound(BodyPart bodypart, String s)
    {
        bodyPart = bodypart;
        defaultContentTransferEncoding = s;
    }

    public void write(OutputStream outputstream)
        throws IOException, CMSException
    {
        try
        {
            if(SMIMEUtil.isCanonicalisationRequired((MimeBodyPart)bodyPart, defaultContentTransferEncoding))
                outputstream = new CRLFOutputStream(outputstream);
            bodyPart.writeTo(outputstream);
        }
        catch(MessagingException messagingexception)
        {
            throw new CMSException("can't write BodyPart to stream.", messagingexception);
        }
    }

    public Object getContent()
    {
        return bodyPart;
    }

    private BodyPart bodyPart;
    private String defaultContentTransferEncoding;
}
