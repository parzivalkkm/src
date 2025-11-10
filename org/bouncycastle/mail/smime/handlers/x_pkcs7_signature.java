// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.handlers;

import java.awt.datatransfer.DataFlavor;
import java.io.*;
import javax.activation.*;
import javax.mail.MessagingException;
import javax.mail.internet.MimeBodyPart;

public class x_pkcs7_signature
    implements DataContentHandler
{

    public x_pkcs7_signature()
    {
    }

    public Object getContent(DataSource datasource)
        throws IOException
    {
        return datasource.getInputStream();
    }

    public Object getTransferData(DataFlavor dataflavor, DataSource datasource)
        throws IOException
    {
        if(ADF.equals(dataflavor))
            return getContent(datasource);
        else
            return null;
    }

    public DataFlavor[] getTransferDataFlavors()
    {
        return ADFs;
    }

    public void writeTo(Object obj, String s, OutputStream outputstream)
        throws IOException
    {
        if(obj instanceof MimeBodyPart)
            try
            {
                ((MimeBodyPart)obj).writeTo(outputstream);
            }
            catch(MessagingException messagingexception)
            {
                throw new IOException(messagingexception.getMessage());
            }
        else
        if(obj instanceof byte[])
            outputstream.write((byte[])obj);
        else
        if(obj instanceof InputStream)
        {
            InputStream inputstream = (InputStream)obj;
            int i;
            while((i = inputstream.read()) >= 0) 
                outputstream.write(i);
        } else
        {
            throw new IOException("unknown object in writeTo " + obj);
        }
    }

    static Class _mthclass$(String s)
    {
        return Class.forName(s);
        ClassNotFoundException classnotfoundexception;
        classnotfoundexception;
        throw new NoClassDefFoundError(classnotfoundexception.getMessage());
    }

    private static final ActivationDataFlavor ADF;
    private static final DataFlavor ADFs[];

    static 
    {
        ADF = new ActivationDataFlavor(javax.mail.internet.MimeBodyPart.class, "application/x-pkcs7-signature", "Signature");
        ADFs = (new DataFlavor[] {
            ADF
        });
    }
}
