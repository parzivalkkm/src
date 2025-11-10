// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.handlers;

import java.awt.datatransfer.DataFlavor;
import java.io.*;
import javax.activation.*;
import javax.mail.MessagingException;
import javax.mail.internet.MimeBodyPart;
import org.bouncycastle.mail.smime.SMIMEStreamingProcessor;

public class PKCS7ContentHandler
    implements DataContentHandler
{

    PKCS7ContentHandler(ActivationDataFlavor activationdataflavor, DataFlavor adataflavor[])
    {
        _adf = activationdataflavor;
        _dfs = adataflavor;
    }

    public Object getContent(DataSource datasource)
        throws IOException
    {
        return datasource.getInputStream();
    }

    public Object getTransferData(DataFlavor dataflavor, DataSource datasource)
        throws IOException
    {
        if(_adf.equals(dataflavor))
            return getContent(datasource);
        else
            return null;
    }

    public DataFlavor[] getTransferDataFlavors()
    {
        return _dfs;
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
            Object obj1 = (InputStream)obj;
            if(!(obj1 instanceof BufferedInputStream))
                obj1 = new BufferedInputStream(((InputStream) (obj1)));
            int i;
            while((i = ((InputStream) (obj1)).read()) >= 0) 
                outputstream.write(i);
        } else
        if(obj instanceof SMIMEStreamingProcessor)
        {
            SMIMEStreamingProcessor smimestreamingprocessor = (SMIMEStreamingProcessor)obj;
            smimestreamingprocessor.write(outputstream);
        } else
        {
            throw new IOException("unknown object in writeTo " + obj);
        }
    }

    private final ActivationDataFlavor _adf;
    private final DataFlavor _dfs[];
}
