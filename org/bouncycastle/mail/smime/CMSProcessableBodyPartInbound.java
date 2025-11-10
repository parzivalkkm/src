// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime;

import java.io.IOException;
import java.io.OutputStream;
import javax.mail.BodyPart;
import javax.mail.MessagingException;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.CMSProcessable;

// Referenced classes of package org.bouncycastle.mail.smime:
//            SMIMEUtil

public class CMSProcessableBodyPartInbound
    implements CMSProcessable
{

    public CMSProcessableBodyPartInbound(BodyPart bodypart)
    {
        this(bodypart, "7bit");
    }

    public CMSProcessableBodyPartInbound(BodyPart bodypart, String s)
    {
        bodyPart = bodypart;
        defaultContentTransferEncoding = s;
    }

    public void write(OutputStream outputstream)
        throws IOException, CMSException
    {
        try
        {
            SMIMEUtil.outputBodyPart(outputstream, bodyPart, defaultContentTransferEncoding);
        }
        catch(MessagingException messagingexception)
        {
            throw new CMSException("can't write BodyPart to stream: " + messagingexception, messagingexception);
        }
    }

    public Object getContent()
    {
        return bodyPart;
    }

    private final BodyPart bodyPart;
    private final String defaultContentTransferEncoding;
}
