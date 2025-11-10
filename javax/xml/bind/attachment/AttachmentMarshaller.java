// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttachmentMarshaller.java

package javax.xml.bind.attachment;

import javax.activation.DataHandler;

public abstract class AttachmentMarshaller
{

    public AttachmentMarshaller()
    {
    }

    public abstract String addMtomAttachment(DataHandler datahandler, String s, String s1);

    public abstract String addMtomAttachment(byte abyte0[], int i, int j, String s, String s1, String s2);

    public boolean isXOPPackage()
    {
        return false;
    }

    public abstract String addSwaRefAttachment(DataHandler datahandler);
}
