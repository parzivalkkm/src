// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttachmentUnmarshaller.java

package javax.xml.bind.attachment;

import javax.activation.DataHandler;

public abstract class AttachmentUnmarshaller
{

    public AttachmentUnmarshaller()
    {
    }

    public abstract DataHandler getAttachmentAsDataHandler(String s);

    public abstract byte[] getAttachmentAsByteArray(String s);

    public boolean isXOPPackage()
    {
        return false;
    }
}
