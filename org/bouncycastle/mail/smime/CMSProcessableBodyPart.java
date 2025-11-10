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

public class CMSProcessableBodyPart
    implements CMSProcessable
{

    public CMSProcessableBodyPart(BodyPart bodypart)
    {
        bodyPart = bodypart;
    }

    public void write(OutputStream outputstream)
        throws IOException, CMSException
    {
        try
        {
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
}
