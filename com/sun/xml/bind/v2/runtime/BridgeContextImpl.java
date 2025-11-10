// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BridgeContextImpl.java

package com.sun.xml.bind.v2.runtime;

import com.sun.xml.bind.api.BridgeContext;
import com.sun.xml.bind.v2.runtime.unmarshaller.UnmarshallerImpl;
import javax.xml.bind.JAXBException;
import javax.xml.bind.ValidationEventHandler;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.bind.attachment.AttachmentUnmarshaller;

// Referenced classes of package com.sun.xml.bind.v2.runtime:
//            JAXBContextImpl, MarshallerImpl

public final class BridgeContextImpl extends BridgeContext
{

    BridgeContextImpl(JAXBContextImpl context)
    {
        unmarshaller = context.createUnmarshaller();
        marshaller = context.createMarshaller();
    }

    public void setErrorHandler(ValidationEventHandler handler)
    {
        try
        {
            unmarshaller.setEventHandler(handler);
            marshaller.setEventHandler(handler);
        }
        catch(JAXBException e)
        {
            throw new Error(e);
        }
    }

    public void setAttachmentMarshaller(AttachmentMarshaller m)
    {
        marshaller.setAttachmentMarshaller(m);
    }

    public void setAttachmentUnmarshaller(AttachmentUnmarshaller u)
    {
        unmarshaller.setAttachmentUnmarshaller(u);
    }

    public AttachmentMarshaller getAttachmentMarshaller()
    {
        return marshaller.getAttachmentMarshaller();
    }

    public AttachmentUnmarshaller getAttachmentUnmarshaller()
    {
        return unmarshaller.getAttachmentUnmarshaller();
    }

    public final UnmarshallerImpl unmarshaller;
    public final MarshallerImpl marshaller;
}
