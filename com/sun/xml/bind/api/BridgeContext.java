// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BridgeContext.java

package com.sun.xml.bind.api;

import javax.xml.bind.ValidationEventHandler;
import javax.xml.bind.attachment.AttachmentMarshaller;
import javax.xml.bind.attachment.AttachmentUnmarshaller;

/**
 * @deprecated Class BridgeContext is deprecated
 */

public abstract class BridgeContext
{

    protected BridgeContext()
    {
    }

    public abstract void setErrorHandler(ValidationEventHandler validationeventhandler);

    public abstract void setAttachmentMarshaller(AttachmentMarshaller attachmentmarshaller);

    public abstract void setAttachmentUnmarshaller(AttachmentUnmarshaller attachmentunmarshaller);

    public abstract AttachmentMarshaller getAttachmentMarshaller();

    public abstract AttachmentUnmarshaller getAttachmentUnmarshaller();
}
